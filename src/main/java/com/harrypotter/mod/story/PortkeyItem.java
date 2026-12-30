package com.harrypotter.mod.story;

import com.harrypotter.mod.init.ModEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

public class PortkeyItem extends Item {
    public PortkeyItem(Properties properties) {
        super(properties);
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (world.isClientSide) return ActionResult.success(stack);
        if (world.dimension() != World.OVERWORLD) {
            player.displayClientMessage(new StringTextComponent("Портключ работает только в обычном мире."), true);
            return ActionResult.fail(stack);
        }
        int year = Math.min(Story.year(player), 7);
        CompoundNBT data = Story.data(player);
        boolean first = !data.contains("place");
        BlockPos origin = first ? player.blockPosition().offset(16, -1, -7) : BlockPos.of(data.getLong("place"));
        if (first) {
            build((ServerWorld) world, origin, year);
            data.putLong("place", origin.asLong());
        }
        player.teleportTo(origin.getX() + 2.5D, origin.getY() + 1, origin.getZ() + 7.5D);
        populate((ServerWorld) world, origin, player);
        player.displayClientMessage(new StringTextComponent("§6" + Story.task(player)), false);
        return ActionResult.success(stack);
    }

    private static void box(ServerWorld world, BlockPos o, int sx, int sy, int sz, BlockState wall, boolean roof) {
        for (int x = 0; x < sx; x++) {
            for (int z = 0; z < sz; z++) {
                for (int y = 0; y <= sy; y++) {
                    boolean edge = x == 0 || z == 0 || x == sx - 1 || z == sz - 1;
                    boolean solid = y == 0 || edge || (roof && y == sy);
                    BlockState state = solid ? wall : Blocks.AIR.defaultBlockState();
                    if (y == 0 && x % 4 == 2 && z % 4 == 2) state = Blocks.GLOWSTONE.defaultBlockState();
                    world.setBlock(o.offset(x, y, z), state, 2);
                }
            }
        }
    }

    private static void build(ServerWorld world, BlockPos o, int year) {
        BlockState wall;
        switch (year) {
            case 2: wall = Blocks.MOSSY_COBBLESTONE.defaultBlockState(); break;
            case 3: wall = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(); break;
            case 4: wall = Blocks.COARSE_DIRT.defaultBlockState(); break;
            case 5: wall = Blocks.NETHER_BRICKS.defaultBlockState(); break;
            case 6: wall = Blocks.STONE.defaultBlockState(); break;
            default: wall = Blocks.STONE_BRICKS.defaultBlockState();
        }
        boolean open = year == 4 || year == 7;
        box(world, o, 25, year == 4 ? 1 : 7, 15, wall, !open);

        if (year == 1 || year == 7) {
            for (int x : new int[]{-4, 24}) {
                for (int z : new int[]{-4, 14}) {
                    box(world, o.offset(x, 0, z), 5, 16, 5, wall, true);
                }
            }
        }
        door(world, o.offset(0, 1, 7));
        for (int i = 4; i < 22; i += 4) {
            if (year == 2) {
                world.setBlock(o.offset(i, 1, 2), Blocks.COBWEB.defaultBlockState(), 2);
                world.setBlock(o.offset(i, 1, 12), Blocks.COBWEB.defaultBlockState(), 2);
            } else if (year == 4) {
                world.setBlock(o.offset(i, 1, 3), Blocks.COBBLESTONE_WALL.defaultBlockState(), 2);
                world.setBlock(o.offset(i, 1, 11), Blocks.COBBLESTONE_WALL.defaultBlockState(), 2);
            } else if (year == 6) {
                world.setBlock(o.offset(i, 0, 3), Blocks.WATER.defaultBlockState(), 2);
                world.setBlock(o.offset(i, 0, 11), Blocks.WATER.defaultBlockState(), 2);
            }
        }
        if (year == 1) {
            // Большой зал отделён стеной от подземелья
            for (int z = 1; z < 14; z++) {
                for (int y = 1; y < 7; y++) {
                    world.setBlock(o.offset(8, y, z), wall, 2);
                }
            }
            door(world, o.offset(8, 1, 7));
            spawn(world, ModEntities.DUMBLEDORE.get(), o.offset(3, 1, 3));
            spawn(world, ModEntities.HERMIONE.get(), o.offset(3, 1, 11));
            spawn(world, ModEntities.RON.get(), o.offset(5, 1, 11));
        }
    }

    private static void door(ServerWorld world, BlockPos pos) {
        BlockState door = Blocks.OAK_DOOR.defaultBlockState()
                .setValue(net.minecraft.block.DoorBlock.FACING, net.minecraft.util.Direction.EAST);
        world.setBlock(pos, door.setValue(net.minecraft.block.DoorBlock.HALF,
                net.minecraft.state.properties.DoubleBlockHalf.LOWER), 18);
        world.setBlock(pos.above(), door.setValue(net.minecraft.block.DoorBlock.HALF,
                net.minecraft.state.properties.DoubleBlockHalf.UPPER), 18);
    }

    public static void populate(ServerWorld world, BlockPos o, PlayerEntity player) {
        String[] q = Story.current(player);
        if (q == null || q[0].equals("CAST")) return;
        net.minecraft.util.ResourceLocation id = new net.minecraft.util.ResourceLocation(q[1]);
        AxisAlignedBB area = new AxisAlignedBB(o, o.offset(25, 8, 15));
        if (q[0].equals("ITEM")) {
            Item item = net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(id);
            boolean there = !world.getEntitiesOfClass(net.minecraft.entity.item.ItemEntity.class, area,
                    e -> e.getItem().getItem() == item).isEmpty();
            if (!there) {
                net.minecraft.entity.item.ItemEntity drop = new net.minecraft.entity.item.ItemEntity(
                        world, o.getX() + 20.5D, o.getY() + 1.5D, o.getZ() + 7.5D, new ItemStack(item));
                drop.setExtendedLifetime();
                world.addFreshEntity(drop);
            }
            return;
        }
        EntityType<?> type = net.minecraftforge.registries.ForgeRegistries.ENTITIES.getValue(id);
        int alive = world.getEntitiesOfClass(MobEntity.class, area, e -> e.getType() == type && e.isAlive()).size();
        int need = q[0].equals("TALK") ? 1 : Integer.parseInt(q[2]) - Story.data(player).getInt("kills");
        for (int i = alive; i < need; i++) {
            spawn(world, type, q[0].equals("TALK") ? o.offset(4, 1, 5) : o.offset(12 + i % 5 * 2, 1, 3 + i / 5 * 4));
        }
    }

    private static void spawn(ServerWorld world, EntityType<?> type, BlockPos pos) {
        Entity entity = type.spawn(world, null, null, pos, SpawnReason.EVENT, false, false);
        if (!(entity instanceof MobEntity)) return;
        MobEntity mob = (MobEntity) entity;
        mob.setPersistenceRequired();
        if (type == EntityType.SKELETON) {
            mob.setItemSlot(EquipmentSlotType.MAINHAND, new ItemStack(Items.BOW));
            mob.setItemSlot(EquipmentSlotType.HEAD, new ItemStack(Items.LEATHER_HELMET));
        }
    }
}

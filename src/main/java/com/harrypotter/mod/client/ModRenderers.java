package com.harrypotter.mod.client;

import com.harrypotter.mod.entities.PhoenixEntity;
import com.harrypotter.mod.init.ModEntities;
import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.renderer.entity.BipedRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.client.renderer.entity.model.BipedModel;
import net.minecraft.client.renderer.entity.model.ChickenModel;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MobEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ModRenderers {

    public static void register() {
        biped(ModEntities.WIZARDS.get("arthur").get(), "ministry", 1.02F);
        biped(ModEntities.WIZARDS.get("molly").get(), "healer", 0.95F);
        biped(ModEntities.WIZARDS.get("slughorn").get(), "professor2", 1.0F);
        biped(ModEntities.WIZARDS.get("trelawney").get(), "professor2", 0.97F);
        biped(ModEntities.WIZARDS.get("sprout").get(), "professor2", 0.9F);
        biped(ModEntities.WIZARDS.get("tonks").get(), "auror", 0.95F);
        biped(ModEntities.WIZARDS.get("moody").get(), "auror", 1.0F);
        biped(ModEntities.WIZARDS.get("kingsley").get(), "ministry", 1.08F);
        biped(ModEntities.WIZARDS.get("cedric").get(), "student2", 1.0F);
        biped(ModEntities.WIZARDS.get("cho").get(), "student2", 0.92F);
        biped(ModEntities.WIZARDS.get("ollivander").get(), "professor", 0.95F);
        biped(ModEntities.WIZARDS.get("pomfrey").get(), "healer", 0.95F);
        biped(ModEntities.DARK_WIZARDS.get("greyback").get(), "dark", 1.15F);
        biped(ModEntities.DARK_WIZARDS.get("umbridge").get(), "ministry", 0.88F);
        biped(ModEntities.DARK_WIZARDS.get("quirrell").get(), "professor2", 1.0F);
        biped(ModEntities.DARK_WIZARDS.get("pettigrew").get(), "dark", 0.85F);
        biped(ModEntities.WIZARDS.get("mcgonagall").get(), "professor", 1.0F);
        biped(ModEntities.WIZARDS.get("hagrid").get(), "auror", 1.45F);
        biped(ModEntities.WIZARDS.get("flitwick").get(), "professor", 0.6F);
        biped(ModEntities.WIZARDS.get("lupin").get(), "auror", 1.0F);
        biped(ModEntities.WIZARDS.get("sirius").get(), "auror", 1.02F);
        biped(ModEntities.WIZARDS.get("neville").get(), "student", 0.95F);
        biped(ModEntities.WIZARDS.get("luna").get(), "student", 0.9F);
        biped(ModEntities.WIZARDS.get("ginny").get(), "student", 0.88F);
        biped(ModEntities.WIZARDS.get("draco").get(), "student", 0.95F);
        biped(ModEntities.DARK_WIZARDS.get("bellatrix").get(), "dark", 0.97F);
        biped(ModEntities.DARK_WIZARDS.get("lucius").get(), "dark", 1.02F);
        biped(ModEntities.DEMENTOR.get(), "zombie/zombie", 1.2F);
        biped(ModEntities.DEATH_EATER.get(), "dark", 1.0F);
        biped(ModEntities.HOUSE_ELF.get(), "steve", 0.65F);
        biped(ModEntities.HARRY_POTTER.get(), "student", 0.94F);
        biped(ModEntities.HERMIONE.get(), "student", 0.9F);
        biped(ModEntities.RON.get(), "student", 0.98F);
        biped(ModEntities.VOLDEMORT.get(), "dark", 1.0F);
        biped(ModEntities.DUMBLEDORE.get(), "professor", 1.0F);
        biped(ModEntities.SNAPE.get(), "professor", 1.0F);
        RenderingRegistry.registerEntityRenderingHandler(ModEntities.ACROMANTULA.get(), manager ->
                new SpiderRenderer<com.harrypotter.mod.entities.AcromantulaEntity>(manager) {
                    @Override
                    public ResourceLocation getTextureLocation(com.harrypotter.mod.entities.AcromantulaEntity e) {
                        return new ResourceLocation("harrypotter", "textures/entity/acromantula.png");
                    }
                });
        RenderingRegistry.registerEntityRenderingHandler(ModEntities.PHOENIX.get(), manager ->
                new MobRenderer<PhoenixEntity, ChickenModel<PhoenixEntity>>(manager, new ChickenModel<>(), 0.3F) {
                    @Override
                    public ResourceLocation getTextureLocation(PhoenixEntity e) {
                        return new ResourceLocation("harrypotter", "textures/entity/phoenix.png");
                    }
                });
    }

    private static <T extends MobEntity> void biped(EntityType<T> type, String texture, float scale) {
        ResourceLocation location = !texture.equals("steve") && !texture.startsWith("zombie")
                ? new ResourceLocation("harrypotter", "textures/entity/" + texture + ".png")
                : new ResourceLocation("textures/entity/" + texture + ".png");
        RenderingRegistry.registerEntityRenderingHandler(type, manager ->
                new BipedRenderer<T, BipedModel<T>>(manager, new BipedModel<T>(net.minecraft.client.renderer.RenderType::entityCutoutNoCull, 0.0F, 0.0F, 64, 64), 0.5F) {
                    @Override
                    public ResourceLocation getTextureLocation(T e) {
                        ResourceLocation own = new ResourceLocation("harrypotter", "textures/entity/" + type.getRegistryName().getPath() + ".png");
                        return net.minecraft.client.Minecraft.getInstance().getResourceManager().hasResource(own) ? own : location;
                    }

                    @Override
                    protected void scale(T e, MatrixStack stack, float partialTicks) {
                        stack.scale(scale, scale, scale);
                    }
                });
    }
}

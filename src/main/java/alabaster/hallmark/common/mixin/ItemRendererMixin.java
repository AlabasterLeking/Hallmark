package alabaster.hallmark.common.mixin;

import alabaster.hallmark.client.HallmarkClient;
import alabaster.hallmark.common.item.MonocleItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {
    @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true)
    private BakedModel hallmark$monocleHeadModel(BakedModel model, ItemStack stack, ItemDisplayContext displayContext) {
        if (displayContext == ItemDisplayContext.HEAD && stack.getItem() instanceof MonocleItem) {
            return Minecraft.getInstance().getModelManager().getModel(HallmarkClient.MONOCLE_3D);
        }
        return model;
    }
}
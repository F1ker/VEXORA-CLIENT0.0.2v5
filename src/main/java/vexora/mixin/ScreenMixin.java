package vexora.mixin;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vexora.VexoraClient;
import vexora.modules.HudModule;
import vexora.modules.TargetHudModule;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    @Inject(method="mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at=@At("HEAD"), cancellable=true)
    private void vexora$hudClick(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir){
        if(!((Object)this instanceof ChatScreen))return;
        HudModule hud=VexoraClient.hud();
        if(click.button()==0){if(hud!=null && hud.editorClick(click.x(),click.y())){cir.setReturnValue(true);return;} TargetHudModule target=VexoraClient.targetHud();if(target!=null&&target.editorClick(click.x(),click.y()))cir.setReturnValue(true);}
    }
    @Inject(method="mouseDragged(Lnet/minecraft/client/gui/Click;DD)Z", at=@At("HEAD"), cancellable=true)
    private void vexora$hudDrag(Click click,double dx,double dy,CallbackInfoReturnable<Boolean> cir){
        if(!((Object)this instanceof ChatScreen))return;
        HudModule hud=VexoraClient.hud(); TargetHudModule target=VexoraClient.targetHud(); boolean dragging=false; if(hud!=null&&hud.isEditorDragging()){hud.editorDrag(click.x(),click.y());dragging=true;} if(target!=null&&target.isEditorDragging()){target.editorDrag(click.x(),click.y());dragging=true;} if(dragging)cir.setReturnValue(true);
    }
    @Inject(method="mouseReleased(Lnet/minecraft/client/gui/Click;)Z", at=@At("HEAD"))
    private void vexora$hudRelease(Click click,CallbackInfoReturnable<Boolean> cir){
        if(!((Object)this instanceof ChatScreen))return; HudModule hud=VexoraClient.hud();if(hud!=null){hud.editorRelease();} TargetHudModule target=VexoraClient.targetHud();if(target!=null)target.editorRelease();VexoraClient.save();
    }
}

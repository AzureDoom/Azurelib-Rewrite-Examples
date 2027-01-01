package mod.azure.azexamples.events;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraftforge.client.event.sound.SoundLoadEvent;
import net.minecraftforge.event.ForgeSubscribe;

import mod.azure.azexamples.CommonStrings;

@SideOnly(Side.CLIENT)
public final class ExampleSounds {

    @ForgeSubscribe
    public void onSoundLoad(SoundLoadEvent event) {
        event.manager.addSound(CommonStrings.MOD_ID + ":vigilance_fire.ogg");
    }
}

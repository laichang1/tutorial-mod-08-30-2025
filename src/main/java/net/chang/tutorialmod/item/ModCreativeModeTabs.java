package net.chang.tutorialmod.item;

import net.chang.tutorialmod.TutorialMod;
import net.chang.tutorialmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> URPL_BLOCKS_TAB = CREATIVE_MODE_TABS.register("urpl_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.URPL_BLOCK.get()))
                    .title(Component.translatable("creativetab.tutorialmod.urpl_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.URPL_BLOCK.get());
                        output.accept(ModBlocks.URPL_ORE.get());
                        output.accept(ModItems.URPL.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> URPL_WEAPONS_TAB = CREATIVE_MODE_TABS.register("urpl_weapons_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.URPL_SWORD.get()))
                    .withTabsBefore(URPL_BLOCKS_TAB.getId())
                    .title(Component.translatable("creativetab.tutorialmod.urpl_weapons"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.URPL_SWORD.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}

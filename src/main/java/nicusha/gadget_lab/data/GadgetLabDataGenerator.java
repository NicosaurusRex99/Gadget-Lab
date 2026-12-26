package nicusha.gadget_lab.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.data.loot.LootTableProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import nicusha.gadget_lab.GadgetLab;
import nicusha.gadget_lab.data.loot.ModBlockLootProvider;
import nicusha.gadget_lab.data.tag.ModBlockTagProvider;
import nicusha.gadget_lab.data.tag.ModEnchantmentTagProvider;
import nicusha.gadget_lab.data.tag.ModItemTagProvider;

@EventBusSubscriber(modid = GadgetLab.MODID)
public class GadgetLabDataGenerator {

    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.ENCHANTMENT, ModEnchantmentProvider::bootstrap)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootProvider::new, LootContextParamSets.BLOCK))
                .recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        event.addProvider(output -> new ModLangProvider(output, "en_us"));

        String[] popularLanguages = {"es_es", "es_mx", "fr_fr", "fr_ca", "de_de", "zh_cn", "zh_tw", "ja_jp", "ru_ru", "pt_br", "pt_pt", "it_it", "ko_kr", "pl_pl", "nl_nl", "tr_tr", "uk_ua", "cs_cz", "sv_se", "hu_hu", "fi_fi", "da_dk", "nb_no", "el_gr", "ro_ro", "id_id", "vi_vn", "th_th", "hi_in"};

        for (String lang : popularLanguages) {
            event.addProvider(output -> new ModLangProvider(output, lang));
        }

        event.addProvider(ModModelProvider::new);
        event.addProvider(ModEquipmentProvider::new);
        event.addProvider(ModBlockTagProvider::new);
        event.addProvider(ModItemTagProvider::new);
        event.addProvider(ModEnchantmentTagProvider::new);
    }
}

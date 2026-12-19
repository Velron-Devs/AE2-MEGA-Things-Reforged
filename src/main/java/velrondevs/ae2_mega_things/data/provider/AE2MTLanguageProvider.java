package velrondevs.ae2_mega_things.data.provider;

import velrondevs.ae2_mega_things.AE2MEGAThings;
import velrondevs.ae2_mega_things.init.AE2MTItems;
import velrondevs.ae2_mega_things.init.AE2MTTexts;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class AE2MTLanguageProvider extends LanguageProvider {

    public AE2MTLanguageProvider(PackOutput output) {
        super(output, AE2MEGAThings.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        for (var item : AE2MTItems.ITEMS) {
            add(item.asItem(), item.getEnglishName());
        }

        for (var text : AE2MTTexts.ENTRIES) {
            add(text.getTranslationKey(), text.getEnglishText());
        }
    }
}

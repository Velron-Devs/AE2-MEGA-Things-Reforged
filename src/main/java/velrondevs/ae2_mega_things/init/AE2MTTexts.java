package velrondevs.ae2_mega_things.init;

import java.util.List;

import appeng.core.localization.LocalizationEnum;

public final class AE2MTTexts {

    public static final List<LocalizationEnum> ENTRIES = List.of(Chat.values());

    private AE2MTTexts() {
    }

    public enum Chat implements LocalizationEnum {
        OnlyEmptyDISKsCanBeDisassembled("Only empty DISK drives can be disassembled."),
        UnknownDISKDrive("Unknown DISK Drive '[%s]'");

        private final String englishText;

        Chat(String englishText) {
            this.englishText = englishText;
        }

        @Override
        public String getEnglishText() {
            return englishText;
        }

        @Override
        public String getTranslationKey() {
            return "chat.ae2_mega_things." + name();
        }
    }
}

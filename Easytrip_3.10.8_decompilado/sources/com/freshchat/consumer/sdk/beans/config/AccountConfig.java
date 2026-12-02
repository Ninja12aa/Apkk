package com.freshchat.consumer.sdk.beans.config;

/* loaded from: classes3.dex */
public class AccountConfig {
    private FAQAPIVersion fcFaqApiVersion;

    /* loaded from: classes3.dex */
    public enum FAQAPIVersion {
        STANDALONE(1),
        KBASE_SERVICE(2);

        private final int apiVersionCode;

        FAQAPIVersion(int i) {
            this.apiVersionCode = i;
        }

        public static FAQAPIVersion fromInt(int i) {
            for (FAQAPIVersion fAQAPIVersion : values()) {
                if (fAQAPIVersion.asInt() == i) {
                    return fAQAPIVersion;
                }
            }
            return STANDALONE;
        }

        public int asInt() {
            return this.apiVersionCode;
        }
    }

    public FAQAPIVersion getFcFaqApiVersion() {
        if (this.fcFaqApiVersion == null) {
            this.fcFaqApiVersion = DefaultAccountConfig.DEFAULT_FAQ_API_VERSION;
        }
        return this.fcFaqApiVersion;
    }

    public void setFcFaqApiVersion(FAQAPIVersion fAQAPIVersion) {
        this.fcFaqApiVersion = fAQAPIVersion;
    }
}

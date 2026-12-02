package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.beans.config.AccountConfig;

/* loaded from: classes3.dex */
/* synthetic */ class ai {
    static final /* synthetic */ int[] rg;

    static {
        int[] iArr = new int[AccountConfig.FAQAPIVersion.values().length];
        rg = iArr;
        try {
            iArr[AccountConfig.FAQAPIVersion.STANDALONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            rg[AccountConfig.FAQAPIVersion.KBASE_SERVICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
enum EnumC2536h1 {
    BANNER,
    ALERT,
    THANK_YOU_PROMPT,
    FORM;

    public static EnumC2536h1 a(String str) {
        EnumC2536h1 enumC2536h1 = BANNER;
        if (enumC2536h1.name().equals(str)) {
            return enumC2536h1;
        }
        EnumC2536h1 enumC2536h2 = ALERT;
        if (enumC2536h2.name().equals(str)) {
            return enumC2536h2;
        }
        EnumC2536h1 enumC2536h3 = THANK_YOU_PROMPT;
        if (enumC2536h3.name().equals(str)) {
            return enumC2536h3;
        }
        EnumC2536h1 enumC2536h4 = FORM;
        if (enumC2536h4.name().equals(str)) {
            return enumC2536h4;
        }
        return null;
    }
}

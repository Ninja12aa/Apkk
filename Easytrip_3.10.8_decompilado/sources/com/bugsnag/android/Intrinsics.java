package com.bugsnag.android;

/* loaded from: classes3.dex */
class Intrinsics {
    Intrinsics() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}

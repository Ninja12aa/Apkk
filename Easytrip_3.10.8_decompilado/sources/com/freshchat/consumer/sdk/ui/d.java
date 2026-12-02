package com.freshchat.consumer.sdk.ui;

import com.freshchat.consumer.sdk.k.l;

/* loaded from: classes3.dex */
/* synthetic */ class d {
    static final /* synthetic */ int[] pN;

    static {
        int[] iArr = new int[l.a.values().length];
        pN = iArr;
        try {
            iArr[l.a.FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            pN[l.a.CREATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            pN[l.a.PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

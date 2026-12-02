package com.freshchat.consumer.sdk.activity;

import com.freshchat.consumer.sdk.j.az;

/* loaded from: classes3.dex */
/* synthetic */ class bl {
    static final /* synthetic */ int[] jz;
    static final /* synthetic */ int[] ld;

    static {
        int[] iArr = new int[com.freshchat.consumer.sdk.j.c.a.values().length];
        ld = iArr;
        try {
            iArr[com.freshchat.consumer.sdk.j.c.a.SHOW_PROGRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            ld[com.freshchat.consumer.sdk.j.c.a.SHOW_CONTENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            ld[com.freshchat.consumer.sdk.j.c.a.EXIT_WITH_MESSAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[az.c.values().length];
        jz = iArr2;
        try {
            iArr2[az.c.INVALID_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            jz[az.c.UNKNOWN_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            jz[az.c.INVALID_PARAMS.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}

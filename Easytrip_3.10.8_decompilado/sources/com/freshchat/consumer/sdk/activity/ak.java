package com.freshchat.consumer.sdk.activity;

import com.freshchat.consumer.sdk.service.Status;

/* loaded from: classes3.dex */
/* synthetic */ class ak {
    static final /* synthetic */ int[] pi;

    static {
        int[] iArr = new int[Status.values().length];
        pi = iArr;
        try {
            iArr[Status.INIT_LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            pi[Status.NO_INTERNET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            pi[Status.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            pi[Status.COMPLETE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            pi[Status.ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}

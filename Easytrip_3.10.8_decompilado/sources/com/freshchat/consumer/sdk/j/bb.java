package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.JwtTokenStatus;

/* loaded from: classes3.dex */
/* synthetic */ class bb {
    static final /* synthetic */ int[] lj;

    static {
        int[] iArr = new int[JwtTokenStatus.values().length];
        lj = iArr;
        try {
            iArr[JwtTokenStatus.TOKEN_VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            lj[JwtTokenStatus.TOKEN_NOT_SET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            lj[JwtTokenStatus.TOKEN_NOT_PROCESSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            lj[JwtTokenStatus.TOKEN_EXPIRED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            lj[JwtTokenStatus.TOKEN_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}

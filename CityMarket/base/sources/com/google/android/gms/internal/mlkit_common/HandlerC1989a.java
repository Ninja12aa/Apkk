package com.google.android.gms.internal.mlkit_common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC1989a extends Handler {
    public HandlerC1989a() {
        Looper.getMainLooper();
    }

    public HandlerC1989a(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}

package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1669h0 extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18035a;

    public AbstractC1669h0(String str) {
        this.f18035a = str;
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final String a() {
        return this.f18035a;
    }

    @Override // com.google.android.gms.internal.measurement.F
    public void d(RuntimeException runtimeException, AbstractC1583c abstractC1583c) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}

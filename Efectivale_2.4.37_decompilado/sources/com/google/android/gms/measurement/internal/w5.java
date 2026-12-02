package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w5 implements zzei {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ v4 f8803a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w5(x5 x5Var, v4 v4Var) {
        this.f8803a = v4Var;
    }

    @Override // com.google.android.gms.measurement.internal.zzei
    public final boolean zza() {
        if (this.f8803a.q() && Log.isLoggable(this.f8803a.b().C(), 3)) {
            return true;
        }
        return false;
    }
}

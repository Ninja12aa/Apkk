package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* loaded from: classes.dex */
public abstract class F7 extends C7 {

    /* renamed from: X, reason: collision with root package name */
    public final S7 f6838X;

    public F7(String str, E7 e7, S7 s7, V7 v7) {
        super(str, e7, v7);
        X2.E4.b(s7.f7119c);
        this.f6838X = s7;
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final S7 zzh() {
        return S7.a(this.f6838X, zzl());
    }

    public F7(String str, UUID uuid, String str2, S7 s7, V7 v7) {
        super(str, uuid, str2, v7);
        X2.E4.b(s7.f7119c);
        this.f6838X = s7;
    }
}

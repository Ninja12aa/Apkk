package com.google.android.gms.internal.measurement;

import B.C0028p;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class M7 extends C7 implements E7 {

    /* renamed from: Y, reason: collision with root package name */
    public static final C0028p f7039Y = new C0028p(5);

    /* renamed from: X, reason: collision with root package name */
    public final C0028p f7040X;

    public M7(UUID uuid, String str, C0028p c0028p, V7 v7) {
        super("<missing root>", uuid, str, v7);
        this.f7040X = c0028p;
    }

    @Override // com.google.android.gms.internal.measurement.E7
    public final Exception b() {
        return this.f7040X;
    }

    @Override // com.google.android.gms.internal.measurement.E7
    public final N7 r(String str, S7 s7, boolean z2, V7 v7) {
        if (z2) {
            AtomicReference atomicReference = I7.f6891a;
        }
        return new N7(str, this, s7, z2, v7);
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final W7 t(String str, S7 s7, V7 v7) {
        AtomicReference atomicReference = I7.f6891a;
        return r(str, s7, true, v7);
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final S7 zzh() {
        return R7.f7109e;
    }
}

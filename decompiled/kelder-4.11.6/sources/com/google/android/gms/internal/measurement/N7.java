package com.google.android.gms.internal.measurement;

import B.C0028p;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class N7 extends F7 implements E7 {

    /* renamed from: Y, reason: collision with root package name */
    public final Exception f7052Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f7053Z;

    public N7(String str, E7 e7, S7 s7, boolean z2, V7 v7) {
        super("<missing root>:".concat(str), e7, S7.a(s7, R7.f7110f), v7);
        this.f7052Y = e7.b();
        this.f7053Z = z2;
    }

    @Override // com.google.android.gms.internal.measurement.E7
    public final Exception b() {
        return this.f7052Y;
    }

    @Override // com.google.android.gms.internal.measurement.E7
    public final N7 r(String str, S7 s7, boolean z2, V7 v7) {
        boolean z6 = this.f7053Z;
        if (z2 && !z6) {
            AtomicReference atomicReference = I7.f6891a;
        }
        boolean z7 = true;
        if ((!z2 || z6) && !z6) {
            z7 = false;
        }
        return new N7(str, this, s7, z7, v7);
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final W7 t(String str, S7 s7, V7 v7) {
        AtomicReference atomicReference = I7.f6891a;
        return r(str, s7, true, v7);
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final S7 zzl() {
        return R7.f7109e;
    }

    public N7(UUID uuid, String str, String str2, S7 s7, C0028p c0028p, V7 v7) {
        super("<missing root>:".concat(str2), uuid, str, S7.a(s7, R7.f7110f), v7);
        this.f7052Y = c0028p;
        this.f7053Z = false;
    }
}

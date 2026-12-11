package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* loaded from: classes.dex */
public final class O7 extends F7 {

    /* renamed from: Y, reason: collision with root package name */
    public static final O7 f7060Y;

    static {
        UUID randomUUID = UUID.randomUUID();
        f7060Y = new O7("<skip trace>", randomUUID, C7.a(randomUUID), R7.f7109e, I7.c());
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final W7 t(String str, S7 s7, V7 v7) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // com.google.android.gms.internal.measurement.W7
    public final S7 zzl() {
        return R7.f7109e;
    }
}

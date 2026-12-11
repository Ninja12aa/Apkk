package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class C3 extends AbstractBinderC0796c3 {

    /* renamed from: c, reason: collision with root package name */
    public final g3.F0 f6768c;

    public C3(g3.F0 f02) {
        this.f6768c = f02;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final int b() {
        return System.identityHashCode(this.f6768c);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final void k(String str, String str2, Bundle bundle, long j) {
        this.f6768c.onEvent(str, str2, bundle, j);
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class B3 extends AbstractBinderC0796c3 {

    /* renamed from: c, reason: collision with root package name */
    public final g3.E0 f6751c;

    public B3(g3.E0 e02) {
        this.f6751c = e02;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final int b() {
        return System.identityHashCode(this.f6751c);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final void k(String str, String str2, Bundle bundle, long j) {
        ((U.g) this.f6751c).j(str, str2, bundle, j);
    }
}

package com.google.android.gms.internal.measurement;

import S5.AbstractC1174s;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1861s7 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1878t7 f18344e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1861s7(C1878t7 c1878t7, S5.X3 x10) {
        super(x10);
        Objects.requireNonNull(c1878t7);
        this.f18344e = c1878t7;
    }

    @Override // S5.AbstractC1174s
    public final void a() {
        C1878t7 c1878t7 = this.f18344e;
        c1878t7.m();
        c1878t7.c().f7003n.a("Starting upload from DelayedRunnable");
        c1878t7.f7088b.r();
    }
}

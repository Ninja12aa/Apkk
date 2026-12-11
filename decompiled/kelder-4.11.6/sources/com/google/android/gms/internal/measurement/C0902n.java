package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0902n extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final C0902n f7456b = new C0902n(C0946s.f7542a);

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f7457a;

    public C0902n(C0946s c0946s) {
        this.f7457a = new AtomicReference(c0946s);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final void a(String str, Level level, boolean z2) {
        ((r) this.f7457a.get()).a(str, level, z2);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final C0991x b() {
        return ((r) this.f7457a.get()).b();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final AbstractC0842h c() {
        return ((r) this.f7457a.get()).c();
    }
}

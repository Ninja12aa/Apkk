package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1837r0 extends C1905v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1837r0 f18292b = new C1837r0(C1939x0.f18464a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f18293a;

    public C1837r0(C1905v0 c1905v0) {
        this.f18293a = new AtomicReference(c1905v0);
    }

    @Override // com.google.android.gms.internal.measurement.C1905v0
    public final void a(String str, Level level, boolean z10) {
        ((C1905v0) this.f18293a.get()).a(str, level, z10);
    }

    @Override // com.google.android.gms.internal.measurement.C1905v0
    public final G0 b() {
        return ((C1905v0) this.f18293a.get()).b();
    }

    @Override // com.google.android.gms.internal.measurement.C1905v0
    public final I c() {
        return ((C1905v0) this.f18293a.get()).c();
    }
}

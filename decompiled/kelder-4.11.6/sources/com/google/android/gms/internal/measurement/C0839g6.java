package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839g6 extends AbstractC0859i6 {

    /* renamed from: W, reason: collision with root package name */
    public volatile long f7340W;

    /* renamed from: X, reason: collision with root package name */
    public final long f7341X;

    public C0839g6(String str, C2.k kVar, long j) {
        super(str, kVar);
        this.f7341X = j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object a() {
        return Long.valueOf(this.f7341X);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object c(Object obj) {
        return (Long) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object d() {
        return Long.valueOf(this.f7340W);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ void e(Object obj) {
        this.f7340W = ((Long) obj).longValue();
    }
}

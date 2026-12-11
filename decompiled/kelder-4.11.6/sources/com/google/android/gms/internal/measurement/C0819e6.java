package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0819e6 extends AbstractC0859i6 {

    /* renamed from: W, reason: collision with root package name */
    public volatile boolean f7312W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f7313X;

    public C0819e6(String str, C2.k kVar, boolean z2) {
        super(str, kVar);
        this.f7313X = z2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object a() {
        return Boolean.valueOf(this.f7313X);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object c(Object obj) {
        return (Boolean) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object d() {
        return Boolean.valueOf(this.f7312W);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ void e(Object obj) {
        this.f7312W = ((Boolean) obj).booleanValue();
    }
}

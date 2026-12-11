package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0829f6 extends AbstractC0859i6 {

    /* renamed from: W, reason: collision with root package name */
    public volatile double f7319W;

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object a() {
        return Double.valueOf(-3.0d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.f7319W);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ void e(Object obj) {
        this.f7319W = ((Double) obj).doubleValue();
    }
}

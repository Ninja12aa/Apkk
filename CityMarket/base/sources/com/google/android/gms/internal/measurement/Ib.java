package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class Ib extends Nb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile double f17488e;

    public Ib(String str, String str2, InterfaceC1833qc interfaceC1833qc) {
        super("com.google.android.gms.measurement", "measurement.test.double_flag", interfaceC1833qc);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object c(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object d(Object obj) {
        return (Double) obj;
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ Object e() {
        return Double.valueOf(this.f17488e);
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ void f(Object obj) {
        this.f17488e = ((Double) obj).doubleValue();
    }
}

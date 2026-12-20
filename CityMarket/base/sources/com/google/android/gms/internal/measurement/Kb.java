package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class Kb extends Nb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f17529e;

    public Kb(String str, String str2, InterfaceC1833qc interfaceC1833qc) {
        super("com.google.android.gms.measurement", str2, interfaceC1833qc);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object c(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object d(Object obj) {
        return (Long) obj;
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ Object e() {
        return Long.valueOf(this.f17529e);
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ void f(Object obj) {
        this.f17529e = ((Long) obj).longValue();
    }
}

package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class Fb extends Nb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f17411e;

    public Fb(String str, String str2, InterfaceC1833qc interfaceC1833qc) {
        super("com.google.android.gms.measurement", str2, interfaceC1833qc);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object c(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final /* synthetic */ Object d(Object obj) {
        return (Boolean) obj;
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ Object e() {
        return Boolean.valueOf(this.f17411e);
    }

    @Override // com.google.android.gms.internal.measurement.Nb
    public final /* synthetic */ void f(Object obj) {
        this.f17411e = ((Boolean) obj).booleanValue();
    }
}

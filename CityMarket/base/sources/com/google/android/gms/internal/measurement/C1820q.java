package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1820q extends AbstractC1870t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1870t f18254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1870t f18255d;

    public C1820q(AbstractC1870t abstractC1870t, AbstractC1870t abstractC1870t2) {
        this.f18254c = abstractC1870t;
        this.f18255d = abstractC1870t2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1870t
    public final void a() {
        AbstractC1870t abstractC1870t = this.f18255d;
        try {
            this.f18254c.a();
        } finally {
            abstractC1870t.a();
        }
    }
}

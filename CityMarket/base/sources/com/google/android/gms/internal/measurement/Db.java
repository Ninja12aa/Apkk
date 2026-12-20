package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Db extends Wc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1764mb f17357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1563ad f17358b;

    public Db(C1764mb c1764mb, C1563ad c1563ad) {
        this.f17357a = c1764mb;
        this.f17358b = c1563ad;
    }

    @Override // com.google.android.gms.internal.measurement.Wc
    public final C1764mb a() {
        return this.f17357a;
    }

    @Override // com.google.android.gms.internal.measurement.Wc
    public final C1563ad b() {
        return this.f17358b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Wc) {
            Wc wc = (Wc) obj;
            C1764mb c1764mb = this.f17357a;
            if (c1764mb != null ? c1764mb.equals(wc.a()) : wc.a() == null) {
                if (this.f17358b.equals(wc.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        C1764mb c1764mb = this.f17357a;
        return (((c1764mb == null ? 0 : c1764mb.hashCode()) ^ 1000003) * 1000003) ^ this.f17358b.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17357a);
        String string = this.f17358b.toString();
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 52 + string.length() + 1);
        Dc.a.q(sb2, "SnapshotBlobAndResult{snapshotBlob=", strValueOf, ", snapshotResult=", string);
        sb2.append('}');
        return sb2.toString();
    }
}

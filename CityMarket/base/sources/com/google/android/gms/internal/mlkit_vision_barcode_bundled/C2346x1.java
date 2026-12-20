package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C2346x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile N1 f19352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile H0 f19353b;

    public final int a() {
        if (this.f19353b != null) {
            return ((G0) this.f19353b).f19145c.length;
        }
        if (this.f19352a != null) {
            return this.f19352a.c();
        }
        return 0;
    }

    public final H0 b() {
        if (this.f19353b != null) {
            return this.f19353b;
        }
        synchronized (this) {
            try {
                if (this.f19353b != null) {
                    return this.f19353b;
                }
                if (this.f19352a == null) {
                    this.f19353b = H0.f19146b;
                } else {
                    this.f19353b = this.f19352a.p();
                }
                return this.f19353b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(N1 n10) {
        if (this.f19352a != null) {
            return;
        }
        synchronized (this) {
            if (this.f19352a != null) {
                return;
            }
            try {
                this.f19352a = n10;
                this.f19353b = H0.f19146b;
            } catch (C2321s1 unused) {
                this.f19352a = n10;
                this.f19353b = H0.f19146b;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2346x1)) {
            return false;
        }
        C2346x1 c2346x1 = (C2346x1) obj;
        N1 n10 = this.f19352a;
        N1 n11 = c2346x1.f19352a;
        if (n10 == null && n11 == null) {
            return b().equals(c2346x1.b());
        }
        if (n10 != null && n11 != null) {
            return n10.equals(n11);
        }
        if (n10 != null) {
            c2346x1.c(n10.m());
            return n10.equals(c2346x1.f19352a);
        }
        c(n11.m());
        return this.f19352a.equals(n11);
    }

    public int hashCode() {
        return 1;
    }
}

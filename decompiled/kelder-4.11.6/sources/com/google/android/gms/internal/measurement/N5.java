package com.google.android.gms.internal.measurement;

import java.util.Objects;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class N5 implements Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final long f7046S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7047T;

    /* renamed from: U, reason: collision with root package name */
    public final int f7048U;

    /* renamed from: V, reason: collision with root package name */
    public final long f7049V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f7050W;

    /* renamed from: X, reason: collision with root package name */
    public final RuntimeException f7051X;

    public N5(long j, String str, int i5, long j6, Object obj) {
        X2.E4.b(((j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0) == (str != null));
        this.f7046S = j;
        this.f7047T = str;
        this.f7048U = i5;
        this.f7049V = j6;
        this.f7050W = obj;
        if (i5 != 5) {
            this.f7051X = null;
            return;
        }
        if (obj == null) {
            this.f7051X = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof U)) {
            this.f7051X = null;
        } else {
            this.f7051X = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    public final Object a() {
        int i5 = this.f7048U;
        if (i5 == 0) {
            return Boolean.FALSE;
        }
        if (i5 == 1) {
            return Boolean.TRUE;
        }
        long j = this.f7049V;
        if (i5 == 2) {
            return Long.valueOf(j);
        }
        if (i5 == 3) {
            return Double.valueOf(Double.longBitsToDouble(j));
        }
        Object obj = this.f7050W;
        if (i5 == 4) {
            obj.getClass();
            return obj;
        }
        if (i5 != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((U) obj).q();
        } catch (Throwable th) {
            RuntimeException runtimeException = this.f7051X;
            if (runtimeException != null) {
                th.addSuppressed(runtimeException);
            }
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        N5 n5 = (N5) obj;
        long j = n5.f7046S;
        long j6 = this.f7046S;
        int compare = Long.compare(j6, j);
        if (compare != 0) {
            return compare;
        }
        if (j6 != 0) {
            return 0;
        }
        String str = this.f7047T;
        str.getClass();
        String str2 = n5.f7047T;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N5)) {
            return false;
        }
        N5 n5 = (N5) obj;
        return this.f7046S == n5.f7046S && Objects.equals(this.f7047T, n5.f7047T);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f7046S), this.f7047T);
    }

    public final String toString() {
        String str = this.f7047T;
        if (str == null) {
            str = Long.toString(this.f7046S);
        }
        String valueOf = String.valueOf(a());
        return AbstractC1781v.f(new StringBuilder(String.valueOf(str).length() + 1 + valueOf.length()), str, ":", valueOf);
    }
}

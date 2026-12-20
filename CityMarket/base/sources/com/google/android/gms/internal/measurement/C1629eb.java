package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.eb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1629eb implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RuntimeException f17991f;

    public C1629eb(long j10, String str, int i10, long j11, Object obj) {
        com.google.common.base.o.e(((j10 > 0L ? 1 : (j10 == 0L ? 0 : -1)) == 0) == (str != null));
        this.f17986a = j10;
        this.f17987b = str;
        this.f17988c = i10;
        this.f17989d = j11;
        this.f17990e = obj;
        if (i10 != 5) {
            this.f17991f = null;
            return;
        }
        if (obj == null) {
            this.f17991f = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof AbstractC1754m1)) {
            this.f17991f = null;
        } else {
            this.f17991f = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    public final Object a() {
        int i10 = this.f17988c;
        if (i10 == 0) {
            return Boolean.FALSE;
        }
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        long j10 = this.f17989d;
        if (i10 == 2) {
            return Long.valueOf(j10);
        }
        if (i10 == 3) {
            return Double.valueOf(Double.longBitsToDouble(j10));
        }
        Object obj = this.f17990e;
        if (i10 == 4) {
            obj.getClass();
            return obj;
        }
        if (i10 != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((AbstractC1754m1) obj).q();
        } catch (Throwable th) {
            RuntimeException runtimeException = this.f17991f;
            if (runtimeException != null) {
                th.addSuppressed(runtimeException);
            }
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1629eb c1629eb = (C1629eb) obj;
        long j10 = c1629eb.f17986a;
        long j11 = this.f17986a;
        int iCompare = Long.compare(j11, j10);
        if (iCompare != 0) {
            return iCompare;
        }
        if (j11 != 0) {
            return 0;
        }
        String str = this.f17987b;
        str.getClass();
        String str2 = c1629eb.f17987b;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1629eb)) {
            return false;
        }
        C1629eb c1629eb = (C1629eb) obj;
        return this.f17986a == c1629eb.f17986a && Objects.equals(this.f17987b, c1629eb.f17987b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f17986a), this.f17987b);
    }

    public final String toString() {
        String string = this.f17987b;
        if (string == null) {
            string = Long.toString(this.f17986a);
        }
        String strValueOf = String.valueOf(a());
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 1 + strValueOf.length());
        sb2.append(string);
        sb2.append(':');
        sb2.append(strValueOf);
        return sb2.toString();
    }
}

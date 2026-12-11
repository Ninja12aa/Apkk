package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class C8 {

    /* renamed from: d, reason: collision with root package name */
    public static final long f6775d;

    /* renamed from: e, reason: collision with root package name */
    public static final C8 f6776e;

    /* renamed from: a, reason: collision with root package name */
    public final int f6777a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6778b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6779c;

    static {
        long j = 0;
        for (int i5 = 0; i5 < 7; i5++) {
            j |= (i5 + 1) << ((int) ((" #(+,-0".charAt(i5) - ' ') * 3));
        }
        f6775d = j;
        f6776e = new C8(0, -1, -1);
    }

    public C8(int i5, int i6, int i7) {
        this.f6777a = i5;
        this.f6778b = i6;
        this.f6779c = i7;
    }

    public static int e(int i5, String str, int i6) {
        if (i5 == i6) {
            throw F4.f.b(i5 - 1, "missing precision", str);
        }
        int i7 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char charAt = (char) (str.charAt(i8) - '0');
            if (charAt >= '\n') {
                throw F4.f.b(i8, "invalid precision character", str);
            }
            i7 = (i7 * 10) + charAt;
            if (i7 > 999999) {
                throw F4.f.a(i5, i6, "precision too large", str);
            }
        }
        if (i7 != 0) {
            return i7;
        }
        if (i6 == i5 + 1) {
            return 0;
        }
        throw F4.f.a(i5, i6, "invalid precision", str);
    }

    public final boolean a() {
        return this == f6776e;
    }

    public final boolean b(int i5, boolean z2) {
        int i6;
        if (a()) {
            return true;
        }
        int i7 = ~i5;
        int i8 = this.f6777a;
        if ((i7 & i8) != 0) {
            return false;
        }
        if ((!z2 && this.f6779c != -1) || (i8 & 9) == 9 || (i6 = i8 & 96) == 96) {
            return false;
        }
        return i6 == 0 || this.f6778b != -1;
    }

    public final boolean c() {
        return (this.f6777a & 128) != 0;
    }

    public final void d(StringBuilder sb) {
        if (a()) {
            return;
        }
        int i5 = 0;
        while (true) {
            int i6 = this.f6777a & (-129);
            int i7 = 1 << i5;
            if (i7 > i6) {
                break;
            }
            if ((i6 & i7) != 0) {
                sb.append(" #(+,-0".charAt(i5));
            }
            i5++;
        }
        int i8 = this.f6778b;
        if (i8 != -1) {
            sb.append(i8);
        }
        int i9 = this.f6779c;
        if (i9 != -1) {
            sb.append('.');
            sb.append(i9);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8) {
            C8 c8 = (C8) obj;
            if (c8.f6777a == this.f6777a && c8.f6778b == this.f6778b && c8.f6779c == this.f6779c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f6777a * 31) + this.f6778b) * 31) + this.f6779c;
    }
}

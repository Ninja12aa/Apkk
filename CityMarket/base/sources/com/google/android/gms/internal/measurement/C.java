package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f17315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C f17316e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17319c;

    static {
        long jCharAt = 0;
        for (int i10 = 0; i10 < 7; i10++) {
            jCharAt |= (((long) i10) + 1) << ((int) (((long) (" #(+,-0".charAt(i10) - ' ')) * 3));
        }
        f17315d = jCharAt;
        f17316e = new C(0, -1, -1);
    }

    private C(int i10, int i11, int i12) {
        this.f17317a = i10;
        this.f17318b = i11;
        this.f17319c = i12;
    }

    public static C a(String str, int i10, int i11, boolean z10) {
        if (i10 == i11 && !z10) {
            return f17316e;
        }
        int i12 = true != z10 ? 0 : 128;
        while (i10 != i11) {
            int i13 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt < ' ' || cCharAt > '0') {
                if (cCharAt > '9') {
                    throw O0.b(i10, "invalid flag", str);
                }
                int i14 = cCharAt - '0';
                while (i13 != i11) {
                    int i15 = i13 + 1;
                    char cCharAt2 = str.charAt(i13);
                    if (cCharAt2 == '.') {
                        return new C(i12, i14, g(i15, i11, str));
                    }
                    char c10 = (char) (cCharAt2 - '0');
                    if (c10 >= '\n') {
                        throw O0.b(i13, "invalid width character", str);
                    }
                    i14 = (i14 * 10) + c10;
                    if (i14 > 999999) {
                        throw O0.a(i10, i11, "width too large", str);
                    }
                    i13 = i15;
                }
                return new C(i12, i14, -1);
            }
            int i16 = ((int) ((f17315d >>> ((cCharAt - ' ') * 3)) & 7)) - 1;
            if (i16 < 0) {
                if (cCharAt == '.') {
                    return new C(i12, -1, g(i13, i11, str));
                }
                throw O0.b(i10, "invalid flag", str);
            }
            int i17 = 1 << i16;
            if ((i12 & i17) != 0) {
                throw O0.b(i10, "repeated flag", str);
            }
            i12 |= i17;
            i10 = i13;
        }
        return new C(i12, -1, -1);
    }

    public static int g(int i10, int i11, String str) {
        if (i10 == i11) {
            throw O0.b(i10 - 1, "missing precision", str);
        }
        int i12 = 0;
        for (int i13 = i10; i13 < i11; i13++) {
            char cCharAt = (char) (str.charAt(i13) - '0');
            if (cCharAt >= '\n') {
                throw O0.b(i13, "invalid precision character", str);
            }
            i12 = (i12 * 10) + cCharAt;
            if (i12 > 999999) {
                throw O0.a(i10, i11, "precision too large", str);
            }
        }
        if (i12 != 0) {
            return i12;
        }
        if (i11 == i10 + 1) {
            return 0;
        }
        throw O0.a(i10, i11, "invalid precision", str);
    }

    public final C b() {
        if (!c()) {
            int i10 = this.f17317a;
            int i11 = i10 & 128;
            if (i11 == 0) {
                return f17316e;
            }
            if (i11 != i10 || this.f17318b != -1 || this.f17319c != -1) {
                return new C(i11, -1, -1);
            }
        }
        return this;
    }

    public final boolean c() {
        return this == f17316e;
    }

    public final boolean d(int i10, boolean z10) {
        int i11;
        if (c()) {
            return true;
        }
        int i12 = ~i10;
        int i13 = this.f17317a;
        if ((i12 & i13) != 0) {
            return false;
        }
        if (z10 || this.f17319c == -1) {
            return ((i13 & 9) == 9 || (i11 = i13 & 96) == 96 || (i11 != 0 && this.f17318b == -1)) ? false : true;
        }
        return false;
    }

    public final boolean e() {
        return (this.f17317a & 128) != 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C) {
            C c10 = (C) obj;
            if (c10.f17317a == this.f17317a && c10.f17318b == this.f17318b && c10.f17319c == this.f17319c) {
                return true;
            }
        }
        return false;
    }

    public final void f(StringBuilder sb2) {
        if (c()) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = this.f17317a & (-129);
            int i12 = 1 << i10;
            if (i12 > i11) {
                break;
            }
            if ((i11 & i12) != 0) {
                sb2.append(" #(+,-0".charAt(i10));
            }
            i10++;
        }
        int i13 = this.f17318b;
        if (i13 != -1) {
            sb2.append(i13);
        }
        int i14 = this.f17319c;
        if (i14 != -1) {
            sb2.append('.');
            sb2.append(i14);
        }
    }

    public final int hashCode() {
        return (((this.f17317a * 31) + this.f17318b) * 31) + this.f17319c;
    }
}

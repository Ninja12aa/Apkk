package v0;

import java.util.Objects;
import u7.AbstractC1330t;

/* renamed from: v0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1350M {

    /* renamed from: a, reason: collision with root package name */
    public Object f16780a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16781b;

    /* renamed from: c, reason: collision with root package name */
    public int f16782c;

    /* renamed from: d, reason: collision with root package name */
    public long f16783d;

    /* renamed from: e, reason: collision with root package name */
    public long f16784e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16785f;

    /* renamed from: g, reason: collision with root package name */
    public C1359b f16786g = C1359b.f16869c;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
    }

    public final long a(int i9, int i10) {
        C1358a a2 = this.f16786g.a(i9);
        if (a2.f16858a != -1) {
            return a2.f16863f[i10];
        }
        return -9223372036854775807L;
    }

    public final int b(long j9) {
        int i9;
        C1358a a2;
        int i10;
        C1359b c1359b = this.f16786g;
        long j10 = this.f16783d;
        c1359b.getClass();
        if (j9 != Long.MIN_VALUE && (j10 == -9223372036854775807L || j9 < j10)) {
            int i11 = 0;
            while (true) {
                i9 = c1359b.f16871a;
                if (i11 >= i9) {
                    break;
                }
                c1359b.a(i11).getClass();
                c1359b.a(i11).getClass();
                if (0 > j9 && ((i10 = (a2 = c1359b.a(i11)).f16858a) == -1 || a2.a(-1) < i10)) {
                    break;
                }
                i11++;
            }
            if (i11 < i9) {
                if (j10 != -9223372036854775807L) {
                    c1359b.a(i11).getClass();
                    if (0 <= j10) {
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    public final int c(long j9) {
        int i9;
        C1359b c1359b = this.f16786g;
        int i10 = c1359b.f16871a;
        int i11 = i10 - 1;
        if (i11 == i10 - 1) {
            c1359b.a(i11).getClass();
        }
        while (i11 >= 0 && j9 != Long.MIN_VALUE) {
            c1359b.a(i11).getClass();
            if (j9 >= 0) {
                break;
            }
            i11--;
        }
        if (i11 >= 0) {
            C1358a a2 = c1359b.a(i11);
            int i12 = a2.f16858a;
            if (i12 != -1) {
                while (i9 < i12) {
                    int i13 = a2.f16862e[i9];
                    i9 = (i13 == 0 || i13 == 1) ? 0 : i9 + 1;
                }
            }
            return i11;
        }
        return -1;
    }

    public final long d(int i9) {
        this.f16786g.a(i9).getClass();
        return 0L;
    }

    public final int e(int i9) {
        return this.f16786g.a(i9).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1350M.class.equals(obj.getClass())) {
            return false;
        }
        C1350M c1350m = (C1350M) obj;
        return Objects.equals(this.f16780a, c1350m.f16780a) && Objects.equals(this.f16781b, c1350m.f16781b) && this.f16782c == c1350m.f16782c && this.f16783d == c1350m.f16783d && this.f16784e == c1350m.f16784e && this.f16785f == c1350m.f16785f && Objects.equals(this.f16786g, c1350m.f16786g);
    }

    public final boolean f(int i9) {
        C1359b c1359b = this.f16786g;
        int i10 = c1359b.f16871a;
        if (i9 != i10 - 1 || i9 != i10 - 1) {
            return false;
        }
        c1359b.a(i9).getClass();
        return false;
    }

    public final boolean g(int i9) {
        this.f16786g.a(i9).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i9, long j9, long j10, C1359b c1359b, boolean z8) {
        this.f16780a = obj;
        this.f16781b = obj2;
        this.f16782c = i9;
        this.f16783d = j9;
        this.f16784e = j10;
        this.f16786g = c1359b;
        this.f16785f = z8;
    }

    public final int hashCode() {
        Object obj = this.f16780a;
        int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f16781b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f16782c) * 31;
        long j9 = this.f16783d;
        int i9 = (hashCode2 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f16784e;
        return this.f16786g.hashCode() + ((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f16785f ? 1 : 0)) * 31);
    }
}

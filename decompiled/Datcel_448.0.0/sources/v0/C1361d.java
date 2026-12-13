package v0;

import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* renamed from: v0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1361d {

    /* renamed from: e, reason: collision with root package name */
    public static final C1361d f16874e = new C1361d(0, 0, 1);

    /* renamed from: a, reason: collision with root package name */
    public final int f16875a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16876b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16877c;

    /* renamed from: d, reason: collision with root package name */
    public C1360c f16878d;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1527v.F(5);
    }

    public C1361d(int i9, int i10, int i11) {
        this.f16875a = i9;
        this.f16876b = i10;
        this.f16877c = i11;
    }

    public final C1360c a() {
        if (this.f16878d == null) {
            this.f16878d = new C1360c(this);
        }
        return this.f16878d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1361d.class != obj.getClass()) {
            return false;
        }
        C1361d c1361d = (C1361d) obj;
        return this.f16875a == c1361d.f16875a && this.f16876b == c1361d.f16876b && this.f16877c == c1361d.f16877c;
    }

    public final int hashCode() {
        return (((((((527 + this.f16875a) * 31) + this.f16876b) * 31) + this.f16877c) * 31) + 1) * 961;
    }
}

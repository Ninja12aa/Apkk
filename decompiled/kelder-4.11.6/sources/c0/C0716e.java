package c0;

import B.AbstractC0020i;

/* renamed from: c0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0716e {

    /* renamed from: d, reason: collision with root package name */
    public static final C0716e f6429d = new C0716e(0, 0, 0);

    /* renamed from: e, reason: collision with root package name */
    public static final C0716e f6430e = new C0716e(1, 3, 2);

    /* renamed from: f, reason: collision with root package name */
    public static final C0716e f6431f = new C0716e(6, 7, 1);

    /* renamed from: g, reason: collision with root package name */
    public static final C0716e f6432g = new C0716e(6, 6, 1);

    /* renamed from: a, reason: collision with root package name */
    public final int f6433a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6434b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6435c;

    public C0716e(int i5, int i6, int i7) {
        this.f6433a = i5;
        this.f6434b = i6;
        this.f6435c = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0716e)) {
            return false;
        }
        C0716e c0716e = (C0716e) obj;
        return this.f6433a == c0716e.f6433a && this.f6434b == c0716e.f6434b && this.f6435c == c0716e.f6435c;
    }

    public final int hashCode() {
        return this.f6435c ^ ((((this.f6433a ^ 1000003) * 1000003) ^ this.f6434b) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderDataSpace{standard=");
        sb.append(this.f6433a);
        sb.append(", transfer=");
        sb.append(this.f6434b);
        sb.append(", range=");
        return AbstractC0020i.k(sb, this.f6435c, "}");
    }
}

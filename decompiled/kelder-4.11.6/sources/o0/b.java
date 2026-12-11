package o0;

import android.graphics.Insets;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f11395e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f11396a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11397b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11398c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11399d;

    public b(int i5, int i6, int i7, int i8) {
        this.f11396a = i5;
        this.f11397b = i6;
        this.f11398c = i7;
        this.f11399d = i8;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f11396a, bVar2.f11396a), Math.max(bVar.f11397b, bVar2.f11397b), Math.max(bVar.f11398c, bVar2.f11398c), Math.max(bVar.f11399d, bVar2.f11399d));
    }

    public static b b(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f11395e : new b(i5, i6, i7, i8);
    }

    public static b c(Insets insets) {
        int i5;
        int i6;
        int i7;
        int i8;
        i5 = insets.left;
        i6 = insets.top;
        i7 = insets.right;
        i8 = insets.bottom;
        return b(i5, i6, i7, i8);
    }

    public final Insets d() {
        return Z.a.d(this.f11396a, this.f11397b, this.f11398c, this.f11399d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11399d == bVar.f11399d && this.f11396a == bVar.f11396a && this.f11398c == bVar.f11398c && this.f11397b == bVar.f11397b;
    }

    public final int hashCode() {
        return (((((this.f11396a * 31) + this.f11397b) * 31) + this.f11398c) * 31) + this.f11399d;
    }

    public final String toString() {
        return "Insets{left=" + this.f11396a + ", top=" + this.f11397b + ", right=" + this.f11398c + ", bottom=" + this.f11399d + '}';
    }
}

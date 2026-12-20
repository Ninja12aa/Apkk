package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f2851e = new e(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f2852a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2853b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2854c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2855d;

    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private e(int i10, int i11, int i12, int i13) {
        this.f2852a = i10;
        this.f2853b = i11;
        this.f2854c = i12;
        this.f2855d = i13;
    }

    public static e a(e eVar, e eVar2) {
        return b(Math.max(eVar.f2852a, eVar2.f2852a), Math.max(eVar.f2853b, eVar2.f2853b), Math.max(eVar.f2854c, eVar2.f2854c), Math.max(eVar.f2855d, eVar2.f2855d));
    }

    public static e b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f2851e : new e(i10, i11, i12, i13);
    }

    public static e c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static e d(Insets insets) {
        int i10;
        int i11;
        int i12;
        int i13;
        i10 = insets.left;
        i11 = insets.top;
        i12 = insets.right;
        i13 = insets.bottom;
        return b(i10, i11, i12, i13);
    }

    public Insets e() {
        return a.a(this.f2852a, this.f2853b, this.f2854c, this.f2855d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2855d == eVar.f2855d && this.f2852a == eVar.f2852a && this.f2854c == eVar.f2854c && this.f2853b == eVar.f2853b;
    }

    public int hashCode() {
        return (((((this.f2852a * 31) + this.f2853b) * 31) + this.f2854c) * 31) + this.f2855d;
    }

    public String toString() {
        return "Insets{left=" + this.f2852a + ", top=" + this.f2853b + ", right=" + this.f2854c + ", bottom=" + this.f2855d + '}';
    }
}

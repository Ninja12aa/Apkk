package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f2748e = new f(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f2749a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2750b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2751c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2752d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    private f(int i6, int i7, int i8, int i9) {
        this.f2749a = i6;
        this.f2750b = i7;
        this.f2751c = i8;
        this.f2752d = i9;
    }

    public static f a(f fVar, f fVar2) {
        return b(Math.max(fVar.f2749a, fVar2.f2749a), Math.max(fVar.f2750b, fVar2.f2750b), Math.max(fVar.f2751c, fVar2.f2751c), Math.max(fVar.f2752d, fVar2.f2752d));
    }

    public static f b(int i6, int i7, int i8, int i9) {
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return f2748e;
        }
        return new f(i6, i7, i8, i9);
    }

    public static f c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static f d(Insets insets) {
        int i6;
        int i7;
        int i8;
        int i9;
        i6 = insets.left;
        i7 = insets.top;
        i8 = insets.right;
        i9 = insets.bottom;
        return b(i6, i7, i8, i9);
    }

    public Insets e() {
        return a.a(this.f2749a, this.f2750b, this.f2751c, this.f2752d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2752d == fVar.f2752d && this.f2749a == fVar.f2749a && this.f2751c == fVar.f2751c && this.f2750b == fVar.f2750b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f2749a * 31) + this.f2750b) * 31) + this.f2751c) * 31) + this.f2752d;
    }

    public String toString() {
        return "Insets{left=" + this.f2749a + ", top=" + this.f2750b + ", right=" + this.f2751c + ", bottom=" + this.f2752d + '}';
    }
}

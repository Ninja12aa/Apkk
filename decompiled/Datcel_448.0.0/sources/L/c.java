package L;

import android.graphics.Insets;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f4119e = new c(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f4120a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4121b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4122c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4123d;

    public c(int i9, int i10, int i11, int i12) {
        this.f4120a = i9;
        this.f4121b = i10;
        this.f4122c = i11;
        this.f4123d = i12;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f4120a, cVar2.f4120a), Math.max(cVar.f4121b, cVar2.f4121b), Math.max(cVar.f4122c, cVar2.f4122c), Math.max(cVar.f4123d, cVar2.f4123d));
    }

    public static c b(int i9, int i10, int i11, int i12) {
        return (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f4119e : new c(i9, i10, i11, i12);
    }

    public static c c(Insets insets) {
        int i9;
        int i10;
        int i11;
        int i12;
        i9 = insets.left;
        i10 = insets.top;
        i11 = insets.right;
        i12 = insets.bottom;
        return b(i9, i10, i11, i12);
    }

    public final Insets d() {
        return b.a(this.f4120a, this.f4121b, this.f4122c, this.f4123d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f4123d == cVar.f4123d && this.f4120a == cVar.f4120a && this.f4122c == cVar.f4122c && this.f4121b == cVar.f4121b;
    }

    public final int hashCode() {
        return (((((this.f4120a * 31) + this.f4121b) * 31) + this.f4122c) * 31) + this.f4123d;
    }

    public final String toString() {
        return "Insets{left=" + this.f4120a + ", top=" + this.f4121b + ", right=" + this.f4122c + ", bottom=" + this.f4123d + '}';
    }
}

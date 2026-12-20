package p3;

import java.io.Serializable;
import u3.g0;

/* loaded from: classes.dex */
public class f implements Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final f f32563e = new f(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f32564a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32565b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32566c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32567d;

    public f(int i10, int i11, int i12, int i13) {
        this.f32564a = i10;
        this.f32565b = i11;
        this.f32566c = i12;
        this.f32567d = i13;
    }

    public static f b(r3.k kVar, String str) {
        return c(kVar, str, 0);
    }

    public static f c(r3.k kVar, String str, int i10) {
        return new f(g0.f34458c.f(g(kVar, str + "_left")) + i10, g0.f34458c.f(g(kVar, str + "_top")) + i10, g0.f34458c.f(g(kVar, str + "_right")) + i10, g0.f34458c.f(g(kVar, str + "_bottom")) + i10);
    }

    private static int g(r3.k kVar, String str) {
        Integer H = g0.f34473r.H(kVar.k(str), "dip");
        if (H != null) {
            return H.intValue();
        }
        return 0;
    }

    public f a(f fVar) {
        return new f(this.f32564a + fVar.f32564a, this.f32565b + fVar.f32565b, this.f32566c + fVar.f32566c, this.f32567d + fVar.f32567d);
    }

    public int d() {
        return this.f32564a + this.f32566c;
    }

    public int e() {
        return this.f32565b + this.f32567d;
    }

    public boolean f() {
        return this.f32564a == 0 && this.f32565b == 0 && this.f32566c == 0 && this.f32567d == 0;
    }
}

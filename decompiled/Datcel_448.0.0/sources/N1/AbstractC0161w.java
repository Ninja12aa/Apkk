package N1;

import android.graphics.Rect;
import android.view.View;
import g0.C0731d;
import g0.InterfaceC0735h;
import g5.C0764g;

/* renamed from: N1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0161w {

    /* renamed from: a, reason: collision with root package name */
    public int f4689a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4690b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4691c;

    public AbstractC0161w(int i9, h5.d dVar, C0764g c0764g) {
        this.f4689a = i9;
        this.f4690b = dVar;
        this.f4691c = c0764g;
    }

    public static AbstractC0161w a(I i9, int i10) {
        if (i10 == 0) {
            return new C0160v(i9, 0);
        }
        if (i10 == 1) {
            return new C0160v(i9, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i9);

    public abstract AbstractC0161w p(o5.c cVar);

    public AbstractC0161w(I i9) {
        this.f4689a = Integer.MIN_VALUE;
        this.f4691c = new Rect();
        this.f4690b = i9;
    }

    public AbstractC0161w(InterfaceC0735h interfaceC0735h) {
        this.f4689a = 0;
        this.f4691c = new C0731d();
        this.f4690b = interfaceC0735h;
    }
}

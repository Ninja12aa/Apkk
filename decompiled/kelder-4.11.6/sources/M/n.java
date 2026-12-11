package M;

import B.A0;
import B.C0026n;
import B.D0;
import B.E0;
import B.w0;
import D.C0091l;
import D.F;
import D.W;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f2429a;

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f2430b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2431c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f2432d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2433e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2434f;

    /* renamed from: g, reason: collision with root package name */
    public final C0091l f2435g;

    /* renamed from: h, reason: collision with root package name */
    public int f2436h;

    /* renamed from: i, reason: collision with root package name */
    public int f2437i;

    /* renamed from: k, reason: collision with root package name */
    public E0 f2438k;

    /* renamed from: l, reason: collision with root package name */
    public m f2439l;
    public boolean j = false;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f2440m = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    public boolean f2441n = false;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f2442o = new ArrayList();

    public n(int i5, int i6, C0091l c0091l, Matrix matrix, boolean z2, Rect rect, int i7, int i8, boolean z6) {
        this.f2434f = i5;
        this.f2429a = i6;
        this.f2435g = c0091l;
        this.f2430b = matrix;
        this.f2431c = z2;
        this.f2432d = rect;
        this.f2437i = i7;
        this.f2436h = i8;
        this.f2433e = z6;
        this.f2439l = new m(c0091l.f1131a, i6);
    }

    public final void a(Runnable runnable) {
        AbstractC0294o.a();
        b();
        this.f2440m.add(runnable);
    }

    public final void b() {
        v0.e.g(!this.f2441n, "Edge is already closed.");
    }

    public final void c() {
        AbstractC0294o.a();
        this.f2439l.a();
        this.f2441n = true;
    }

    public final E0 d(F f6, boolean z2) {
        AbstractC0294o.a();
        b();
        C0091l c0091l = this.f2435g;
        E0 e02 = new E0(c0091l.f1131a, f6, z2, c0091l.f1132b, c0091l.f1133c, new i(this, 0));
        try {
            A0 a02 = e02.f90l;
            m mVar = this.f2439l;
            Objects.requireNonNull(mVar);
            if (mVar.g(a02, new j(mVar, 0))) {
                H.l.f(mVar.f1019e).addListener(new A.b(13, a02), AbstractC0329u.a());
            }
            this.f2438k = e02;
            f();
            return e02;
        } catch (W e6) {
            throw new AssertionError("Surface is somehow already closed", e6);
        } catch (RuntimeException e7) {
            e02.d();
            throw e7;
        }
    }

    public final void e() {
        boolean z2;
        AbstractC0294o.a();
        b();
        m mVar = this.f2439l;
        mVar.getClass();
        AbstractC0294o.a();
        if (mVar.f2427q == null) {
            synchronized (mVar.f1015a) {
                z2 = mVar.f1017c;
            }
            if (!z2) {
                return;
            }
        }
        this.j = false;
        this.f2439l.a();
        this.f2439l = new m(this.f2435g.f1131a, this.f2429a);
        Iterator it = this.f2440m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        D0 d02;
        Executor executor;
        AbstractC0294o.a();
        C0026n c0026n = new C0026n(this.f2432d, this.f2437i, this.f2436h, this.f2431c, this.f2430b, this.f2433e);
        E0 e02 = this.f2438k;
        if (e02 != null) {
            synchronized (e02.f80a) {
                e02.f91m = c0026n;
                d02 = e02.f92n;
                executor = e02.f93o;
            }
            if (d02 != null && executor != null) {
                executor.execute(new w0(d02, c0026n, 0));
            }
        }
        Iterator it = this.f2442o.iterator();
        while (it.hasNext()) {
            ((v0.a) it.next()).accept(c0026n);
        }
    }
}

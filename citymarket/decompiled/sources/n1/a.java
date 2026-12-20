package n1;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: c, reason: collision with root package name */
    private final d f31465c;

    /* renamed from: e, reason: collision with root package name */
    protected x1.c f31467e;

    /* renamed from: a, reason: collision with root package name */
    final List f31463a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    private boolean f31464b = false;

    /* renamed from: d, reason: collision with root package name */
    protected float f31466d = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    private Object f31468f = null;

    /* renamed from: g, reason: collision with root package name */
    private float f31469g = -1.0f;

    /* renamed from: h, reason: collision with root package name */
    private float f31470h = -1.0f;

    public interface b {
        void a();
    }

    private static final class c implements d {
        private c() {
        }

        @Override // n1.a.d
        public boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // n1.a.d
        public x1.a b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // n1.a.d
        public boolean c(float f10) {
            return false;
        }

        @Override // n1.a.d
        public float d() {
            return 1.0f;
        }

        @Override // n1.a.d
        public float e() {
            return 0.0f;
        }

        @Override // n1.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    private interface d {
        boolean a(float f10);

        x1.a b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    private static final class e implements d {

        /* renamed from: a, reason: collision with root package name */
        private final List f31471a;

        /* renamed from: c, reason: collision with root package name */
        private x1.a f31473c = null;

        /* renamed from: d, reason: collision with root package name */
        private float f31474d = -1.0f;

        /* renamed from: b, reason: collision with root package name */
        private x1.a f31472b = f(0.0f);

        e(List list) {
            this.f31471a = list;
        }

        private x1.a f(float f10) {
            List list = this.f31471a;
            x1.a aVar = (x1.a) list.get(list.size() - 1);
            if (f10 >= aVar.f()) {
                return aVar;
            }
            for (int size = this.f31471a.size() - 2; size >= 1; size--) {
                x1.a aVar2 = (x1.a) this.f31471a.get(size);
                if (this.f31472b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return (x1.a) this.f31471a.get(0);
        }

        @Override // n1.a.d
        public boolean a(float f10) {
            x1.a aVar = this.f31473c;
            x1.a aVar2 = this.f31472b;
            if (aVar == aVar2 && this.f31474d == f10) {
                return true;
            }
            this.f31473c = aVar2;
            this.f31474d = f10;
            return false;
        }

        @Override // n1.a.d
        public x1.a b() {
            return this.f31472b;
        }

        @Override // n1.a.d
        public boolean c(float f10) {
            if (this.f31472b.a(f10)) {
                return !this.f31472b.i();
            }
            this.f31472b = f(f10);
            return true;
        }

        @Override // n1.a.d
        public float d() {
            return ((x1.a) this.f31471a.get(r0.size() - 1)).c();
        }

        @Override // n1.a.d
        public float e() {
            return ((x1.a) this.f31471a.get(0)).f();
        }

        @Override // n1.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    private static final class f implements d {

        /* renamed from: a, reason: collision with root package name */
        private final x1.a f31475a;

        /* renamed from: b, reason: collision with root package name */
        private float f31476b = -1.0f;

        f(List list) {
            this.f31475a = (x1.a) list.get(0);
        }

        @Override // n1.a.d
        public boolean a(float f10) {
            if (this.f31476b == f10) {
                return true;
            }
            this.f31476b = f10;
            return false;
        }

        @Override // n1.a.d
        public x1.a b() {
            return this.f31475a;
        }

        @Override // n1.a.d
        public boolean c(float f10) {
            return !this.f31475a.i();
        }

        @Override // n1.a.d
        public float d() {
            return this.f31475a.c();
        }

        @Override // n1.a.d
        public float e() {
            return this.f31475a.f();
        }

        @Override // n1.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List list) {
        this.f31465c = o(list);
    }

    private float g() {
        if (this.f31469g == -1.0f) {
            this.f31469g = this.f31465c.e();
        }
        return this.f31469g;
    }

    private static d o(List list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f31463a.add(bVar);
    }

    protected x1.a b() {
        k1.e.b("BaseKeyframeAnimation#getCurrentKeyframe");
        x1.a b10 = this.f31465c.b();
        k1.e.c("BaseKeyframeAnimation#getCurrentKeyframe");
        return b10;
    }

    float c() {
        if (this.f31470h == -1.0f) {
            this.f31470h = this.f31465c.d();
        }
        return this.f31470h;
    }

    protected float d() {
        x1.a b10 = b();
        if (b10 == null || b10.i()) {
            return 0.0f;
        }
        return b10.f35844d.getInterpolation(e());
    }

    float e() {
        if (this.f31464b) {
            return 0.0f;
        }
        x1.a b10 = b();
        if (b10.i()) {
            return 0.0f;
        }
        return (this.f31466d - b10.f()) / (b10.c() - b10.f());
    }

    public float f() {
        return this.f31466d;
    }

    public Object h() {
        float e10 = e();
        if (this.f31467e == null && this.f31465c.a(e10)) {
            return this.f31468f;
        }
        x1.a b10 = b();
        Interpolator interpolator = b10.f35845e;
        Object i10 = (interpolator == null || b10.f35846f == null) ? i(b10, d()) : j(b10, e10, interpolator.getInterpolation(e10), b10.f35846f.getInterpolation(e10));
        this.f31468f = i10;
        return i10;
    }

    abstract Object i(x1.a aVar, float f10);

    protected Object j(x1.a aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        k1.e.b("BaseKeyframeAnimation#notifyListeners");
        for (int i10 = 0; i10 < this.f31463a.size(); i10++) {
            ((b) this.f31463a.get(i10)).a();
        }
        k1.e.c("BaseKeyframeAnimation#notifyListeners");
    }

    public void l() {
        this.f31464b = true;
    }

    public void m(float f10) {
        k1.e.b("BaseKeyframeAnimation#setProgress");
        if (this.f31465c.isEmpty()) {
            k1.e.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        if (f10 < g()) {
            f10 = g();
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f31466d) {
            k1.e.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        this.f31466d = f10;
        if (this.f31465c.c(f10)) {
            k();
        }
        k1.e.c("BaseKeyframeAnimation#setProgress");
    }

    public void n(x1.c cVar) {
        x1.c cVar2 = this.f31467e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f31467e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}

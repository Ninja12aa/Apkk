package s8;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class h implements q8.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f16058a;

    /* renamed from: b, reason: collision with root package name */
    public volatile q8.b f16059b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f16060c;

    /* renamed from: d, reason: collision with root package name */
    public Method f16061d;

    /* renamed from: e, reason: collision with root package name */
    public r8.a f16062e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f16063f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f16064t;

    public h(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z8) {
        this.f16058a = str;
        this.f16063f = linkedBlockingQueue;
        this.f16064t = z8;
    }

    @Override // q8.b
    public final void A(String str, Object obj, Serializable serializable) {
        k().A(str, obj, serializable);
    }

    public final boolean B() {
        Boolean bool = this.f16060c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f16061d = this.f16059b.getClass().getMethod("log", r8.b.class);
            this.f16060c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f16060c = Boolean.FALSE;
        }
        return this.f16060c.booleanValue();
    }

    @Override // q8.b
    public final void a(String str, Object obj) {
        k().a(str, obj);
    }

    @Override // q8.b
    public final void b(String str, Object... objArr) {
        k().b(str, objArr);
    }

    @Override // q8.b
    public final boolean c() {
        return k().c();
    }

    @Override // q8.b
    public final boolean d() {
        return k().d();
    }

    @Override // q8.b
    public final void e(Object... objArr) {
        k().e(objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && h.class == obj.getClass() && this.f16058a.equals(((h) obj).f16058a);
    }

    @Override // q8.b
    public final void f(Integer num, String str) {
        k().f(num, str);
    }

    @Override // q8.b
    public final void g(String str, Throwable th) {
        k().g(str, th);
    }

    @Override // q8.b
    public final String getName() {
        return this.f16058a;
    }

    @Override // q8.b
    public final void h(Object obj, String str) {
        k().h(obj, str);
    }

    public final int hashCode() {
        return this.f16058a.hashCode();
    }

    @Override // q8.b
    public final void i(String str, Throwable th) {
        k().i(str, th);
    }

    @Override // q8.b
    public final void j(String str, Throwable th) {
        k().j(str, th);
    }

    public final q8.b k() {
        if (this.f16059b != null) {
            return this.f16059b;
        }
        if (this.f16064t) {
            return d.f16053a;
        }
        if (this.f16062e == null) {
            r8.a aVar = new r8.a();
            aVar.f15823b = this;
            aVar.f15822a = this.f16058a;
            aVar.f15824c = this.f16063f;
            this.f16062e = aVar;
        }
        return this.f16062e;
    }

    @Override // q8.b
    public final void l(String str) {
        k().l(str);
    }

    @Override // q8.b
    public final void m(String str) {
        k().m(str);
    }

    @Override // q8.b
    public final void n(String str) {
        k().n(str);
    }

    @Override // q8.b
    public final boolean o() {
        return k().o();
    }

    @Override // q8.b
    public final boolean p(int i9) {
        return k().p(i9);
    }

    @Override // q8.b
    public final void q(String str, Object... objArr) {
        k().q(str, objArr);
    }

    @Override // q8.b
    public final void r(Object obj, Object obj2, String str) {
        k().r(obj, obj2, str);
    }

    @Override // q8.b
    public final void s(Object obj, String str) {
        k().s(obj, str);
    }

    @Override // q8.b
    public final boolean t() {
        return k().t();
    }

    @Override // q8.b
    public final void u(String str) {
        k().u(str);
    }

    @Override // q8.b
    public final boolean v() {
        return k().v();
    }

    @Override // q8.b
    public final void w(String str, Object obj, Serializable serializable) {
        k().w(str, obj, serializable);
    }

    @Override // q8.b
    public final void x(String str, Object obj, Serializable serializable) {
        k().x(str, obj, serializable);
    }

    @Override // q8.b
    public final void y(Integer num, String str) {
        k().y(num, str);
    }

    @Override // q8.b
    public final void z(String str, Serializable serializable) {
        k().z(str, serializable);
    }
}

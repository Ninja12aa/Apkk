package kb;

import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class m extends e0 {

    /* renamed from: f, reason: collision with root package name */
    private e0 f30253f;

    public m(e0 e0Var) {
        aa.k.f(e0Var, "delegate");
        this.f30253f = e0Var;
    }

    @Override // kb.e0
    public e0 a() {
        return this.f30253f.a();
    }

    @Override // kb.e0
    public e0 b() {
        return this.f30253f.b();
    }

    @Override // kb.e0
    public long c() {
        return this.f30253f.c();
    }

    @Override // kb.e0
    public e0 d(long j10) {
        return this.f30253f.d(j10);
    }

    @Override // kb.e0
    public boolean e() {
        return this.f30253f.e();
    }

    @Override // kb.e0
    public void f() {
        this.f30253f.f();
    }

    @Override // kb.e0
    public e0 g(long j10, TimeUnit timeUnit) {
        aa.k.f(timeUnit, "unit");
        return this.f30253f.g(j10, timeUnit);
    }

    @Override // kb.e0
    public long h() {
        return this.f30253f.h();
    }

    public final e0 i() {
        return this.f30253f;
    }

    public final m j(e0 e0Var) {
        aa.k.f(e0Var, "delegate");
        this.f30253f = e0Var;
        return this;
    }
}

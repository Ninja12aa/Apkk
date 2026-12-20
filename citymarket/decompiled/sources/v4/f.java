package v4;

import h2.a0;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
class f implements c3.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f34614a;

    /* renamed from: b, reason: collision with root package name */
    private final b2.f f34615b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f34616c;

    /* renamed from: d, reason: collision with root package name */
    private r3.f f34617d;

    public f(String str) {
        this.f34614a = str;
        this.f34615b = d.e(str);
        r3.f f10 = k.f(str);
        this.f34617d = f10;
        this.f34616c = f10 != null && f10.size() == 0;
    }

    private c3.g h(boolean z10, s6.l lVar) {
        c3.g i10 = k.i(z10, lVar);
        k.g(i10.c(), this.f34614a);
        return i10;
    }

    public static void i() {
        if (g0.f34456a.get().a0() && g0.f34456a.get().Q() && g0.f34461f.d()) {
            g0.f34465j.b("sendPendingsToServerInBackground (Sync.Send) from Post BC or post procedure call ");
            g0.f34474s.k();
        }
    }

    @Override // c3.a
    public boolean a() {
        return this.f34616c;
    }

    @Override // c3.a
    public c3.g b(r3.b bVar, List list) {
        if (this.f34615b == null) {
            return k.e(this.f34614a);
        }
        bVar.Z(list);
        k.a();
        try {
            this.f34615b.f(bVar);
            k.c();
            boolean a10 = this.f34615b.a();
            this.f34616c = a10;
            return a10 ? c3.g.g() : h(false, this.f34615b.d());
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }

    @Override // c3.a
    public c3.g c(r3.b bVar) {
        return f(bVar);
    }

    @Override // c3.a
    public c3.g d(r3.b bVar) {
        return f(bVar);
    }

    @Override // c3.a
    public c3.g delete() {
        if (this.f34615b == null) {
            return k.e(this.f34614a);
        }
        k.a();
        try {
            this.f34615b.delete();
            boolean a10 = this.f34615b.a();
            this.f34616c = a10;
            if (a10) {
                k.b();
            }
            k.c();
            i();
            return h(this.f34616c, this.f34615b.d());
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }

    @Override // c3.a
    public c3.g e(r3.b bVar) {
        return f(bVar);
    }

    @Override // c3.a
    public c3.g f(r3.b bVar) {
        if (this.f34615b == null) {
            return k.e(this.f34614a);
        }
        k.a();
        try {
            try {
                this.f34615b.c(bVar);
                boolean a10 = this.f34615b.a();
                this.f34616c = a10;
                if (a10) {
                    k.b();
                    bVar.X();
                }
                k.c();
                i();
                return h(this.f34616c, this.f34615b.d());
            } catch (a0 e10) {
                s6.l lVar = new s6.l();
                lVar.m(e10.a() != null ? e10.a().getMessage().contains("error code 19: constraint failed") ? "SQL constraint failed." : e10.a().getMessage() : e10.getMessage(), 1, "");
                c3.g i10 = k.i(false, lVar);
                k.c();
                return i10;
            }
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }

    @Override // c3.a
    public void g(r3.b bVar) {
        b2.f fVar = this.f34615b;
        if (fVar != null) {
            fVar.b(bVar);
        }
    }

    @Override // c3.a
    public r3.f getMessages() {
        r3.f fVar = this.f34617d;
        return fVar == null ? new r3.f() : fVar;
    }

    @Override // c3.a
    public String getName() {
        return this.f34614a;
    }
}

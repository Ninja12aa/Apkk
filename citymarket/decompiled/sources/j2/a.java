package j2;

import aa.g;
import aa.k;
import android.app.Activity;
import e3.h0;
import u3.b;
import x2.h1;

/* loaded from: classes.dex */
public final class a implements u3.b {

    /* renamed from: d, reason: collision with root package name */
    public static final C0237a f29498d = new C0237a(null);

    /* renamed from: a, reason: collision with root package name */
    private b f29499a;

    /* renamed from: b, reason: collision with root package name */
    private c f29500b;

    /* renamed from: c, reason: collision with root package name */
    private d f29501c;

    /* renamed from: j2.a$a, reason: collision with other inner class name */
    public static final class C0237a {
        private C0237a() {
        }

        public /* synthetic */ C0237a(g gVar) {
            this();
        }
    }

    @Override // u3.b
    public void a(String str) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    @Override // u3.b
    public void b(String str, String str2, String str3, String str4, double d10, long j10, String str5) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.b(str, str2, str3, str4, d10, j10, str5);
        }
    }

    @Override // u3.b
    public void c(Activity activity, String str) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.c(activity, str);
        }
    }

    @Override // u3.b
    public void d(String str) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.d(str);
        }
    }

    @Override // u3.b
    public void e(Activity activity, h0 h0Var) {
        b bVar;
        if (h0Var == null || (bVar = this.f29499a) == null) {
            return;
        }
        bVar.e(activity, h0Var);
    }

    @Override // u3.b
    public void f(Activity activity) {
        k.f(activity, "activity");
        b bVar = this.f29499a;
        if (bVar != null) {
            bVar.f(activity);
        }
    }

    @Override // u3.b
    public void g(String str, String str2, String str3, long j10, x3.e eVar) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.g(str, str2, str3, j10, eVar);
        }
    }

    @Override // u3.b
    public boolean h() {
        return b.a.a(this);
    }

    @Override // u3.b
    public void i(Activity activity) {
        k.f(activity, "activity");
        b bVar = this.f29499a;
        if (bVar != null) {
            bVar.i(activity);
        }
    }

    @Override // u3.b
    public void j(h1 h1Var, e3.a aVar) {
        k.f(h1Var, "context");
        k.f(aVar, "action");
        b bVar = this.f29499a;
        if (bVar != null) {
            bVar.j(h1Var, aVar);
        }
    }

    @Override // u3.b
    public void k(String str, String str2, double d10, double d11, double d12, String str3) {
        c cVar = this.f29500b;
        if (cVar != null) {
            cVar.k(str, str2, d10, d11, d12, str3);
        }
    }

    @Override // u3.b
    public void l(b bVar) {
        k.f(bVar, "provider");
        this.f29499a = bVar;
        if (bVar instanceof d) {
            this.f29501c = (d) bVar;
        }
        if (bVar instanceof c) {
            this.f29500b = (c) bVar;
        }
    }

    @Override // u3.b
    public d m() {
        return this.f29501c;
    }
}

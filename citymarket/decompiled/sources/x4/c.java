package x4;

import android.content.Context;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    private e f36087a;

    public static void h(Context context, b bVar) {
        c cVar = new c();
        cVar.f36087a = new e(context, bVar);
        d.v(cVar);
    }

    private static String i(j jVar) {
        return jVar.b();
    }

    @Override // x4.h
    public synchronized void a() {
        e eVar = this.f36087a;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // x4.h
    public synchronized Iterable b(j jVar, List list, String str, int i10) {
        return this.f36087a.f(i(jVar), list, str, i10);
    }

    @Override // x4.h
    public synchronized j c(j jVar) {
        return this.f36087a.o(jVar);
    }

    @Override // x4.h
    public synchronized void clear() {
        g0.f34465j.b("Clearing cache database...");
        this.f36087a.b();
    }

    @Override // x4.h
    public synchronized void d(j jVar) {
        this.f36087a.c(i(jVar), jVar);
    }

    @Override // x4.h
    public synchronized List e(j jVar) {
        return this.f36087a.q(i(jVar), jVar);
    }

    @Override // x4.h
    public synchronized void f(j jVar) {
        this.f36087a.s(jVar);
    }

    @Override // x4.h
    public synchronized void g(j jVar, List list) {
        this.f36087a.h(i(jVar), jVar, list);
    }
}

package p020b4;

import P3.a;
import Y3.c;
import java.util.Map;

/* JADX INFO: compiled from: DefaultInAppInternal.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f16234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f16235b;

    public b(d dVar, c cVar) {
        this.f16234a = dVar;
        this.f16235b = cVar;
    }

    @Override // p020b4.c
    public final void a(a aVar) {
        this.f16234a.f16237b = aVar;
    }

    @Override // Y3.c
    public final void b(String str, Map<String, String> map, p304t2.a aVar) {
        h(str, map, aVar);
    }

    @Override // p020b4.c
    public final boolean c() {
        return this.f16234a.f16236a;
    }

    @Override // Y3.c
    public final String e(String str, Map<String, String> map, p304t2.a aVar) {
        return this.f16235b.e(str, map, aVar);
    }

    @Override // p020b4.c
    public final a f() {
        return this.f16234a.f16237b;
    }

    @Override // Y3.c
    public final void g(String str, Map<String, String> map, p304t2.a aVar) {
        e(str, map, aVar);
    }

    @Override // Y3.c
    public final String h(String str, Map<String, String> map, p304t2.a aVar) {
        p051d3.b.b(str, "EventName must not be null!");
        return this.f16235b.h(str, map, aVar);
    }

    @Override // p020b4.c
    public final void pause() {
        this.f16234a.f16236a = true;
    }

    @Override // p020b4.c
    public final void resume() {
        this.f16234a.f16236a = false;
    }
}

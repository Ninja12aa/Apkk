package F0;

/* loaded from: classes.dex */
public final class f implements W0.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2130a;

    @Override // W0.o
    public void a() {
        j jVar = this.f2130a;
        jVar.f2157N.a();
        b bVar = jVar.P;
        if (bVar != null) {
            throw bVar;
        }
    }

    public void b() {
        long j9;
        j jVar = this.f2130a;
        synchronized (X0.b.f7334b) {
            try {
                j9 = X0.b.f7335c ? X0.b.f7336d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        jVar.f2167Y = j9;
        jVar.B(true);
    }
}

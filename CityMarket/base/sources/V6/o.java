package V6;

import p055d7.u;

/* JADX INFO: compiled from: RegistryConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8544a = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8545b = new a();

    /* JADX INFO: compiled from: RegistryConfiguration.java */
    public class a {
    }

    /* JADX INFO: compiled from: RegistryConfiguration.java */
    public static class b implements n {
        private b() {
        }

        public /* synthetic */ b(int i10) {
            this();
        }

        @Override // V6.n
        public final e a(com.google.crypto.tink.c cVar, p pVar) {
            u uVar = u.f26554b;
            return !uVar.f26555a.get().f26508b.containsKey(cVar.f21118a) ? new p055d7.k(cVar, pVar) : uVar.a(cVar, pVar);
        }

        @Override // V6.n
        public final com.google.crypto.tink.c b(e eVar, p pVar) {
            return u.f26554b.g(eVar, pVar);
        }
    }

    private o() {
    }
}

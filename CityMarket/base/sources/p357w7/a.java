package p357w7;

import G7.c;
import G7.d;
import G7.e;
import H7.b;

/* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f36807a = new a();

    /* JADX INFO: renamed from: w7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
    public static final class C0483a implements d<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0483a f36808a = new C0483a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f36809b = c.c("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f36810c = c.c("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f36811d = c.c("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f36812e = c.c("variantId");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f36813f = c.c("templateVersion");

        private C0483a() {
        }

        @Override // G7.a
        public final void encode(Object obj, e eVar) {
            l lVar = (l) obj;
            e eVar2 = eVar;
            eVar2.add(f36809b, lVar.d());
            eVar2.add(f36810c, lVar.b());
            eVar2.add(f36811d, lVar.c());
            eVar2.add(f36812e, lVar.f());
            eVar2.add(f36813f, lVar.e());
        }
    }

    private a() {
    }

    @Override // H7.a
    public final void configure(b<?> bVar) {
        C0483a c0483a = C0483a.f36808a;
        bVar.registerEncoder(l.class, c0483a);
        bVar.registerEncoder(b.class, c0483a);
    }
}

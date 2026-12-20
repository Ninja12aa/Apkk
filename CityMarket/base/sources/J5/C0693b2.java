package J5;

/* JADX INFO: renamed from: J5.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0693b2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0693b2 f3526a = new C0693b2();

    static {
        G7.c.b bVar = new G7.c.b("detectorMode");
        C0704d c0704d = new C0704d();
        c0704d.f3536a = 1;
        G7.c.b bVarH = E.z.h(c0704d, bVar, "multipleObjectsEnabled");
        C0704d c0704d2 = new C0704d();
        c0704d2.f3536a = 2;
        G7.c.b bVarH2 = E.z.h(c0704d2, bVarH, "classificationEnabled");
        C0704d c0704d3 = new C0704d();
        c0704d3.f3536a = 3;
        G7.c.b bVarH3 = E.z.h(c0704d3, bVarH2, "maxPerObjectLabelCount");
        C0704d c0704d4 = new C0704d();
        c0704d4.f3536a = 4;
        G7.c.b bVarH4 = E.z.h(c0704d4, bVarH3, "classificationConfidenceThreshold");
        C0704d c0704d5 = new C0704d();
        c0704d5.f3536a = 5;
        G7.c.b bVarH5 = E.z.h(c0704d5, bVarH4, "customLocalModelOptions");
        C0704d c0704d6 = new C0704d();
        c0704d6.f3536a = 6;
        Dc.a.n(c0704d6, bVarH5);
    }

    private C0693b2() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}

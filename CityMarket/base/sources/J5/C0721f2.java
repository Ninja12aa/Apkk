package J5;

/* JADX INFO: renamed from: J5.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0721f2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0721f2 f3550a = new C0721f2();

    static {
        G7.c.b bVar = new G7.c.b("detectorMode");
        C0704d c0704d = new C0704d();
        c0704d.f3536a = 1;
        G7.c.b bVarH = E.z.h(c0704d, bVar, "personDetectionMode");
        C0704d c0704d2 = new C0704d();
        c0704d2.f3536a = 2;
        G7.c.b bVarH2 = E.z.h(c0704d2, bVarH, "landmarkDetectionMode");
        C0704d c0704d3 = new C0704d();
        c0704d3.f3536a = 3;
        G7.c.b bVarH3 = E.z.h(c0704d3, bVarH2, "preferredHardwareConfigs");
        C0704d c0704d4 = new C0704d();
        c0704d4.f3536a = 4;
        G7.c.b bVarH4 = E.z.h(c0704d4, bVarH3, "runConfig");
        C0704d c0704d5 = new C0704d();
        c0704d5.f3536a = 5;
        Dc.a.n(c0704d5, bVarH4);
    }

    private C0721f2() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}

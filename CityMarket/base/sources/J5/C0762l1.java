package J5;

/* JADX INFO: renamed from: J5.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0762l1 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0762l1 f3587a = new C0762l1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f3588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f3589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f3590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f3591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f3592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f3593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f3594h;

    static {
        G7.c.b bVar = new G7.c.b("durationMs");
        C0704d c0704d = new C0704d();
        c0704d.f3536a = 1;
        f3588b = B.l.i(c0704d, bVar);
        G7.c.b bVar2 = new G7.c.b("imageSource");
        C0704d c0704d2 = new C0704d();
        c0704d2.f3536a = 2;
        f3589c = B.l.i(c0704d2, bVar2);
        G7.c.b bVar3 = new G7.c.b("imageFormat");
        C0704d c0704d3 = new C0704d();
        c0704d3.f3536a = 3;
        f3590d = B.l.i(c0704d3, bVar3);
        G7.c.b bVar4 = new G7.c.b("imageByteSize");
        C0704d c0704d4 = new C0704d();
        c0704d4.f3536a = 4;
        f3591e = B.l.i(c0704d4, bVar4);
        G7.c.b bVar5 = new G7.c.b("imageWidth");
        C0704d c0704d5 = new C0704d();
        c0704d5.f3536a = 5;
        f3592f = B.l.i(c0704d5, bVar5);
        G7.c.b bVar6 = new G7.c.b("imageHeight");
        C0704d c0704d6 = new C0704d();
        c0704d6.f3536a = 6;
        f3593g = B.l.i(c0704d6, bVar6);
        G7.c.b bVar7 = new G7.c.b("rotationDegrees");
        C0704d c0704d7 = new C0704d();
        c0704d7.f3536a = 7;
        f3594h = B.l.i(c0704d7, bVar7);
    }

    private C0762l1() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        C0799r3 c0799r3 = (C0799r3) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f3588b, c0799r3.f3735a);
        eVar2.add(f3589c, c0799r3.f3736b);
        eVar2.add(f3590d, c0799r3.f3737c);
        eVar2.add(f3591e, c0799r3.f3738d);
        eVar2.add(f3592f, c0799r3.f3739e);
        eVar2.add(f3593g, c0799r3.f3740f);
        eVar2.add(f3594h, c0799r3.f3741g);
    }
}

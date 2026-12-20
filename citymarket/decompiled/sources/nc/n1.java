package nc;

/* loaded from: classes3.dex */
abstract class n1 {

    /* renamed from: a, reason: collision with root package name */
    static final t f32012a = new p1();

    /* renamed from: b, reason: collision with root package name */
    static final v f32013b = new r1();

    static t a(e eVar) {
        return eVar.f() < 1 ? f32012a : new p1(eVar);
    }

    static v b(e eVar) {
        return eVar.f() < 1 ? f32013b : new r1(eVar);
    }
}

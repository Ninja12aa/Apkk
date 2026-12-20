package ac;

/* loaded from: classes3.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    String f664a;

    /* renamed from: b, reason: collision with root package name */
    int f665b;

    /* renamed from: c, reason: collision with root package name */
    int f666c;

    /* renamed from: d, reason: collision with root package name */
    int f667d;

    /* renamed from: e, reason: collision with root package name */
    e f668e;

    e(String str, he.j jVar) {
        int i10;
        this.f664a = str;
        if (jVar instanceof zb.f) {
            zb.f fVar = (zb.f) jVar;
            this.f665b = fVar.p();
            this.f666c = fVar.o();
            i10 = fVar.i();
        } else {
            i10 = -1;
            this.f665b = -1;
            this.f666c = -1;
        }
        this.f667d = i10;
    }
}

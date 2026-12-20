package ee;

import java.io.InputStream;

/* loaded from: classes3.dex */
class b implements y {

    /* renamed from: a, reason: collision with root package name */
    private final j9.b f27408a;

    public b() {
        j9.b h10 = j9.b.h();
        this.f27408a = h10;
        h10.i(true);
    }

    private g b(je.h hVar) {
        return new c(this.f27408a.g().a(hVar));
    }

    @Override // ee.y
    public g a(InputStream inputStream) {
        return b(new je.h(inputStream));
    }
}

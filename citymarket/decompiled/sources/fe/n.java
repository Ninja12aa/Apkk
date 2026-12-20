package fe;

import java.util.Date;

/* loaded from: classes3.dex */
class n implements g0 {

    /* renamed from: a, reason: collision with root package name */
    private final m f27996a;

    public n(Class cls) {
        this.f27996a = new m(cls);
    }

    @Override // fe.g0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Date a(String str) {
        return this.f27996a.a(Long.valueOf(o.a(str).getTime()));
    }
}

package c9;

import java.util.Map;

/* loaded from: classes3.dex */
public final class h extends l {

    /* renamed from: e, reason: collision with root package name */
    public static final h f5812e = new h();

    private h() {
        super(n.f5827f, null);
    }

    @Override // c9.l
    public void b(String str, Map map) {
        b9.b.b(str, "description");
        b9.b.b(map, "attributes");
    }

    @Override // c9.l
    public void c(k kVar) {
        b9.b.b(kVar, "messageEvent");
    }

    @Override // c9.l
    public void e(j jVar) {
        b9.b.b(jVar, "options");
    }

    @Override // c9.l
    public void g(String str, a aVar) {
        b9.b.b(str, "key");
        b9.b.b(aVar, "value");
    }

    public String toString() {
        return "BlankSpan";
    }
}

package O6;

import java.util.Iterator;

/* renamed from: O6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0201b implements io.flutter.embedding.engine.renderer.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5072b;

    public /* synthetic */ C0201b(Object obj, int i9) {
        this.f5071a = i9;
        this.f5072b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
        switch (this.f5071a) {
            case 0:
                C0203d c0203d = (C0203d) this.f5072b;
                J.f o8 = c0203d.f5075a.o();
                if (o8 instanceof io.flutter.embedding.engine.renderer.k) {
                    ((io.flutter.embedding.engine.renderer.k) o8).a();
                }
                c0203d.f5082h = false;
                break;
            case 1:
                v vVar = (v) this.f5072b;
                vVar.f5169v = false;
                Iterator it = vVar.f5168u.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).a();
                }
                break;
            case 2:
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f5072b).f12697d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        switch (this.f5071a) {
            case 0:
                C0203d c0203d = (C0203d) this.f5072b;
                J.f o8 = c0203d.f5075a.o();
                if (o8 instanceof io.flutter.embedding.engine.renderer.k) {
                    ((io.flutter.embedding.engine.renderer.k) o8).b();
                }
                c0203d.f5082h = true;
                c0203d.f5083i = true;
                break;
            case 1:
                v vVar = (v) this.f5072b;
                vVar.f5169v = true;
                Iterator it = vVar.f5168u.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).b();
                }
                break;
            case 2:
                M m = (M) this.f5072b;
                m.f5060a.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.j jVar = m.f5061b;
                if (jVar != null) {
                    jVar.g(this);
                    break;
                }
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f5072b).f12697d = true;
                break;
        }
    }

    private final void c() {
    }
}

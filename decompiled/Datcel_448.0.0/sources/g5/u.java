package g5;

import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class u implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f12256b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0764g f12257c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f12258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12259e;

    public /* synthetic */ u(E e9, F f9, C0764g c0764g, Object obj, int i9) {
        this.f12255a = i9;
        this.f12258d = e9;
        this.f12256b = f9;
        this.f12257c = c0764g;
        this.f12259e = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f12255a) {
            case 0:
                F f9 = this.f12256b;
                E e9 = this.f12258d;
                l5.i iVar = (l5.i) e9.f12139c.get(f9);
                if (iVar == null) {
                    break;
                } else {
                    C0764g c0764g = this.f12257c;
                    C0764g B8 = C0764g.B(iVar.f14189a, c0764g);
                    C0759b y8 = C0759b.y((HashMap) this.f12259e);
                    e9.f12143g.b(c0764g, y8);
                    break;
                }
            default:
                E e10 = this.f12258d;
                l5.i iVar2 = (l5.i) e10.f12139c.get(this.f12256b);
                if (iVar2 == null) {
                    break;
                } else {
                    C0764g c0764g2 = iVar2.f14189a;
                    C0764g c0764g3 = this.f12257c;
                    C0764g B9 = C0764g.B(c0764g2, c0764g3);
                    l5.i a2 = B9.isEmpty() ? iVar2 : l5.i.a(c0764g3);
                    i5.b bVar = e10.f12143g;
                    o5.s sVar = (o5.s) this.f12259e;
                    bVar.c(a2, sVar);
                    break;
                }
        }
        return Collections.EMPTY_LIST;
    }
}

package g5;

import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class z implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0764g f12281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0759b f12282c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f12283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0759b f12284e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E f12285f;

    public z(E e9, boolean z8, C0764g c0764g, C0759b c0759b, long j9, C0759b c0759b2) {
        this.f12285f = e9;
        this.f12280a = z8;
        this.f12281b = c0764g;
        this.f12282c = c0759b;
        this.f12283d = j9;
        this.f12284e = c0759b2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z8 = this.f12280a;
        long j9 = this.f12283d;
        C0764g c0764g = this.f12281b;
        E e9 = this.f12285f;
        if (z8) {
            e9.f12143g.o(j9, this.f12282c, c0764g);
        }
        M m = e9.f12138b;
        Long valueOf = Long.valueOf(j9);
        m.getClass();
        AbstractC0876n.c(j9 > ((Long) m.f12163c).longValue());
        ArrayList arrayList = (ArrayList) m.f12162b;
        C0759b c0759b = this.f12284e;
        arrayList.add(new H(j9, c0759b, c0764g));
        m.f12161a = ((C0759b) m.f12161a).k(c0764g, c0759b);
        m.f12163c = valueOf;
        return E.a(e9, new h5.c(h5.d.f12345d, c0764g, c0759b));
    }
}

package g5;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: g5.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC0757B implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12132a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0764g f12133b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f12134c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12135d;

    public CallableC0757B(E e9, C0764g c0764g, o5.s sVar) {
        this.f12134c = e9;
        this.f12133b = c0764g;
        this.f12135d = sVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f12132a) {
            case 0:
                E e9 = this.f12134c;
                i5.b bVar = e9.f12143g;
                C0764g c0764g = this.f12133b;
                l5.i a2 = l5.i.a(c0764g);
                o5.s sVar = (o5.s) this.f12135d;
                bVar.c(a2, sVar);
                return E.a(e9, new h5.e(h5.d.f12346e, c0764g, sVar));
            default:
                C0759b y8 = C0759b.y((HashMap) this.f12135d);
                E e10 = this.f12134c;
                i5.b bVar2 = e10.f12143g;
                C0764g c0764g2 = this.f12133b;
                bVar2.b(c0764g2, y8);
                return E.a(e10, new h5.c(h5.d.f12346e, c0764g2, y8));
        }
    }

    public CallableC0757B(E e9, HashMap hashMap, C0764g c0764g) {
        this.f12134c = e9;
        this.f12135d = hashMap;
        this.f12133b = c0764g;
    }
}

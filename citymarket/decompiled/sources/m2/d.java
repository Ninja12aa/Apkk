package m2;

import i2.o;
import u3.g0;
import x3.l;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static l f30981a = new l();

    static {
        int i10 = o.f29023c;
        a(new c("gx_none", i10, i10));
        a(new c("gx_push_up", o.f29031k, o.f29030j));
        a(new c("gx_push_down", o.f29025e, o.f29024d));
        a(new c("gx_push_left", o.f29027g, o.f29026f));
        a(new c("gx_push_right", o.f29029i, o.f29028h));
        a(new c("gx_fade", o.f29022b, o.f29021a));
        a(new c("gx_slide_up", o.f29033m, o.f29034n, o.f29041u, o.f29042v, o.f29032l));
        a(new c("gx_slide_down", o.f29033m, o.f29034n, o.f29035o, o.f29036p, o.f29032l));
        a(new c("gx_slide_left", o.f29033m, o.f29034n, o.f29037q, o.f29038r, o.f29032l));
        a(new c("gx_slide_right", o.f29033m, o.f29034n, o.f29039s, o.f29040t, o.f29032l));
    }

    public static void a(c cVar) {
        f30981a.put(cVar.getName(), cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c b(String str) {
        if (g0.f34473r.i(str)) {
            return (c) f30981a.get(str);
        }
        return null;
    }
}

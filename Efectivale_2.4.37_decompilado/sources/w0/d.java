package w0;

import a1.i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f15364a = new AtomicReference();

    /* renamed from: b, reason: collision with root package name */
    private final k.a f15365b = new k.a();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        i iVar = (i) this.f15364a.getAndSet(null);
        if (iVar == null) {
            iVar = new i(cls, cls2, cls3);
        } else {
            iVar.a(cls, cls2, cls3);
        }
        synchronized (this.f15365b) {
            list = (List) this.f15365b.get(iVar);
        }
        this.f15364a.set(iVar);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f15365b) {
            this.f15365b.put(new i(cls, cls2, cls3), list);
        }
    }
}

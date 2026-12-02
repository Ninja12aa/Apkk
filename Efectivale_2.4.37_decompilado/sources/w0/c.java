package w0;

import a1.i;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static final m f15361c = new m(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new v0.f(), null)), null);

    /* renamed from: a, reason: collision with root package name */
    private final k.a f15362a = new k.a();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f15363b = new AtomicReference();

    private i b(Class cls, Class cls2, Class cls3) {
        i iVar = (i) this.f15363b.getAndSet(null);
        if (iVar == null) {
            iVar = new i();
        }
        iVar.a(cls, cls2, cls3);
        return iVar;
    }

    public m a(Class cls, Class cls2, Class cls3) {
        m mVar;
        i b7 = b(cls, cls2, cls3);
        synchronized (this.f15362a) {
            mVar = (m) this.f15362a.get(b7);
        }
        this.f15363b.set(b7);
        return mVar;
    }

    public boolean c(m mVar) {
        return f15361c.equals(mVar);
    }

    public void d(Class cls, Class cls2, Class cls3, m mVar) {
        synchronized (this.f15362a) {
            k.a aVar = this.f15362a;
            i iVar = new i(cls, cls2, cls3);
            if (mVar == null) {
                mVar = f15361c;
            }
            aVar.put(iVar, mVar);
        }
    }
}

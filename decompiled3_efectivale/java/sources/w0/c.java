package w0;

import a1.i;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static final m f15347c = new m(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new v0.f(), null)), null);

    /* renamed from: a, reason: collision with root package name */
    private final k.a f15348a = new k.a();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f15349b = new AtomicReference();

    private i b(Class cls, Class cls2, Class cls3) {
        i iVar = (i) this.f15349b.getAndSet(null);
        if (iVar == null) {
            iVar = new i();
        }
        iVar.a(cls, cls2, cls3);
        return iVar;
    }

    public m a(Class cls, Class cls2, Class cls3) {
        m mVar;
        i b7 = b(cls, cls2, cls3);
        synchronized (this.f15348a) {
            mVar = (m) this.f15348a.get(b7);
        }
        this.f15349b.set(b7);
        return mVar;
    }

    public boolean c(m mVar) {
        return f15347c.equals(mVar);
    }

    public void d(Class cls, Class cls2, Class cls3, m mVar) {
        synchronized (this.f15348a) {
            k.a aVar = this.f15348a;
            i iVar = new i(cls, cls2, cls3);
            if (mVar == null) {
                mVar = f15347c;
            }
            aVar.put(iVar, mVar);
        }
    }
}

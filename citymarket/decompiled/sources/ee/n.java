package ee;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
class n extends LinkedHashMap implements u {

    /* renamed from: a, reason: collision with root package name */
    private final m f27446a;

    protected n(m mVar) {
        this.f27446a = mVar;
    }

    private void l(f fVar) {
        Iterator it = fVar.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            k kVar = new k(this.f27446a, aVar);
            if (!aVar.c()) {
                put(kVar.getName(), kVar);
            }
        }
    }

    @Override // ee.u, java.lang.Iterable
    public Iterator iterator() {
        return keySet().iterator();
    }

    public m m(String str) {
        return (m) super.get(str);
    }

    @Override // ee.u
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public m a(String str) {
        return (m) super.remove(str);
    }

    public n(m mVar, f fVar) {
        this.f27446a = mVar;
        l(fVar);
    }
}

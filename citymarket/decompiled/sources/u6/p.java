package u6;

import v6.u;
import v6.v;

/* loaded from: classes.dex */
public class p implements l6.p {

    class a extends InheritableThreadLocal implements u {

        /* renamed from: a, reason: collision with root package name */
        v f34511a;

        public a(v vVar) {
            this.f34511a = vVar;
        }

        @Override // java.lang.InheritableThreadLocal
        public Object childValue(Object obj) {
            if (this.f34511a != null) {
                return null;
            }
            return super.childValue(obj);
        }

        @Override // java.lang.ThreadLocal, v6.u
        public Object get() {
            v vVar;
            Object obj = super.get();
            if (obj != null || (vVar = this.f34511a) == null) {
                return obj;
            }
            set(vVar.a());
            return super.get();
        }
    }

    @Override // l6.p
    public u a(v vVar) {
        return new a(vVar);
    }

    @Override // l6.p
    public t6.a getInstance() {
        return t6.c.a();
    }
}

package E0;

import androidx.lifecycle.D;
import androidx.lifecycle.E;
import androidx.lifecycle.InterfaceC0722u;
import q2.C1560d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends D {

    /* renamed from: l, reason: collision with root package name */
    public final C1560d f779l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC0722u f780m;

    /* renamed from: n, reason: collision with root package name */
    public b f781n;

    public a(C1560d c1560d) {
        this.f779l = c1560d;
        if (c1560d.f12419a == null) {
            c1560d.f12419a = this;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @Override // androidx.lifecycle.B
    public final void g() {
        C1560d c1560d = this.f779l;
        c1560d.f12420b = true;
        c1560d.f12422d = false;
        c1560d.f12421c = false;
        c1560d.f12427i.drainPermits();
        c1560d.c();
    }

    @Override // androidx.lifecycle.B
    public final void h() {
        this.f779l.f12420b = false;
    }

    @Override // androidx.lifecycle.B
    public final void j(E e5) {
        super.j(e5);
        this.f780m = null;
        this.f781n = null;
    }

    public final void m() {
        InterfaceC0722u interfaceC0722u = this.f780m;
        b bVar = this.f781n;
        if (interfaceC0722u != null && bVar != null) {
            super.j(bVar);
            e(interfaceC0722u, bVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.f779l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}

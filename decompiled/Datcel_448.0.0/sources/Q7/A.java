package Q7;

import z7.AbstractC1567a;
import z7.C1573g;
import z7.InterfaceC1574h;
import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public abstract class A extends AbstractC1567a implements InterfaceC1574h {

    /* renamed from: b, reason: collision with root package name */
    public static final C0246z f5502b = new C0246z(C1573g.f18073a, C0245y.f5621a);

    public A() {
        super(C1573g.f18073a);
    }

    public abstract void c(z7.k kVar, Runnable runnable);

    public boolean d() {
        return !(this instanceof F0);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [I7.l, kotlin.jvm.internal.l] */
    @Override // z7.AbstractC1567a, z7.k
    public final InterfaceC1575i get(InterfaceC1576j key) {
        InterfaceC1575i interfaceC1575i;
        kotlin.jvm.internal.k.f(key, "key");
        if (!(key instanceof C0246z)) {
            if (C1573g.f18073a == key) {
                return this;
            }
            return null;
        }
        C0246z c0246z = (C0246z) key;
        InterfaceC1576j interfaceC1576j = this.f18066a;
        if ((interfaceC1576j == c0246z || c0246z.f5623b == interfaceC1576j) && (interfaceC1575i = (InterfaceC1575i) c0246z.f5622a.invoke(this)) != null) {
            return interfaceC1575i;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v2, types: [I7.l, kotlin.jvm.internal.l] */
    @Override // z7.AbstractC1567a, z7.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z7.k minusKey(InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        boolean z8 = key instanceof C0246z;
        z7.l lVar = z7.l.f18074a;
        if (z8) {
            C0246z c0246z = (C0246z) key;
            InterfaceC1576j interfaceC1576j = this.f18066a;
            return (interfaceC1576j == c0246z || c0246z.f5623b == interfaceC1576j) ? ((InterfaceC1575i) c0246z.f5622a.invoke(this)) != null ? lVar : this : this;
        }
        if (C1573g.f18073a == key) {
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + E.j(this);
    }
}

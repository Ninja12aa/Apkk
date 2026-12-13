package B7;

import Q7.A;
import Q7.C0234m;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z7.C1573g;
import z7.InterfaceC1572f;
import z7.InterfaceC1574h;
import z7.InterfaceC1575i;
import z7.k;

/* loaded from: classes.dex */
public abstract class c extends a {
    private final k _context;
    private transient InterfaceC1572f intercepted;

    public c(InterfaceC1572f interfaceC1572f, k kVar) {
        super(interfaceC1572f);
        this._context = kVar;
    }

    @Override // z7.InterfaceC1572f
    public k getContext() {
        k kVar = this._context;
        kotlin.jvm.internal.k.c(kVar);
        return kVar;
    }

    public final InterfaceC1572f intercepted() {
        InterfaceC1572f interfaceC1572f = this.intercepted;
        if (interfaceC1572f != null) {
            return interfaceC1572f;
        }
        InterfaceC1574h interfaceC1574h = (InterfaceC1574h) getContext().get(C1573g.f18073a);
        InterfaceC1572f hVar = interfaceC1574h != null ? new V7.h((A) interfaceC1574h, this) : this;
        this.intercepted = hVar;
        return hVar;
    }

    @Override // B7.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1572f interfaceC1572f = this.intercepted;
        if (interfaceC1572f != null && interfaceC1572f != this) {
            InterfaceC1575i interfaceC1575i = getContext().get(C1573g.f18073a);
            kotlin.jvm.internal.k.c(interfaceC1575i);
            V7.h hVar = (V7.h) interfaceC1572f;
            do {
                atomicReferenceFieldUpdater = V7.h.f7125u;
            } while (atomicReferenceFieldUpdater.get(hVar) == V7.a.f7115d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            C0234m c0234m = obj instanceof C0234m ? (C0234m) obj : null;
            if (c0234m != null) {
                c0234m.n();
            }
        }
        this.intercepted = b.f457a;
    }

    public c(InterfaceC1572f interfaceC1572f) {
        this(interfaceC1572f, interfaceC1572f != null ? interfaceC1572f.getContext() : null);
    }
}

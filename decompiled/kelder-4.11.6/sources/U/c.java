package U;

import C.l;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0694t;
import androidx.lifecycle.InterfaceC0695u;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class c implements InterfaceC0694t {

    /* renamed from: S, reason: collision with root package name */
    public final l f3114S;

    /* renamed from: T, reason: collision with root package name */
    public final InterfaceC0695u f3115T;

    public c(InterfaceC0695u interfaceC0695u, l lVar) {
        this.f3115T = interfaceC0695u;
        this.f3114S = lVar;
    }

    @G(EnumC0689n.ON_DESTROY)
    public void onDestroy(InterfaceC0695u interfaceC0695u) {
        l lVar = this.f3114S;
        synchronized (lVar.f430T) {
            try {
                c i5 = lVar.i(interfaceC0695u);
                if (i5 == null) {
                    return;
                }
                lVar.r(interfaceC0695u);
                Iterator it = ((Set) ((HashMap) lVar.f432V).get(i5)).iterator();
                while (it.hasNext()) {
                    ((HashMap) lVar.f431U).remove((a) it.next());
                }
                ((HashMap) lVar.f432V).remove(i5);
                i5.f3115T.getLifecycle().b(i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @G(EnumC0689n.ON_START)
    public void onStart(InterfaceC0695u interfaceC0695u) {
        this.f3114S.q(interfaceC0695u);
    }

    @G(EnumC0689n.ON_STOP)
    public void onStop(InterfaceC0695u interfaceC0695u) {
        this.f3114S.r(interfaceC0695u);
    }
}

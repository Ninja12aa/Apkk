package M0;

import B.AbstractC0025m0;
import B0.C;
import B0.H;
import G5.i;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0710h;
import androidx.lifecycle.InterfaceC0720s;
import androidx.lifecycle.InterfaceC0722u;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import e.h;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC0720s {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1957H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f1958L;

    public /* synthetic */ b(int i6, Object obj) {
        this.f1957H = i6;
        this.f1958L = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        View view;
        switch (this.f1957H) {
            case 0:
                f fVar = (f) this.f1958L;
                if (enumC0716n == EnumC0716n.ON_CREATE) {
                    interfaceC0722u.a().b(this);
                    Bundle a6 = fVar.c().a("androidx.savedstate.Restarter");
                    if (a6 != null) {
                        ArrayList<String> stringArrayList = a6.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            for (String str : stringArrayList) {
                                try {
                                    Class<? extends U> asSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                                    i.e("{\n                Class.…class.java)\n            }", asSubclass);
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            i.e("{\n                constr…wInstance()\n            }", newInstance);
                                            if (fVar instanceof b0) {
                                                a0 g6 = ((b0) fVar).g();
                                                e c6 = fVar.c();
                                                g6.getClass();
                                                LinkedHashMap linkedHashMap = g6.f6037a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str2 = (String) it.next();
                                                    i.f("key", str2);
                                                    V v6 = (V) linkedHashMap.get(str2);
                                                    i.c(v6);
                                                    P.a(v6, c6, fVar.a());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    c6.d();
                                                }
                                            } else {
                                                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                            }
                                        } catch (Exception e5) {
                                            throw new RuntimeException(AbstractC0025m0.C("Failed to instantiate ", str), e5);
                                        }
                                    } catch (NoSuchMethodException e6) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
                                    }
                                } catch (ClassNotFoundException e7) {
                                    throw new RuntimeException(AbstractC0025m0.D("Class ", str, " wasn't found"), e7);
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    return;
                }
                throw new AssertionError("Next event must be ON_CREATE");
            case 1:
                if (enumC0716n == EnumC0716n.ON_STOP && (view = ((C) this.f1958L).f392z0) != null) {
                    view.cancelPendingInputEvents();
                    return;
                }
                return;
            case 2:
                new HashMap();
                InterfaceC0710h[] interfaceC0710hArr = (InterfaceC0710h[]) this.f1958L;
                if (interfaceC0710hArr.length <= 0) {
                    if (interfaceC0710hArr.length <= 0) {
                        return;
                    }
                    InterfaceC0710h interfaceC0710h = interfaceC0710hArr[0];
                    throw null;
                }
                InterfaceC0710h interfaceC0710h2 = interfaceC0710hArr[0];
                throw null;
            case 3:
                if (enumC0716n == EnumC0716n.ON_CREATE) {
                    interfaceC0722u.a().b(this);
                    ((Q) this.f1958L).b();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0716n).toString());
            default:
                H h6 = (H) this.f1958L;
                if (h6.f7218X == null) {
                    h hVar = (h) h6.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        h6.f7218X = hVar.f7199a;
                    }
                    if (h6.f7218X == null) {
                        h6.f7218X = new a0();
                    }
                }
                h6.f6331H.b(this);
                return;
        }
    }
}

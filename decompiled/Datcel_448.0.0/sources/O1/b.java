package O1;

import B2.v;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0397h;
import androidx.lifecycle.InterfaceC0408t;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import androidx.lifecycle.Z;
import androidx.lifecycle.a0;
import androidx.lifecycle.r;
import f.i;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;

/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4975a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4976b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f4975a = i9;
        this.f4976b = obj;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        View view;
        switch (this.f4975a) {
            case 0:
                if (enumC0402m != EnumC0402m.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0408t.k().b(this);
                f fVar = (f) this.f4976b;
                Bundle c3 = fVar.b().c("androidx.savedstate.Restarter");
                if (c3 == null) {
                    return;
                }
                ArrayList<String> stringArrayList = c3.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        k.e(asSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(new Object[0]);
                                k.e(newInstance, "{\n                constr…wInstance()\n            }");
                                if (!(fVar instanceof a0)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                Z j9 = ((a0) fVar).j();
                                e b9 = fVar.b();
                                j9.getClass();
                                LinkedHashMap linkedHashMap = j9.f9091a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String key = (String) it.next();
                                    k.f(key, "key");
                                    V v9 = (V) linkedHashMap.get(key);
                                    k.c(v9);
                                    P.a(v9, b9, fVar.k());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    b9.h();
                                }
                            } catch (Exception e9) {
                                throw new RuntimeException(U4.e.h("Failed to instantiate ", str), e9);
                            }
                        } catch (NoSuchMethodException e10) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
                        }
                    } catch (ClassNotFoundException e11) {
                        throw new RuntimeException(v.k("Class ", str, " wasn't found"), e11);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC0397h[] interfaceC0397hArr = (InterfaceC0397h[]) this.f4976b;
                if (interfaceC0397hArr.length > 0) {
                    InterfaceC0397h interfaceC0397h = interfaceC0397hArr[0];
                    throw null;
                }
                if (interfaceC0397hArr.length <= 0) {
                    return;
                }
                InterfaceC0397h interfaceC0397h2 = interfaceC0397hArr[0];
                throw null;
            case 2:
                if (enumC0402m != EnumC0402m.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0402m).toString());
                }
                interfaceC0408t.k().b(this);
                ((Q) this.f4976b).b();
                return;
            case 3:
                AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f4976b;
                if (abstractActivityC0918A.f11875e == null) {
                    i iVar = (i) abstractActivityC0918A.getLastNonConfigurationInstance();
                    if (iVar != null) {
                        abstractActivityC0918A.f11875e = iVar.f11854a;
                    }
                    if (abstractActivityC0918A.f11875e == null) {
                        abstractActivityC0918A.f11875e = new Z();
                    }
                }
                abstractActivityC0918A.f2946a.b(this);
                return;
            default:
                if (enumC0402m != EnumC0402m.ON_STOP || (view = ((AbstractComponentCallbacksC0965x) this.f4976b).f13984U) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
        }
    }
}

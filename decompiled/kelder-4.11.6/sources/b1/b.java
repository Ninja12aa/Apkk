package b1;

import B.AbstractC0020i;
import android.os.Bundle;
import androidx.fragment.app.M;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;
import androidx.lifecycle.T;
import androidx.lifecycle.Y;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import e.m;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class b implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6329S;

    /* renamed from: T, reason: collision with root package name */
    public final g f6330T;

    public /* synthetic */ b(g gVar, int i5) {
        this.f6329S = i5;
        this.f6330T = gVar;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        switch (this.f6329S) {
            case 0:
                if (enumC0689n != EnumC0689n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0695u.getLifecycle().b(this);
                g gVar = this.f6330T;
                Bundle a3 = gVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (a3 == null) {
                    return;
                }
                ArrayList<String> stringArrayList = a3.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        l.e(asSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(new Object[0]);
                                l.e(newInstance, "{\n                constr…wInstance()\n            }");
                                if (!(gVar instanceof e0)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                d0 viewModelStore = ((e0) gVar).getViewModelStore();
                                e savedStateRegistry = gVar.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f6176a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String key = (String) it.next();
                                    l.f(key, "key");
                                    Y y6 = (Y) linkedHashMap.get(key);
                                    l.c(y6);
                                    T.a(y6, savedStateRegistry, gVar.getLifecycle());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e6) {
                                throw new RuntimeException(AbstractC1781v.d("Failed to instantiate ", str), e6);
                            }
                        } catch (NoSuchMethodException e7) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
                        }
                    } catch (ClassNotFoundException e8) {
                        throw new RuntimeException(AbstractC0020i.j("Class ", str, " wasn't found"), e8);
                    }
                }
                return;
            default:
                M m6 = (M) this.f6330T;
                m.access$ensureViewModelStore(m6);
                m6.getLifecycle().b(this);
                return;
        }
    }
}

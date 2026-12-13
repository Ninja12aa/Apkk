package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import o0.C1021b;
import p0.C1053a;
import p0.C1054b;

/* loaded from: classes.dex */
public final class T implements X {

    /* renamed from: a, reason: collision with root package name */
    public final Application f9079a;

    /* renamed from: b, reason: collision with root package name */
    public final W f9080b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f9081c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0404o f9082d;

    /* renamed from: e, reason: collision with root package name */
    public final O1.e f9083e;

    public T(Application application, O1.f fVar, Bundle bundle) {
        W w9;
        this.f9083e = fVar.b();
        this.f9082d = fVar.k();
        this.f9081c = bundle;
        this.f9079a = application;
        if (application != null) {
            if (W.f9087c == null) {
                W.f9087c = new W(application);
            }
            w9 = W.f9087c;
            kotlin.jvm.internal.k.c(w9);
        } else {
            w9 = new W(null);
        }
        this.f9080b = w9;
    }

    @Override // androidx.lifecycle.X
    public final V a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.X
    public final V b(Class cls, C1021b c1021b) {
        C1054b c1054b = C1054b.f14896a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1021b.f10757a;
        String str = (String) linkedHashMap.get(c1054b);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(P.f9071a) == null || linkedHashMap.get(P.f9072b) == null) {
            if (this.f9082d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(W.f9088d);
        boolean isAssignableFrom = AbstractC0390a.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom || application == null) ? U.a(cls, U.f9085b) : U.a(cls, U.f9084a);
        return a2 == null ? this.f9080b.b(cls, c1021b) : (!isAssignableFrom || application == null) ? U.b(cls, a2, P.c(c1021b)) : U.b(cls, a2, application, P.c(c1021b));
    }

    public final V d(Class cls, String str) {
        AutoCloseable autoCloseable;
        Application application;
        AbstractC0404o abstractC0404o = this.f9082d;
        if (abstractC0404o == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC0390a.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom || this.f9079a == null) ? U.a(cls, U.f9085b) : U.a(cls, U.f9084a);
        if (a2 == null) {
            if (this.f9079a != null) {
                return this.f9080b.a(cls);
            }
            if (Y.f9090a == null) {
                Y.f9090a = new Y();
            }
            kotlin.jvm.internal.k.c(Y.f9090a);
            return t2.c.h(cls);
        }
        O1.e eVar = this.f9083e;
        kotlin.jvm.internal.k.c(eVar);
        Bundle bundle = this.f9081c;
        Bundle c3 = eVar.c(str);
        Class[] clsArr = M.f9062f;
        M b9 = P.b(c3, bundle);
        N n2 = new N(str, b9);
        n2.h(eVar, abstractC0404o);
        EnumC0403n enumC0403n = ((C0410v) abstractC0404o).f9115c;
        if (enumC0403n == EnumC0403n.f9105b || enumC0403n.compareTo(EnumC0403n.f9107d) >= 0) {
            eVar.h();
        } else {
            abstractC0404o.a(new C0395f(eVar, abstractC0404o));
        }
        V b10 = (!isAssignableFrom || (application = this.f9079a) == null) ? U.b(cls, a2, b9) : U.b(cls, a2, application, b9);
        b10.getClass();
        C1053a c1053a = b10.f9086a;
        if (c1053a == null) {
            return b10;
        }
        if (c1053a.f14895d) {
            C1053a.a(n2);
            return b10;
        }
        synchronized (c1053a.f14892a) {
            autoCloseable = (AutoCloseable) c1053a.f14893b.put("androidx.lifecycle.savedstate.vm.tag", n2);
        }
        C1053a.a(autoCloseable);
        return b10;
    }
}

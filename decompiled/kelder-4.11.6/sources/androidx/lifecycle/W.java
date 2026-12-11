package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class W implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Application f6154a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f6155b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f6156c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0691p f6157d;

    /* renamed from: e, reason: collision with root package name */
    public final b1.e f6158e;

    public W(Application application, b1.g gVar, Bundle bundle) {
        a0 a0Var;
        this.f6158e = gVar.getSavedStateRegistry();
        this.f6157d = gVar.getLifecycle();
        this.f6156c = bundle;
        this.f6154a = application;
        if (application != null) {
            if (a0.f6166c == null) {
                a0.f6166c = new a0(application);
            }
            a0Var = a0.f6166c;
            kotlin.jvm.internal.l.c(a0Var);
        } else {
            a0Var = new a0(null);
        }
        this.f6155b = a0Var;
    }

    @Override // androidx.lifecycle.b0
    public final Y a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return c(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.b0
    public final Y b(Class cls, P0.c cVar) {
        Z z2 = Z.f6165b;
        LinkedHashMap linkedHashMap = cVar.f2839a;
        String str = (String) linkedHashMap.get(z2);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(T.f6146a) == null || linkedHashMap.get(T.f6147b) == null) {
            if (this.f6157d != null) {
                return c(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(Z.f6164a);
        boolean isAssignableFrom = AbstractC0676a.class.isAssignableFrom(cls);
        Constructor a3 = (!isAssignableFrom || application == null) ? X.a(cls, X.f6160b) : X.a(cls, X.f6159a);
        return a3 == null ? this.f6155b.b(cls, cVar) : (!isAssignableFrom || application == null) ? X.b(cls, a3, T.c(cVar)) : X.b(cls, a3, application, T.c(cVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Y c(Class cls, String str) {
        Object obj;
        Application application;
        AbstractC0691p abstractC0691p = this.f6157d;
        if (abstractC0691p == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC0676a.class.isAssignableFrom(cls);
        Constructor a3 = (!isAssignableFrom || this.f6154a == null) ? X.a(cls, X.f6160b) : X.a(cls, X.f6159a);
        if (a3 == null) {
            if (this.f6154a != null) {
                return this.f6155b.a(cls);
            }
            if (c0.f6172a == null) {
                c0.f6172a = new c0();
            }
            c0 c0Var = c0.f6172a;
            kotlin.jvm.internal.l.c(c0Var);
            return c0Var.a(cls);
        }
        b1.e eVar = this.f6158e;
        kotlin.jvm.internal.l.c(eVar);
        Bundle bundle = this.f6156c;
        Bundle a6 = eVar.a(str);
        Class[] clsArr = P.f6137f;
        P b2 = T.b(a6, bundle);
        Q q2 = new Q(str, b2);
        q2.a(abstractC0691p, eVar);
        EnumC0690o enumC0690o = ((C0697w) abstractC0691p).f6195c;
        if (enumC0690o == EnumC0690o.f6185T || enumC0690o.compareTo(EnumC0690o.f6187V) >= 0) {
            eVar.d();
        } else {
            abstractC0691p.a(new C0682g(abstractC0691p, eVar));
        }
        Y b4 = (!isAssignableFrom || (application = this.f6154a) == null) ? X.b(cls, a3, b2) : X.b(cls, a3, application, b2);
        synchronized (b4.f6161a) {
            try {
                obj = b4.f6161a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    b4.f6161a.put("androidx.lifecycle.savedstate.vm.tag", q2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != 0) {
            q2 = obj;
        }
        if (b4.f6163c) {
            Y.a(q2);
        }
        return b4;
    }
}

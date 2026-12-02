package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T implements Y {

    /* renamed from: H, reason: collision with root package name */
    public final Application f6022H;

    /* renamed from: L, reason: collision with root package name */
    public final X f6023L;

    /* renamed from: M, reason: collision with root package name */
    public final Bundle f6024M;

    /* renamed from: Q, reason: collision with root package name */
    public final AbstractC0718p f6025Q;

    /* renamed from: X, reason: collision with root package name */
    public final M0.e f6026X;

    public T(Application application, B0.H h6, Bundle bundle) {
        X x6;
        this.f6026X = (M0.e) h6.f7217Q.f237M;
        this.f6025Q = h6.f6331H;
        this.f6024M = bundle;
        this.f6022H = application;
        if (application != null) {
            if (X.f6034M == null) {
                X.f6034M = new X(application);
            }
            x6 = X.f6034M;
            G5.i.c(x6);
        } else {
            x6 = new X(null);
        }
        this.f6023L = x6;
    }

    @Override // androidx.lifecycle.Y
    public final V a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object, androidx.lifecycle.Z] */
    public final V b(Class cls, String str) {
        Constructor a6;
        V b6;
        Object obj;
        Application application;
        AbstractC0718p abstractC0718p = this.f6025Q;
        if (abstractC0718p != null) {
            boolean isAssignableFrom = AbstractC0703a.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.f6022H != null) {
                a6 = U.a(cls, U.f6027a);
            } else {
                a6 = U.a(cls, U.f6028b);
            }
            if (a6 == null) {
                if (this.f6022H != null) {
                    return this.f6023L.a(cls);
                }
                if (Z.f6036H == null) {
                    Z.f6036H = new Object();
                }
                Z z3 = Z.f6036H;
                G5.i.c(z3);
                return z3.a(cls);
            }
            M0.e eVar = this.f6026X;
            G5.i.c(eVar);
            Bundle bundle = this.f6024M;
            Bundle a7 = eVar.a(str);
            Class[] clsArr = M.f5996f;
            M b7 = P.b(a7, bundle);
            N n6 = new N(str, b7);
            n6.a(eVar, abstractC0718p);
            EnumC0717o enumC0717o = ((C0724w) abstractC0718p).f6056c;
            if (enumC0717o != EnumC0717o.INITIALIZED && !enumC0717o.a(EnumC0717o.STARTED)) {
                abstractC0718p.a(new C0708f(eVar, abstractC0718p));
            } else {
                eVar.d();
            }
            if (isAssignableFrom && (application = this.f6022H) != null) {
                b6 = U.b(cls, a6, application, b7);
            } else {
                b6 = U.b(cls, a6, b7);
            }
            synchronized (b6.f6029a) {
                try {
                    obj = b6.f6029a.get("androidx.lifecycle.savedstate.vm.tag");
                    if (obj == 0) {
                        b6.f6029a.put("androidx.lifecycle.savedstate.vm.tag", n6);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (obj != 0) {
                n6 = obj;
            }
            if (b6.f6031c) {
                V.a(n6);
            }
            return b6;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.Y
    public final V o(Class cls, D0.b bVar) {
        Constructor a6;
        W w6 = W.f6033b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f602a;
        String str = (String) linkedHashMap.get(w6);
        if (str != null) {
            if (linkedHashMap.get(P.f6005a) != null && linkedHashMap.get(P.f6006b) != null) {
                Application application = (Application) linkedHashMap.get(W.f6032a);
                boolean isAssignableFrom = AbstractC0703a.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    a6 = U.a(cls, U.f6027a);
                } else {
                    a6 = U.a(cls, U.f6028b);
                }
                if (a6 == null) {
                    return this.f6023L.o(cls, bVar);
                }
                if (isAssignableFrom && application != null) {
                    return U.b(cls, a6, application, P.c(bVar));
                }
                return U.b(cls, a6, P.c(bVar));
            }
            if (this.f6025Q != null) {
                return b(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }
}

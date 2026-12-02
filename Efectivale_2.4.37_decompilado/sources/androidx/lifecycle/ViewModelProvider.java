package androidx.lifecycle;

import android.app.Application;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ViewModelProvider {

    /* renamed from: a, reason: collision with root package name */
    private final z f3758a;

    /* renamed from: b, reason: collision with root package name */
    private final Factory f3759b;

    /* renamed from: c, reason: collision with root package name */
    private final CreationExtras f3760c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Factory {
        w a(Class cls);

        w b(Class cls, CreationExtras creationExtras);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements Factory {

        /* renamed from: b, reason: collision with root package name */
        private static b f3767b;

        /* renamed from: a, reason: collision with root package name */
        public static final a f3766a = new a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final CreationExtras.Key f3768c = a.C0042a.f3769a;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a {

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* renamed from: androidx.lifecycle.ViewModelProvider$b$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0042a implements CreationExtras.Key {

                /* renamed from: a, reason: collision with root package name */
                public static final C0042a f3769a = new C0042a();

                private C0042a() {
                }
            }

            public /* synthetic */ a(s5.f fVar) {
                this();
            }

            public final b a() {
                if (b.f3767b == null) {
                    b.f3767b = new b();
                }
                b bVar = b.f3767b;
                s5.h.c(bVar);
                return bVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public w a(Class cls) {
            s5.h.f(cls, "modelClass");
            try {
                Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
                s5.h.e(newInstance, "{\n                modelC…wInstance()\n            }");
                return (w) newInstance;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            }
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ w b(Class cls, CreationExtras creationExtras) {
            return x.b(this, cls, creationExtras);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        public abstract void c(w wVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(z zVar, Factory factory) {
        this(zVar, factory, null, 4, null);
        s5.h.f(zVar, "store");
        s5.h.f(factory, "factory");
    }

    public w a(Class cls) {
        s5.h.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public w b(String str, Class cls) {
        w a7;
        c cVar;
        s5.h.f(str, "key");
        s5.h.f(cls, "modelClass");
        w b7 = this.f3758a.b(str);
        if (cls.isInstance(b7)) {
            Object obj = this.f3759b;
            if (obj instanceof c) {
                cVar = (c) obj;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                s5.h.c(b7);
                cVar.c(b7);
            }
            s5.h.d(b7, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return b7;
        }
        androidx.lifecycle.viewmodel.a aVar = new androidx.lifecycle.viewmodel.a(this.f3760c);
        aVar.c(b.f3768c, str);
        try {
            a7 = this.f3759b.b(cls, aVar);
        } catch (AbstractMethodError unused) {
            a7 = this.f3759b.a(cls);
        }
        this.f3758a.d(str, a7);
        return a7;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends b {

        /* renamed from: f, reason: collision with root package name */
        private static a f3762f;

        /* renamed from: d, reason: collision with root package name */
        private final Application f3764d;

        /* renamed from: e, reason: collision with root package name */
        public static final C0040a f3761e = new C0040a(null);

        /* renamed from: g, reason: collision with root package name */
        public static final CreationExtras.Key f3763g = C0040a.C0041a.f3765a;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.lifecycle.ViewModelProvider$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0040a {

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* renamed from: androidx.lifecycle.ViewModelProvider$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0041a implements CreationExtras.Key {

                /* renamed from: a, reason: collision with root package name */
                public static final C0041a f3765a = new C0041a();

                private C0041a() {
                }
            }

            public /* synthetic */ C0040a(s5.f fVar) {
                this();
            }

            public final Factory a(ViewModelStoreOwner viewModelStoreOwner) {
                s5.h.f(viewModelStoreOwner, "owner");
                if (viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) {
                    return ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelProviderFactory();
                }
                return b.f3766a.a();
            }

            public final a b(Application application) {
                s5.h.f(application, "application");
                if (a.f3762f == null) {
                    a.f3762f = new a(application);
                }
                a aVar = a.f3762f;
                s5.h.c(aVar);
                return aVar;
            }

            private C0040a() {
            }
        }

        private a(Application application, int i6) {
            this.f3764d = application;
        }

        private final w g(Class cls, Application application) {
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                try {
                    w wVar = (w) cls.getConstructor(Application.class).newInstance(application);
                    s5.h.e(wVar, "{\n                try {\n…          }\n            }");
                    return wVar;
                } catch (IllegalAccessException e6) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e6);
                } catch (InstantiationException e7) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e7);
                } catch (NoSuchMethodException e8) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e8);
                } catch (InvocationTargetException e9) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e9);
                }
            }
            return super.a(cls);
        }

        @Override // androidx.lifecycle.ViewModelProvider.b, androidx.lifecycle.ViewModelProvider.Factory
        public w a(Class cls) {
            s5.h.f(cls, "modelClass");
            Application application = this.f3764d;
            if (application != null) {
                return g(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.ViewModelProvider.b, androidx.lifecycle.ViewModelProvider.Factory
        public w b(Class cls, CreationExtras creationExtras) {
            s5.h.f(cls, "modelClass");
            s5.h.f(creationExtras, "extras");
            if (this.f3764d != null) {
                return a(cls);
            }
            Application application = (Application) creationExtras.a(f3763g);
            if (application != null) {
                return g(cls, application);
            }
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            s5.h.f(application, "application");
        }
    }

    public ViewModelProvider(z zVar, Factory factory, CreationExtras creationExtras) {
        s5.h.f(zVar, "store");
        s5.h.f(factory, "factory");
        s5.h.f(creationExtras, "defaultCreationExtras");
        this.f3758a = zVar;
        this.f3759b = factory;
        this.f3760c = creationExtras;
    }

    public /* synthetic */ ViewModelProvider(z zVar, Factory factory, CreationExtras creationExtras, int i6, s5.f fVar) {
        this(zVar, factory, (i6 & 4) != 0 ? CreationExtras.a.f3849b : creationExtras);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner) {
        this(viewModelStoreOwner.getViewModelStore(), a.f3761e.a(viewModelStoreOwner), y.a(viewModelStoreOwner));
        s5.h.f(viewModelStoreOwner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner, Factory factory) {
        this(viewModelStoreOwner.getViewModelStore(), factory, y.a(viewModelStoreOwner));
        s5.h.f(viewModelStoreOwner, "owner");
        s5.h.f(factory, "factory");
    }
}

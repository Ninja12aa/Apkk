package androidx.lifecycle;

import android.app.Application;
import j0.a;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    private final m0 f3914a;

    /* renamed from: b, reason: collision with root package name */
    private final b f3915b;

    /* renamed from: c, reason: collision with root package name */
    private final j0.a f3916c;

    public static class a extends c {

        /* renamed from: f, reason: collision with root package name */
        private static a f3918f;

        /* renamed from: d, reason: collision with root package name */
        private final Application f3920d;

        /* renamed from: e, reason: collision with root package name */
        public static final C0060a f3917e = new C0060a(null);

        /* renamed from: g, reason: collision with root package name */
        public static final a.b f3919g = C0060a.C0061a.f3921a;

        /* renamed from: androidx.lifecycle.j0$a$a, reason: collision with other inner class name */
        public static final class C0060a {

            /* renamed from: androidx.lifecycle.j0$a$a$a, reason: collision with other inner class name */
            private static final class C0061a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0061a f3921a = new C0061a();

                private C0061a() {
                }
            }

            private C0060a() {
            }

            public /* synthetic */ C0060a(aa.g gVar) {
                this();
            }

            public final b a(n0 n0Var) {
                aa.k.f(n0Var, "owner");
                return n0Var instanceof h ? ((h) n0Var).getDefaultViewModelProviderFactory() : c.f3922a.a();
            }

            public final a b(Application application) {
                aa.k.f(application, "application");
                if (a.f3918f == null) {
                    a.f3918f = new a(application);
                }
                a aVar = a.f3918f;
                aa.k.c(aVar);
                return aVar;
            }
        }

        public a() {
            this(null, 0);
        }

        private final i0 e(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                i0 i0Var = (i0) cls.getConstructor(Application.class).newInstance(application);
                aa.k.e(i0Var, "{\n                try {\n…          }\n            }");
                return i0Var;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.j0.c, androidx.lifecycle.j0.b
        public i0 create(Class cls) {
            aa.k.f(cls, "modelClass");
            Application application = this.f3920d;
            if (application != null) {
                return e(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            aa.k.f(application, "application");
        }

        @Override // androidx.lifecycle.j0.c, androidx.lifecycle.j0.b
        public i0 create(Class cls, j0.a aVar) {
            aa.k.f(cls, "modelClass");
            aa.k.f(aVar, "extras");
            if (this.f3920d != null) {
                return create(cls);
            }
            Application application = (Application) aVar.a(f3919g);
            if (application != null) {
                return e(cls, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.create(cls);
        }

        private a(Application application, int i10) {
            this.f3920d = application;
        }
    }

    public interface b {
        i0 create(Class cls);

        i0 create(Class cls, j0.a aVar);
    }

    public static class c implements b {

        /* renamed from: b, reason: collision with root package name */
        private static c f3923b;

        /* renamed from: a, reason: collision with root package name */
        public static final a f3922a = new a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final a.b f3924c = a.C0062a.f3925a;

        public static final class a {

            /* renamed from: androidx.lifecycle.j0$c$a$a, reason: collision with other inner class name */
            private static final class C0062a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0062a f3925a = new C0062a();

                private C0062a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(aa.g gVar) {
                this();
            }

            public final c a() {
                if (c.f3923b == null) {
                    c.f3923b = new c();
                }
                c cVar = c.f3923b;
                aa.k.c(cVar);
                return cVar;
            }
        }

        @Override // androidx.lifecycle.j0.b
        public i0 create(Class cls) {
            aa.k.f(cls, "modelClass");
            try {
                Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                aa.k.e(newInstance, "{\n                modelC…wInstance()\n            }");
                return (i0) newInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }

        @Override // androidx.lifecycle.j0.b
        public /* synthetic */ i0 create(Class cls, j0.a aVar) {
            return k0.b(this, cls, aVar);
        }
    }

    public static class d {
        public abstract void a(i0 i0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var, b bVar) {
        this(m0Var, bVar, null, 4, null);
        aa.k.f(m0Var, "store");
        aa.k.f(bVar, "factory");
    }

    public i0 a(Class cls) {
        aa.k.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public i0 b(String str, Class cls) {
        i0 create;
        aa.k.f(str, "key");
        aa.k.f(cls, "modelClass");
        i0 b10 = this.f3914a.b(str);
        if (!cls.isInstance(b10)) {
            j0.d dVar = new j0.d(this.f3916c);
            dVar.c(c.f3924c, str);
            try {
                create = this.f3915b.create(cls, dVar);
            } catch (AbstractMethodError unused) {
                create = this.f3915b.create(cls);
            }
            this.f3914a.d(str, create);
            return create;
        }
        Object obj = this.f3915b;
        d dVar2 = obj instanceof d ? (d) obj : null;
        if (dVar2 != null) {
            aa.k.c(b10);
            dVar2.a(b10);
        }
        aa.k.d(b10, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return b10;
    }

    public j0(m0 m0Var, b bVar, j0.a aVar) {
        aa.k.f(m0Var, "store");
        aa.k.f(bVar, "factory");
        aa.k.f(aVar, "defaultCreationExtras");
        this.f3914a = m0Var;
        this.f3915b = bVar;
        this.f3916c = aVar;
    }

    public /* synthetic */ j0(m0 m0Var, b bVar, j0.a aVar, int i10, aa.g gVar) {
        this(m0Var, bVar, (i10 & 4) != 0 ? a.C0236a.f29488b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var) {
        this(n0Var.getViewModelStore(), a.f3917e.a(n0Var), l0.a(n0Var));
        aa.k.f(n0Var, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, b bVar) {
        this(n0Var.getViewModelStore(), bVar, l0.a(n0Var));
        aa.k.f(n0Var, "owner");
        aa.k.f(bVar, "factory");
    }
}

package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewModelProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/lifecycle/U;", "", "Le1/f;", "impl", "<init>", "(Le1/f;)V", "Landroidx/lifecycle/V;", "store", "Landroidx/lifecycle/U$c;", "factory", "Ld1/a;", "defaultCreationExtras", "(Landroidx/lifecycle/V;Landroidx/lifecycle/U$c;Ld1/a;)V", "Landroidx/lifecycle/W;", "owner", "(Landroidx/lifecycle/W;)V", "(Landroidx/lifecycle/W;Landroidx/lifecycle/U$c;)V", "c", "e", "d", "a", "b", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f15281b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final f f15282c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p065e1.f f15283a;

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/U$a;", "Landroidx/lifecycle/U$d;", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "a", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class a extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final C0195a f15284d = new C0195a(null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public static a f15285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final b f15286f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Application f15287c;

        /* JADX INFO: renamed from: androidx.lifecycle.U$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/U$a$a;", "", "<init>", "()V", "Landroidx/lifecycle/U$a;", "_instance", "Landroidx/lifecycle/U$a;", "Ld1/a$c;", "Landroid/app/Application;", "APPLICATION_KEY", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0195a {
            private C0195a() {
            }

            public /* synthetic */ C0195a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: CreationExtras.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/U$a$b", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b implements d1.a.c<Application> {
        }

        static {
            int i10 = p049d1.a.f26376b;
            f15286f = new b();
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        private a(Application application, int i10) {
            this.f15287c = application;
        }

        @Override // androidx.lifecycle.U.d, androidx.lifecycle.U.c
        @NotNull
        public final <T extends Q> T a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.f15287c;
            if (application != null) {
                return (T) d(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.U.d, androidx.lifecycle.U.c
        @NotNull
        public final Q b(@NotNull Class modelClass, @NotNull p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.f15287c != null) {
                return a(modelClass);
            }
            Application application = (Application) extras.a(f15286f);
            if (application != null) {
                return d(modelClass, application);
            }
            if (C1478a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(modelClass);
        }

        public final <T extends Q> T d(Class<T> cls, Application application) {
            if (!C1478a.class.isAssignableFrom(cls)) {
                return (T) super.a(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.c(tNewInstance);
                return tNewInstance;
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
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/U$b;", "", "<init>", "()V", "Ld1/a$c;", "", "VIEW_MODEL_KEY", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    public interface c {

        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/U$c$a;", "", "<init>", "()V", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int f15288a = 0;

            static {
                new a();
            }

            private a() {
            }
        }

        static {
            int i10 = a.f15288a;
        }

        @NotNull
        default <T extends Q> T a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            p065e1.g.f26660a.getClass();
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }

        @NotNull
        default Q b(@NotNull Class modelClass, @NotNull p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return a(modelClass);
        }

        @NotNull
        default Q c(@NotNull p174kotlin.reflect.c modelClass, @NotNull p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return b(p188ld.a.b(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/U$d;", "Landroidx/lifecycle/U$c;", "<init>", "()V", "a", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f15289a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public static d f15290b;

        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/U$d$a;", "", "<init>", "()V", "Landroidx/lifecycle/U$d;", "_instance", "Landroidx/lifecycle/U$d;", "Ld1/a$c;", "", "VIEW_MODEL_KEY", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            f fVar = U.f15282c;
        }

        @Override // androidx.lifecycle.U.c
        @NotNull
        public <T extends Q> T a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            p065e1.c.f26651a.getClass();
            return (T) p065e1.c.a(modelClass);
        }

        @Override // androidx.lifecycle.U.c
        @NotNull
        public Q b(@NotNull Class modelClass, @NotNull p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return a(modelClass);
        }

        @Override // androidx.lifecycle.U.c
        @NotNull
        public final Q c(@NotNull p174kotlin.reflect.c modelClass, @NotNull p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return b(p188ld.a.b(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/U$e;", "", "<init>", "()V", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class e {
        public void d(@NotNull Q viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/U$f", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements d1.a.c<String> {
    }

    static {
        int i10 = p049d1.a.f26376b;
        f15282c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public U(@NotNull V store, @NotNull c factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public U(@NotNull V store, @NotNull c factory, @NotNull p049d1.a defaultCreationExtras) {
        this(new p065e1.f(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    public /* synthetic */ U(V v10, c cVar, p049d1.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(v10, cVar, (i10 & 4) != 0 ? d1.a.b.f26378c : aVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U(@NotNull W owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        V viewModelStore = owner.getViewModelStore();
        p065e1.g.f26660a.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        this(viewModelStore, owner instanceof InterfaceC1485h ? ((InterfaceC1485h) owner).getDefaultViewModelProviderFactory() : p065e1.b.f26650a, p065e1.g.a(owner));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U(@NotNull W owner, @NotNull c factory) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
        V viewModelStore = owner.getViewModelStore();
        p065e1.g.f26660a.getClass();
        this(viewModelStore, factory, p065e1.g.a(owner));
    }

    private U(p065e1.f fVar) {
        this.f15283a = fVar;
    }

    @NotNull
    public final <T extends Q> T a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) b(p188ld.a.e(modelClass));
    }

    @NotNull
    public final <T extends Q> T b(@NotNull p174kotlin.reflect.c<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        p065e1.g.f26660a.getClass();
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String strP = modelClass != null ? modelClass.p() : null;
        if (strP != null) {
            return (T) this.f15283a.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strP), modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}

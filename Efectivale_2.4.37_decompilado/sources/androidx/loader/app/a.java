package androidx.loader.app;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import k.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends LoaderManager {

    /* renamed from: a, reason: collision with root package name */
    private final LifecycleOwner f3851a;

    /* renamed from: b, reason: collision with root package name */
    private final C0046a f3852b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0046a extends w {

        /* renamed from: f, reason: collision with root package name */
        private static final ViewModelProvider.Factory f3853f = new C0047a();

        /* renamed from: b, reason: collision with root package name */
        private h f3854b = new h();

        /* renamed from: e, reason: collision with root package name */
        private boolean f3855e = false;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.loader.app.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0047a implements ViewModelProvider.Factory {
            C0047a() {
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public w a(Class cls) {
                return new C0046a();
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ w b(Class cls, CreationExtras creationExtras) {
                return x.b(this, cls, creationExtras);
            }
        }

        C0046a() {
        }

        static C0046a e(z zVar) {
            return (C0046a) new ViewModelProvider(zVar, f3853f).a(C0046a.class);
        }

        public void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f3854b.j() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.f3854b.j() > 0) {
                    android.support.v4.media.session.a.a(this.f3854b.k(0));
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f3854b.h(0));
                    printWriter.print(": ");
                    throw null;
                }
            }
        }

        void f() {
            if (this.f3854b.j() <= 0) {
                return;
            }
            android.support.v4.media.session.a.a(this.f3854b.k(0));
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.w
        public void onCleared() {
            super.onCleared();
            if (this.f3854b.j() <= 0) {
                this.f3854b.b();
            } else {
                android.support.v4.media.session.a.a(this.f3854b.k(0));
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(LifecycleOwner lifecycleOwner, z zVar) {
        this.f3851a = lifecycleOwner;
        this.f3852b = C0046a.e(zVar);
    }

    @Override // androidx.loader.app.LoaderManager
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f3852b.d(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.LoaderManager
    public void c() {
        this.f3852b.f();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.core.util.a.a(this.f3851a, sb);
        sb.append("}}");
        return sb.toString();
    }
}

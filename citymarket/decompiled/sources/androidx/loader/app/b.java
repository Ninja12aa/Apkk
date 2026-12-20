package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.h;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.m0;
import androidx.lifecycle.o;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.loader.app.a;
import androidx.loader.content.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* renamed from: c, reason: collision with root package name */
    static boolean f3960c = false;

    /* renamed from: a, reason: collision with root package name */
    private final o f3961a;

    /* renamed from: b, reason: collision with root package name */
    private final c f3962b;

    public static class a extends t implements b.InterfaceC0066b {

        /* renamed from: l, reason: collision with root package name */
        private final int f3963l;

        /* renamed from: m, reason: collision with root package name */
        private final Bundle f3964m;

        /* renamed from: n, reason: collision with root package name */
        private final androidx.loader.content.b f3965n;

        /* renamed from: o, reason: collision with root package name */
        private o f3966o;

        /* renamed from: p, reason: collision with root package name */
        private C0064b f3967p;

        /* renamed from: q, reason: collision with root package name */
        private androidx.loader.content.b f3968q;

        a(int i10, Bundle bundle, androidx.loader.content.b bVar, androidx.loader.content.b bVar2) {
            this.f3963l = i10;
            this.f3964m = bundle;
            this.f3965n = bVar;
            this.f3968q = bVar2;
            bVar.registerListener(i10, this);
        }

        @Override // androidx.loader.content.b.InterfaceC0066b
        public void a(androidx.loader.content.b bVar, Object obj) {
            if (b.f3960c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(obj);
                return;
            }
            if (b.f3960c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            l(obj);
        }

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.f3960c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f3965n.startLoading();
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.f3960c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f3965n.stopLoading();
        }

        @Override // androidx.lifecycle.LiveData
        public void m(u uVar) {
            super.m(uVar);
            this.f3966o = null;
            this.f3967p = null;
        }

        @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
        public void n(Object obj) {
            super.n(obj);
            androidx.loader.content.b bVar = this.f3968q;
            if (bVar != null) {
                bVar.reset();
                this.f3968q = null;
            }
        }

        androidx.loader.content.b o(boolean z10) {
            if (b.f3960c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f3965n.cancelLoad();
            this.f3965n.abandon();
            C0064b c0064b = this.f3967p;
            if (c0064b != null) {
                m(c0064b);
                if (z10) {
                    c0064b.c();
                }
            }
            this.f3965n.unregisterListener(this);
            if ((c0064b == null || c0064b.b()) && !z10) {
                return this.f3965n;
            }
            this.f3965n.reset();
            return this.f3968q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f3963l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f3964m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f3965n);
            this.f3965n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f3967p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f3967p);
                this.f3967p.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().dataToString(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        androidx.loader.content.b q() {
            return this.f3965n;
        }

        void r() {
            o oVar = this.f3966o;
            C0064b c0064b = this.f3967p;
            if (oVar == null || c0064b == null) {
                return;
            }
            super.m(c0064b);
            h(oVar, c0064b);
        }

        androidx.loader.content.b s(o oVar, a.InterfaceC0063a interfaceC0063a) {
            C0064b c0064b = new C0064b(this.f3965n, interfaceC0063a);
            h(oVar, c0064b);
            u uVar = this.f3967p;
            if (uVar != null) {
                m(uVar);
            }
            this.f3966o = oVar;
            this.f3967p = c0064b;
            return this.f3965n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f3963l);
            sb2.append(" : ");
            androidx.core.util.b.a(this.f3965n, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0064b implements u {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.loader.content.b f3969a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0063a f3970b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3971c = false;

        C0064b(androidx.loader.content.b bVar, a.InterfaceC0063a interfaceC0063a) {
            this.f3969a = bVar;
            this.f3970b = interfaceC0063a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f3971c);
        }

        boolean b() {
            return this.f3971c;
        }

        void c() {
            if (this.f3971c) {
                if (b.f3960c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f3969a);
                }
                this.f3970b.onLoaderReset(this.f3969a);
            }
        }

        @Override // androidx.lifecycle.u
        public void onChanged(Object obj) {
            if (b.f3960c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f3969a + ": " + this.f3969a.dataToString(obj));
            }
            this.f3970b.onLoadFinished(this.f3969a, obj);
            this.f3971c = true;
        }

        public String toString() {
            return this.f3970b.toString();
        }
    }

    static class c extends i0 {

        /* renamed from: c, reason: collision with root package name */
        private static final j0.b f3972c = new a();

        /* renamed from: a, reason: collision with root package name */
        private h f3973a = new h();

        /* renamed from: b, reason: collision with root package name */
        private boolean f3974b = false;

        static class a implements j0.b {
            a() {
            }

            @Override // androidx.lifecycle.j0.b
            public i0 create(Class cls) {
                return new c();
            }

            @Override // androidx.lifecycle.j0.b
            public /* synthetic */ i0 create(Class cls, j0.a aVar) {
                return k0.b(this, cls, aVar);
            }
        }

        c() {
        }

        static c d(m0 m0Var) {
            return (c) new j0(m0Var, f3972c).a(c.class);
        }

        public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f3973a.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f3973a.k(); i10++) {
                    a aVar = (a) this.f3973a.l(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f3973a.h(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void c() {
            this.f3974b = false;
        }

        a e(int i10) {
            return (a) this.f3973a.e(i10);
        }

        boolean f() {
            return this.f3974b;
        }

        void g() {
            int k10 = this.f3973a.k();
            for (int i10 = 0; i10 < k10; i10++) {
                ((a) this.f3973a.l(i10)).r();
            }
        }

        void h(int i10, a aVar) {
            this.f3973a.i(i10, aVar);
        }

        void i() {
            this.f3974b = true;
        }

        @Override // androidx.lifecycle.i0
        protected void onCleared() {
            super.onCleared();
            int k10 = this.f3973a.k();
            for (int i10 = 0; i10 < k10; i10++) {
                ((a) this.f3973a.l(i10)).o(true);
            }
            this.f3973a.b();
        }
    }

    b(o oVar, m0 m0Var) {
        this.f3961a = oVar;
        this.f3962b = c.d(m0Var);
    }

    private androidx.loader.content.b e(int i10, Bundle bundle, a.InterfaceC0063a interfaceC0063a, androidx.loader.content.b bVar) {
        try {
            this.f3962b.i();
            androidx.loader.content.b onCreateLoader = interfaceC0063a.onCreateLoader(i10, bundle);
            if (onCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
            }
            a aVar = new a(i10, bundle, onCreateLoader, bVar);
            if (f3960c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f3962b.h(i10, aVar);
            this.f3962b.c();
            return aVar.s(this.f3961a, interfaceC0063a);
        } catch (Throwable th) {
            this.f3962b.c();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f3962b.b(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public androidx.loader.content.b c(int i10, Bundle bundle, a.InterfaceC0063a interfaceC0063a) {
        if (this.f3962b.f()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a e10 = this.f3962b.e(i10);
        if (f3960c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (e10 == null) {
            return e(i10, bundle, interfaceC0063a, null);
        }
        if (f3960c) {
            Log.v("LoaderManager", "  Re-using existing loader " + e10);
        }
        return e10.s(this.f3961a, interfaceC0063a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f3962b.g();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.core.util.b.a(this.f3961a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}

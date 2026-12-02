package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.o;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final k0.b f5230b = new k0.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.work.impl.utils.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0068a extends a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0.g f5231e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ UUID f5232f;

        C0068a(k0.g gVar, UUID uuid) {
            this.f5231e = gVar;
            this.f5232f = uuid;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase q6 = this.f5231e.q();
            q6.c();
            try {
                a(this.f5231e, this.f5232f.toString());
                q6.r();
                q6.g();
                g(this.f5231e);
            } catch (Throwable th) {
                q6.g();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0.g f5233e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f5234f;

        b(k0.g gVar, String str) {
            this.f5233e = gVar;
            this.f5234f = str;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase q6 = this.f5233e.q();
            q6.c();
            try {
                Iterator it = q6.B().p(this.f5234f).iterator();
                while (it.hasNext()) {
                    a(this.f5233e, (String) it.next());
                }
                q6.r();
                q6.g();
                g(this.f5233e);
            } catch (Throwable th) {
                q6.g();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0.g f5235e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f5236f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f5237g;

        c(k0.g gVar, String str, boolean z6) {
            this.f5235e = gVar;
            this.f5236f = str;
            this.f5237g = z6;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase q6 = this.f5235e.q();
            q6.c();
            try {
                Iterator it = q6.B().l(this.f5236f).iterator();
                while (it.hasNext()) {
                    a(this.f5235e, (String) it.next());
                }
                q6.r();
                q6.g();
                if (this.f5237g) {
                    g(this.f5235e);
                }
            } catch (Throwable th) {
                q6.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, k0.g gVar) {
        return new C0068a(gVar, uuid);
    }

    public static a c(String str, k0.g gVar, boolean z6) {
        return new c(gVar, str, z6);
    }

    public static a d(String str, k0.g gVar) {
        return new b(gVar, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        WorkSpecDao B = workDatabase.B();
        DependencyDao t6 = workDatabase.t();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            o m6 = B.m(str2);
            if (m6 != o.SUCCEEDED && m6 != o.FAILED) {
                B.b(o.CANCELLED, str2);
            }
            linkedList.addAll(t6.b(str2));
        }
    }

    void a(k0.g gVar, String str) {
        f(gVar.q(), str);
        gVar.o().l(str);
        Iterator it = gVar.p().iterator();
        while (it.hasNext()) {
            ((Scheduler) it.next()).e(str);
        }
    }

    public Operation e() {
        return this.f5230b;
    }

    void g(k0.g gVar) {
        k0.d.b(gVar.k(), gVar.q(), gVar.p());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f5230b.a(Operation.f4931a);
        } catch (Throwable th) {
            this.f5230b.a(new Operation.b.a(th));
        }
    }
}

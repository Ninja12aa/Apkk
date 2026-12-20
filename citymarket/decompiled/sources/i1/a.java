package i1;

import androidx.work.impl.WorkDatabase;
import androidx.work.o;
import androidx.work.u;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a1.c f28880a = new a1.c();

    /* renamed from: i1.a$a, reason: collision with other inner class name */
    class C0226a extends a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1.j f28881b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f28882c;

        C0226a(a1.j jVar, UUID uuid) {
            this.f28881b = jVar;
            this.f28882c = uuid;
        }

        @Override // i1.a
        void h() {
            WorkDatabase q10 = this.f28881b.q();
            q10.c();
            try {
                a(this.f28881b, this.f28882c.toString());
                q10.r();
                q10.g();
                g(this.f28881b);
            } catch (Throwable th) {
                q10.g();
                throw th;
            }
        }
    }

    class b extends a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1.j f28883b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f28884c;

        b(a1.j jVar, String str) {
            this.f28883b = jVar;
            this.f28884c = str;
        }

        @Override // i1.a
        void h() {
            WorkDatabase q10 = this.f28883b.q();
            q10.c();
            try {
                Iterator it = q10.B().o(this.f28884c).iterator();
                while (it.hasNext()) {
                    a(this.f28883b, (String) it.next());
                }
                q10.r();
                q10.g();
                g(this.f28883b);
            } catch (Throwable th) {
                q10.g();
                throw th;
            }
        }
    }

    class c extends a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1.j f28885b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f28886c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28887d;

        c(a1.j jVar, String str, boolean z10) {
            this.f28885b = jVar;
            this.f28886c = str;
            this.f28887d = z10;
        }

        @Override // i1.a
        void h() {
            WorkDatabase q10 = this.f28885b.q();
            q10.c();
            try {
                Iterator it = q10.B().k(this.f28886c).iterator();
                while (it.hasNext()) {
                    a(this.f28885b, (String) it.next());
                }
                q10.r();
                q10.g();
                if (this.f28887d) {
                    g(this.f28885b);
                }
            } catch (Throwable th) {
                q10.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, a1.j jVar) {
        return new C0226a(jVar, uuid);
    }

    public static a c(String str, a1.j jVar, boolean z10) {
        return new c(jVar, str, z10);
    }

    public static a d(String str, a1.j jVar) {
        return new b(jVar, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        h1.q B = workDatabase.B();
        h1.b t10 = workDatabase.t();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            u l10 = B.l(str2);
            if (l10 != u.SUCCEEDED && l10 != u.FAILED) {
                B.a(u.CANCELLED, str2);
            }
            linkedList.addAll(t10.a(str2));
        }
    }

    void a(a1.j jVar, String str) {
        f(jVar.q(), str);
        jVar.o().l(str);
        Iterator it = jVar.p().iterator();
        while (it.hasNext()) {
            ((a1.e) it.next()).d(str);
        }
    }

    public androidx.work.o e() {
        return this.f28880a;
    }

    void g(a1.j jVar) {
        a1.f.b(jVar.k(), jVar.q(), jVar.p());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f28880a.a(androidx.work.o.f5194a);
        } catch (Throwable th) {
            this.f28880a.a(new o.b.a(th));
        }
    }
}

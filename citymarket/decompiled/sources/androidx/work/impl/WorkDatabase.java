package androidx.work.impl;

import android.content.Context;
import androidx.room.g;
import androidx.room.h;
import androidx.work.impl.a;
import h1.e;
import h1.k;
import h1.n;
import h1.q;
import h1.t;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import t0.c;

/* loaded from: classes.dex */
public abstract class WorkDatabase extends h {

    /* renamed from: l, reason: collision with root package name */
    private static final long f5038l = TimeUnit.DAYS.toMillis(1);

    class a implements c.InterfaceC0289c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5039a;

        a(Context context) {
            this.f5039a = context;
        }

        @Override // t0.c.InterfaceC0289c
        public c a(c.b bVar) {
            c.b.a a10 = c.b.a(this.f5039a);
            a10.c(bVar.f34211b).b(bVar.f34212c).d(true);
            return new u0.c().a(a10.a());
        }
    }

    class b extends h.b {
        b() {
        }

        @Override // androidx.room.h.b
        public void c(t0.b bVar) {
            super.c(bVar);
            bVar.q();
            try {
                bVar.z(WorkDatabase.w());
                bVar.W();
            } finally {
                bVar.m0();
            }
        }
    }

    public static WorkDatabase s(Context context, Executor executor, boolean z10) {
        h.a a10;
        if (z10) {
            a10 = g.c(context, WorkDatabase.class).c();
        } else {
            a10 = g.a(context, WorkDatabase.class, a1.h.d());
            a10.f(new a(context));
        }
        return (WorkDatabase) a10.g(executor).a(u()).b(androidx.work.impl.a.f5048a).b(new a.h(context, 2, 3)).b(androidx.work.impl.a.f5049b).b(androidx.work.impl.a.f5050c).b(new a.h(context, 5, 6)).b(androidx.work.impl.a.f5051d).b(androidx.work.impl.a.f5052e).b(androidx.work.impl.a.f5053f).b(new a.i(context)).b(new a.h(context, 10, 11)).b(androidx.work.impl.a.f5054g).e().d();
    }

    static h.b u() {
        return new b();
    }

    static long v() {
        return System.currentTimeMillis() - f5038l;
    }

    static String w() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + v() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract n A();

    public abstract q B();

    public abstract t C();

    public abstract h1.b t();

    public abstract e x();

    public abstract h1.h y();

    public abstract k z();
}

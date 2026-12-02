package x5;

import g5.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.scheduling.TaskContext;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class z extends kotlinx.coroutines.scheduling.h {

    /* renamed from: f, reason: collision with root package name */
    public int f15520f;

    public z(int i6) {
        this.f15520f = i6;
    }

    public abstract void b(Object obj, Throwable th);

    public abstract Continuation c();

    public Throwable d(Object obj) {
        l lVar;
        if (obj instanceof l) {
            lVar = (l) obj;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            return null;
        }
        return lVar.f15503a;
    }

    public final void f(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            g5.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        s5.h.c(th);
        t.a(c().getContext(), new u("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object a7;
        Job job;
        Object a8;
        TaskContext taskContext = this.f13490e;
        try {
            kotlinx.coroutines.internal.b bVar = (kotlinx.coroutines.internal.b) c();
            Continuation continuation = bVar.f13415h;
            Object obj = bVar.f13417j;
            CoroutineContext context = continuation.getContext();
            Object c7 = kotlinx.coroutines.internal.r.c(context, obj);
            if (c7 != kotlinx.coroutines.internal.r.f13442a) {
                q.b(continuation, context, c7);
            }
            try {
                CoroutineContext context2 = continuation.getContext();
                Object g6 = g();
                Throwable d6 = d(g6);
                if (d6 == null && a0.b(this.f15520f)) {
                    job = (Job) context2.m(Job.f13408d);
                } else {
                    job = null;
                }
                if (job != null && !job.R()) {
                    CancellationException B = job.B();
                    b(g6, B);
                    l.a aVar = g5.l.f11908b;
                    continuation.resumeWith(g5.l.a(g5.m.a(B)));
                } else if (d6 != null) {
                    l.a aVar2 = g5.l.f11908b;
                    continuation.resumeWith(g5.l.a(g5.m.a(d6)));
                } else {
                    l.a aVar3 = g5.l.f11908b;
                    continuation.resumeWith(g5.l.a(e(g6)));
                }
                g5.r rVar = g5.r.f11914a;
                kotlinx.coroutines.internal.r.a(context, c7);
                try {
                    taskContext.a();
                    a8 = g5.l.a(g5.r.f11914a);
                } catch (Throwable th) {
                    l.a aVar4 = g5.l.f11908b;
                    a8 = g5.l.a(g5.m.a(th));
                }
                f(null, g5.l.b(a8));
            } catch (Throwable th2) {
                kotlinx.coroutines.internal.r.a(context, c7);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                l.a aVar5 = g5.l.f11908b;
                taskContext.a();
                a7 = g5.l.a(g5.r.f11914a);
            } catch (Throwable th4) {
                l.a aVar6 = g5.l.f11908b;
                a7 = g5.l.a(g5.m.a(th4));
            }
            f(th3, g5.l.b(a7));
        }
    }

    public Object e(Object obj) {
        return obj;
    }
}

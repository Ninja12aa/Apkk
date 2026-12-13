package U4;

import E0.w;
import Q4.i;
import Q4.j;
import Z4.l;
import android.content.Context;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class c implements W4.b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6791a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6792b;

    /* renamed from: c, reason: collision with root package name */
    public final f f6793c;

    /* renamed from: d, reason: collision with root package name */
    public final h f6794d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f6795e;

    /* renamed from: f, reason: collision with root package name */
    public final Executor f6796f;

    /* renamed from: g, reason: collision with root package name */
    public final Executor f6797g;

    /* renamed from: h, reason: collision with root package name */
    public final Task f6798h;

    /* renamed from: i, reason: collision with root package name */
    public final i4.e f6799i;

    /* renamed from: j, reason: collision with root package name */
    public w f6800j;

    public c(i iVar, B5.b bVar, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService) {
        D.g(iVar);
        D.g(bVar);
        this.f6791a = new ArrayList();
        this.f6792b = new ArrayList();
        iVar.b();
        String h9 = iVar.h();
        f fVar = new f();
        Context context = iVar.f5448a;
        D.g(context);
        D.d(h9);
        fVar.f6805a = new l(new d(0, context, "com.google.firebase.appcheck.store." + h9));
        this.f6793c = fVar;
        iVar.b();
        this.f6794d = new h(context, this, executor2, scheduledExecutorService);
        this.f6795e = executor;
        this.f6796f = executor2;
        this.f6797g = executor3;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor3.execute(new A6.l(24, this, taskCompletionSource));
        this.f6798h = taskCompletionSource.getTask();
        this.f6799i = new i4.e(25);
    }

    public final void a(W4.a aVar) {
        this.f6791a.add(aVar);
        h hVar = this.f6794d;
        int size = this.f6792b.size() + this.f6791a.size();
        if (hVar.f6809b == 0 && size > 0) {
            hVar.f6809b = size;
        } else if (hVar.f6809b > 0 && size == 0) {
            hVar.f6808a.getClass();
        }
        hVar.f6809b = size;
        w wVar = this.f6800j;
        if (wVar != null) {
            long j9 = wVar.f2008a + wVar.f2009b;
            this.f6799i.getClass();
            if (j9 - System.currentTimeMillis() > 300000) {
                aVar.e(a.a(this.f6800j));
            }
        }
    }

    public final Task b(final boolean z8) {
        return this.f6798h.continueWithTask(this.f6796f, new Continuation() { // from class: U4.b
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                boolean z9 = z8;
                c cVar = c.this;
                if (z9) {
                    cVar.getClass();
                } else {
                    w wVar = cVar.f6800j;
                    if (wVar != null) {
                        long j9 = wVar.f2008a + wVar.f2009b;
                        cVar.f6799i.getClass();
                        if (j9 - System.currentTimeMillis() > 300000) {
                            return Tasks.forResult(a.a(cVar.f6800j));
                        }
                    }
                }
                return Tasks.forResult(new a("eyJlcnJvciI6IlVOS05PV05fRVJST1IifQ==", new j("No AppCheckProvider installed.")));
            }
        });
    }
}

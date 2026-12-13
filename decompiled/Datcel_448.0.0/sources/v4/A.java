package v4;

import Y4.C0343v;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class A extends z {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17105t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ z f17106u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ d f17107v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(d dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, z zVar) {
        super(taskCompletionSource);
        this.f17107v = dVar;
        this.f17105t = taskCompletionSource2;
        this.f17106u = zVar;
    }

    @Override // v4.z
    public final void b() {
        synchronized (this.f17107v.f17120f) {
            try {
                d dVar = this.f17107v;
                TaskCompletionSource taskCompletionSource = this.f17105t;
                dVar.f17119e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new C0343v(dVar, taskCompletionSource, 4));
                if (this.f17107v.l.getAndIncrement() > 0) {
                    this.f17107v.f17116b.b("Already connected to the service.", new Object[0]);
                }
                d.b(this.f17107v, this.f17106u);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

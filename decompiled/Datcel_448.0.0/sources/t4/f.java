package t4;

import Y4.C0343v;
import com.google.android.gms.tasks.TaskCompletionSource;
import s4.C1240d;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f16306b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1240d f16307c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f16308d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, C1240d c1240d) {
        super(taskCompletionSource);
        this.f16306b = taskCompletionSource2;
        this.f16307c = c1240d;
        this.f16308d = hVar;
    }

    @Override // t4.e
    public final void a() {
        synchronized (this.f16308d.f16317f) {
            try {
                h hVar = this.f16308d;
                TaskCompletionSource taskCompletionSource = this.f16306b;
                hVar.f16316e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new C0343v(hVar, taskCompletionSource, 3));
                if (this.f16308d.f16322k.getAndIncrement() > 0) {
                    this.f16308d.f16313b.d("Already connected to the service.", new Object[0]);
                }
                h.b(this.f16308d, this.f16307c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

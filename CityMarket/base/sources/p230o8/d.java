package p230o8;

import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f33956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f33957b;

    public d(e eVar, Task task) {
        this.f33957b = eVar;
        this.f33956a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33957b.f33960c) {
            try {
                p214n8.d<TResult> dVar = this.f33957b.f33958a;
                if (dVar != 0) {
                    dVar.onSuccess((TResult) this.f33956a.c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

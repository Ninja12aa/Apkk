package p230o8;

import com.huawei.hmf.tasks.Task;
import p214n8.c;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f33951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f33952b;

    public b(c cVar, Task task) {
        this.f33952b = cVar;
        this.f33951a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33952b.f33955c) {
            try {
                c cVar = this.f33952b.f33953a;
                if (cVar != null) {
                    cVar.onFailure(this.f33951a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

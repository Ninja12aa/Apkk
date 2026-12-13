package Y2;

import com.google.android.gms.internal.base.zao;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class n implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7877a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7878b;

    public /* synthetic */ n(Object obj, int i9) {
        this.f7877a = i9;
        this.f7878b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7877a) {
            case 0:
                ((ExecutorService) this.f7878b).execute(new C3.b(runnable, 1));
                break;
            default:
                ((zao) this.f7878b).post(runnable);
                break;
        }
    }
}

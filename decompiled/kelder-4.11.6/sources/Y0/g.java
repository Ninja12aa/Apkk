package Y0;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4152S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Context f4153T;

    public /* synthetic */ g(Context context, int i5) {
        this.f4152S = i5;
        this.f4153T = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4152S) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.f4153T, 1));
                break;
            default:
                e.t(this.f4153T, new X0.c(), e.f4141a, false);
                break;
        }
    }
}

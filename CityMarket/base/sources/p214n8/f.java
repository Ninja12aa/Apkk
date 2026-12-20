package p214n8;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f33673c = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f33674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o8.a.b f33675b;

    public static final class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public f() {
        p230o8.a aVar = p230o8.a.f33947b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(p230o8.a.f33948c, p230o8.a.f33949d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f33674a = threadPoolExecutor;
        new a();
        this.f33675b = p230o8.a.f33947b.f33950a;
    }
}

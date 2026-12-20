package j1;

import android.os.Handler;
import android.os.Looper;
import i1.k;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class b implements j1.a {

    /* renamed from: a, reason: collision with root package name */
    private final k f29494a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f29495b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private final Executor f29496c = new a();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            b.this.d(runnable);
        }
    }

    public b(Executor executor) {
        this.f29494a = new k(executor);
    }

    @Override // j1.a
    public Executor a() {
        return this.f29496c;
    }

    @Override // j1.a
    public void b(Runnable runnable) {
        this.f29494a.execute(runnable);
    }

    @Override // j1.a
    public k c() {
        return this.f29494a;
    }

    public void d(Runnable runnable) {
        this.f29495b.post(runnable);
    }
}

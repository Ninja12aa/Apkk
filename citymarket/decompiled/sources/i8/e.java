package i8;

import aa.k;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final ExecutorService f29365a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private static final Handler f29366b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private static final ExecutorService f29367c = Executors.newSingleThreadExecutor();

    /* renamed from: d, reason: collision with root package name */
    private static final ExecutorService f29368d = Executors.newSingleThreadExecutor();

    static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z9.a f29369a;

        a(z9.a aVar) {
            this.f29369a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f29369a.b();
        }
    }

    public static final boolean a(z9.a aVar) {
        k.g(aVar, "function");
        return f29366b.post(new a(aVar));
    }

    public static final ExecutorService b() {
        return f29368d;
    }
}

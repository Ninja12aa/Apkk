package J0;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1548H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Context f1549L;

    public /* synthetic */ g(Context context, int i6) {
        this.f1548H = i6;
        this.f1549L = context;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        switch (this.f1548H) {
            case 0:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = j.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                int nextInt = new Random().nextInt(Math.max(1000, 1));
                handler.postDelayed(new g(this.f1549L, 1), nextInt + 5000);
                return;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.f1549L, 2));
                return;
            default:
                f.s(this.f1549L, new Object(), f.f1539a, false);
                return;
        }
    }

    public /* synthetic */ g(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f1548H = 0;
        this.f1549L = context;
    }
}

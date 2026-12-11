package Z1;

import V.J;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: c, reason: collision with root package name */
    public static final Handler f5067c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public static final ExecutorService f5068d;

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel.Result f5069a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5070b;

    static {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(8);
        l.e(newFixedThreadPool, "newFixedThreadPool(...)");
        f5068d = newFixedThreadPool;
    }

    public d(MethodChannel.Result result) {
        this.f5069a = result;
    }

    public final void a(Serializable serializable) {
        if (this.f5070b) {
            return;
        }
        this.f5070b = true;
        MethodChannel.Result result = this.f5069a;
        this.f5069a = null;
        f5067c.post(new J(7, result, serializable));
    }
}

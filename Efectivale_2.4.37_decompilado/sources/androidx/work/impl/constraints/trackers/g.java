package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: e, reason: collision with root package name */
    private static g f5098e;

    /* renamed from: a, reason: collision with root package name */
    private a f5099a;

    /* renamed from: b, reason: collision with root package name */
    private b f5100b;

    /* renamed from: c, reason: collision with root package name */
    private e f5101c;

    /* renamed from: d, reason: collision with root package name */
    private f f5102d;

    private g(Context context, TaskExecutor taskExecutor) {
        Context applicationContext = context.getApplicationContext();
        this.f5099a = new a(applicationContext, taskExecutor);
        this.f5100b = new b(applicationContext, taskExecutor);
        this.f5101c = new e(applicationContext, taskExecutor);
        this.f5102d = new f(applicationContext, taskExecutor);
    }

    public static synchronized g c(Context context, TaskExecutor taskExecutor) {
        g gVar;
        synchronized (g.class) {
            try {
                if (f5098e == null) {
                    f5098e = new g(context, taskExecutor);
                }
                gVar = f5098e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public a a() {
        return this.f5099a;
    }

    public b b() {
        return this.f5100b;
    }

    public e d() {
        return this.f5101c;
    }

    public f e() {
        return this.f5102d;
    }
}

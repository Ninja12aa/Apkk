package Y4;

import I.RunnableC0054c;
import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0544c;
import com.google.android.gms.internal.p002firebaseauthapi.zze;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f7897a;

    /* renamed from: b, reason: collision with root package name */
    public final C0334l f7898b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f7899c;

    public D(Q4.i iVar) {
        iVar.b();
        Context context = iVar.f5448a;
        C0334l c0334l = new C0334l();
        C0334l.f7992f.e("Initializing TokenRefresher", new Object[0]);
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        c0334l.f7996d = new zze(handlerThread.getLooper());
        iVar.b();
        c0334l.f7997e = new RunnableC0054c(c0334l, iVar.f5449b);
        c0334l.f7995c = 300000L;
        this.f7899c = false;
        this.f7897a = 0;
        this.f7898b = c0334l;
        ComponentCallbacks2C0544c.b((Application) context.getApplicationContext());
        ComponentCallbacks2C0544c.f10047e.a(new F(this));
    }
}

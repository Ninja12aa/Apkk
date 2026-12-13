package U4;

import R2.C;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0544c;
import com.google.android.gms.common.internal.D;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final C f6808a;

    /* renamed from: b, reason: collision with root package name */
    public volatile int f6809b;

    public h(Context context, c cVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        D.g(context);
        D.g(cVar);
        C c3 = new C(cVar, executor, scheduledExecutorService);
        i4.e eVar = new i4.e(25);
        this.f6808a = c3;
        ComponentCallbacks2C0544c.b((Application) context.getApplicationContext());
        ComponentCallbacks2C0544c.f10047e.a(new g(this, c3, eVar));
    }
}

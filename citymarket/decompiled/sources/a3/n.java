package a3;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import e3.z;

/* loaded from: classes.dex */
public abstract class n extends Application implements u3.g {

    /* renamed from: a, reason: collision with root package name */
    private final u3.d f474a = new b(this, this);

    /* renamed from: b, reason: collision with root package name */
    private z f475b = null;

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.f474a.g(context);
    }

    protected void c(t4.a aVar) {
        this.f474a.q(aVar);
    }

    protected void d(z zVar) {
        this.f475b = zVar;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f474a.onConfigurationChanged(configuration);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        this.f474a.k(this.f475b);
    }
}

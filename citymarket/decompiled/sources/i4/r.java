package i4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import u3.g0;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29266a = false;

    public abstract void a(h hVar);

    public abstract h b(Activity activity, d5.c cVar, h4.b bVar);

    protected Object c(Activity activity, x3.b bVar) {
        if (!x3.v.d(e(activity))) {
            g0.f34465j.c("No key was provided for selected Maps Provider API");
            return null;
        }
        if (!this.f29266a && !g(activity)) {
            g0.f34465j.c("Maps Provider SDK cannot be initialized");
            return null;
        }
        try {
            this.f29266a = true;
            return bVar.a(null);
        } catch (Exception e10) {
            g0.f34465j.a("Could not create Maps control instance", e10);
            this.f29266a = false;
            return null;
        }
    }

    public abstract View d(Activity activity, o oVar);

    protected abstract String e(Context context);

    public View f(Activity activity, o oVar) {
        return d(activity, oVar);
    }

    protected abstract boolean g(Activity activity);
}

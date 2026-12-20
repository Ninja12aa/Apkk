package b3;

import a3.h;
import aa.k;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.o;
import com.genexus.android.core.activities.StartupActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: a, reason: collision with root package name */
    private o f5234a;

    /* renamed from: b, reason: collision with root package name */
    private ActivityResultRegistry f5235b;

    /* renamed from: c, reason: collision with root package name */
    private List f5236c = new ArrayList();

    private final void a() {
        o oVar = this.f5234a;
        ActivityResultRegistry activityResultRegistry = this.f5235b;
        if (oVar == null || activityResultRegistry == null) {
            return;
        }
        Iterator it = this.f5236c.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            b(oVar, activityResultRegistry, null);
        }
    }

    private final void b(o oVar, ActivityResultRegistry activityResultRegistry, a aVar) {
        throw null;
    }

    @Override // a3.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
        this.f5234a = null;
        this.f5235b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a3.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        k.f(activity, "activity");
        if (!(activity instanceof ComponentActivity) || (activity instanceof StartupActivity)) {
            return;
        }
        this.f5234a = (o) activity;
        this.f5235b = ((ComponentActivity) activity).getActivityResultRegistry();
        a();
    }
}

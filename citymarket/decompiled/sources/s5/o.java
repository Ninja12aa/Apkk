package s5;

import android.app.Activity;
import com.genexus.android.core.controls.r1;
import q5.s0;
import u3.g0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final r1.d f33875a = new r1().d();

    public final void a(Activity activity) {
        aa.k.f(activity, "activity");
        r1.d dVar = this.f33875a;
        if (dVar != null) {
            try {
                dVar.f(activity);
            } catch (IllegalArgumentException e10) {
                g0.f34465j.b("Cannot dismiss progress dialog " + e10.getMessage());
            }
        }
    }

    public final void b(Activity activity) {
        aa.k.f(activity, "activity");
        this.f33875a.d(activity, null, activity.getResources().getText(s0.f32962j).toString());
    }
}

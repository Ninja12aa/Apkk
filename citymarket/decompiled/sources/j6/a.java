package j6;

import android.content.Context;
import com.genexus.android.core.controls.LoadingIndicatorView;
import com.genexus.android.core.controls.l1;
import com.genexus.android.core.controls.r1;
import j5.v;
import j5.w;
import u3.g0;

/* loaded from: classes.dex */
public class a implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        LoadingIndicatorView.b(new d());
        r1.h(new g());
        v.a(new w("AnimationView", c.class));
        String c10 = g0.f34457b.c("gxlaunch");
        if (g0.f34457b.b(c10)) {
            l1.b(new e(c10));
        }
    }
}

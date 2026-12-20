package e6;

import android.content.Context;
import com.genexus.android.notifications.onesignal.OneSignalProvider;
import com.onesignal.w3;
import u3.g0;

/* loaded from: classes.dex */
public class b implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        w3.O0(context);
        w3.E1(g0.f34456a.i().getString(d.f27342a));
        w3.I1(new a(context));
        g0.f34469n.c(new OneSignalProvider());
    }
}

package k0;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: k0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1484e {

    /* renamed from: a, reason: collision with root package name */
    public final B2.q f10403a = new B2.q();

    public final void a(Activity activity) {
        B2.q qVar = this.f10403a;
        ArrayList arrayList = (ArrayList) qVar.f375U;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC1483d) qVar.f376V);
    }
}

package O2;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Q0 {
    public static void a(Activity activity) {
        View a6;
        int hashCode = activity.hashCode();
        HashMap hashMap = K1.e.f1642Q;
        HashMap hashMap2 = null;
        if (!R1.a.b(K1.e.class)) {
            try {
                hashMap2 = K1.e.f1642Q;
            } catch (Throwable th) {
                R1.a.a(th, K1.e.class);
            }
        }
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap2.get(valueOf);
        if (obj == null) {
            obj = new K1.e(activity);
            hashMap2.put(valueOf, obj);
        }
        K1.e eVar = (K1.e) obj;
        if (!R1.a.b(K1.e.class)) {
            try {
                if (!R1.a.b(eVar)) {
                    try {
                        if (!eVar.f1645M.getAndSet(true) && (a6 = G1.e.a((Activity) eVar.f1643H.get())) != null) {
                            ViewTreeObserver viewTreeObserver = a6.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(eVar);
                                eVar.a();
                            }
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, eVar);
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, K1.e.class);
            }
        }
    }

    public static void b(Activity activity) {
        View a6;
        int hashCode = activity.hashCode();
        HashMap hashMap = K1.e.f1642Q;
        HashMap hashMap2 = null;
        if (!R1.a.b(K1.e.class)) {
            try {
                hashMap2 = K1.e.f1642Q;
            } catch (Throwable th) {
                R1.a.a(th, K1.e.class);
            }
        }
        K1.e eVar = (K1.e) hashMap2.remove(Integer.valueOf(hashCode));
        if (eVar != null && !R1.a.b(K1.e.class)) {
            try {
                if (!R1.a.b(eVar)) {
                    try {
                        if (eVar.f1645M.getAndSet(false) && (a6 = G1.e.a((Activity) eVar.f1643H.get())) != null) {
                            ViewTreeObserver viewTreeObserver = a6.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnGlobalLayoutListener(eVar);
                            }
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, eVar);
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, K1.e.class);
            }
        }
    }
}

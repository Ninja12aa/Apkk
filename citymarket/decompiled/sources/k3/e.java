package k3;

import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public abstract class e {
    static f a(d dVar, t3.b bVar) {
        if (bVar == null) {
            return null;
        }
        if (x3.v.d(bVar.l("@actionElement"))) {
            return new b(dVar, bVar);
        }
        t3.b c10 = bVar.c(FirebaseAnalytics.Event.SEARCH);
        if (c10 != null) {
            return new g(dVar, c10);
        }
        t3.b c11 = bVar.c("data");
        if (c11 != null) {
            return new c(dVar, c11);
        }
        t3.b c12 = bVar.c("actionGroup");
        if (c12 != null) {
            return new h(dVar, c12);
        }
        u3.g0.f34465j.d("Unknown member in action group: " + bVar.toString());
        return null;
    }
}

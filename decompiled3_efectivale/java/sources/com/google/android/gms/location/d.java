package com.google.android.gms.location;

import java.util.Comparator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class d implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ActivityTransition activityTransition = (ActivityTransition) obj;
        ActivityTransition activityTransition2 = (ActivityTransition) obj2;
        t1.e.m(activityTransition);
        t1.e.m(activityTransition2);
        int t02 = activityTransition.t0();
        int t03 = activityTransition2.t0();
        if (t02 != t03) {
            if (t02 < t03) {
                return -1;
            }
            return 1;
        }
        int u02 = activityTransition.u0();
        int u03 = activityTransition2.u0();
        if (u02 == u03) {
            return 0;
        }
        if (u02 < u03) {
            return -1;
        }
        return 1;
    }
}

package com.google.android.gms.location;

import java.util.Comparator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class f implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        DetectedActivity detectedActivity = (DetectedActivity) obj;
        DetectedActivity detectedActivity2 = (DetectedActivity) obj2;
        t1.e.m(detectedActivity);
        t1.e.m(detectedActivity2);
        int compareTo = Integer.valueOf(detectedActivity2.t0()).compareTo(Integer.valueOf(detectedActivity.t0()));
        if (compareTo == 0) {
            return Integer.valueOf(detectedActivity.u0()).compareTo(Integer.valueOf(detectedActivity2.u0()));
        }
        return compareTo;
    }
}

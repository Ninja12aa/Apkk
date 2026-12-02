package com.google.android.gms.location;

import java.util.Comparator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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

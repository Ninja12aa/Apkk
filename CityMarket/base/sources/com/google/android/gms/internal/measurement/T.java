package com.google.android.gms.internal.measurement;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f17701a = new Q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S f17702b = new S();

    public static L a(Set set) {
        L l9 = new L(f17701a, null);
        l9.f17541d = f17702b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C1786o c1786o = (C1786o) it.next();
            R0.a(c1786o, Constants.KEY);
            HashMap map = l9.f17539b;
            HashMap map2 = l9.f17538a;
            boolean z10 = c1786o.f18191c;
            if (z10) {
                K k10 = L.f17537f;
                if (!z10) {
                    throw new IllegalArgumentException("key must be repeating");
                }
                map2.remove(c1786o);
                map.put(c1786o, k10);
            } else {
                J j10 = L.f17536e;
                map.remove(c1786o);
                map2.put(c1786o, j10);
            }
        }
        return l9;
    }
}

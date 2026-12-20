package com.onesignal;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.w3;

/* loaded from: classes3.dex */
class t1 extends x1 {
    t1() {
    }

    @Override // com.onesignal.x1
    String a() {
        return FirebaseAnalytics.Param.LOCATION;
    }

    @Override // com.onesignal.x1
    void b(w3.z zVar) {
        w3.j1(zVar, true);
    }
}

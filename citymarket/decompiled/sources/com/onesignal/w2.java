package com.onesignal;

import com.onesignal.i4;

/* loaded from: classes3.dex */
class w2 {

    /* renamed from: a, reason: collision with root package name */
    private i4.f f25635a = null;

    w2() {
    }

    private void p(boolean z10) {
        h4.j(h4.f25168a, "PREFS_OS_RECEIVE_RECEIPTS_ENABLED", z10);
    }

    private void r(boolean z10) {
        h4.j(h4.f25168a, "OS_RESTORE_TTL_FILTER", this.f25635a.f25215g);
    }

    void a() {
        this.f25635a = null;
    }

    boolean b() {
        return h4.b(h4.f25168a, "OS_CLEAR_GROUP_SUMMARY_CLICK", true);
    }

    boolean c() {
        return h4.b(h4.f25168a, "GT_FIREBASE_TRACKING_ENABLED", false);
    }

    i4.f d() {
        return this.f25635a;
    }

    boolean e() {
        return h4.b(h4.f25168a, "ONESIGNAL_USER_PROVIDED_CONSENT", false);
    }

    boolean f() {
        i4.f fVar = this.f25635a;
        return (fVar == null || fVar.f25221m == null) ? false : true;
    }

    boolean g() {
        return h4.b(h4.f25168a, "PREFS_OS_DISABLE_GMS_MISSING_PROMPT", false);
    }

    boolean h() {
        return h4.b(h4.f25168a, "PREFS_OS_LOCATION_SHARED", true);
    }

    boolean i() {
        return h4.b(h4.f25168a, "PREFS_OS_REQUIRES_USER_PRIVACY_CONSENT", false);
    }

    boolean j() {
        return h4.b(h4.f25168a, "PREFS_OS_RECEIVE_RECEIPTS_ENABLED", false);
    }

    boolean k() {
        return this.f25635a != null;
    }

    boolean l() {
        return h4.b(h4.f25168a, "OS_RESTORE_TTL_FILTER", true);
    }

    void m(boolean z10) {
        h4.j(h4.f25168a, "PREFS_OS_DISABLE_GMS_MISSING_PROMPT", z10);
    }

    void n(boolean z10) {
        h4.j(h4.f25168a, "PREFS_OS_LOCATION_SHARED", z10);
    }

    void o(boolean z10) {
        h4.j(h4.f25168a, "PREFS_OS_REQUIRES_USER_PRIVACY_CONSENT", z10);
    }

    void q(i4.f fVar, e7.f fVar2, a3 a3Var, e2 e2Var) {
        this.f25635a = fVar;
        String str = h4.f25168a;
        h4.j(str, "GT_FIREBASE_TRACKING_ENABLED", fVar.f25214f);
        r(fVar.f25215g);
        h4.j(str, "OS_CLEAR_GROUP_SUMMARY_CLICK", fVar.f25216h);
        h4.j(str, a3Var.h(), fVar.f25222n.f25208h);
        p(fVar.f25217i);
        e2Var.b("OneSignal saveInfluenceParams: " + fVar.f25222n.toString());
        fVar2.j(fVar.f25222n);
        Boolean bool = fVar.f25218j;
        if (bool != null) {
            m(bool.booleanValue());
        }
        Boolean bool2 = fVar.f25219k;
        if (bool2 != null) {
            s(bool2.booleanValue());
        }
        Boolean bool3 = fVar.f25220l;
        if (bool3 != null) {
            w3.R1(bool3.booleanValue());
        }
        Boolean bool4 = fVar.f25221m;
        if (bool4 != null) {
            o(bool4.booleanValue());
        }
    }

    void s(boolean z10) {
        h4.j(h4.f25168a, "PREFS_OS_UNSUBSCRIBE_WHEN_NOTIFICATIONS_DISABLED", z10);
    }

    boolean t() {
        return h4.b(h4.f25168a, "PREFS_OS_UNSUBSCRIBE_WHEN_NOTIFICATIONS_DISABLED", true);
    }
}

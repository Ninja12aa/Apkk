package com.genexus.android.core.externalobjects.analytics.crashlytics;

import aa.k;
import h2.p;
import j2.d;
import m9.c;
import u3.g0;
import x3.e;

/* loaded from: classes.dex */
public final class CrashlyticsAPIOffline {
    public static final CrashlyticsAPIOffline INSTANCE = new CrashlyticsAPIOffline();

    private CrashlyticsAPIOffline() {
    }

    public static final boolean didCrashOnPreviousExecution() {
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            return m10.t();
        }
        return false;
    }

    public static final boolean isEnabled() {
        return g0.f34479x.h();
    }

    public static final void log(String str) {
        k.f(str, "message");
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            m10.h(str);
        }
    }

    public static final void removeCustomKey(String str) {
        k.f(str, "key");
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            m10.s(str);
        }
    }

    public static final void setCustomKey(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            m10.l(str, str2);
        }
    }

    public static final void setCustomKeys(p pVar) {
        k.f(pVar, "customKeys");
        Object GetJSONObject = pVar.GetJSONObject();
        k.d(GetJSONObject, "null cannot be cast to non-null type json.org.json.JSONArray");
        e b10 = e.f36045b.b((c) GetJSONObject);
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            m10.r(b10);
        }
    }

    public static final void setUserId(String str) {
        k.f(str, "userId");
        d m10 = g0.f34479x.m();
        if (m10 != null) {
            m10.a(str);
        }
    }
}

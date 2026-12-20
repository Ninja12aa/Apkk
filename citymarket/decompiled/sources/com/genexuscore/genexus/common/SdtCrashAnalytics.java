package com.genexuscore.genexus.common;

import a2.a;
import com.genexus.android.core.externalobjects.analytics.crashlytics.CrashlyticsAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtCrashAnalytics extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7932a = new HashMap();

    public SdtCrashAnalytics() {
        this(new u0(SdtCrashAnalytics.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7932a.get(str);
    }

    public boolean getgxTv_SdtCrashAnalytics_Enabled() {
        return ((Boolean) a.c(CrashlyticsAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.analytics.crashlytics.CrashlyticsAPIOffline", "isEnabled", null)).booleanValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public void k(String str) {
        a.c(CrashlyticsAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.analytics.crashlytics.CrashlyticsAPIOffline", "log", new Object[]{str});
    }

    public void l(String str) {
        a.c(CrashlyticsAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.analytics.crashlytics.CrashlyticsAPIOffline", "setUserId", new Object[]{str});
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        return (short) 1;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
    }

    public SdtCrashAnalytics(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCrashAnalytics");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtCrashAnalytics(u0 u0Var) {
        super(u0Var, "SdtCrashAnalytics");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

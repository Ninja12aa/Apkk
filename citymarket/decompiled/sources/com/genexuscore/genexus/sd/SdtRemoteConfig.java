package com.genexuscore.genexus.sd;

import a2.a;
import com.genexus.android.core.externalobjects.RemoteConfigAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtRemoteConfig extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8267a = new HashMap();

    public SdtRemoteConfig() {
        this(new u0(SdtRemoteConfig.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8267a.get(str);
    }

    public short getgxTv_SdtRemoteConfig_Lastfetchstatus() {
        return ((Number) a.c(RemoteConfigAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.RemoteConfigAPIOffline", "lastFetchStatus", null)).shortValue();
    }

    public Date getgxTv_SdtRemoteConfig_Lastsuccessfulfetch() {
        return (Date) a.c(RemoteConfigAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.RemoteConfigAPIOffline", "lastSuccessfulFetch", null);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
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

    public SdtRemoteConfig(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRemoteConfig");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRemoteConfig(u0 u0Var) {
        super(u0Var, "SdtRemoteConfig");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

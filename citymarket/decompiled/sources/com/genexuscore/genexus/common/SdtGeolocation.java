package com.genexuscore.genexus.common;

import a2.a;
import com.genexus.android.location.GeoLocationAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtGeolocation extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7974a = new HashMap();

    public SdtGeolocation() {
        this(new u0(SdtGeolocation.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7974a.get(str);
    }

    public byte getgxTv_SdtGeolocation_Authorizationstatus() {
        return ((Number) a.c(GeoLocationAPI.OBJECT_NAME, "com.genexus.android.location.GeolocationAPIOffline", "authorizationStatus", null)).byteValue();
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

    public SdtGeolocation(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGeolocation");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGeolocation(u0 u0Var) {
        super(u0Var, "SdtGeolocation");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

package com.genexuscore.genexus.common;

import a2.a;
import com.genexus.android.location.MapsAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.s;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMaps extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8066a = new HashMap();

    public SdtMaps() {
        this(new u0(SdtMaps.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8066a.get(str);
    }

    public byte getgxTv_SdtMaps_Authorizationstatus() {
        return ((Number) a.c(MapsAPI.OBJECT_NAME, "com.genexus.android.location.MapsAPIOffline", "authorizationStatus", null)).byteValue();
    }

    public boolean getgxTv_SdtMaps_Authorized() {
        return ((Boolean) a.c(MapsAPI.OBJECT_NAME, "com.genexus.android.location.MapsAPIOffline", "authorized", null)).booleanValue();
    }

    public boolean getgxTv_SdtMaps_Serviceenabled() {
        return ((Boolean) a.c(MapsAPI.OBJECT_NAME, "com.genexus.android.location.MapsAPIOffline", "serviceEnabled", null)).booleanValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public BigDecimal k(s sVar, s sVar2) {
        new BigDecimal(0);
        return new BigDecimal(((Number) a.c(MapsAPI.OBJECT_NAME, "com.genexus.android.location.MapsAPIOffline", "getDistance", new Object[]{sVar, sVar2})).doubleValue());
    }

    public SdtLocationInfo l(int i10, int i11, boolean z10, boolean z11) {
        new SdtLocationInfo(this.remoteHandle, this.context);
        return (SdtLocationInfo) a.c(MapsAPI.OBJECT_NAME, "com.genexus.android.location.MapsAPIOffline", "getLocation", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z11)});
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

    public SdtMaps(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMaps");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMaps(u0 u0Var) {
        super(u0Var, "SdtMaps");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

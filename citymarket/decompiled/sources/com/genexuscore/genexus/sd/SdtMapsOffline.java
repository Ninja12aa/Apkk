package com.genexuscore.genexus.sd;

import a2.a;
import com.genexus.android.location.MapsOfflineAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.b0;
import h2.s;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMapsOffline extends c {

    /* renamed from: d, reason: collision with root package name */
    private static HashMap f8259d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected String f8260a;

    /* renamed from: b, reason: collision with root package name */
    protected s f8261b;

    /* renamed from: c, reason: collision with root package name */
    protected s f8262c;

    public SdtMapsOffline() {
        this(new u0(SdtMapsOffline.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8259d.get(str);
    }

    public b0 getgxTv_SdtMapsOffline_Downloadedregions() {
        return (b0) a.c(MapsOfflineAPI.OBJECT_NAME, "com.genexus.android.location.MapsOfflineAPIOffline", "getDownloadedRegions", null);
    }

    public boolean getgxTv_SdtMapsOffline_Isofflinegeographicdatasupported() {
        return ((Boolean) a.c(MapsOfflineAPI.OBJECT_NAME, "com.genexus.android.location.MapsOfflineAPIOffline", "isOfflineGeographicDataSupported", null)).booleanValue();
    }

    public int getgxTv_SdtMapsOffline_Size() {
        return ((Number) a.c(MapsOfflineAPI.OBJECT_NAME, "com.genexus.android.location.MapsOfflineAPIOffline", "getSize", null)).intValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8260a = "";
        this.f8261b = new s();
        this.f8262c = new s();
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

    public SdtMapsOffline(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMapsOffline");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMapsOffline(u0 u0Var) {
        super(u0Var, "SdtMapsOffline");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

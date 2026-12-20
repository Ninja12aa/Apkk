package com.genexuscore.genexus.sd;

import a2.a;
import com.genexus.android.core.externalobjects.NetworkAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtNetwork extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8263a = new HashMap();

    public SdtNetwork() {
        this(new u0(SdtNetwork.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8263a.get(str);
    }

    public String getgxTv_SdtNetwork_Applicationserverurl() {
        return (String) a.c(NetworkAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.NetworkAPIOffline", "applicationServerUrl", null);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public byte k() {
        return ((Number) a.c(NetworkAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.NetworkAPIOffline", "type", new Object[0])).byteValue();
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

    public SdtNetwork(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtNetwork");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtNetwork(u0 u0Var) {
        super(u0Var, "SdtNetwork");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

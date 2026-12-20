package com.genexuscore.genexus.common;

import a2.a;
import com.genexus.android.core.externalobjects.RuntimeAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtRuntime extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8081a = new HashMap();

    public SdtRuntime() {
        this(new u0(SdtRuntime.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8081a.get(str);
    }

    public short getgxTv_SdtRuntime_Environment() {
        return ((Number) a.c(RuntimeAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.RuntimeAPIOffline", "getEnvironment", null)).shortValue();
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

    public SdtRuntime(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRuntime");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRuntime(u0 u0Var) {
        super(u0Var, "SdtRuntime");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

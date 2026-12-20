package com.genexuscore.genexus.common;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtAnalytics extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7894a = new HashMap();

    public SdtAnalytics() {
        this(new u0(SdtAnalytics.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7894a.get(str);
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

    public SdtAnalytics(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAnalytics");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAnalytics(u0 u0Var) {
        super(u0Var, "SdtAnalytics");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

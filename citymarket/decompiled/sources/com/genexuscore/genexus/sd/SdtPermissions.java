package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtPermissions extends c {

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f8264b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected String f8265a;

    public SdtPermissions() {
        this(new u0(SdtPermissions.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8264b.get(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8265a = "";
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

    public SdtPermissions(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPermissions");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPermissions(u0 u0Var) {
        super(u0Var, "SdtPermissions");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

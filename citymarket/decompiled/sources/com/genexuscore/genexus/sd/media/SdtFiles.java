package com.genexuscore.genexus.sd.media;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtFiles extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8300a = new HashMap();

    public SdtFiles() {
        this(new u0(SdtFiles.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8300a.get(str);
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

    public SdtFiles(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtFiles");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtFiles(u0 u0Var) {
        super(u0Var, "SdtFiles");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

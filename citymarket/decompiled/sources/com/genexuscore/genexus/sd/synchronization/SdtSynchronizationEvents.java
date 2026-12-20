package com.genexuscore.genexus.sd.synchronization;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtSynchronizationEvents extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8583a = new HashMap();

    public SdtSynchronizationEvents() {
        this(new u0(SdtSynchronizationEvents.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8583a.get(str);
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

    public SdtSynchronizationEvents(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSynchronizationEvents");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSynchronizationEvents(u0 u0Var) {
        super(u0Var, "SdtSynchronizationEvents");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

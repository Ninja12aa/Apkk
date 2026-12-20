package com.genexuscore.genexus.sd.notifications;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocalNotifications extends c {

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f8382b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected p f8383a;

    public SdtLocalNotifications() {
        this(new u0(SdtLocalNotifications.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8382b.get(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8383a = new p();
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

    public SdtLocalNotifications(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocalNotifications");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocalNotifications(u0 u0Var) {
        super(u0Var, "SdtLocalNotifications");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

package com.genexuscore.genexus.client;

import a2.a;
import com.genexus.android.core.externalobjects.ClientStorageAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtClientStorage extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7892a = new HashMap();

    public SdtClientStorage() {
        this(new u0(SdtClientStorage.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7892a.get(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public String k(String str) {
        return (String) a.c(ClientStorageAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ClientStorageAPIOffline", "get", new Object[]{str});
    }

    public void l(String str) {
        a.c(ClientStorageAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ClientStorageAPIOffline", "remove", new Object[]{str});
    }

    public void m(String str, String str2) {
        a.c(ClientStorageAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ClientStorageAPIOffline", "set", new Object[]{str, str2});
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

    public SdtClientStorage(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtClientStorage");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtClientStorage(u0 u0Var) {
        super(u0Var, "SdtClientStorage");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

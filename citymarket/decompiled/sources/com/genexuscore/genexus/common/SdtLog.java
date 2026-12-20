package com.genexuscore.genexus.common;

import a2.a;
import com.genexus.android.core.externalobjects.LogAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.google.firebase.messaging.Constants;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLog extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8065a = new HashMap();

    public SdtLog() {
        this(new u0(SdtLog.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8065a.get(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public void k(String str, String str2) {
        a.c(LogAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.LogAPIOffline", "debug", new Object[]{str, str2});
    }

    public void l(String str, String str2) {
        a.c(LogAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.LogAPIOffline", Constants.IPC_BUNDLE_KEY_SEND_ERROR, new Object[]{str, str2});
    }

    public void m(String str, String str2) {
        a.c(LogAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.LogAPIOffline", "fatal", new Object[]{str, str2});
    }

    public void n(String str, String str2) {
        a.c(LogAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.LogAPIOffline", "info", new Object[]{str, str2});
    }

    public void o(String str, String str2) {
        a.c(LogAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.LogAPIOffline", "warning", new Object[]{str, str2});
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

    public SdtLog(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLog");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLog(u0 u0Var) {
        super(u0Var, "SdtLog");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

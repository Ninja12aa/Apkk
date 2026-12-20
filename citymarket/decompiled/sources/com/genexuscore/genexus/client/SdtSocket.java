package com.genexuscore.genexus.client;

import a2.a;
import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtSocket extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7893a = new HashMap();

    public SdtSocket() {
        this(new u0(SdtSocket.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7893a.get(str);
    }

    public byte getgxTv_SdtSocket_Status() {
        return ((Number) a.c(WebSocketClient.OBJECT_NAME, "com.genexus.android.websockets.WebSocketAPIOffline", "status", null)).byteValue();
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

    public SdtSocket(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSocket");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSocket(u0 u0Var) {
        super(u0Var, "SdtSocket");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

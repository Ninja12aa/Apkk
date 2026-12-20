package com.genexuscore.genexus.social;

import a2.a;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtWeChat extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8624a = new HashMap();

    public SdtWeChat() {
        this(new u0(SdtWeChat.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8624a.get(str);
    }

    public boolean getgxTv_SdtWeChat_Isavailable() {
        return ((Boolean) a.c("GeneXus.Social.WeChat", "com.genexus.android.payments.wechat.WeChatOffline", "isAvailable", null)).booleanValue();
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

    public SdtWeChat(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtWeChat");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtWeChat(u0 u0Var) {
        super(u0Var, "SdtWeChat");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

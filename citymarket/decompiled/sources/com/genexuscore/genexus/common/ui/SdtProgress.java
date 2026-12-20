package com.genexuscore.genexus.common.ui;

import a2.a;
import com.genexus.android.core.externalobjects.ProgressIndicatorAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtProgress extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8104a = new HashMap();

    public SdtProgress() {
        this(new u0(SdtProgress.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8104a.get(str);
    }

    public String getgxTv_SdtProgress_Class() {
        return (String) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getClass", null);
    }

    public String getgxTv_SdtProgress_Description() {
        return (String) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getDescription", null);
    }

    public int getgxTv_SdtProgress_Maxvalue() {
        return ((Number) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getMaxValue", null)).intValue();
    }

    public String getgxTv_SdtProgress_Title() {
        return (String) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getTitle", null);
    }

    public byte getgxTv_SdtProgress_Type() {
        return ((Number) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getType", null)).byteValue();
    }

    public int getgxTv_SdtProgress_Value() {
        return ((Number) a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "getValue", null)).intValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    public void k() {
        a.b(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "hide", new Object[0]);
    }

    public void l() {
        a.b(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "show", new Object[0]);
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        return (short) 1;
    }

    public void setgxTv_SdtProgress_Class(String str) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setClass", new Object[]{str});
    }

    public void setgxTv_SdtProgress_Description(String str) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setDescription", new Object[]{str});
    }

    public void setgxTv_SdtProgress_Maxvalue(int i10) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setMaxValue", new Object[]{Integer.valueOf(i10)});
    }

    public void setgxTv_SdtProgress_Title(String str) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setTitle", new Object[]{str});
    }

    public void setgxTv_SdtProgress_Type(byte b10) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setType", new Object[]{Byte.valueOf(b10)});
    }

    public void setgxTv_SdtProgress_Value(int i10) {
        a.c(ProgressIndicatorAPI.OBJECT_NAME, "com.genexus.android.core.externalobjects.ProgressIndicatorAPIOffline", "setValue", new Object[]{Integer.valueOf(i10)});
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
    }

    public SdtProgress(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtProgress");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtProgress(u0 u0Var) {
        super(u0Var, "SdtProgress");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

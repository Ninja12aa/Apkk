package com.genexuscore.genexus.client;

import a2.a;
import com.genexus.android.core.externalobjects.ClientInformationAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtClientInformation extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f7891a = new HashMap();

    public SdtClientInformation() {
        this(new u0(SdtClientInformation.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7891a.get(str);
    }

    public String getgxTv_SdtClientInformation_Applicationid() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "applicationId", null);
    }

    public String getgxTv_SdtClientInformation_Appversioncode() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "getAppVersionCode", null);
    }

    public String getgxTv_SdtClientInformation_Appversionname() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "getAppVersionName", null);
    }

    public byte getgxTv_SdtClientInformation_Devicetype() {
        return ((Number) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "deviceType", null)).byteValue();
    }

    public String getgxTv_SdtClientInformation_Id() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "id", null);
    }

    public String getgxTv_SdtClientInformation_Language() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "getLanguage", null);
    }

    public String getgxTv_SdtClientInformation_Osname() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "osName", null);
    }

    public String getgxTv_SdtClientInformation_Osversion() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "osVersion", null);
    }

    public String getgxTv_SdtClientInformation_Platformname() {
        return (String) a.c(ClientInformationAPI.OBJECT_NAME, "com.genexus.android.device.ClientInformation", "getPlatformName", null);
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

    public SdtClientInformation(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtClientInformation");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtClientInformation(u0 u0Var) {
        super(u0Var, "SdtClientInformation");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}

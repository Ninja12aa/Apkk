package com.genexus.android.core.externalobjects;

import com.genexus.android.device.ClientInformation;
import java.util.List;

/* loaded from: classes.dex */
public class ClientInformationAPI extends com.genexus.android.core.externalapi.h {
    public static final String OBJECT_NAME = "GeneXus.Client.ClientInformation";

    public ClientInformationAPI(x2.m mVar) {
        super(mVar);
    }

    @Override // com.genexus.android.core.externalapi.h
    public com.genexus.android.core.externalapi.m execute(String str, List<Object> list) {
        Object applicationId;
        if (str.equalsIgnoreCase("id")) {
            applicationId = ClientInformation.id();
        } else if (str.equalsIgnoreCase("osname")) {
            applicationId = ClientInformation.osName();
        } else if (str.equalsIgnoreCase("osversion")) {
            applicationId = ClientInformation.osVersion();
        } else if (str.equalsIgnoreCase("PlatformName")) {
            applicationId = ClientInformation.getPlatformName();
        } else if (str.equalsIgnoreCase("language")) {
            applicationId = ClientInformation.getLanguage();
        } else if (str.equalsIgnoreCase("devicetype")) {
            applicationId = Integer.valueOf(ClientInformation.deviceType());
        } else if (str.equalsIgnoreCase("appVersionCode")) {
            applicationId = ClientInformation.getAppVersionCode();
        } else if (str.equalsIgnoreCase("appVersionName")) {
            applicationId = ClientInformation.getAppVersionName();
        } else if (str.equalsIgnoreCase("instalationId")) {
            applicationId = ClientInformation.instalationId();
        } else {
            if (!str.equalsIgnoreCase("applicationId")) {
                return com.genexus.android.core.externalapi.m.d(this, str);
            }
            applicationId = ClientInformation.applicationId();
        }
        return com.genexus.android.core.externalapi.m.i(applicationId);
    }
}

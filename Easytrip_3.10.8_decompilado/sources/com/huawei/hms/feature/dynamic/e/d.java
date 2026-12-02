package com.huawei.hms.feature.dynamic.e;

import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.security.CertificateUtil;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

/* loaded from: classes3.dex */
public class d implements DynamicModule.VersionPolicy {
    public static final String a = "d";

    @Override // com.huawei.hms.feature.dynamic.DynamicModule.VersionPolicy
    public Bundle getModuleInfo(Context context, String str) throws DynamicModule.LoadingException {
        Bundle remoteModuleInfo = DynamicModule.getRemoteModuleInfo(context, str);
        Bundle localModuleInfo = DynamicModule.getLocalModuleInfo(context, str);
        String str2 = a;
        Logger.i(str2, "The version of remote module " + str + CertificateUtil.DELIMITER + remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.k));
        Logger.i(str2, "The version of local module " + str + CertificateUtil.DELIMITER + localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.l));
        if (remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.k) >= localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.l)) {
            Logger.i(str2, "Choose remote module info.");
            return remoteModuleInfo;
        }
        Logger.i(str2, "Choose local module info.");
        return localModuleInfo;
    }
}

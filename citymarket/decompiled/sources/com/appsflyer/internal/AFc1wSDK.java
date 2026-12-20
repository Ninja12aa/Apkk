package com.appsflyer.internal;

import aa.k;
import com.appsflyer.AppsFlyerLib;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import java.util.Map;
import n9.q;
import o9.f0;

/* loaded from: classes.dex */
public final class AFc1wSDK extends AFb1wSDK {
    public static final AFa1ySDK AFa1ySDK = new AFa1ySDK(null);

    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(aa.g gVar) {
            this();
        }

        public static String AFInAppEventParameterName(String str, String str2, String str3, String str4, String str5) {
            k.f(str, "");
            k.f(str2, "");
            k.f(str4, "");
            k.f(str5, "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(str2);
            return AFb1vSDK.AFInAppEventType(AFb1vSDK.AFInAppEventType(str5, str3, sb2.toString()), str4);
        }

        static String AFInAppEventType(String str, String str2, String str3) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(String.format(AFc1vSDK.values, AppsFlyerLib.getInstance().getHostPrefix(), AFb1zSDK.AFInAppEventType().getHostName()));
            sb2.append(str);
            sb2.append(str3);
            sb2.append("?device_id=");
            sb2.append(str2);
            return sb2.toString();
        }
    }

    private AFc1wSDK(String str, Map<String, String> map, byte[] bArr, String str2, boolean z10) {
        super(str, bArr, str2, map, z10);
    }

    public static final AFc1wSDK AFKeystoreWrapper(String str, String str2, String str3, String str4) {
        Map e10;
        k.f(str, "");
        k.f(str3, "");
        k.f(str4, "");
        String AFInAppEventType = AFa1ySDK.AFInAppEventType(str, str2, str3);
        String valueOf = String.valueOf(System.currentTimeMillis());
        e10 = f0.e(q.a(HttpHeaders.CONNECTION, "close"), q.a("af_request_epoch_ms", valueOf), q.a("af_sig", AFa1ySDK.AFInAppEventParameterName(str, str3, str2, str4, valueOf)));
        AFc1wSDK aFc1wSDK = new AFc1wSDK(AFInAppEventType, e10, null, null, false, 28, null);
        aFc1wSDK.AFInAppEventParameterName(ModuleDescriptor.MODULE_VERSION);
        return aFc1wSDK;
    }

    /* synthetic */ AFc1wSDK(String str, Map map, byte[] bArr, String str2, boolean z10, int i10, aa.g gVar) {
        this(str, map, (i10 & 4) != 0 ? null : bArr, (i10 & 8) != 0 ? HttpMethods.GET : str2, (i10 & 16) != 0 ? false : z10);
    }
}

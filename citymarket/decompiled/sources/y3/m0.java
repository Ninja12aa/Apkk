package y3;

import android.content.Context;
import com.genexus.android.device.ClientInformation;
import com.google.common.net.HttpHeaders;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import va.b0;

/* loaded from: classes.dex */
public abstract class m0 {
    public static void a(b0.a aVar, HashMap hashMap) {
        c(hashMap, aVar);
    }

    public static void b(b0.a aVar, String str, Context context) {
        String i10 = n5.f.i(context, str);
        if (i10 == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10.length(); i11++) {
            char charAt = i10.charAt(i11);
            if (charAt > ' ' && charAt < '~') {
                sb2.append(charAt);
            }
        }
        String sb3 = sb2.toString();
        if (!j(sb3)) {
            try {
                sb3 = URLEncoder.encode(sb3, StandardCharsets.UTF_8.toString());
            } catch (UnsupportedEncodingException e10) {
                u3.g0.f34465j.a("addFilenameHeader UnsupportedEncodingException ", e10);
            }
        }
        aVar.a("x-gx-filename", sb3);
    }

    private static void c(HashMap hashMap, b0.a aVar) {
        for (String str : hashMap.keySet()) {
            String str2 = (String) hashMap.get(str);
            if (str2 != null) {
                aVar.a(str, str2);
            }
        }
    }

    public static void d(b0.a aVar) {
        c(h(), aVar);
    }

    public static void e(b0.a aVar) {
        c(i(), aVar);
    }

    public static Date f(String str) {
        return o2.M(str);
    }

    public static HashMap g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("DeviceOSName", ClientInformation.osName());
        linkedHashMap.put("DeviceOSVersion", ClientInformation.osVersion());
        linkedHashMap.put("DeviceId", ClientInformation.id());
        linkedHashMap.put("DeviceName", ClientInformation.deviceName());
        linkedHashMap.put("DevicePlatform", ClientInformation.getPlatformName());
        linkedHashMap.put("DeviceType", String.valueOf(ClientInformation.deviceType()));
        linkedHashMap.put("GXAppVersionCode", ClientInformation.getAppVersionCode());
        linkedHashMap.put("GXAppVersionName", ClientInformation.getAppVersionName());
        linkedHashMap.put("GXApplicationId", ClientInformation.applicationId());
        return linkedHashMap;
    }

    public static HashMap h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        j3.a e10 = u3.g0.f34463h.e();
        if (e10 != null) {
            linkedHashMap.put("GeneXus-Language", e10.getName());
        }
        String c10 = u3.g0.f34475t.c();
        if (c10 != null) {
            linkedHashMap.put("GeneXus-Theme", c10);
        }
        linkedHashMap.put("GeneXus-Agent", "SmartDevice Application");
        linkedHashMap.put(HttpHeaders.ACCEPT_LANGUAGE, ClientInformation.getLanguage());
        linkedHashMap.put("GxTZOffset", o2.V());
        linkedHashMap.putAll(g());
        return linkedHashMap;
    }

    public static HashMap i() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String m10 = u3.g0.f34456a.get().A().m();
        if (x3.v.d(m10)) {
            linkedHashMap.put(HttpHeaders.AUTHORIZATION, u3.g0.f34456a.get().A().n() + " " + m10);
        }
        return linkedHashMap;
    }

    private static boolean j(String str) {
        return StandardCharsets.US_ASCII.newEncoder().canEncode(str);
    }
}

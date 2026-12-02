package com.huawei.location.lite.common.util;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class SystemPropertiesUtil {
    private static final String CLASS_NAME = "android.os.SystemProperties";
    private static final String NULL_FLAG = "NULL";
    private static final String TAG = "SystemPropertiesUtil";
    private static volatile String androidVersion;
    private static volatile String characteristics;
    private static volatile String emuiVerion;
    private static volatile String fullVersionId;
    private static volatile String hardware;
    private static Map<String, String> honorProMap;
    private static volatile String manufacturer;
    private static volatile String model;
    private static volatile String platform;
    private static volatile String region;
    private static volatile String vendor;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String get(String str, String str2) {
        String str3;
        Object invoke;
        try {
            invoke = ReflectionUtils.invoke(null, ReflectionUtils.getMethod(ReflectionUtils.getClass(CLASS_NAME), "get", String.class, String.class), str, str2);
        } catch (Exception unused) {
            LogLocation.e(TAG, "get SystemProperties Exception");
        }
        if (invoke instanceof String) {
            str3 = (String) invoke;
            if (TextUtils.equals(str3, str2)) {
                String honorProKey = getHonorProKey(str);
                if (!TextUtils.isEmpty(honorProKey)) {
                    return get(honorProKey, str2);
                }
            }
            return str3;
        }
        str3 = str2;
        if (TextUtils.equals(str3, str2)) {
        }
        return str3;
    }

    public static String getAndroidVersion() {
        if (!TextUtils.isEmpty(androidVersion)) {
            return androidVersion;
        }
        androidVersion = get("ro.build.version.release", NULL_FLAG);
        return androidVersion;
    }

    public static String getCharacter() {
        if (!TextUtils.isEmpty(characteristics)) {
            return characteristics;
        }
        characteristics = get("ro.build.characteristics", "");
        return characteristics;
    }

    public static String getEMUIVersion() {
        if (!TextUtils.isEmpty(emuiVerion)) {
            return emuiVerion;
        }
        emuiVerion = get("ro.build.version.emui", NULL_FLAG);
        return emuiVerion;
    }

    public static String getEmulator() {
        if (!TextUtils.isEmpty(vendor)) {
            return vendor;
        }
        vendor = get("ro.kernel.qemu", "");
        return vendor;
    }

    public static String getHardWare() {
        if (!TextUtils.isEmpty(hardware)) {
            return hardware;
        }
        hardware = get("ro.boot.hardware", "UNDEFINED");
        return hardware;
    }

    private static synchronized String getHonorProKey(String str) {
        String str2;
        synchronized (SystemPropertiesUtil.class) {
            if (honorProMap == null) {
                initHonorProMapMap();
            }
            str2 = honorProMap.get(str);
        }
        return str2;
    }

    public static String getModel() {
        if (!TextUtils.isEmpty(model)) {
            return model;
        }
        model = get("ro.product.model", "");
        return model;
    }

    public static String getPlatform() {
        if (!TextUtils.isEmpty(platform)) {
            return platform;
        }
        platform = get("ro.board.platform", "");
        return platform;
    }

    public static String getProRegion() {
        if (!TextUtils.isEmpty(region)) {
            return region;
        }
        region = get("ro.product.locale.region", "");
        return region;
    }

    public static String getProperty(String str, String str2) {
        return get(str, str2);
    }

    public static String getVendor() {
        if (!TextUtils.isEmpty(manufacturer)) {
            return manufacturer;
        }
        manufacturer = get("ro.product.manufacturer", "");
        return manufacturer;
    }

    public static String getVersion() {
        if (!TextUtils.isEmpty(fullVersionId)) {
            return fullVersionId;
        }
        String[] strArr = {get("ro.build.realversion.id", NULL_FLAG), get("ro.build.cust.id", NULL_FLAG), get("ro.build.display.id", NULL_FLAG)};
        fullVersionId = Build.DISPLAY;
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            String str = strArr[i];
            if (!NULL_FLAG.equals(str)) {
                fullVersionId = str;
                break;
            }
            i++;
        }
        return fullVersionId;
    }

    private static void initHonorProMapMap() {
        HashMap hashMap = new HashMap(4);
        honorProMap = hashMap;
        hashMap.put("ro.hw.country", "msc.sys.country");
        honorProMap.put("ro.build.hw_emui_api_level", "ro.build.magic_api_level");
        honorProMap.put("ro.build.version.emui", "ro.build.version.magic");
        honorProMap.put("ro.config.hw_nlp", "msc.config.nlp");
    }
}

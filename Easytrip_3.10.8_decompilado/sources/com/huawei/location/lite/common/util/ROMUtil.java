package com.huawei.location.lite.common.util;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.huawei.hms.feature.dynamic.f.e;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.location.lite.common.log.LogLocation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class ROMUtil {
    private static final String BUILD_VERSION_CLASS_HONOR = "com.hihonor.android.os.Build$VERSION";
    public static final String MANUFACTURER_HONOR = "HONOR";
    public static final String MANUFACTURER_HUAWEI = "HUAWEI";
    public static final int ROM_TYPE_EMUI = 1;
    public static final int ROM_TYPE_HARMONY = 3;
    public static final int ROM_TYPE_HARMONY_OEM = 5;
    public static final int ROM_TYPE_MAGIC_UI = 2;
    public static final int ROM_TYPE_NOT_HUAWEI = -1;
    public static final int ROM_TYPE_USE_BRAND_CUST = 4;
    private static final String TAG = "ROMUtil";
    private static AtomicInteger emuiVersionCode;
    private static AtomicBoolean isHuaweiDevice;
    private static AtomicBoolean romHmsGms;
    private static AtomicBoolean romRegionIsCn;
    private static AtomicInteger romType;

    public static String getEmuiVerName() {
        String eMUIVersion = SystemPropertiesUtil.getEMUIVersion();
        LogLocation.d(TAG, "Emui version name: " + eMUIVersion);
        return eMUIVersion;
    }

    public static int getEmuiVersionCode() {
        AtomicInteger atomicInteger = emuiVersionCode;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        int versionCodeFromBuild = getVersionCodeFromBuild(0);
        if (versionCodeFromBuild <= 0) {
            try {
                versionCodeFromBuild = Integer.parseInt(SystemPropertiesUtil.get("ro.build.hw_emui_api_level", AppEventsConstants.EVENT_PARAM_VALUE_NO));
            } catch (NumberFormatException unused) {
                LogLocation.e(TAG, "NumberFormatException: get hw_emui_api_level failed");
            }
        }
        LogLocation.d(TAG, "EMUI_VERSION_CODE: " + versionCodeFromBuild);
        AtomicInteger atomicInteger2 = new AtomicInteger(versionCodeFromBuild);
        emuiVersionCode = atomicInteger2;
        return atomicInteger2.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r1 > 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getHuaweiPlatformROMType() {
        int i;
        AtomicInteger atomicInteger = romType;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        String str = Build.MANUFACTURER;
        int emuiVersionCode2 = getEmuiVersionCode();
        str.hashCode();
        if (str.equals("HONOR")) {
            if (emuiVersionCode2 <= 0 || emuiVersionCode2 > 25) {
                if (emuiVersionCode2 == 26 || emuiVersionCode2 >= 29) {
                    i = 2;
                }
                i = -1;
            }
            i = 1;
        } else if (!str.equals("HUAWEI")) {
            if (emuiVersionCode2 >= 27) {
                i = isUseBrandCust() ? 4 : 5;
            }
            i = -1;
        } else if (emuiVersionCode2 >= 27) {
            i = 3;
        }
        LogLocation.d(TAG, "Rom type is " + i);
        AtomicInteger atomicInteger2 = new AtomicInteger(i);
        romType = atomicInteger2;
        return atomicInteger2.get();
    }

    private static int getVersionCodeFromBuild(int i) {
        String str;
        try {
            Class<?> cls = Class.forName(EmuiUtil.BUILDEX_VERSION);
            Field field = cls.getField(EmuiUtil.EMUI_SDK_INT);
            AccessibleObject.setAccessible(new Field[]{field}, true);
            Object obj = field.get(cls);
            return (obj == null || !(obj instanceof Integer)) ? i : ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            str = "getVersionCodeFromBuild ClassCastException";
            LogLocation.e(TAG, str);
            return i;
        } catch (ClassNotFoundException unused2) {
            i = getVersionCodeFromHonorBuild(i);
            str = "getVersionCodeFromBuild ClassNotFoundException";
            LogLocation.e(TAG, str);
            return i;
        } catch (IllegalAccessException unused3) {
            str = "getVersionCodeFromBuild IllegalAccessException";
            LogLocation.e(TAG, str);
            return i;
        } catch (NoSuchFieldException unused4) {
            str = "getVersionCodeFromBuild NoSuchFieldException";
            LogLocation.e(TAG, str);
            return i;
        } catch (Exception unused5) {
            str = "getVersionCodeFromBuild unknown exception";
            LogLocation.e(TAG, str);
            return i;
        }
    }

    private static int getVersionCodeFromHonorBuild(int i) {
        String str;
        try {
            Class<?> cls = Class.forName(BUILD_VERSION_CLASS_HONOR);
            Field field = cls.getField(EmuiUtil.EMUI_SDK_INT);
            AccessibleObject.setAccessible(new Field[]{field}, true);
            Object obj = field.get(cls);
            return (obj == null || !(obj instanceof Integer)) ? i : ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            str = "getVersionCodeFromHonorBuild ClassCastException";
            LogLocation.e(TAG, str);
            return i;
        } catch (ClassNotFoundException unused2) {
            str = "getVersionCodeFromHonorBuild ClassNotFoundException";
            LogLocation.e(TAG, str);
            return i;
        } catch (IllegalAccessException unused3) {
            str = "getVersionCodeFromHonorBuild IllegalAccessException";
            LogLocation.e(TAG, str);
            return i;
        } catch (NoSuchFieldException unused4) {
            str = "getVersionCodeFromHonorBuild NoSuchFieldException";
            LogLocation.e(TAG, str);
            return i;
        } catch (Exception unused5) {
            str = "getVersionCodeFromHonorBuild unknown exception";
            LogLocation.e(TAG, str);
            return i;
        }
    }

    public static boolean isAbroadHWPlatformRom() {
        return isHuaweiPlatformDevice() && !isChineseRom();
    }

    public static boolean isChineseRom() {
        AtomicBoolean atomicBoolean = romRegionIsCn;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        boolean equalsIgnoreCase = e.e.equalsIgnoreCase(SystemPropertiesUtil.getProRegion());
        LogLocation.d(TAG, "isChineseRom is " + equalsIgnoreCase);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(equalsIgnoreCase);
        romRegionIsCn = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean isGmsRom() {
        AtomicBoolean atomicBoolean = romHmsGms;
        if (atomicBoolean != null) {
            atomicBoolean.get();
        }
        String str = SystemPropertiesUtil.get("ro.com.google.gmsversion", "");
        LogLocation.d(TAG, "isGmsVersion is " + str);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(TextUtils.isEmpty(str) ^ true);
        romHmsGms = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean isHarmony() {
        int huaweiPlatformROMType = getHuaweiPlatformROMType();
        return huaweiPlatformROMType == 3 || huaweiPlatformROMType == 4 || huaweiPlatformROMType == 5;
    }

    public static boolean isHuaweiPlatformDevice() {
        if (isHuaweiDevice != null) {
            LogLocation.d(TAG, "is huawei device:" + isHuaweiDevice.get());
            return isHuaweiDevice.get();
        }
        boolean z = getHuaweiPlatformROMType() != -1;
        LogLocation.d(TAG, "is huawei device:" + z);
        AtomicBoolean atomicBoolean = new AtomicBoolean(z);
        isHuaweiDevice = atomicBoolean;
        return atomicBoolean.get();
    }

    public static boolean isMagic6OrAbove() {
        return getHuaweiPlatformROMType() == 2 && getEmuiVersionCode() >= 32;
    }

    private static boolean isUseBrandCust() {
        return TextUtils.equals(SystemPropertiesUtil.get("hw_sc.product.useBrandCust", ""), "true");
    }
}

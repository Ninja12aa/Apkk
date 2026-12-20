package com.huawei.hms.framework.common;

import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.android.os.BuildEx;
import com.huawei.hms.android.SystemUtils;

/* JADX INFO: loaded from: classes3.dex */
public class EmuiUtil {
    public static final String BUILDEX_VERSION = "com.huawei.android.os.BuildEx$VERSION";
    public static final String EMUI_SDK_INT = "EMUI_SDK_INT";
    public static final String GET_PRIMARY_COLOR = "getPrimaryColor";
    public static final String GET_SUGGESTION_FOR_GROUND_COLOR_STYLE = "getSuggestionForgroundColorStyle";
    public static final String IMMERSION_STYLE = "com.huawei.android.immersion.ImmersionStyle";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f22869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f22870b;

    static {
        int eMUIVersionCode = getEMUIVersionCode();
        Logger.d("KPMS_Util_Emui", "getEmuiType emuiVersionCode=" + eMUIVersionCode);
        if (eMUIVersionCode >= 17) {
            f22869a = 90;
        } else if (eMUIVersionCode >= 15) {
            f22869a = 81;
        } else if (eMUIVersionCode >= 14) {
            f22869a = 60;
        } else if (eMUIVersionCode >= 11) {
            f22869a = 50;
        } else if (eMUIVersionCode >= 10) {
            f22869a = 41;
        } else if (eMUIVersionCode >= 9) {
            f22869a = 40;
        } else if (eMUIVersionCode >= 8) {
            f22869a = 31;
        } else if (eMUIVersionCode >= 7) {
            f22869a = 30;
        }
        if (f22869a == -1) {
            Logger.i("KPMS_Util_Emui", "emuiType is unkown");
        }
        String property = SystemPropUtils.getProperty("get", "ro.product.manufacturer", "android.os.SystemProperties", "");
        if (SystemUtils.PRODUCT_HUAWEI.equalsIgnoreCase(property)) {
            f22870b = true;
        }
        StringBuilder sbQ = C1443e.q("Get Manufacturer: ", property, ", isHuaweiDevice : ");
        sbQ.append(f22870b);
        Logger.i("KPMS_Util_Emui", sbQ.toString());
    }

    public static int getEMUIVersionCode() {
        int iIntValue;
        Object staticFieldObj = ReflectionUtils.getStaticFieldObj(BUILDEX_VERSION, EMUI_SDK_INT);
        if (staticFieldObj != null) {
            try {
                iIntValue = ((Integer) staticFieldObj).intValue();
            } catch (ClassCastException e10) {
                Logger.e("KPMS_Util_Emui", "getEMUIVersionCode ClassCastException:", e10);
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        Logger.d("KPMS_Util_Emui", "the emui version code is::" + iIntValue);
        return iIntValue;
    }

    public static boolean isEMUI() {
        return -1 != f22869a;
    }

    public static boolean isHuaweiDevice() {
        return f22870b;
    }

    public static boolean isUpPVersion() {
        try {
            if (ReflectionUtils.checkCompatible("com.huawei.android.os.BuildEx") && ReflectionUtils.checkCompatible(BUILDEX_VERSION)) {
                return BuildEx.VERSION.EMUI_SDK_INT >= 17;
            }
        } catch (NoSuchMethodError unused) {
            Logger.d("KPMS_Util_Emui", "no such method for com.huawei.android.os.BuildEx.VERSION");
        } catch (Throwable unused2) {
            Logger.d("KPMS_Util_Emui", "com.huawei.android.os.BuildEx.VERSION has other exception");
        }
        Logger.d("KPMS_Util_Emui", "com.huawei.android.os.BuildEx : false");
        return false;
    }
}

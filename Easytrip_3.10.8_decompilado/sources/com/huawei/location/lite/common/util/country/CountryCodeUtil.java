package com.huawei.location.lite.common.util.country;

import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.TelephonyUtil;

/* loaded from: classes5.dex */
public class CountryCodeUtil {
    private static final String COUNTRY_CODE_EU = "EU";
    private static final String TAG = "CountryCodeUtil";
    public static final String UNKNOWN = "UNKNOWN";

    public static String getCountryCode() {
        String networkCountryCode;
        try {
            networkCountryCode = TelephonyUtil.getNetworkCountryCode();
        } catch (Exception unused) {
            LogLocation.e(TAG, "get CountryCode error");
        }
        if (isCodeValidate(networkCountryCode)) {
            LogLocation.d(TAG, "getCountryCode get country code from NETWORK_ISO_COUNTRY");
            return networkCountryCode;
        }
        String vendorCountryCode = TelephonyUtil.getVendorCountryCode();
        if (isCodeValidate(vendorCountryCode)) {
            LogLocation.d(TAG, "getCountryCode get country code from VENDOR_COUNTRY");
            return vendorCountryCode;
        }
        String simCountryCode = TelephonyUtil.getSimCountryCode();
        if (isCodeValidate(simCountryCode)) {
            LogLocation.d(TAG, "getCountryCode get country code from SIM_COUNTRY");
            return simCountryCode;
        }
        String regionLocalCountryCode = TelephonyUtil.getRegionLocalCountryCode();
        if (isCodeValidate(regionLocalCountryCode)) {
            LogLocation.d(TAG, "getCountryCode get country code from LOCALE_INFO");
            return regionLocalCountryCode;
        }
        String deviceLocaleCountryCode = TelephonyUtil.getDeviceLocaleCountryCode();
        if (isCodeValidate(deviceLocaleCountryCode)) {
            LogLocation.d(TAG, "getCountryCode get country code from device locale");
            return deviceLocaleCountryCode;
        }
        LogLocation.w(TAG, "fail to get grs countryCode");
        LogLocation.d(TAG, "get countryCode is null");
        return "UNKNOWN";
    }

    public static String getGrsIssueCountryCode() {
        String issueCountryCode = GrsApp.getInstance().getIssueCountryCode(ContextUtil.getContext());
        return TextUtils.equals("UNKNOWN", issueCountryCode) ? COUNTRY_CODE_EU : issueCountryCode;
    }

    public static String getLocationCountryCode() {
        if (TelephonyUtil.isAirplaneModeOn()) {
            LogLocation.d(TAG, "airplane Mode is on");
            return "UNKNOWN";
        }
        String networkCountryCode = TelephonyUtil.getNetworkCountryCode();
        if (TextUtils.isEmpty(networkCountryCode) && !TelephonyUtil.isSimNetworkRoaming()) {
            networkCountryCode = TelephonyUtil.getSimCountryCode();
        }
        if (!TextUtils.isEmpty(networkCountryCode)) {
            return networkCountryCode;
        }
        LogLocation.d(TAG, "get countryCode is UNKNOWN");
        return "UNKNOWN";
    }

    public static String getNetWorkDr() {
        String networkCountryCode = TelephonyUtil.getNetworkCountryCode();
        return TextUtils.isEmpty(networkCountryCode) ? "" : CountryConfig.country2DR(networkCountryCode);
    }

    public static String getPrivacyCountryCode() {
        try {
            String networkCountryCode = TelephonyUtil.getNetworkCountryCode();
            if (!isCodeValidate(networkCountryCode)) {
                return getGrsIssueCountryCode();
            }
            LogLocation.d(TAG, "getCountryCode get country code from NETWORK_ISO_COUNTRY");
            return networkCountryCode;
        } catch (Exception unused) {
            LogLocation.e(TAG, "get CountryCode error");
            LogLocation.d(TAG, "get countryCode is null");
            return COUNTRY_CODE_EU;
        }
    }

    public static boolean isCodeValidate(String str) {
        return (TextUtils.isEmpty(str) || "UNKNOWN".equals(str)) ? false : true;
    }
}

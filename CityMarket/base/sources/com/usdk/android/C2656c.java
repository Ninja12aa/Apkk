package com.usdk.android;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.Build;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.usdk.android.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2656c {
    @AttrGatheringMethod(attrName = "manufacturer_code", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A140")
    private static String A(Context context) {
        return c2(context).getManufacturerCode();
    }

    @AttrGatheringMethod(attrName = "tts_default_synth", threeDsIndex = "A082")
    private static String A0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "tts_default_synth");
    }

    @AttrGatheringMethod(attrName = "stay_on_while_plugged_in", minOSVersion = 17, threeDsIndex = "A093")
    private static String A1(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "stay_on_while_plugged_in");
    }

    @AttrGatheringMethod(attrName = "tm_is_hearing_aid_compatibility_supported", minOSVersion = Build.API_LEVELS.API_23, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A022")
    @SuppressLint({"NewApi"})
    private static Boolean A2(Context context) {
        return Boolean.valueOf(c2(context).isHearingAidCompatibilitySupported());
    }

    @AttrGatheringMethod(attrName = "tm_network_country_iso", threeDsIndex = "A008")
    private static String B(Context context) {
        return c2(context).getNetworkCountryIso();
    }

    private static String B0(Locale locale) {
        return locale.toLanguageTag();
    }

    @AttrGatheringMethod(attrName = "wifi_is_5ghz_band_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A032")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean B1(Context context) {
        return Boolean.valueOf(h2(context).is5GHzBandSupported());
    }

    @AttrGatheringMethod(attrName = "rooted", threeDsIndex = "SW01")
    private static Boolean B2(Context context) {
        String str;
        String str2;
        C2672t c2672t = new C2672t();
        C2663j c2663j = C2672t.f26318d;
        String[] strArrSplit = System.getenv("PATH").split(":");
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (String strL : strArrSplit) {
            String str3 = File.separator;
            if (!strL.endsWith(str3)) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, str3);
            }
            arrayList.add(strL);
        }
        try {
            Process processExec = Runtime.getRuntime().exec("/system/bin/sh");
            InputStream inputStream = processExec.getInputStream();
            Charset charset = UsdkThreeDS2ServiceImpl.f26111h;
            c2672t.f26319a = new InputStreamReader(inputStream, charset);
            c2672t.f26320b = new InputStreamReader(processExec.getErrorStream(), charset);
            c2672t.f26321c = new OutputStreamWriter(processExec.getOutputStream(), charset);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (c2672t.b("ls", "/system/app/").toLowerCase().contains("superuser") || ((str = android.os.Build.TAGS) != null && (str.contains("test-keys") || str.contains("dev-keys")))) {
                        break;
                    }
                    return Boolean.valueOf(z10);
                }
                String str4 = (String) it.next();
                String str5 = str4 + "su";
                String strB = c2672t.b("stat", str5);
                if (strB.contains("File: ") && strB.contains("su")) {
                    str2 = "su was found here: " + str4;
                } else if (c2672t.b("ls", str5).trim().equals(str5)) {
                    str2 = "su was found here: " + str4;
                }
                c2663j.a(str2);
                break;
            }
            z10 = true;
        } catch (IOException e10) {
            c2663j.b("Can't detect root", e10);
        }
        return Boolean.valueOf(z10);
    }

    @AttrGatheringMethod(attrName = "cellular_network_ip_address", threeDsIndex = "C010")
    private static synchronized String C(Context context) {
        String str;
        String str2 = null;
        try {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                str = null;
                while (networkInterfaces.hasMoreElements()) {
                    try {
                        NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                        Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && networkInterfaceNextElement.getName().startsWith("rmnet")) {
                                if (inetAddressNextElement instanceof Inet6Address) {
                                    str = inetAddressNextElement.getHostAddress().split(W0.f24417c)[0].split("%")[0];
                                } else {
                                    str2 = inetAddressNextElement.getHostAddress().split(W0.f24417c)[0];
                                }
                            }
                        }
                    } catch (SocketException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (SocketException unused2) {
            str = null;
        }
        if (str2 != null) {
            return str2;
        }
        return str != null ? str : "";
    }

    private static List<String> C0(Context context) {
        ArrayList arrayList = new ArrayList();
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        for (int i10 = 0; i10 < installedPackages.size(); i10++) {
            PackageInfo packageInfo = installedPackages.get(i10);
            if ((packageInfo.applicationInfo.flags & 1) == 0) {
                arrayList.add(packageInfo.packageName);
            }
        }
        return arrayList;
    }

    @AttrGatheringMethod(attrName = "bluetooth_discoverability_timeout", threeDsIndex = "A101")
    private static String C1(Context context) {
        return Settings.System.getString(context.getContentResolver(), "bluetooth_discoverability_timeout");
    }

    @AttrGatheringMethod(attrName = "mode_ringer_streams_affected", threeDsIndex = "A108")
    private static String D(Context context) {
        return Settings.System.getString(context.getContentResolver(), "mode_ringer_streams_affected");
    }

    @AttrGatheringMethod(attrName = "font_scale", threeDsIndex = "A106")
    private static String D0(Context context) {
        return String.valueOf(Settings.System.getInt(context.getContentResolver(), "font_scale", 0));
    }

    @AttrGatheringMethod(attrName = "is_development_settings_enabled", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A090")
    private static Boolean D1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "development_settings_enabled")));
    }

    @AttrGatheringMethod(attrName = "tm_network_operator", threeDsIndex = "A009")
    private static String E(Context context) {
        return c2(context).getNetworkOperator();
    }

    @AttrGatheringMethod(attrName = "sdk_app_id", threeDsIndex = "C014")
    private static String E0(Context context) {
        return new T(context).a();
    }

    @AttrGatheringMethod(attrName = "subscription_id", minOSVersion = 30, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A145")
    private static String E1(Context context) {
        return String.valueOf(c2(context).getSubscriptionId());
    }

    @AttrGatheringMethod(attrName = "date_format", threeDsIndex = "A102")
    private static String F(Context context) {
        return Settings.System.getString(context.getContentResolver(), android.os.Build.VERSION.SDK_INT >= 31 ? "time_12_24" : "date_format");
    }

    @AttrGatheringMethod(attrName = "use_google_mail", minOSVersion = 17, threeDsIndex = "A096")
    private static String F0(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "use_google_mail");
    }

    @AttrGatheringMethod(attrName = "wifi_is_device_to_ap_rtt_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A033")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean F1(Context context) {
        return Boolean.valueOf(android.os.Build.VERSION.SDK_INT >= 29 ? context.getPackageManager().hasSystemFeature("android.hardware.wifi.rtt") : h2(context).isDeviceToApRttSupported());
    }

    @AttrGatheringMethod(attrName = "build_model", threeDsIndex = "C002")
    private static String G(Context context) {
        return android.os.Build.MANUFACTURER + "||" + android.os.Build.MODEL;
    }

    @AttrGatheringMethod(attrName = "is_accessibility_display_inversion_enabled", minOSVersion = 21, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A065")
    @SuppressLint({"InlinedApi"})
    private static Boolean G0(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "accessibility_display_inversion_enabled")));
    }

    @AttrGatheringMethod(attrName = "build_board", threeDsIndex = "A042")
    private static String G1(Context context) {
        return android.os.Build.BOARD;
    }

    @AttrGatheringMethod(attrName = "tm_network_type", threeDsIndex = "A011")
    private static String H(Context context) {
        return String.valueOf(c2(context).getDataNetworkType());
    }

    @AttrGatheringMethod(attrName = "total_bytes", minOSVersion = 18, threeDsIndex = "A136")
    private static String H0(Context context) {
        return String.valueOf(new StatFs(Environment.getRootDirectory().getName()).getTotalBytes());
    }

    @AttrGatheringMethod(attrName = "is_dtmf_tone_when_dialing_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A104")
    private static Boolean H1(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "dtmf_tone")));
    }

    @AttrGatheringMethod(attrName = "default_input_method", threeDsIndex = "A071")
    private static String I(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "default_input_method");
    }

    @AttrGatheringMethod(attrName = "sdk_ref_number", threeDsIndex = "C016")
    private static String I0(Context context) {
        return "3DS_LOA_SDK_MSIG_020200_00790";
    }

    @AttrGatheringMethod(attrName = "sys_prop_setting_version", maxOSVersion = Build.API_LEVELS.API_23, threeDsIndex = "A079")
    private static String I1(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "sys.settings_system_version");
    }

    @AttrGatheringMethod(attrName = "multi_sim_supported", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A143")
    private static String J(Context context) {
        return String.valueOf(c2(context).isMultiSimSupported());
    }

    @AttrGatheringMethod(attrName = "user_rotation", threeDsIndex = "A121")
    private static String J0(Context context) {
        return Settings.System.getString(context.getContentResolver(), "user_rotation");
    }

    @AttrGatheringMethod(attrName = "wifi_is_enhanced_power_reporting_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A034")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean J1(Context context) {
        return Boolean.valueOf(h2(context).isEnhancedPowerReportingSupported());
    }

    @AttrGatheringMethod(attrName = "tm_phone_count", minOSVersion = Build.API_LEVELS.API_23, threeDsIndex = "A012")
    @SuppressLint({"NewApi"})
    private static String K(Context context) {
        int i10 = android.os.Build.VERSION.SDK_INT;
        TelephonyManager telephonyManagerC2 = c2(context);
        return String.valueOf(i10 < 30 ? telephonyManagerC2.getPhoneCount() : telephonyManagerC2.getActiveModemCount());
    }

    @AttrGatheringMethod(attrName = "is_accessibility_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A066")
    private static Boolean K0(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "accessibility_enabled")));
    }

    @AttrGatheringMethod(attrName = "bonded_devices_alias", minOSVersion = 30, returnType = Attribute.ReturnType.LIST, threeDsIndex = "A149")
    @SuppressLint({"MissingPermission"})
    private static List<String> K1(Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<BluetoothDevice> it = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().getBondedDevices().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAlias());
        }
        return arrayList;
    }

    @AttrGatheringMethod(attrName = "device_name", permission = "android.permission.BLUETOOTH", threeDsIndex = "C009")
    private static String L(Context context) {
        return A.d(BluetoothAdapter.getDefaultAdapter().getName());
    }

    @AttrGatheringMethod(attrName = "build_hardware", threeDsIndex = "A048")
    private static String L0(Context context) {
        return android.os.Build.HARDWARE;
    }

    @AttrGatheringMethod(attrName = "is_haptic_feedback_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A107")
    private static Boolean L1(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "haptic_feedback_enabled")));
    }

    @AttrGatheringMethod(attrName = "mute_streams_affected", threeDsIndex = "A110")
    private static String M(Context context) {
        return Settings.System.getString(context.getContentResolver(), "mute_streams_affected");
    }

    @AttrGatheringMethod(attrName = "sdk_trans_id", threeDsIndex = "C018")
    private static String M0(Context context) {
        return "sdk_trans_id_placeholder";
    }

    private static int M1(Context context) {
        return context.getPackageManager().getSystemAvailableFeatures().length;
    }

    @AttrGatheringMethod(attrName = "tm_phone_type", threeDsIndex = "A013")
    private static String N(Context context) {
        return String.valueOf(c2(context).getPhoneType());
    }

    @AttrGatheringMethod(attrName = "build_version_codename", threeDsIndex = "A060")
    private static String N0(Context context) {
        return android.os.Build.VERSION.CODENAME;
    }

    @AttrGatheringMethod(attrName = "wifi_is_p2p_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A035")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean N1(Context context) {
        return Boolean.valueOf(h2(context).isP2pSupported());
    }

    @AttrGatheringMethod(attrName = "is_device_provisioned_1", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A072")
    private static Boolean O(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "device_provisioned")));
    }

    @AttrGatheringMethod(attrName = "is_accessibility_speak_password", maxOSVersion = 26, minOSVersion = 15, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A067")
    private static Boolean O0(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "speak_password")));
    }

    @AttrGatheringMethod(attrName = "build_bootloader", threeDsIndex = "A043")
    private static String O1(Context context) {
        return android.os.Build.BOOTLOADER;
    }

    @AttrGatheringMethod(attrName = "network_preference", minOSVersion = 17, threeDsIndex = "A092")
    private static String P(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "network_preference");
    }

    @AttrGatheringMethod(attrName = "http_proxy", minOSVersion = 17, threeDsIndex = "A091")
    private static String P0(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "http_proxy");
    }

    @AttrGatheringMethod(attrName = "is_install_non_market_apps_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A076")
    private static Boolean P1(Context context) {
        return Boolean.valueOf(context.getPackageManager().canRequestPackageInstalls());
    }

    @AttrGatheringMethod(attrName = "tm_sim_country_iso", threeDsIndex = "A014")
    private static String Q(Context context) {
        return c2(context).getSimCountryIso();
    }

    @AttrGatheringMethod(attrName = HianalyticsBaseData.SDK_VERSION, threeDsIndex = "C015")
    private static String Q0(Context context) {
        return "6.6.71";
    }

    @AttrGatheringMethod(attrName = "system_available_features_hash", threeDsIndex = "A127")
    private static String Q1(Context context) {
        return String.valueOf(M1(context));
    }

    private static Display R(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    @AttrGatheringMethod(attrName = "build_version_incremental", threeDsIndex = "A061")
    private static String R0(Context context) {
        return android.os.Build.VERSION.INCREMENTAL;
    }

    @AttrGatheringMethod(attrName = "wifi_is_preferred_network_offload_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A036")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean R1(Context context) {
        return Boolean.valueOf(h2(context).isPreferredNetworkOffloadSupported());
    }

    @AttrGatheringMethod(attrName = "notification_sound", threeDsIndex = "A109")
    private static String S(Context context) {
        return Settings.System.getString(context.getContentResolver(), "notification_sound");
    }

    @AttrGatheringMethod(attrName = "airplane_mode_radios", minOSVersion = 17, threeDsIndex = "A085")
    private static String S0(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "airplane_mode_radios");
    }

    @AttrGatheringMethod(attrName = "build_brand", threeDsIndex = "A044")
    private static String S1(Context context) {
        return android.os.Build.BRAND;
    }

    @AttrGatheringMethod(attrName = "tm_sim_operator", threeDsIndex = "A015")
    private static String T(Context context) {
        return c2(context).getSimOperator();
    }

    @AttrGatheringMethod(attrName = "imei_sv", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A003")
    @SuppressLint({"MissingPermission, NewApi"})
    private static String T0(Context context) {
        return c2(context).getImei();
    }

    @AttrGatheringMethod(attrName = "is_safe_mode_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A124")
    private static Boolean T1(Context context) {
        return Boolean.valueOf(context.getPackageManager().isSafeMode());
    }

    @AttrGatheringMethod(attrName = "display_density", threeDsIndex = "A131")
    private static String U(Context context) {
        return String.valueOf((int) a0(context).density);
    }

    @AttrGatheringMethod(attrName = "secure_frp_mode", minOSVersion = 30, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A151")
    private static Boolean U0(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "secure_frp_mode")));
    }

    @AttrGatheringMethod(attrName = "system_shared_library_names_count", threeDsIndex = "A128")
    private static String U1(Context context) {
        return String.valueOf(context.getPackageManager().getSystemSharedLibraryNames().length);
    }

    @AttrGatheringMethod(attrName = "os_name", threeDsIndex = "C003")
    private static String V(Context context) {
        StringBuilder sb2 = new StringBuilder("Android ");
        for (Field field : android.os.Build.VERSION_CODES.class.getFields()) {
            try {
                if (field.getInt(new Object()) == android.os.Build.VERSION.SDK_INT) {
                    sb2.append(field.getName());
                    sb2.append(" ");
                    break;
                }
                continue;
            } catch (IllegalAccessException | IllegalArgumentException | NullPointerException unused) {
            }
        }
        sb2.append(android.os.Build.VERSION.RELEASE);
        sb2.append(" API ");
        sb2.append(android.os.Build.VERSION.SDK_INT);
        return sb2.toString();
    }

    @AttrGatheringMethod(attrName = "build_version_release", threeDsIndex = "C004")
    private static String V0(Context context) {
        return android.os.Build.VERSION.RELEASE;
    }

    @AttrGatheringMethod(attrName = "wifi_is_scan_always_available", minOSVersion = 18, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A037")
    @SuppressLint({"MissingPermission"})
    private static Boolean V1(Context context) {
        return Boolean.valueOf(h2(context).isScanAlwaysAvailable());
    }

    @AttrGatheringMethod(attrName = "tm_sim_operator_name", threeDsIndex = "A016")
    private static String W(Context context) {
        return c2(context).getSimOperatorName();
    }

    @AttrGatheringMethod(attrName = "allowed_geolocation_origins", threeDsIndex = "A068")
    private static String W0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "allowed_geolocation_origins");
    }

    @AttrGatheringMethod(attrName = "bt_adapter_address", minOSVersion = 18, threeDsIndex = "A039")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String W1(Context context) {
        return ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().getAddress();
    }

    @AttrGatheringMethod(attrName = "display_density_dpi", threeDsIndex = "A132")
    private static String X(Context context) {
        return String.valueOf(a0(context).densityDpi);
    }

    @AttrGatheringMethod(attrName = "input_method_selector_visibility", threeDsIndex = "A075")
    private static String X0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "input_method_selector_visibility");
    }

    @AttrGatheringMethod(attrName = "is_skip_first_use_hints_enabled", minOSVersion = 21, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A078")
    @SuppressLint({"InlinedApi"})
    private static Boolean X1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "skip_first_use_hints")));
    }

    @AttrGatheringMethod(attrName = "passpoint_fqdn", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A147")
    private static String Y(Context context) {
        return l1(context).getPasspointFqdn();
    }

    @AttrGatheringMethod(attrName = "sim_сarrier_id", minOSVersion = 28, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A138")
    private static String Y0(Context context) {
        return String.valueOf(c2(context).getSimCarrierId());
    }

    @AttrGatheringMethod(attrName = "network_operator_name", threeDsIndex = "A010")
    private static String Y1(Context context) {
        return c2(context).getNetworkOperatorName();
    }

    @AttrGatheringMethod(attrName = "tm_sim_serial_number", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A017")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String Z(Context context) {
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return c2(context).getSimSerialNumber();
        }
        return null;
    }

    @AttrGatheringMethod(attrName = "build_version_sdk", threeDsIndex = "A063")
    private static int Z0(Context context) {
        return android.os.Build.VERSION.SDK_INT;
    }

    @AttrGatheringMethod(attrName = "wifi_is_tdls_supported", minOSVersion = 21, permission = "android.permission.ACCESS_WIFI_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A038")
    @SuppressLint({"MissingPermission", "NewApi"})
    private static Boolean Z1(Context context) {
        return Boolean.valueOf(h2(context).isTdlsSupported());
    }

    @AttrGatheringMethod(attrName = "build_radio", threeDsIndex = "A052")
    private static String a(Context context) {
        return android.os.Build.getRadioVersion();
    }

    private static DisplayMetrics a0(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        R(context).getMetrics(displayMetrics);
        return displayMetrics;
    }

    @AttrGatheringMethod(attrName = "android_id", threeDsIndex = "A069")
    @SuppressLint({"HardwareIds"})
    private static String a1(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    @AttrGatheringMethod(attrName = "bt_bonded_devices_mac", minOSVersion = 18, returnType = Attribute.ReturnType.LIST, threeDsIndex = "A040")
    @SuppressLint({"MissingPermission"})
    private static List<String> a2(Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<BluetoothDevice> it = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().getBondedDevices().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAddress());
        }
        return arrayList;
    }

    @AttrGatheringMethod(attrName = "is_wait_for_debugger", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A097")
    private static Boolean b(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "wait_for_debugger")));
    }

    @AttrGatheringMethod(attrName = "passpoint_provider_friendly_name", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A148")
    private static String b0(Context context) {
        return l1(context).getPasspointProviderFriendlyName();
    }

    @AttrGatheringMethod(attrName = "installer_package_name", threeDsIndex = "A126")
    private static String b1(Context context) {
        return android.os.Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(context.getPackageName());
    }

    @AttrGatheringMethod(attrName = "is_sound_effects_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A115")
    private static Boolean b2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "sound_effects_enabled")));
    }

    @AttrGatheringMethod(attrName = "tm_is_network_roaming", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A023")
    private static Boolean c(Context context) {
        return Boolean.valueOf(c2(context).isNetworkRoaming());
    }

    @AttrGatheringMethod(attrName = "tm_sim_state", threeDsIndex = "A018")
    private static String c0(Context context) {
        return String.valueOf(c2(context).getSimState());
    }

    @AttrGatheringMethod(attrName = "sim_сarrier_name", minOSVersion = 28, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A139")
    private static String c1(Context context) {
        return c2(context).getSimCarrierIdName().toString();
    }

    private static TelephonyManager c2(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    @AttrGatheringMethod(attrName = "tampered", threeDsIndex = "SW02")
    private static Boolean d(Context context) {
        new C2676x();
        boolean zEquals = true;
        try {
            new p0();
            HashSet hashSetB = p0.b(context, C2676x.class.getPackage().getName());
            int i10 = android.os.Build.VERSION.SDK_INT;
            hashSetB.remove(C2658e.class.getCanonicalName());
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            C2676x.c(hashSetB, contextClassLoader);
            ArrayList arrayListB = C2676x.b(hashSetB, contextClassLoader);
            Collections.sort(arrayListB);
            ArrayList arrayListA = C2676x.a(hashSetB, contextClassLoader);
            Collections.sort(arrayListA);
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            Iterator it2 = arrayListA.iterator();
            while (it2.hasNext()) {
                sb3.append((String) it2.next());
            }
            String str = string + sb3.toString();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            String strB = A.b(messageDigest.digest(str.getBytes()));
            String str2 = "tamperingDetectionResult-6.6.71-" + i10;
            SharedPreferences sharedPreferences = context.getSharedPreferences(a0.f26127a, 0);
            String string2 = sharedPreferences.getString(str2, null);
            if (string2 == null) {
                sharedPreferences.edit().putString(str2, strB).apply();
                zEquals = false;
            } else {
                zEquals = true ^ strB.equals(string2);
            }
        } catch (Exception e10) {
            Log.e("Q", "Can not make tampering checks. In this case tampered status considered as 'tampered'", e10);
        }
        return Boolean.valueOf(zEquals);
    }

    @AttrGatheringMethod(attrName = "display_scaled_density", threeDsIndex = "A133")
    private static synchronized String d0(Context context) {
        return String.valueOf((int) a0(context).scaledDensity);
    }

    @AttrGatheringMethod(attrName = "vibrate_on", threeDsIndex = "A122")
    private static String d1(Context context) {
        return Settings.System.getString(context.getContentResolver(), "vibrate_on");
    }

    @AttrGatheringMethod(attrName = "wifi_mac_address", permission = "android.permission.ACCESS_WIFI_STATE", threeDsIndex = "A028")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String d2(Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            return null;
        }
        return h2(context).getConnectionInfo().getMacAddress();
    }

    @AttrGatheringMethod(attrName = "build_version_security_patch", minOSVersion = Build.API_LEVELS.API_23, threeDsIndex = "A064")
    @SuppressLint({"InlinedApi"})
    private static String e(Context context) {
        return android.os.Build.VERSION.SECURITY_PATCH;
    }

    @AttrGatheringMethod(attrName = "platform", threeDsIndex = "C001")
    private static String e0(Context context) {
        return "Android";
    }

    @AttrGatheringMethod(attrName = "animator_duration_scale", minOSVersion = 17, threeDsIndex = "A087")
    private static String e1(Context context) {
        return String.valueOf(Settings.Global.getInt(context.getContentResolver(), "animator_duration_scale", 0));
    }

    @AttrGatheringMethod(attrName = "bt_is_enabled", minOSVersion = 18, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A041")
    @SuppressLint({"MissingPermission"})
    private static Boolean e2(Context context) {
        return Boolean.valueOf(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled());
    }

    @AttrGatheringMethod(attrName = "is_wifi_networks_available_notification_on", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A098")
    private static Boolean f(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "wifi_networks_available_notification_on")));
    }

    @AttrGatheringMethod(attrName = "tm_subscriber_id", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A002")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String f0(Context context) {
        return null;
    }

    @AttrGatheringMethod(attrName = "is_accelerometer_rotation_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A099")
    private static Boolean f1(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "accelerometer_rotation")));
    }

    @AttrGatheringMethod(attrName = "is_text_auto_caps_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A116")
    private static Boolean f2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "auto_caps")));
    }

    @AttrGatheringMethod(attrName = "tm_is_sms_capable", minOSVersion = 21, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A024")
    @SuppressLint({"NewApi"})
    private static Boolean g(Context context) {
        return Boolean.valueOf(c2(context).isSmsCapable());
    }

    @AttrGatheringMethod(attrName = "display_xdpi", threeDsIndex = "A134")
    private static String g0(Context context) {
        return String.valueOf((int) a0(context).xdpi);
    }

    @AttrGatheringMethod(attrName = "sim_specific_carrier_id", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A141")
    private static String g1(Context context) {
        return String.valueOf(c2(context).getSimSpecificCarrierId());
    }

    @AttrGatheringMethod(attrName = "time_12_24", threeDsIndex = "A120")
    private static String g2(Context context) {
        return Settings.System.getString(context.getContentResolver(), "time_12_24");
    }

    @AttrGatheringMethod(attrName = "build_serial", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A053")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String h(Context context) {
        if (android.os.Build.VERSION.SDK_INT > 29) {
            return null;
        }
        return android.os.Build.getSerial();
    }

    @AttrGatheringMethod(attrName = "build_product", threeDsIndex = "A051")
    private static String h0(Context context) {
        return android.os.Build.PRODUCT;
    }

    @AttrGatheringMethod(attrName = "web_view_user_agent", minOSVersion = 17, threeDsIndex = "A137")
    private static String h1(Context context) {
        return WebSettings.getDefaultUserAgent(context);
    }

    private static WifiManager h2(Context context) {
        return (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    @AttrGatheringMethod(attrName = "local_date_time", threeDsIndex = "C017")
    private static String i(Context context) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(System.currentTimeMillis()));
    }

    @AttrGatheringMethod(attrName = "tm_voice_mail_alpha_tag", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A019")
    @SuppressLint({"MissingPermission"})
    private static String i0(Context context) {
        return c2(context).getVoiceMailAlphaTag();
    }

    @AttrGatheringMethod(attrName = "apk_list_hash", returnType = Attribute.ReturnType.LIST, threeDsIndex = "A125")
    private static List<String> i1(Context context) {
        return C0(context);
    }

    @AttrGatheringMethod(attrName = "build_device", threeDsIndex = "A045")
    private static String i2(Context context) {
        return android.os.Build.DEVICE;
    }

    @AttrGatheringMethod(attrName = "tm_is_tty_mode_supported", minOSVersion = Build.API_LEVELS.API_23, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A025")
    @SuppressLint({"NewApi", "MissingPermission"})
    private static Boolean j(Context context) {
        return Boolean.valueOf(android.os.Build.VERSION.SDK_INT >= 28 ? ((TelecomManager) context.getSystemService("telecom")).isTtySupported() : c2(context).isTtyModeSupported());
    }

    @AttrGatheringMethod(attrName = "display_ydpi", threeDsIndex = "A135")
    private static String j0(Context context) {
        return String.valueOf((int) a0(context).ydpi);
    }

    @AttrGatheringMethod(attrName = "is_adb_enabled", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A084")
    private static Boolean j1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "adb_enabled")));
    }

    @AttrGatheringMethod(attrName = "is_text_auto_punctuate_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A117")
    private static Boolean j2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "auto_punctuate")));
    }

    @AttrGatheringMethod(attrName = "build_supported_32_bit_abis", minOSVersion = 21, returnType = Attribute.ReturnType.LIST, threeDsIndex = "A054")
    @SuppressLint({"NewApi"})
    private static List<String> k(Context context) {
        return new ArrayList(Arrays.asList(android.os.Build.SUPPORTED_32_BIT_ABIS));
    }

    @AttrGatheringMethod(attrName = "ringtone", threeDsIndex = "A111")
    private static String k0(Context context) {
        return Settings.System.getString(context.getContentResolver(), "ringtone");
    }

    @AttrGatheringMethod(attrName = "sim_specific_carrier_id_name", minOSVersion = 29, returnType = Attribute.ReturnType.STRING, threeDsIndex = "A142")
    private static String k1(Context context) {
        return String.valueOf(c2(context).getSimCarrierIdName());
    }

    @AttrGatheringMethod(attrName = "time_zone", threeDsIndex = "C006")
    private static String k2(Context context) {
        return String.valueOf((TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000) / 3600);
    }

    @AttrGatheringMethod(attrName = "locale", threeDsIndex = "C005")
    private static String l(Context context) {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    @AttrGatheringMethod(attrName = "tm_voice_mail_number", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A020")
    @SuppressLint({"MissingPermission"})
    private static String l0(Context context) {
        String voiceMailNumber = c2(context).getVoiceMailNumber();
        return voiceMailNumber != null ? A.d(voiceMailNumber) : "";
    }

    @SuppressLint({"MissingPermission"})
    private static WifiInfo l1(Context context) {
        return h2(context).getConnectionInfo();
    }

    @AttrGatheringMethod(attrName = "isb_6ghz_band_supported", minOSVersion = 30, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A146")
    private static Boolean l2(Context context) {
        return Boolean.valueOf(h2(context).is6GHzBandSupported());
    }

    @AttrGatheringMethod(attrName = "tm_is_voice_capable", minOSVersion = Build.API_LEVELS.API_22, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A026")
    @SuppressLint({"NewApi"})
    private static Boolean m(Context context) {
        return Boolean.valueOf(c2(context).isVoiceCapable());
    }

    @AttrGatheringMethod(attrName = "dtmf_tone_type_when_dialing", minOSVersion = Build.API_LEVELS.API_23, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A103")
    @SuppressLint({"InlinedApi"})
    private static Boolean m0(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "dtmf_tone_type")));
    }

    @AttrGatheringMethod(attrName = "application_package_name", threeDsIndex = "C013")
    private static String m1(Context context) {
        String str = a0.f26127a;
        return context.getPackageName();
    }

    @AttrGatheringMethod(attrName = "build_display", threeDsIndex = "A046")
    private static String m2(Context context) {
        return android.os.Build.DISPLAY;
    }

    @AttrGatheringMethod(attrName = "build_supported_64_bit_abis", minOSVersion = 21, returnType = Attribute.ReturnType.LIST, threeDsIndex = "A055")
    @SuppressLint({"NewApi"})
    private static List<String> n(Context context) {
        return new ArrayList(Arrays.asList(android.os.Build.SUPPORTED_64_BIT_ABIS));
    }

    @AttrGatheringMethod(attrName = "rtt_calling_mode", minOSVersion = 28, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A150")
    private static Boolean n0(Context context) {
        return Boolean.valueOf("1".equals(Settings.Secure.getString(context.getContentResolver(), "rtt_calling_mode")));
    }

    @AttrGatheringMethod(attrName = "is_always_finish_activities", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A086")
    private static Boolean n1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "always_finish_activities")));
    }

    @AttrGatheringMethod(attrName = "is_text_auto_replace_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A118")
    private static Boolean n2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "auto_replace")));
    }

    @AttrGatheringMethod(attrName = "location_latitude", permission = "android.permission.ACCESS_FINE_LOCATION", threeDsIndex = "C011")
    private static String o(Context context) {
        Location location = C2662i.a().f26209c;
        if (location == null) {
            return "";
        }
        double latitude = location.getLatitude();
        int i10 = A.f26016a;
        return String.format(Locale.US, "%.3f", Double.valueOf(latitude)).replace(",", ".");
    }

    @AttrGatheringMethod(attrName = "transition_animation_scale", minOSVersion = 17, threeDsIndex = "A094")
    private static String o0(Context context) {
        return String.valueOf(Settings.Global.getInt(context.getContentResolver(), "transition_animation_scale", 0));
    }

    @AttrGatheringMethod(attrName = "sku", minOSVersion = 31, threeDsIndex = "A153")
    @SuppressLint({"NewApi"})
    private static String o1(Context context) {
        return android.os.Build.SKU;
    }

    @AttrGatheringMethod(attrName = "tm_device_id", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A001")
    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static synchronized String o2(Context context) {
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 <= 26) {
            return c2(context).getDeviceId();
        }
        if (i10 > 29) {
            return null;
        }
        if (c2(context).getPhoneType() == 1) {
            return c2(context).getMeid();
        }
        return c2(context).getImei();
    }

    @AttrGatheringMethod(attrName = "tm_is_world_phone", minOSVersion = Build.API_LEVELS.API_23, permission = "android.permission.READ_PHONE_STATE", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A027")
    @SuppressLint({"NewApi"})
    private static Boolean p(Context context) {
        return Boolean.valueOf(c2(context).isWorldPhone());
    }

    @AttrGatheringMethod(attrName = "enabled_accessibility_services", returnType = Attribute.ReturnType.LIST, threeDsIndex = "A073")
    private static List<String> p0(Context context) {
        return new ArrayList(Arrays.asList(Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services").split(":")));
    }

    @AttrGatheringMethod(attrName = "wifi_connection_info_bssid", permission = "android.permission.ACCESS_WIFI_STATE", threeDsIndex = "A029")
    private static String p1(Context context) {
        return l1(context).getBSSID();
    }

    @AttrGatheringMethod(attrName = "debugger", threeDsIndex = "SW04")
    private static Boolean p2(Context context) {
        return Boolean.valueOf(Debug.isDebuggerConnected());
    }

    @AttrGatheringMethod(attrName = "build_tags", threeDsIndex = "A056")
    private static String q(Context context) {
        return android.os.Build.TAGS;
    }

    @AttrGatheringMethod(attrName = "screen_brightness", threeDsIndex = "A112")
    private static String q0(Context context) {
        return String.valueOf(Settings.System.getInt(context.getContentResolver(), "screen_brightness", 0));
    }

    @AttrGatheringMethod(attrName = "apply_ramping_ringer", minOSVersion = 29, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A152")
    private static Boolean q1(Context context) {
        return Boolean.valueOf(android.os.Build.VERSION.SDK_INT >= 33 ? ((AudioManager) context.getSystemService("audio")).isRampingRingerEnabled() : "1.".equals(Settings.Global.getString(context.getContentResolver(), "apply_ramping_ringer")));
    }

    @AttrGatheringMethod(attrName = "build_fingerprint_hash", threeDsIndex = "A047")
    private static String q2(Context context) {
        return A.d(android.os.Build.FINGERPRINT);
    }

    @AttrGatheringMethod(attrName = "location_longitude", permission = "android.permission.ACCESS_FINE_LOCATION", threeDsIndex = "C012")
    private static String r(Context context) {
        Location location = C2662i.a().f26209c;
        if (location == null) {
            return "";
        }
        double longitude = location.getLongitude();
        int i10 = A.f26016a;
        return String.format(Locale.US, "%.3f", Double.valueOf(longitude)).replace(",", ".");
    }

    @AttrGatheringMethod(attrName = "tts_default_pitch", threeDsIndex = "A080")
    private static String r0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "tts_default_pitch");
    }

    @AttrGatheringMethod(attrName = "is_auto_time_enabled", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A088")
    private static Boolean r1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "auto_time")));
    }

    @AttrGatheringMethod(attrName = "is_text_show_password_enabled", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A119")
    private static Boolean r2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "show_password")));
    }

    @AttrGatheringMethod(attrName = "tm_line1_number", permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A005")
    @SuppressLint({"MissingPermission, NewApi"})
    private static String s(Context context) {
        String line1Number = c2(context).getLine1Number();
        int i10 = A.f26016a;
        return !TextUtils.isEmpty(line1Number) ? A.d(line1Number) : "";
    }

    @AttrGatheringMethod(attrName = "enabled_input_methods_hash", returnType = Attribute.ReturnType.LIST, threeDsIndex = "A074")
    private static List<String> s0(Context context) {
        return new ArrayList(Arrays.asList(Settings.Secure.getString(context.getContentResolver(), "enabled_input_methods").split(":")));
    }

    @AttrGatheringMethod(attrName = "soc_manufacturer", minOSVersion = 31, threeDsIndex = "A154")
    @SuppressLint({"NewApi"})
    private static String s1(Context context) {
        return android.os.Build.SOC_MANUFACTURER;
    }

    @AttrGatheringMethod(attrName = "tm_gsm_group_id_level1", minOSVersion = 18, permission = "android.permission.READ_PHONE_STATE", threeDsIndex = "A004")
    @SuppressLint({"MissingPermission, NewApi"})
    private static String s2(Context context) {
        return c2(context).getGroupIdLevel1();
    }

    @AttrGatheringMethod(attrName = "build_time", threeDsIndex = "A057")
    private static String t(Context context) {
        return "1721730487783";
    }

    @AttrGatheringMethod(attrName = "screen_brightness_mode", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A113")
    private static Boolean t0(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "screen_brightness_mode")));
    }

    @AttrGatheringMethod(attrName = "wifi_connection_info_network_id", permission = "android.permission.ACCESS_WIFI_STATE", threeDsIndex = "A031")
    private static String t1(Context context) {
        return String.valueOf(l1(context).getNetworkId());
    }

    @AttrGatheringMethod(attrName = "is_emulator", threeDsIndex = "SW03")
    private static Boolean t2(Context context) {
        return Boolean.valueOf(q0.f26299a);
    }

    @AttrGatheringMethod(attrName = "location_mode", threeDsIndex = "A077")
    private static Integer u(Context context) {
        return android.os.Build.VERSION.SDK_INT >= 28 ? Integer.valueOf(((LocationManager) context.getSystemService("location")).isLocationEnabled() ? 1 : 0) : Integer.valueOf(Settings.Secure.getInt(context.getContentResolver(), "location_mode"));
    }

    @AttrGatheringMethod(attrName = "tts_enabled_plugins", threeDsIndex = "A083")
    private static String u0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "tts_enabled_plugins");
    }

    @AttrGatheringMethod(attrName = "available_locales_count", threeDsIndex = "A130")
    private static String u1(Context context) {
        return String.valueOf(Locale.getAvailableLocales().length);
    }

    @AttrGatheringMethod(attrName = "build_id", threeDsIndex = "A049")
    private static String u2(Context context) {
        return android.os.Build.ID;
    }

    @AttrGatheringMethod(attrName = "tm_mms_user_agent_url", minOSVersion = ConnectionResult.SERVICE_MISSING_PERMISSION, threeDsIndex = "A006")
    @SuppressLint({"NewApi"})
    private static String v(Context context) {
        return c2(context).getMmsUAProfUrl();
    }

    @AttrGatheringMethod(attrName = "end_button_behavior", threeDsIndex = "A105")
    private static String v0(Context context) {
        return Settings.System.getString(context.getContentResolver(), "end_button_behavior");
    }

    @AttrGatheringMethod(attrName = "is_auto_time_zone_enabled", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A089")
    private static Boolean v1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "auto_time_zone")));
    }

    @AttrGatheringMethod(attrName = "is_usb_mass_storage_enabled", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A095")
    private static Boolean v2(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "usb_mass_storage_enabled")));
    }

    @AttrGatheringMethod(attrName = "build_type", threeDsIndex = "A058")
    private static String w(Context context) {
        return android.os.Build.TYPE;
    }

    @AttrGatheringMethod(attrName = "screen_off_timeout", threeDsIndex = "A114")
    private static String w0(Context context) {
        return Settings.System.getString(context.getContentResolver(), "screen_off_timeout");
    }

    @AttrGatheringMethod(attrName = "soc_model", minOSVersion = 31, threeDsIndex = "A155")
    @SuppressLint({"NewApi"})
    private static String w1(Context context) {
        return android.os.Build.SOC_MODEL;
    }

    @AttrGatheringMethod(attrName = "tm_has_icc_card", returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A021")
    private static Boolean w2(Context context) {
        return Boolean.valueOf(c2(context).hasIccCard());
    }

    @AttrGatheringMethod(attrName = "build_manufacturer", threeDsIndex = "A050")
    private static String x(Context context) {
        return android.os.Build.MANUFACTURER;
    }

    @AttrGatheringMethod(attrName = "tts_default_rate", threeDsIndex = "A081")
    private static String x0(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "tts_default_rate");
    }

    @AttrGatheringMethod(attrName = "wifi_connection_info_ssid", permission = "android.permission.ACCESS_WIFI_STATE", threeDsIndex = "A030")
    private static String x1(Context context) {
        return l1(context).getSSID();
    }

    @AttrGatheringMethod(attrName = "invalid_os", threeDsIndex = "SW05")
    private static Boolean x2(Context context) {
        return false;
    }

    @AttrGatheringMethod(attrName = "tm_mms_user_agent", minOSVersion = ConnectionResult.SERVICE_MISSING_PERMISSION, threeDsIndex = "A007")
    @SuppressLint({"NewApi"})
    private static String y(Context context) {
        return c2(context).getMmsUserAgent();
    }

    @AttrGatheringMethod(attrName = "external_storage_state", threeDsIndex = "A129")
    private static String y0(Context context) {
        return Environment.getExternalStorageState();
    }

    @AttrGatheringMethod(attrName = "bluetooth_discoverability", threeDsIndex = "A100")
    private static String y1(Context context) {
        return Settings.System.getString(context.getContentResolver(), "bluetooth_discoverability");
    }

    @AttrGatheringMethod(attrName = "build_version_preview_sdk_int", minOSVersion = Build.API_LEVELS.API_23, threeDsIndex = "A062")
    @SuppressLint({"InlinedApi"})
    private static String y2(Context context) {
        return String.valueOf(android.os.Build.VERSION.PREVIEW_SDK_INT);
    }

    @AttrGatheringMethod(attrName = "build_user", threeDsIndex = "A059")
    private static String z(Context context) {
        return android.os.Build.USER;
    }

    @AttrGatheringMethod(attrName = "screen_resolution", threeDsIndex = "C008")
    @SuppressLint({"ObsoleteSdkInt"})
    private static String z0(Context context) {
        int i10;
        int i11;
        StringBuilder sb2;
        Point point = new Point();
        Display displayR = R(context);
        if (displayR != null) {
            displayR.getRealSize(point);
            i10 = point.x;
            i11 = point.y;
        } else {
            i10 = -1;
            i11 = -1;
        }
        if (i10 > i11) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append("x");
            sb2.append(i11);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("x");
            sb2.append(i10);
        }
        return sb2.toString();
    }

    @AttrGatheringMethod(attrName = "is_data_roaming_1", minOSVersion = 17, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A070")
    private static Boolean z1(Context context) {
        return Boolean.valueOf("1".equals(Settings.Global.getString(context.getContentResolver(), "data_roaming")));
    }

    @AttrGatheringMethod(attrName = "is_vibrate_when_ringing_enabled", minOSVersion = Build.API_LEVELS.API_23, returnType = Attribute.ReturnType.BOOLEAN, threeDsIndex = "A123")
    @SuppressLint({"InlinedApi"})
    private static Boolean z2(Context context) {
        return Boolean.valueOf("1".equals(Settings.System.getString(context.getContentResolver(), "vibrate_when_ringing")));
    }
}

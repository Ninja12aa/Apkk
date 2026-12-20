package com.appsflyer.internal;

import android.content.Context;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.appsflyer.AFLogger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class AFa1bSDK {
    public AFc1fSDK AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    public String AFKeystoreWrapper;
    String valueOf;
    public String values;

    AFa1bSDK() {
    }

    public AFa1bSDK(String str, byte[] bArr, String str2, AFc1fSDK aFc1fSDK) {
        this.values = str;
        this.AFInAppEventType = bArr;
        this.valueOf = str2;
        this.AFInAppEventParameterName = aFc1fSDK;
    }

    static Map<String, String> valueOf(Context context) {
        HashMap hashMap = new HashMap();
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int i10 = context.getResources().getConfiguration().screenLayout & 15;
            hashMap.put("x_px", String.valueOf(displayMetrics.widthPixels));
            hashMap.put("y_px", String.valueOf(displayMetrics.heightPixels));
            hashMap.put("d_dpi", String.valueOf(displayMetrics.densityDpi));
            hashMap.put("size", String.valueOf(i10));
            hashMap.put("xdp", String.valueOf(displayMetrics.xdpi));
            hashMap.put("ydp", String.valueOf(displayMetrics.ydpi));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Couldn't aggregate screen stats: ", th);
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AFa1bSDK.class == obj.getClass()) {
            AFa1bSDK aFa1bSDK = (AFa1bSDK) obj;
            String str = this.valueOf;
            if (str == null ? aFa1bSDK.valueOf != null : !str.equals(aFa1bSDK.valueOf)) {
                return false;
            }
            if (!Arrays.equals(this.AFInAppEventType, aFa1bSDK.AFInAppEventType)) {
                return false;
            }
            String str2 = this.values;
            if (str2 == null ? aFa1bSDK.values != null : !str2.equals(aFa1bSDK.values)) {
                return false;
            }
            String str3 = this.AFKeystoreWrapper;
            if (str3 == null ? aFa1bSDK.AFKeystoreWrapper != null : !str3.equals(aFa1bSDK.AFKeystoreWrapper)) {
                return false;
            }
            if (this.AFInAppEventParameterName == aFa1bSDK.AFInAppEventParameterName) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.valueOf;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + Arrays.hashCode(this.AFInAppEventType)) * 31;
        String str2 = this.values;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.AFKeystoreWrapper;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        AFc1fSDK aFc1fSDK = this.AFInAppEventParameterName;
        return hashCode3 + (aFc1fSDK != null ? aFc1fSDK.hashCode() : 0);
    }

    public AFa1bSDK(char[] cArr) {
        Scanner scanner = new Scanner(new String(cArr));
        int i10 = 0;
        int i11 = 0;
        while (scanner.hasNextLine()) {
            String nextLine = scanner.nextLine();
            if (nextLine.startsWith("url=")) {
                this.values = nextLine.substring(4).trim();
            } else if (nextLine.startsWith("version=")) {
                this.valueOf = nextLine.substring(8).trim();
                Matcher matcher = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$").matcher(this.valueOf);
                if (matcher.matches()) {
                    i10 = Integer.parseInt(matcher.group(1));
                    i11 = Integer.parseInt(matcher.group(2));
                }
            } else if (nextLine.startsWith("data=")) {
                String trim = nextLine.substring(5).trim();
                this.AFInAppEventType = (i10 > 4 || i11 >= 11) ? Base64.decode(trim, 2) : trim.getBytes();
            } else if (nextLine.startsWith("type=")) {
                String trim2 = nextLine.substring(5).trim();
                try {
                    this.AFInAppEventParameterName = AFc1fSDK.valueOf(trim2);
                } catch (Exception e10) {
                    AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(String.valueOf(trim2)), e10);
                }
            }
        }
        scanner.close();
    }

    public final byte[] valueOf() {
        return this.AFInAppEventType;
    }
}

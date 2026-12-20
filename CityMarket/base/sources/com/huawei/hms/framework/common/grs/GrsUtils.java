package com.huawei.hms.framework.common.grs;

import B.l;
import android.support.v4.media.session.c;
import com.huawei.hms.framework.common.StringUtils;
import com.medallia.digital.mobilesdk.W0;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class GrsUtils {
    public static String fixResult(String[] strArr, String str) {
        if (strArr.length <= 2) {
            return str;
        }
        if (str.endsWith(W0.f24417c)) {
            StringBuilder sbN = c.n(str);
            sbN.append(strArr[2]);
            return sbN.toString();
        }
        StringBuilder sbL = l.l(str, W0.f24417c);
        sbL.append(strArr[2]);
        return sbL.toString();
    }

    public static boolean isGRSSchema(String str) {
        return str != null && str.startsWith("grs://");
    }

    public static String[] parseGRSSchema(String str) {
        String[] strArrSplit = StringUtils.substring(str, str.toLowerCase(Locale.ENGLISH).indexOf("grs://") + 6).split(W0.f24417c, 3);
        return strArrSplit.length == 1 ? new String[]{strArrSplit[0], "ROOT"} : strArrSplit;
    }

    public static String[] parseParams(String str) {
        if (str.endsWith(W0.f24417c)) {
            str = StringUtils.substring(str, str.indexOf("grs://"), str.length() - 1);
        }
        return parseGRSSchema(str);
    }
}

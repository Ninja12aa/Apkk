package com.huawei.location.lite.common.util;

import com.huawei.secure.android.common.util.SafeString;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes5.dex */
public class CanonicalQueryString {
    private static final int INIT_BUFFER_SIZE = 128;
    private static final String PARAMETER_EQ = "=";
    private static final String PARAMETER_SEP = "&";
    private SortedMap<String, String> params = new TreeMap();

    public CanonicalQueryString(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        for (String str2 : str.split("&")) {
            int indexOf = str2.indexOf("=");
            if (indexOf != -1) {
                this.params.put(SafeString.substring(str2, 0, indexOf), SafeString.substring(str2, indexOf + 1));
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        for (String str : this.params.keySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            String str2 = this.params.get(str);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
        }
        return sb.toString();
    }
}

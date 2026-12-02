package com.nimbusds.jose.util;

import com.nimbusds.jose.shaded.json.JSONObject;

/* loaded from: classes5.dex */
public class JSONStringUtils {
    public static String toJSONString(String str) {
        return "\"" + JSONObject.escape(str) + "\"";
    }

    private JSONStringUtils() {
    }
}

package com.huawei.wisesecurity.kfs.interceptors;

import android.text.TextUtils;
import com.huawei.wisesecurity.kfs.exception.ParamException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes5.dex */
public class ArgumentChecker {
    private ArgumentChecker() {
    }

    public static void checkHeaderValue(String str) throws ParamException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (char c : str.toCharArray()) {
            if ((c <= 31 && c != '\t') || c >= 127) {
                throw new ParamException("Unexpected char in header value");
            }
        }
    }

    public static void checkHeaderValue(Map<String, String> map) throws ParamException {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            checkHeaderValue(it.next().getValue());
        }
    }

    public static <T> void checkNonNull(T t) throws ParamException {
        if (t == null) {
            throw new ParamException("Null reference");
        }
    }
}

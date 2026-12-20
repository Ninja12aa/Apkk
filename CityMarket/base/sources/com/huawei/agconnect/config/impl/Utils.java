package com.huawei.agconnect.config.impl;

import com.huawei.agconnect.AGCRoutePolicy;
import com.medallia.digital.mobilesdk.W0;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public final class Utils {
    public static String a(String str) {
        int i10 = 0;
        if (str.length() > 0) {
            while (str.charAt(i10) == '/') {
                i10++;
            }
        }
        return W0.f24417c + str.substring(i10);
    }

    public static AGCRoutePolicy b(String str, String str2) {
        if (str == null) {
            if (str2 != null) {
                if (str2.contains("connect-drcn")) {
                    return AGCRoutePolicy.f22453c;
                }
                if (str2.contains("connect-dre")) {
                    return AGCRoutePolicy.f22454d;
                }
                if (str2.contains("connect-drru")) {
                    return AGCRoutePolicy.f22455e;
                }
                if (str2.contains("connect-dra")) {
                    return AGCRoutePolicy.f22456f;
                }
            }
            return AGCRoutePolicy.f22452b;
        }
        switch (str) {
            case "CN":
                return AGCRoutePolicy.f22453c;
            case "DE":
                return AGCRoutePolicy.f22454d;
            case "RU":
                return AGCRoutePolicy.f22455e;
            case "SG":
                return AGCRoutePolicy.f22456f;
            default:
                return AGCRoutePolicy.f22452b;
        }
    }

    public static String c(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(inputStream, "UTF-8");
        char[] cArr = new char[4096];
        while (true) {
            int i10 = inputStreamReader.read(cArr);
            if (-1 == i10) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i10);
        }
    }
}

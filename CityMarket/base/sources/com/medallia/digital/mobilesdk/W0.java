package com.medallia.digital.mobilesdk;

import android.webkit.URLUtil;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24415a = "file://";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f24416b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f24417c = "/";

    public static String a(String str) {
        String host;
        try {
            if (!URLUtil.isValidUrl(str) || (host = new URL(str).getHost()) == null) {
                return str;
            }
            return host.startsWith("www.") ? host.substring(4) : host;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return str;
        }
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(f24417c);
        return str.equals(sb2.toString());
    }

    public static boolean a(String str, boolean z10, ArrayList<String> arrayList, String str2, FormTriggerType formTriggerType) {
        if (str.startsWith(f24415a)) {
            return false;
        }
        if (z10) {
            return true;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Broadcasts.e.a(Broadcasts.e.a.formLinkSelected, str2, formTriggerType, str);
            return false;
        }
        String strA = a(str);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = arrayList.get(i10);
            i10++;
            String str4 = str3;
            if (a(str, str4) || strA.endsWith(str4)) {
                Broadcasts.e.a(Broadcasts.e.a.formLinkSelected, str2, formTriggerType, str);
                return false;
            }
        }
        return true;
    }
}

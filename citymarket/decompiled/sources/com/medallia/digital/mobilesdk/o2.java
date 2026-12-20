package com.medallia.digital.mobilesdk;

import android.webkit.URLUtil;
import com.medallia.digital.mobilesdk.Broadcasts;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
final class o2 {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23976a = "file://";

    /* renamed from: b, reason: collision with root package name */
    private static final int f23977b = 4;

    /* renamed from: c, reason: collision with root package name */
    public static final String f23978c = "/";

    o2() {
    }

    protected static String a(String str) {
        String host;
        try {
            if (URLUtil.isValidUrl(str) && (host = new URL(str).getHost()) != null) {
                return host.startsWith("www.") ? host.substring(4) : host;
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return str;
    }

    private static boolean a(String str, String str2) {
        if (!str.equals(str2)) {
            if (!str.equals(str2 + f23978c)) {
                return false;
            }
        }
        return true;
    }

    protected static boolean a(String str, boolean z10, ArrayList<String> arrayList, String str2, FormTriggerType formTriggerType) {
        if (str.startsWith(f23976a)) {
            return false;
        }
        if (z10) {
            return true;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            String a10 = a(str);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!a(str, next) && !a10.endsWith(next)) {
                }
            }
            return true;
        }
        Broadcasts.d.a(Broadcasts.d.a.formLinkSelected, str2, formTriggerType, str);
        return false;
    }
}

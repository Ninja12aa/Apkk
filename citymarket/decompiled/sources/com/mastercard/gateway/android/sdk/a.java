package com.mastercard.gateway.android.sdk;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
class a implements l {
    a() {
    }

    @Override // com.mastercard.gateway.android.sdk.l
    public void a(HttpsURLConnection httpsURLConnection, String str) {
        String str2 = "REQUEST: " + httpsURLConnection.getRequestMethod() + " " + httpsURLConnection.getURL().toString();
        if (str != null) {
            str2 = str2 + "\n-- Data: " + str;
        }
        Map<String, List<String>> requestProperties = httpsURLConnection.getRequestProperties();
        for (String str3 : requestProperties.keySet()) {
            Iterator<String> it = requestProperties.get(str3).iterator();
            while (it.hasNext()) {
                str2 = str2 + "\n-- " + str3 + ": " + it.next();
            }
        }
        String[] split = str2.split(IOUtils.LINE_SEPARATOR_UNIX);
        for (String str4 : split) {
            c(str4);
        }
    }

    @Override // com.mastercard.gateway.android.sdk.l
    public void b(HttpsURLConnection httpsURLConnection, String str) {
        Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
        String str2 = "RESPONSE: ";
        int i10 = 0;
        for (String str3 : headerFields.keySet()) {
            for (String str4 : headerFields.get(str3)) {
                if (i10 == 0 && str3 == null) {
                    str2 = str2 + str4;
                    if (str != null && str.length() > 0) {
                        str2 = str2 + "\n-- Data: " + str;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str2);
                    sb2.append("\n-- ");
                    sb2.append(str3 == null ? "" : str3 + ": ");
                    sb2.append(str4);
                    str2 = sb2.toString();
                }
                i10++;
            }
        }
        for (String str5 : (str2 + "\n-- Cipher Suite: " + httpsURLConnection.getCipherSuite()).split(IOUtils.LINE_SEPARATOR_UNIX)) {
            c(str5);
        }
    }

    public void c(String str) {
        Log.d(Gateway.class.getSimpleName(), str);
    }
}

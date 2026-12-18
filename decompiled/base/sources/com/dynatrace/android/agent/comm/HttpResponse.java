package com.dynatrace.android.agent.comm;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpResponse {
    public final String body;
    public final Map headers;
    public final int responseCode;
    public final String responseMessage;

    public HttpResponse(int i, String str, String str2, Map<String, List<String>> map) {
        this.responseCode = i;
        this.responseMessage = str;
        this.body = str2;
        this.headers = map;
    }

    public boolean isSuccessful() {
        int i = this.responseCode;
        return i >= 200 && i <= 299;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            HttpResponse httpResponse = (HttpResponse) obj;
            if (this.responseCode != httpResponse.responseCode) {
                return false;
            }
            String str = this.responseMessage;
            if (str == null ? httpResponse.responseMessage != null : !str.equals(httpResponse.responseMessage)) {
                return false;
            }
            String str2 = this.body;
            if (str2 != null) {
                return str2.equals(httpResponse.body);
            }
            if (httpResponse.body == null) {
                return true;
            }
        }
        return false;
    }
}

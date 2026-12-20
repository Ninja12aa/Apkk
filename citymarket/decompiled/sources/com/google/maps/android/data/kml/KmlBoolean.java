package com.google.maps.android.data.kml;

import com.genexus.android.websockets.WebSocketClient;

/* loaded from: classes2.dex */
public class KmlBoolean {
    public static boolean parseBoolean(String str) {
        return WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED.equals(str) || "true".equals(str);
    }
}

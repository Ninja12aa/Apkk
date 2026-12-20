package com.genexus.android.websockets;

import com.genexus.android.websockets.e;
import u3.g0;

/* loaded from: classes.dex */
public class WebSocketAPIOffline {

    /* renamed from: a, reason: collision with root package name */
    private static e f7788a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7789a;

        static {
            int[] iArr = new int[e.a.values().length];
            f7789a = iArr;
            try {
                iArr[e.a.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7789a[e.a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static void a() {
        if (b()) {
            return;
        }
        f7788a = f.a();
    }

    private static boolean b() {
        return f7788a != null;
    }

    public static void close() {
        a();
        f7788a.l();
    }

    public static void open(String str) {
        a();
        f7788a.k();
        boolean j10 = f7788a.j(str);
        g0.f34465j.b("WebSocket connection open: " + j10);
    }

    public static void send(String str) {
        a();
        f7788a.p(str);
    }

    public static int status() {
        String str;
        a();
        int i10 = a.f7789a[f7788a.m().ordinal()];
        if (i10 == 1) {
            str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Invalid Connection Status value");
            }
            str = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
        }
        return Integer.parseInt(str);
    }
}

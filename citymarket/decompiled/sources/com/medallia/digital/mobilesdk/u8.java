package com.medallia.digital.mobilesdk;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes3.dex */
final class u8 {

    /* renamed from: a, reason: collision with root package name */
    static final int f24477a = 1024;

    u8() {
    }

    static ByteArrayOutputStream a(InputStream inputStream) {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    static boolean b() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g4.c().b().getSystemService("connectivity");
            if (connectivityManager == null) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return true;
        }
    }

    static boolean a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g4.c().b().getSystemService("connectivity");
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(0).isConnected();
            }
            return false;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return false;
        }
    }
}

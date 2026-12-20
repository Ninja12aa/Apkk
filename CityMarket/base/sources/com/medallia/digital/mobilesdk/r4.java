package com.medallia.digital.mobilesdk;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.datastore.preferences.protobuf.C1443e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f25271a = 1024;

    public static ByteArrayOutputStream a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static <T extends Serializable> T a(Intent intent, String str, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (T) intent.getSerializableExtra(str, cls);
        }
        try {
            return cls.cast(intent.getSerializableExtra(str));
        } catch (ClassCastException e10) {
            StringBuilder sbQ = C1443e.q("Unexpected type for extra ", str, ": ");
            sbQ.append(e10.getMessage());
            J1.c(sbQ.toString());
            return null;
        }
    }

    public static boolean a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) S1.c().b().getSystemService("connectivity");
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(0).isConnected();
            }
            return false;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return false;
        }
    }

    public static boolean b() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) S1.c().b().getSystemService("connectivity");
            if (connectivityManager == null) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return true;
        }
    }
}

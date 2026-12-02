package com.huawei.location.lite.common.util;

import com.huawei.location.lite.common.log.LogLocation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLDecoder;

/* loaded from: classes5.dex */
public class HttpUtils {
    private static final int BUFF_SIZE = 4096;
    private static final String TAG = "HttpUtils";
    private static final String UTF8_CHARSET = "UTF-8";

    private static void copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public static byte[] toByteArray(InputStream inputStream) {
        try {
            if (inputStream == null) {
                return new byte[0];
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    copy(inputStream, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        LogLocation.e(TAG, "toByteArray close error");
                    }
                    return byteArray;
                } finally {
                }
            } catch (IOException unused2) {
                LogLocation.d(TAG, "toByteArray error");
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                    LogLocation.e(TAG, "toByteArray close error");
                }
                return new byte[0];
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException unused4) {
                LogLocation.e(TAG, "toByteArray close error");
            }
            throw th;
        }
    }

    public static String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }
}

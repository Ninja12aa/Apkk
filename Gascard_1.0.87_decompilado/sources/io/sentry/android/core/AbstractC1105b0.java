package io.sentry.android.core;

import O2.S6;
import android.content.Context;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1105b0 {

    /* renamed from: a, reason: collision with root package name */
    public static String f9085a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f9086b = Charset.forName("UTF-8");

    /* renamed from: c, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9087c = new Object();

    public static String a(Context context) {
        AutoClosableReentrantLock autoClosableReentrantLock = f9087c;
        autoClosableReentrantLock.a();
        try {
            if (f9085a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    boolean exists = file.exists();
                    Charset charset = f9086b;
                    if (!exists) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            String a6 = S6.a();
                            fileOutputStream.write(a6.getBytes(charset));
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            f9085a = a6;
                            autoClosableReentrantLock.close();
                            return a6;
                        } finally {
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        byte[] bArr = new byte[(int) randomAccessFile.length()];
                        randomAccessFile.readFully(bArr);
                        String str = new String(bArr, charset);
                        randomAccessFile.close();
                        f9085a = str;
                    } finally {
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            String str2 = f9085a;
            autoClosableReentrantLock.close();
            return str2;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}

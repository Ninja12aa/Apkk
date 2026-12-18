package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class f0 implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final URL f11053b;

    /* renamed from: e, reason: collision with root package name */
    private com.google.android.gms.tasks.c f11054e;

    /* renamed from: f, reason: collision with root package name */
    private volatile InputStream f11055f;

    private f0(URL url) {
        this.f11053b = url;
    }

    private byte[] c() {
        URLConnection openConnection = this.f11053b.openConnection();
        if (openConnection.getContentLength() <= 1048576) {
            InputStream inputStream = openConnection.getInputStream();
            try {
                this.f11055f = inputStream;
                byte[] b7 = i2.k.b(i2.k.a(inputStream, 1048577L));
                if (inputStream != null) {
                    inputStream.close();
                }
                if (Log.isLoggable("FirebaseMessaging", 2)) {
                    new StringBuilder(String.valueOf(this.f11053b).length() + 34);
                    int length = b7.length;
                }
                if (b7.length <= 1048576) {
                    return b7;
                }
                throw new IOException("Image exceeds max size of 1048576");
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        throw new IOException("Content-Length exceeds max size of 1048576");
    }

    public static f0 j(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new f0(new URL(str));
        } catch (MalformedURLException unused) {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                str2 = "Not downloading image, bad URL: ".concat(valueOf);
            } else {
                str2 = new String("Not downloading image, bad URL: ");
            }
            Log.w("FirebaseMessaging", str2);
            return null;
        }
    }

    public Bitmap b() {
        Log.i("FirebaseMessaging", "Starting download of: ".concat(String.valueOf(this.f11053b)));
        byte[] c7 = c();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c7, 0, c7.length);
        if (decodeByteArray != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                "Successfully downloaded image: ".concat(String.valueOf(this.f11053b));
            }
            return decodeByteArray;
        }
        throw new IOException("Failed to decode image: ".concat(String.valueOf(this.f11053b)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            i2.l.a(this.f11055f);
        } catch (NullPointerException e6) {
            Log.e("FirebaseMessaging", "Failed to close the image download stream.", e6);
        }
    }

    public com.google.android.gms.tasks.c m() {
        return (com.google.android.gms.tasks.c) t1.e.m(this.f11054e);
    }

    public void y(Executor executor) {
        this.f11054e = com.google.android.gms.tasks.f.c(executor, new Callable() { // from class: com.google.firebase.messaging.e0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f0.this.b();
            }
        });
    }
}

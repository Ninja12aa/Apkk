package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final URL f8141b;

    /* renamed from: e, reason: collision with root package name */
    private final String f8142e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ c7 f8143f;

    /* renamed from: g, reason: collision with root package name */
    private final t4 f8144g;

    public b7(c7 c7Var, String str, URL url, byte[] bArr, Map map, t4 t4Var, byte[] bArr2) {
        this.f8143f = c7Var;
        t1.e.g(str);
        t1.e.m(url);
        t1.e.m(t4Var);
        this.f8141b = url;
        this.f8144g = t4Var;
        this.f8142e = str;
    }

    private final void b(final int i6, final Exception exc, final byte[] bArr, final Map map) {
        this.f8143f.f8546a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.a7
            @Override // java.lang.Runnable
            public final void run() {
                b7.this.a(i6, exc, bArr, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(int i6, Exception exc, byte[] bArr, Map map) {
        t4 t4Var = this.f8144g;
        t4Var.f8658a.h(this.f8142e, i6, exc, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.measurement.internal.b7] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i6;
        Throwable th;
        HttpURLConnection httpURLConnection;
        ?? r42;
        IOException e6;
        ?? r43;
        InputStream inputStream;
        this.f8143f.g();
        try {
            c7 c7Var = this.f8143f;
            URLConnection openConnection = this.f8141b.openConnection();
            if (openConnection instanceof HttpURLConnection) {
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setDefaultUseCaches(false);
                c7Var.f8546a.z();
                r42 = 60000;
                r43 = 60000;
                httpURLConnection.setConnectTimeout(60000);
                c7Var.f8546a.z();
                httpURLConnection.setReadTimeout(61000);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoInput(true);
                try {
                    i6 = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read > 0) {
                                            byteArrayOutputStream.write(bArr, 0, read);
                                        } else {
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            b(i6, null, byteArray, headerFields);
                                            return;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        } catch (IOException e7) {
                            e6 = e7;
                            r43 = 0;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            b(i6, e6, null, r43);
                        } catch (Throwable th4) {
                            th = th4;
                            r42 = 0;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            b(i6, null, null, r42);
                            throw th;
                        }
                    } catch (IOException e8) {
                        e6 = e8;
                        if (httpURLConnection != null) {
                        }
                        b(i6, e6, null, r43);
                    } catch (Throwable th5) {
                        th = th5;
                        if (httpURLConnection != null) {
                        }
                        b(i6, null, null, r42);
                        throw th;
                    }
                } catch (IOException e9) {
                    i6 = 0;
                    e6 = e9;
                } catch (Throwable th6) {
                    i6 = 0;
                    th = th6;
                }
            } else {
                throw new IOException("Failed to obtain HTTP connection");
            }
        } catch (IOException e10) {
            i6 = 0;
            e6 = e10;
            httpURLConnection = null;
            r43 = 0;
        } catch (Throwable th7) {
            i6 = 0;
            th = th7;
            httpURLConnection = null;
            r42 = 0;
        }
    }
}

package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final URL f8569b;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f8570e;

    /* renamed from: f, reason: collision with root package name */
    private final zzeq f8571f;

    /* renamed from: g, reason: collision with root package name */
    private final String f8572g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f8573h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ r3 f8574i;

    public q3(r3 r3Var, String str, URL url, byte[] bArr, Map map, zzeq zzeqVar) {
        this.f8574i = r3Var;
        t1.e.g(str);
        t1.e.m(url);
        t1.e.m(zzeqVar);
        this.f8569b = url;
        this.f8570e = bArr;
        this.f8571f = zzeqVar;
        this.f8572g = str;
        this.f8573h = map;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0108: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:265), block:B:80:0x0106 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x010b: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:268), block:B:78:0x010a */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i6;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException iOException;
        int i7;
        Map map2;
        Throwable th;
        int responseCode;
        Map map3;
        Map map4;
        InputStream inputStream;
        this.f8574i.g();
        OutputStream outputStream = null;
        try {
            r3 r3Var = this.f8574i;
            URLConnection openConnection = this.f8569b.openConnection();
            if (openConnection instanceof HttpURLConnection) {
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setDefaultUseCaches(false);
                r3Var.f8546a.z();
                httpURLConnection.setConnectTimeout(60000);
                r3Var.f8546a.z();
                httpURLConnection.setReadTimeout(61000);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoInput(true);
                try {
                    Map map5 = this.f8573h;
                    if (map5 != null) {
                        for (Map.Entry entry : map5.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    if (this.f8570e != null) {
                        byte[] O = this.f8574i.f8317b.g0().O(this.f8570e);
                        k3 v6 = this.f8574i.f8546a.b().v();
                        int length = O.length;
                        v6.b("Uploading data. size", Integer.valueOf(length));
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnection.setFixedLengthStreamingMode(length);
                        httpURLConnection.connect();
                        OutputStream outputStream2 = httpURLConnection.getOutputStream();
                        try {
                            outputStream2.write(O);
                            outputStream2.close();
                        } catch (IOException e6) {
                            iOException = e6;
                            i7 = 0;
                            map2 = null;
                            outputStream = outputStream2;
                            if (outputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i7, iOException, null, map2, null));
                        } catch (Throwable th2) {
                            th = th2;
                            map = null;
                            outputStream = outputStream2;
                            i6 = 0;
                            th = th;
                            if (outputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i6, null, null, map, null));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnection.getResponseCode();
                } catch (IOException e7) {
                    iOException = e7;
                    i7 = 0;
                    map2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    i6 = 0;
                    map = null;
                }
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
                                        this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, responseCode, null, byteArray, headerFields, null));
                                        return;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        map2 = null;
                        i7 = responseCode;
                        iOException = e;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e9) {
                                this.f8574i.f8546a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f8572g), e9);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i7, iOException, null, map2, null));
                    } catch (Throwable th6) {
                        th = th6;
                        map = null;
                        i6 = responseCode;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e10) {
                                this.f8574i.f8546a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f8572g), e10);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i6, null, null, map, null));
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                    i7 = responseCode;
                    map2 = map4;
                    iOException = e;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i7, iOException, null, map2, null));
                } catch (Throwable th7) {
                    th = th7;
                    i6 = responseCode;
                    map = map3;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    this.f8574i.f8546a.a().z(new p3(this.f8572g, this.f8571f, i6, null, null, map, null));
                    throw th;
                }
            } else {
                throw new IOException("Failed to obtain HTTP connection");
            }
        } catch (IOException e12) {
            iOException = e12;
            i7 = 0;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th8) {
            th = th8;
            i6 = 0;
            httpURLConnection = null;
            map = null;
        }
    }
}

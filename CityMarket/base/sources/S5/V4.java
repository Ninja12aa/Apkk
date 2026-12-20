package S5;

import com.google.android.gms.internal.measurement.V6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f7125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T4 f7127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W4 f7130f;

    public V4(W4 w10, String str, URL url, byte[] bArr, Map map, T4 t10) {
        Objects.requireNonNull(w10);
        this.f7130f = w10;
        C3247p.e(str);
        C3247p.h(url);
        C3247p.h(t10);
        this.f7125a = url;
        this.f7126b = bArr;
        this.f7127c = t10;
        this.f7128d = str;
        this.f7129e = map;
    }

    public final void a(final int i10, final IOException iOException, final byte[] bArr, final Map map) {
        V6 v10 = this.f7130f.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new Runnable() { // from class: S5.U4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f7111a.f7127c.a(i10, iOException, bArr);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:92:0x016d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.OutputStream] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        ?? r10;
        IOException e10;
        ?? r11;
        InputStream inputStream;
        byte[] bArr;
        String str = this.f7128d;
        W4 w10 = this.f7130f;
        C1178s3 c1178s3 = w10.f7124a;
        C1178s3 c1178s4 = w10.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.l();
        int i10 = 0;
        Map<String, List<String>> map = null;
        try {
            URLConnection uRLConnectionOpenConnection = this.f7125a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            c1178s4.getClass();
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                try {
                    Map map2 = this.f7129e;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    byte[] bArr2 = this.f7126b;
                    if (bArr2 != null) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr2);
                            gZIPOutputStream.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            N2 n10 = c1178s4.f7580f;
                            C1178s3.m(n10);
                            L2 l9 = n10.f7003n;
                            int length = byteArray.length;
                            l9.b(Integer.valueOf(length), "Uploading data. size");
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            httpURLConnection.connect();
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(byteArray);
                                outputStream.close();
                            } catch (IOException e11) {
                                e10 = e11;
                                map = null;
                                r11 = outputStream;
                                if (r11 != 0) {
                                    try {
                                        r11.close();
                                    } catch (IOException e12) {
                                        N2 n11 = c1178s4.f7580f;
                                        C1178s3.m(n11);
                                        n11.f6995f.c(N2.p(str), e12, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                a(i10, e10, null, map);
                            } catch (Throwable th2) {
                                th = th2;
                                map = null;
                                r10 = outputStream;
                                if (r10 != 0) {
                                    try {
                                        r10.close();
                                    } catch (IOException e13) {
                                        N2 n12 = c1178s4.f7580f;
                                        C1178s3.m(n12);
                                        n12.f6995f.c(N2.p(str), e13, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                a(i10, null, null, map);
                                throw th;
                            }
                        } catch (IOException e14) {
                            N2 n13 = c1178s4.f7580f;
                            C1178s3.m(n13);
                            n13.f6995f.b(e14, "Failed to gzip post request content");
                            throw e14;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            if (responseCode == 204) {
                                bArr = W4.f7140c;
                                responseCode = 204;
                            } else {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    inputStream = httpURLConnection.getInputStream();
                                    try {
                                        byte[] bArr3 = new byte[1024];
                                        while (true) {
                                            int i11 = inputStream.read(bArr3);
                                            if (i11 <= 0) {
                                                break;
                                            } else {
                                                byteArrayOutputStream2.write(bArr3, 0, i11);
                                            }
                                        }
                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                        inputStream.close();
                                        bArr = byteArray2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = null;
                                }
                            }
                            httpURLConnection.disconnect();
                            a(responseCode, null, bArr, headerFields);
                        } catch (IOException e15) {
                            map = headerFields;
                            e10 = e15;
                            i10 = responseCode;
                            r11 = 0;
                            if (r11 != 0) {
                                r11.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            a(i10, e10, null, map);
                        } catch (Throwable th5) {
                            map = headerFields;
                            th = th5;
                            i10 = responseCode;
                            r10 = 0;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            a(i10, null, null, map);
                            throw th;
                        }
                    } catch (IOException e16) {
                        e10 = e16;
                        i10 = responseCode;
                        r11 = map;
                        if (r11 != 0) {
                            r11.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(i10, e10, null, map);
                    } catch (Throwable th6) {
                        th = th6;
                        i10 = responseCode;
                        r10 = map;
                        if (r10 != 0) {
                            r10.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(i10, null, null, map);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (IOException e17) {
                e10 = e17;
            }
        } catch (IOException e18) {
            e10 = e18;
            httpURLConnection = null;
            r11 = 0;
            map = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            r10 = 0;
            map = null;
        }
    }
}

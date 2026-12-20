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
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f7052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P2 f7054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f7057f;

    public R2(S2 s10, String str, URL url, byte[] bArr, Map map, P2 p10) {
        Objects.requireNonNull(s10);
        this.f7057f = s10;
        C3247p.e(str);
        C3247p.h(url);
        C3247p.h(p10);
        this.f7052a = url;
        this.f7053b = bArr;
        this.f7054c = p10;
        this.f7055d = str;
        this.f7056e = map;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00d2 A[EDGE_INSN: B:101:0x00d2->B:37:0x00d2 BREAK  A[LOOP:1: B:32:0x00c6->B:34:0x00cc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc A[Catch: all -> 0x00d0, LOOP:1: B:32:0x00c6->B:34:0x00cc, LOOP_END, TryCatch #5 {all -> 0x00d0, blocks: (B:31:0x00c4, B:32:0x00c6, B:34:0x00cc, B:37:0x00d2), top: B:85:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:83:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00fe: MOVE (r11 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:51:0x00fd */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0101: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:52:0x0100 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i10;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException iOException;
        int responseCode;
        Map map2;
        Q2 q10;
        V6 v10;
        Map map3;
        Map map4;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i11;
        String str = this.f7055d;
        S2 s10 = this.f7057f;
        C1178s3 c1178s3 = s10.f7124a;
        C1178s3 c1178s4 = s10.f7124a;
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.l();
        OutputStream outputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = this.f7052a.openConnection();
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
                Map map5 = this.f7056e;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                byte[] bArr2 = this.f7053b;
                if (bArr2 != null) {
                    t6 t6Var = s10.f7088b.f7511g;
                    p6.V(t6Var);
                    byte[] bArrS = t6Var.S(bArr2);
                    N2 n10 = c1178s4.f7580f;
                    C1178s3.m(n10);
                    L2 l9 = n10.f7003n;
                    int length = bArrS.length;
                    l9.b(Integer.valueOf(length), "Uploading data. size");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrS);
                        outputStream2.close();
                        responseCode = httpURLConnection.getResponseCode();
                        try {
                            try {
                                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    inputStream = httpURLConnection.getInputStream();
                                    try {
                                        bArr = new byte[1024];
                                        while (true) {
                                            i11 = inputStream.read(bArr);
                                            if (i11 > 0) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i11);
                                            }
                                        }
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        v10 = c1178s4.f7581g;
                                        C1178s3.m(v10);
                                        q10 = new Q2(this.f7055d, this.f7054c, responseCode, null, byteArray, headerFields, null);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = null;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                map2 = null;
                                iOException = e;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e11) {
                                        N2 n11 = c1178s4.f7580f;
                                        C1178s3.m(n11);
                                        n11.f6995f.c(N2.p(str), e11, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                v10 = c1178s4.f7581g;
                                C1178s3.m(v10);
                                q10 = new Q2(this.f7055d, this.f7054c, responseCode, iOException, null, map2, null);
                            } catch (Throwable th3) {
                                th = th3;
                                map = null;
                                i10 = responseCode;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e12) {
                                        N2 n12 = c1178s4.f7580f;
                                        C1178s3.m(n12);
                                        n12.f6995f.c(N2.p(str), e12, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                V6 v12 = c1178s4.f7581g;
                                C1178s3.m(v12);
                                v12.q(new Q2(this.f7055d, this.f7054c, i10, null, null, map, null));
                                throw th;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            map2 = map4;
                            iOException = e;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            v10 = c1178s4.f7581g;
                            C1178s3.m(v10);
                            q10 = new Q2(this.f7055d, this.f7054c, responseCode, iOException, null, map2, null);
                        } catch (Throwable th4) {
                            th = th4;
                            i10 = responseCode;
                            map = map3;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            V6 v13 = c1178s4.f7581g;
                            C1178s3.m(v13);
                            v13.q(new Q2(this.f7055d, this.f7054c, i10, null, null, map, null));
                            throw th;
                        }
                    } catch (IOException e14) {
                        iOException = e14;
                        responseCode = 0;
                        map2 = null;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        v10 = c1178s4.f7581g;
                        C1178s3.m(v10);
                        q10 = new Q2(this.f7055d, this.f7054c, responseCode, iOException, null, map2, null);
                        v10.q(q10);
                    } catch (Throwable th5) {
                        th = th5;
                        i10 = 0;
                        map = null;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        V6 v14 = c1178s4.f7581g;
                        C1178s3.m(v14);
                        v14.q(new Q2(this.f7055d, this.f7054c, i10, null, null, map, null));
                        throw th;
                    }
                } else {
                    responseCode = httpURLConnection.getResponseCode();
                    Map<String, List<String>> headerFields2 = httpURLConnection.getHeaderFields();
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    inputStream = httpURLConnection.getInputStream();
                    bArr = new byte[1024];
                    while (true) {
                        i11 = inputStream.read(bArr);
                        if (i11 > 0) {
                            break;
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                    byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    httpURLConnection.disconnect();
                    v10 = c1178s4.f7581g;
                    C1178s3.m(v10);
                    q10 = new Q2(this.f7055d, this.f7054c, responseCode, null, byteArray2, headerFields2, null);
                }
            } catch (IOException e15) {
                iOException = e15;
                responseCode = 0;
                map2 = null;
            } catch (Throwable th6) {
                th = th6;
                i10 = 0;
                map = null;
            }
            v10.q(q10);
        } catch (IOException e16) {
            iOException = e16;
            responseCode = 0;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th7) {
            th = th7;
            i10 = 0;
            httpURLConnection = null;
            map = null;
        }
    }
}

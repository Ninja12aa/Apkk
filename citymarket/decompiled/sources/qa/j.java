package qa;

import android.net.Uri;
import com.google.api.client.http.HttpMethods;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes3.dex */
class j implements ra.a {

    /* renamed from: b, reason: collision with root package name */
    private byte[] f33045b;

    /* renamed from: d, reason: collision with root package name */
    private Uri f33047d;

    /* renamed from: c, reason: collision with root package name */
    private String f33046c = null;

    /* renamed from: a, reason: collision with root package name */
    private final r f33044a = f();

    /* renamed from: e, reason: collision with root package name */
    private Map f33048e = new HashMap();

    private r f() {
        return r.b();
    }

    @Override // ra.a
    public int a(byte[] bArr) {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(this.f33047d.toString()).openConnection();
                try {
                    httpsURLConnection.setReadTimeout(60000);
                    httpsURLConnection.setConnectTimeout(60000);
                    httpsURLConnection.setHostnameVerifier(h.a());
                    httpsURLConnection.setRequestMethod(HttpMethods.POST);
                    httpsURLConnection.setSSLSocketFactory(this.f33044a);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                    for (Map.Entry entry : this.f33048e.entrySet()) {
                        httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
                    }
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.flush();
                        int responseCode = httpsURLConnection.getResponseCode();
                        this.f33046c = httpsURLConnection.getHeaderField("correlation-id");
                        if (responseCode == 200) {
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpsURLConnection.getInputStream());
                            try {
                                byte[] bArr2 = new byte[1024];
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                while (true) {
                                    int read = bufferedInputStream2.read(bArr2);
                                    if (read == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, read);
                                }
                                this.f33045b = byteArrayOutputStream.toByteArray();
                                bufferedInputStream = bufferedInputStream2;
                            } catch (Exception e10) {
                                e = e10;
                                bufferedInputStream = bufferedInputStream2;
                                pa.a.b(getClass(), 3, e);
                                na.g.j(getClass(), bufferedInputStream);
                                na.g.j(getClass(), outputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                return -1;
                            } catch (Throwable th) {
                                th = th;
                                bufferedInputStream = bufferedInputStream2;
                                na.g.j(getClass(), bufferedInputStream);
                                na.g.j(getClass(), outputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } else {
                            this.f33045b = new byte[0];
                        }
                        na.g.j(getClass(), bufferedInputStream);
                        na.g.j(getClass(), outputStream);
                        httpsURLConnection.disconnect();
                        return responseCode;
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    outputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            e = e13;
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
            outputStream = null;
        }
    }

    @Override // ra.a
    public String b() {
        return this.f33046c;
    }

    @Override // ra.a
    public void c(Map map) {
        this.f33048e = map;
    }

    @Override // ra.a
    public void d(Uri uri) {
        this.f33047d = uri;
    }

    @Override // ra.a
    public byte[] e() {
        return this.f33045b;
    }
}

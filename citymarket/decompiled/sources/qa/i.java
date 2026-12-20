package qa;

import android.net.Uri;
import com.google.api.client.http.HttpMethods;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes3.dex */
class i implements ra.a {

    /* renamed from: b, reason: collision with root package name */
    private byte[] f33040b;

    /* renamed from: d, reason: collision with root package name */
    private Uri f33042d;

    /* renamed from: c, reason: collision with root package name */
    private String f33041c = null;

    /* renamed from: a, reason: collision with root package name */
    private final r f33039a = f();

    /* renamed from: e, reason: collision with root package name */
    private Map f33043e = new HashMap();

    private r f() {
        return r.b();
    }

    @Override // ra.a
    public int a(byte[] bArr) {
        HttpsURLConnection httpsURLConnection;
        Closeable closeable;
        BufferedInputStream bufferedInputStream;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(this.f33042d.toString()).openConnection();
            } catch (Throwable th) {
                th = th;
            }
            try {
                httpsURLConnection.setReadTimeout(60000);
                httpsURLConnection.setConnectTimeout(60000);
                httpsURLConnection.setRequestMethod(HttpMethods.GET);
                httpsURLConnection.setHostnameVerifier(h.a());
                for (Map.Entry entry : this.f33043e.entrySet()) {
                    httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                this.f33041c = httpsURLConnection.getHeaderField("correlation-id");
                if (responseCode == 200) {
                    bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                    try {
                        byte[] bArr2 = new byte[1024];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int read = bufferedInputStream.read(bArr2);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, read);
                        }
                        this.f33040b = byteArrayOutputStream.toByteArray();
                    } catch (Exception e10) {
                        e = e10;
                        pa.a.b(getClass(), 3, e);
                        na.g.j(getClass(), bufferedInputStream);
                        na.g.j(getClass(), null);
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        return -1;
                    }
                } else {
                    this.f33040b = new byte[0];
                    bufferedInputStream = null;
                }
                na.g.j(getClass(), bufferedInputStream);
                na.g.j(getClass(), null);
                httpsURLConnection.disconnect();
                return responseCode;
            } catch (Exception e11) {
                e = e11;
                bufferedInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                na.g.j(getClass(), closeable);
                na.g.j(getClass(), null);
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            httpsURLConnection = null;
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
            closeable = null;
        }
    }

    @Override // ra.a
    public String b() {
        return this.f33041c;
    }

    @Override // ra.a
    public void c(Map map) {
        this.f33043e = map;
    }

    @Override // ra.a
    public void d(Uri uri) {
        this.f33042d = uri;
    }

    @Override // ra.a
    public byte[] e() {
        return this.f33040b;
    }
}

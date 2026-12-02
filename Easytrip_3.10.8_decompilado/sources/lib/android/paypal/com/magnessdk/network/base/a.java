package lib.android.paypal.com.magnessdk.network.base;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import lib.android.paypal.com.magnessdk.c;

/* loaded from: classes4.dex */
class a implements MagnesNetworking {
    private byte[] b;
    private Uri d;
    private String c = null;
    private final f a = a();
    private Map<String, String> e = new HashMap();

    public f a() throws SSLException {
        return f.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int execute(byte[] bArr) {
        HttpsURLConnection httpsURLConnection;
        Closeable closeable;
        BufferedInputStream bufferedInputStream;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(this.d.toString()).openConnection();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection = null;
            closeable = null;
        }
        try {
            httpsURLConnection.setReadTimeout(c.h.a.HTTP_READ_TIMEOUT.a());
            httpsURLConnection.setConnectTimeout(c.h.a.HTTP_CONNECT_TIMEOUT.a());
            httpsURLConnection.setRequestMethod(c.h.b.GET.toString());
            for (Map.Entry<String, String> entry : this.e.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            this.c = httpsURLConnection.getHeaderField(c.b.b);
            if (responseCode == 200) {
                bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                try {
                    byte[] bArr2 = new byte[c.h.a.READ_BYTE.a()];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = bufferedInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                    this.b = byteArrayOutputStream.toByteArray();
                } catch (Exception e2) {
                    e = e2;
                    lib.android.paypal.com.magnessdk.log.a.a(getClass(), 3, e);
                    int a = c.h.EnumC0139c.HTTP_STATUS_FAILED.a();
                    lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                    lib.android.paypal.com.magnessdk.f.a(getClass(), (Closeable) null);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    return a;
                }
            } else {
                this.b = new byte[0];
                bufferedInputStream = null;
            }
            lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
            lib.android.paypal.com.magnessdk.f.a(getClass(), (Closeable) null);
            httpsURLConnection.disconnect();
            return responseCode;
        } catch (Exception e3) {
            e = e3;
            bufferedInputStream = null;
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), 3, e);
            int a2 = c.h.EnumC0139c.HTTP_STATUS_FAILED.a();
            lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
            lib.android.paypal.com.magnessdk.f.a(getClass(), (Closeable) null);
            if (httpsURLConnection != null) {
            }
            return a2;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            lib.android.paypal.com.magnessdk.f.a(getClass(), closeable);
            lib.android.paypal.com.magnessdk.f.a(getClass(), (Closeable) null);
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            throw th;
        }
    }

    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    public String getPayPalDebugId() {
        return this.c;
    }

    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    public byte[] getResponseContent() {
        return this.b;
    }

    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    public void setHeader(Map<String, String> map) {
        this.e = map;
    }

    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    public void setUri(Uri uri) {
        this.d = uri;
    }
}

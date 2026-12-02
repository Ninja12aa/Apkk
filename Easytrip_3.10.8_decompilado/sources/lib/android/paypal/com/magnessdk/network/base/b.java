package lib.android.paypal.com.magnessdk.network.base;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import lib.android.paypal.com.magnessdk.c;

/* loaded from: classes4.dex */
class b implements MagnesNetworking {
    private byte[] b;
    private Uri d;
    private String c = null;
    private final f a = a();
    private Map<String, String> e = new HashMap();

    private f a() throws SSLException {
        return f.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    @Override // lib.android.paypal.com.magnessdk.network.base.MagnesNetworking
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int execute(byte[] bArr) {
        OutputStream outputStream;
        BufferedInputStream bufferedInputStream;
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.d.toString()).openConnection();
            try {
                httpsURLConnection.setReadTimeout(c.h.a.HTTP_READ_TIMEOUT.a());
                httpsURLConnection.setConnectTimeout(c.h.a.HTTP_CONNECT_TIMEOUT.a());
                httpsURLConnection.setRequestMethod(c.h.b.POST.toString());
                httpsURLConnection.setSSLSocketFactory(this.a);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                for (Map.Entry<String, String> entry : this.e.entrySet()) {
                    httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
                }
                outputStream = httpsURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    outputStream.flush();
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
                            bufferedInputStream2 = bufferedInputStream;
                        } catch (Exception e) {
                            e = e;
                            httpsURLConnection2 = httpsURLConnection;
                            try {
                                lib.android.paypal.com.magnessdk.log.a.a(getClass(), 3, e);
                                int a = c.h.EnumC0139c.HTTP_STATUS_FAILED.a();
                                lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                                lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                                if (httpsURLConnection2 != null) {
                                }
                                return a;
                            } catch (Throwable th) {
                                th = th;
                                httpsURLConnection = httpsURLConnection2;
                                lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                                lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                            lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                            if (httpsURLConnection != null) {
                            }
                            throw th;
                        }
                    } else {
                        this.b = new byte[0];
                    }
                    lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream2);
                    lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                    httpsURLConnection.disconnect();
                    return responseCode;
                } catch (Exception e2) {
                    e = e2;
                    bufferedInputStream = null;
                    httpsURLConnection2 = httpsURLConnection;
                    lib.android.paypal.com.magnessdk.log.a.a(getClass(), 3, e);
                    int a2 = c.h.EnumC0139c.HTTP_STATUS_FAILED.a();
                    lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                    lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    return a2;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = null;
                    httpsURLConnection2 = httpsURLConnection;
                    httpsURLConnection = httpsURLConnection2;
                    lib.android.paypal.com.magnessdk.f.a(getClass(), bufferedInputStream);
                    lib.android.paypal.com.magnessdk.f.a(getClass(), outputStream);
                    if (httpsURLConnection != null) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                outputStream = null;
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
                bufferedInputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
            bufferedInputStream = null;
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

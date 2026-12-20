package T8;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class c extends SSLSocketFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile c f7959e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLContext f7960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f7961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f7962c;

    static {
        new BrowserCompatHostnameVerifier();
        new StrictHostnameVerifier();
        f7958d = c.class.getSimpleName();
        f7959e = null;
    }

    private c(Context context, SecureRandom secureRandom) throws KeyManagementException {
        this.f7960a = null;
        this.f7961b = context.getApplicationContext();
        this.f7960a = b.b();
        this.f7960a.init(null, new X509TrustManager[]{e.a(context)}, secureRandom);
    }

    @Deprecated
    public c(InputStream inputStream, String str) throws KeyManagementException {
        this.f7960a = null;
        this.f7960a = b.b();
        this.f7960a.init(null, new X509TrustManager[]{new a(inputStream, str)}, null);
    }

    public c(InputStream inputStream, String str, SecureRandom secureRandom) throws KeyManagementException {
        this.f7960a = null;
        this.f7960a = b.b();
        this.f7960a.init(null, new X509TrustManager[]{new a(inputStream, str)}, secureRandom);
    }

    @Deprecated
    public c(X509TrustManager x509TrustManager) throws KeyManagementException {
        this.f7960a = null;
        SSLContext sSLContextB = b.b();
        this.f7960a = sSLContextB;
        sSLContextB.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    public c(X509TrustManager x509TrustManager, SecureRandom secureRandom) throws KeyManagementException {
        this.f7960a = null;
        SSLContext sSLContextB = b.b();
        this.f7960a = sSLContextB;
        sSLContextB.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }

    @Deprecated
    public static c a(Context context) {
        System.currentTimeMillis();
        if (context != null && V8.b.f8551a == null) {
            V8.b.f8551a = context.getApplicationContext();
        }
        if (f7959e == null) {
            synchronized (c.class) {
                try {
                    if (f7959e == null) {
                        f7959e = new c(context, (SecureRandom) null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f7959e.f7961b == null && context != null) {
            c cVar = f7959e;
            cVar.getClass();
            cVar.f7961b = context.getApplicationContext();
        }
        System.currentTimeMillis();
        return f7959e;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) throws IOException {
        String str2 = f7958d;
        V8.e.c(str2, "createSocket: host , port");
        Socket socketCreateSocket = this.f7960a.getSocketFactory().createSocket(str, i10);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            V8.e.c(str2, "set default protocols");
            b.a(sSLSocket);
            V8.e.c(str2, "set default cipher suites");
            if (sSLSocket != null) {
                String[] strArr = b.f7956a;
                String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList = new ArrayList();
                List listAsList = Arrays.asList(strArr);
                for (String str3 : enabledCipherSuites) {
                    if (listAsList.contains(str3.toUpperCase(Locale.ENGLISH))) {
                        arrayList.add(str3);
                    }
                }
                if (arrayList.isEmpty()) {
                    String[] strArr2 = b.f7957b;
                    String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str4 : enabledCipherSuites2) {
                        String upperCase = str4.toUpperCase(Locale.ENGLISH);
                        int i11 = 0;
                        while (true) {
                            if (i11 >= 16) {
                                arrayList2.add(str4);
                                break;
                            }
                            if (upperCase.contains(strArr2[i11].toUpperCase(Locale.ENGLISH))) {
                                break;
                            }
                            i11++;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                    }
                } else {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
                }
            }
            this.f7962c = (String[]) ((SSLSocket) socketCreateSocket).getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
        return createSocket(str, i10);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) {
        return createSocket(inetAddress.getHostAddress(), i10);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
        return createSocket(inetAddress.getHostAddress(), i10);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        String str2 = f7958d;
        V8.e.c(str2, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f7960a.getSocketFactory().createSocket(socket, str, i10, z10);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            V8.e.c(str2, "set default protocols");
            b.a(sSLSocket);
            V8.e.c(str2, "set default cipher suites");
            if (sSLSocket != null) {
                String[] strArr = b.f7956a;
                String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList = new ArrayList();
                List listAsList = Arrays.asList(strArr);
                for (String str3 : enabledCipherSuites) {
                    if (listAsList.contains(str3.toUpperCase(Locale.ENGLISH))) {
                        arrayList.add(str3);
                    }
                }
                if (arrayList.isEmpty()) {
                    String[] strArr2 = b.f7957b;
                    String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str4 : enabledCipherSuites2) {
                        String upperCase = str4.toUpperCase(Locale.ENGLISH);
                        int i11 = 0;
                        while (true) {
                            if (i11 >= 16) {
                                arrayList2.add(str4);
                                break;
                            }
                            if (upperCase.contains(strArr2[i11].toUpperCase(Locale.ENGLISH))) {
                                break;
                            }
                            i11++;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                    }
                } else {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
                }
            }
            this.f7962c = (String[]) ((SSLSocket) socketCreateSocket).getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        String[] strArr = this.f7962c;
        return strArr != null ? strArr : new String[0];
    }
}

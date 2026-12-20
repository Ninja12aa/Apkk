package T8;

import android.content.Context;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public class f implements X509TrustManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7966a;

    public f(Context context) {
        this(context, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    public f(Context context, boolean z10) throws CertificateException {
        this.f7966a = new ArrayList();
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        if (V8.b.f8551a == null) {
            V8.b.f8551a = context.getApplicationContext();
        }
        V8.e.c("SX509TM", "loadBksCA");
        System.currentTimeMillis();
        FileInputStream fileInputStreamK = V8.a.k(context);
        if (fileInputStreamK != null) {
            try {
                V8.e.c("SX509TM", "get bks not from assets");
                b(fileInputStreamK);
                if (fileInputStreamK == null) {
                    V8.e.c("SX509TM", " get bks from assets ");
                    b(context.getAssets().open("hmsrootcas.bks"));
                }
            } catch (IOException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
                V8.e.b("SX509TM", "loadBksCA: exception : " + e10.getMessage());
            }
        } else if (fileInputStreamK == null) {
            V8.e.c("SX509TM", " get bks from assets ");
            b(context.getAssets().open("hmsrootcas.bks"));
        }
        System.currentTimeMillis();
        if (z10) {
            a();
        }
        if (this.f7966a.isEmpty()) {
            throw new CertificateException("X509TrustManager is empty");
        }
    }

    public f(InputStream inputStream, String str) {
        this.f7966a = new ArrayList();
        c(inputStream, str);
    }

    public f(InputStream inputStream, String str, boolean z10) {
        this.f7966a = new ArrayList();
        c(inputStream, str);
        if (z10) {
            a();
        }
    }

    public f(String str) {
        this(str, false);
    }

    public f(String str, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        this.f7966a = new ArrayList();
        try {
            fileInputStream = new FileInputStream(str);
            try {
                c(fileInputStream, "");
                V8.d.a(fileInputStream);
                if (z10) {
                    a();
                }
            } catch (Throwable th) {
                th = th;
                V8.d.a(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public final void a() {
        V8.e.c("SX509TM", "loadSystemCA");
        System.currentTimeMillis();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null, null);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    this.f7966a.add((X509TrustManager) trustManager);
                }
            }
        } catch (IOException | NegativeArraySizeException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
            V8.e.b("SX509TM", "loadSystemCA: exception : " + e10.getMessage());
        }
        System.currentTimeMillis();
    }

    public final void b(InputStream inputStream) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            KeyStore keyStore = KeyStore.getInstance("bks");
            keyStore.load(inputStream, "".toCharArray());
            trustManagerFactory.init(keyStore);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.f7966a.add((X509TrustManager) trustManager);
                }
            }
            V8.d.a(inputStream);
        } catch (Throwable th) {
            V8.d.a(inputStream);
            throw th;
        }
    }

    public final void c(InputStream inputStream, String str) {
        if (inputStream == null || str == null) {
            throw new IllegalArgumentException("inputstream or trustPwd is null");
        }
        System.currentTimeMillis();
        try {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
                KeyStore keyStore = KeyStore.getInstance("bks");
                keyStore.load(inputStream, str.toCharArray());
                trustManagerFactory.init(keyStore);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                for (TrustManager trustManager : trustManagers) {
                    if (trustManager instanceof X509TrustManager) {
                        this.f7966a.add((X509TrustManager) trustManager);
                    }
                }
                V8.d.a(inputStream);
            } catch (Throwable th) {
                V8.d.a(inputStream);
                throw th;
            }
        } catch (IOException | NegativeArraySizeException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
            V8.e.b("SX509TM", "loadInputStream: exception : " + e10.getMessage());
            V8.d.a(inputStream);
        }
        System.currentTimeMillis();
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        V8.e.c("SX509TM", "checkClientTrusted: ");
        Iterator it = this.f7966a.iterator();
        while (it.hasNext()) {
            try {
                ((X509TrustManager) it.next()).checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e10) {
                V8.e.b("SX509TM", "checkServerTrusted CertificateException" + e10.getMessage());
            }
        }
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        V8.e.c("SX509TM", "checkServerTrusted begin,size=" + x509CertificateArr.length + ",authType=" + str);
        System.currentTimeMillis();
        ArrayList arrayList = this.f7966a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                V8.e.c("SX509TM", "check server i=" + i10);
                X509TrustManager x509TrustManager = (X509TrustManager) arrayList.get(i10);
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                if (acceptedIssuers != null) {
                    V8.e.c("SX509TM", "client root ca size=" + acceptedIssuers.length);
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                V8.e.c("SX509TM", "checkServerTrusted end, " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                return;
            } catch (CertificateException e10) {
                V8.e.b("SX509TM", "checkServerTrusted error :" + e10.getMessage() + " , time : " + i10);
                if (i10 == size - 1) {
                    if (x509CertificateArr.length > 0) {
                        V8.e.b("SX509TM", "root ca issuer : " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                    }
                    throw e10;
                }
            }
        }
        System.currentTimeMillis();
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f7966a.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(((X509TrustManager) it.next()).getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e10) {
            V8.e.b("SX509TM", "getAcceptedIssuers exception : " + e10.getMessage());
            return new X509Certificate[0];
        }
    }
}

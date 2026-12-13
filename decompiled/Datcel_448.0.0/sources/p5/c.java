package p5;

import B.j;
import L0.w;
import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.util.Base64;
import b5.m;
import e5.x;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import o0.C1022c;
import s3.k;

/* loaded from: classes.dex */
public final class c {
    public static final AtomicInteger l = new AtomicInteger(0);
    public static final Charset m = Charset.forName("UTF-8");

    /* renamed from: n, reason: collision with root package name */
    public static final ThreadFactory f14947n = Executors.defaultThreadFactory();

    /* renamed from: o, reason: collision with root package name */
    public static final Y7.b f14948o = new Y7.b(28);

    /* renamed from: a, reason: collision with root package name */
    public volatile int f14949a = 1;

    /* renamed from: b, reason: collision with root package name */
    public volatile Socket f14950b = null;

    /* renamed from: c, reason: collision with root package name */
    public m f14951c = null;

    /* renamed from: d, reason: collision with root package name */
    public final URI f14952d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14953e;

    /* renamed from: f, reason: collision with root package name */
    public final f f14954f;

    /* renamed from: g, reason: collision with root package name */
    public final g f14955g;

    /* renamed from: h, reason: collision with root package name */
    public final C1022c f14956h;

    /* renamed from: i, reason: collision with root package name */
    public final k f14957i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14958j;

    /* renamed from: k, reason: collision with root package name */
    public final Thread f14959k;

    public c(L1.a aVar, URI uri, HashMap hashMap) {
        int incrementAndGet = l.incrementAndGet();
        this.f14958j = incrementAndGet;
        this.f14959k = f14947n.newThread(new C6.c(this, 24));
        this.f14952d = uri;
        this.f14953e = (String) aVar.f4283h;
        this.f14957i = new k((w) aVar.f4281f, "WebSocket", h.e.i(incrementAndGet, "sk_"), 29);
        C1022c c1022c = new C1022c();
        c1022c.f14495b = null;
        c1022c.f14494a = uri;
        c1022c.f14496c = hashMap;
        byte[] bArr = new byte[16];
        for (int i9 = 0; i9 < 16; i9++) {
            bArr[i9] = (byte) ((Math.random() * 255) + 0);
        }
        c1022c.f14495b = Base64.encodeToString(bArr, 2);
        this.f14956h = c1022c;
        f fVar = new f();
        fVar.f14961a = null;
        fVar.f14962b = null;
        fVar.f14963c = null;
        fVar.f14964d = new byte[112];
        fVar.f14966f = false;
        fVar.f14962b = this;
        this.f14954f = fVar;
        this.f14955g = new g(this, this.f14958j);
    }

    public final synchronized void a() {
        int d4 = j.d(this.f14949a);
        if (d4 == 0) {
            this.f14949a = 5;
            return;
        }
        if (d4 == 1) {
            b();
            return;
        }
        if (d4 != 2) {
            if (d4 != 3) {
                if (d4 != 4) {
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        try {
            this.f14949a = 4;
            this.f14955g.f14969c = true;
            this.f14955g.b((byte) 8, new byte[0]);
        } catch (IOException e9) {
            this.f14951c.U(new d("Failed to send close frame", e9));
        }
    }

    public final synchronized void b() {
        if (this.f14949a == 5) {
            return;
        }
        this.f14954f.f14966f = true;
        this.f14955g.f14969c = true;
        if (this.f14950b != null) {
            try {
                this.f14950b.close();
            } catch (Exception e9) {
                this.f14951c.U(new d("Failed to close", e9));
            }
        }
        this.f14949a = 5;
        m mVar = this.f14951c;
        ((x) mVar.f9452c).f11672i.execute(new e5.w(mVar, 1));
    }

    public final synchronized void c() {
        if (this.f14949a != 1) {
            this.f14951c.U(new d("connect() already called"));
            a();
            return;
        }
        Y7.b bVar = f14948o;
        Thread thread = this.f14959k;
        String str = "TubeSockReader-" + this.f14958j;
        bVar.getClass();
        thread.setName(str);
        this.f14949a = 2;
        this.f14959k.start();
    }

    public final Socket d() {
        URI uri = this.f14952d;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (scheme != null && scheme.equals("ws")) {
            if (port == -1) {
                port = 80;
            }
            try {
                return new Socket(host, port);
            } catch (UnknownHostException e9) {
                throw new d(U4.e.h("unknown host: ", host), e9);
            } catch (IOException e10) {
                throw new d("error while creating socket to " + uri, e10);
            }
        }
        if (scheme == null || !scheme.equals("wss")) {
            throw new d(U4.e.h("unsupported protocol: ", scheme));
        }
        if (port == -1) {
            port = 443;
        }
        SSLSessionCache sSLSessionCache = null;
        String str = this.f14953e;
        if (str != null) {
            try {
                sSLSessionCache = new SSLSessionCache(new File(str));
            } catch (IOException e11) {
                this.f14957i.t("Failed to initialize SSL session cache", e11, new Object[0]);
            }
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLCertificateSocketFactory.getDefault(60000, sSLSessionCache).createSocket(host, port);
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSocket.getSession())) {
                return sSLSocket;
            }
            throw new d("Error while verifying secure socket to " + uri);
        } catch (UnknownHostException e12) {
            throw new d(U4.e.h("unknown host: ", host), e12);
        } catch (IOException e13) {
            throw new d("error while creating secure socket to " + uri, e13);
        }
    }

    public final synchronized void e(byte b9, byte[] bArr) {
        if (this.f14949a != 3) {
            this.f14951c.U(new d("error while sending data: not connected"));
        } else {
            try {
                this.f14955g.b(b9, bArr);
            } catch (IOException e9) {
                this.f14951c.U(new d("Failed to send frame", e9));
                a();
            }
        }
    }
}

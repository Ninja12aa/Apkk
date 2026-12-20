package gb;

import com.google.firebase.messaging.Constants;
import gb.l;
import ha.q;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes3.dex */
public class h implements m {

    /* renamed from: f, reason: collision with root package name */
    private static final l.a f28232f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f28233g;

    /* renamed from: a, reason: collision with root package name */
    private final Method f28234a;

    /* renamed from: b, reason: collision with root package name */
    private final Method f28235b;

    /* renamed from: c, reason: collision with root package name */
    private final Method f28236c;

    /* renamed from: d, reason: collision with root package name */
    private final Method f28237d;

    /* renamed from: e, reason: collision with root package name */
    private final Class f28238e;

    public static final class a {

        /* renamed from: gb.h$a$a, reason: collision with other inner class name */
        public static final class C0219a implements l.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f28239a;

            C0219a(String str) {
                this.f28239a = str;
            }

            @Override // gb.l.a
            public boolean a(SSLSocket sSLSocket) {
                aa.k.f(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                aa.k.e(name, "sslSocket.javaClass.name");
                return q.B(name, this.f28239a + '.', false, 2, null);
            }

            @Override // gb.l.a
            public m b(SSLSocket sSLSocket) {
                aa.k.f(sSLSocket, "sslSocket");
                return h.f28233g.b(sSLSocket.getClass());
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class cls2 = cls;
            while (cls2 != null && (!aa.k.a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            aa.k.c(cls2);
            return new h(cls2);
        }

        public final l.a c(String str) {
            aa.k.f(str, Constants.FirelogAnalytics.PARAM_PACKAGE_NAME);
            return new C0219a(str);
        }

        public final l.a d() {
            return h.f28232f;
        }
    }

    static {
        a aVar = new a(null);
        f28233g = aVar;
        f28232f = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class cls) {
        aa.k.f(cls, "sslSocketClass");
        this.f28238e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        aa.k.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f28234a = declaredMethod;
        this.f28235b = cls.getMethod("setHostname", String.class);
        this.f28236c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f28237d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // gb.m
    public boolean a(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        return this.f28238e.isInstance(sSLSocket);
    }

    @Override // gb.m
    public boolean b() {
        return fb.e.f27854g.b();
    }

    @Override // gb.m
    public String c(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f28236c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            aa.k.e(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (NullPointerException e11) {
            if (aa.k.a(e11.getMessage(), "ssl == null")) {
                return null;
            }
            throw e11;
        } catch (InvocationTargetException e12) {
            throw new AssertionError(e12);
        }
    }

    @Override // gb.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.f28234a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f28235b.invoke(sSLSocket, str);
                }
                this.f28237d.invoke(sSLSocket, fb.m.f27882c.c(list));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}

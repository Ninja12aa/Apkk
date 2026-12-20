package fb;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.iid.MessengerIpcClient;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes3.dex */
public final class h extends m {

    /* renamed from: i, reason: collision with root package name */
    public static final b f27866i = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private final Method f27867d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f27868e;

    /* renamed from: f, reason: collision with root package name */
    private final Method f27869f;

    /* renamed from: g, reason: collision with root package name */
    private final Class f27870g;

    /* renamed from: h, reason: collision with root package name */
    private final Class f27871h;

    private static final class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private boolean f27872a;

        /* renamed from: b, reason: collision with root package name */
        private String f27873b;

        /* renamed from: c, reason: collision with root package name */
        private final List f27874c;

        public a(List list) {
            aa.k.f(list, "protocols");
            this.f27874c = list;
        }

        public final String a() {
            return this.f27873b;
        }

        public final boolean b() {
            return this.f27872a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            aa.k.f(obj, "proxy");
            aa.k.f(method, FirebaseAnalytics.Param.METHOD);
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (aa.k.a(name, "supports") && aa.k.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (aa.k.a(name, MessengerIpcClient.KEY_UNSUPPORTED) && aa.k.a(Void.TYPE, returnType)) {
                this.f27872a = true;
                return null;
            }
            if (aa.k.a(name, "protocols") && objArr.length == 0) {
                return this.f27874c;
            }
            if ((aa.k.a(name, "selectProtocol") || aa.k.a(name, "select")) && aa.k.a(String.class, returnType) && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                    }
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj3 = list.get(i10);
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            String str = (String) obj3;
                            if (!this.f27874c.contains(str)) {
                                if (i10 == size) {
                                    break;
                                }
                                i10++;
                            } else {
                                this.f27873b = str;
                                return str;
                            }
                        }
                    }
                    String str2 = (String) this.f27874c.get(0);
                    this.f27873b = str2;
                    return str2;
                }
            }
            if ((!aa.k.a(name, "protocolSelected") && !aa.k.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj4 = objArr[0];
            if (obj4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.f27873b = (String) obj4;
            return null;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final m a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                aa.k.e(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                aa.k.e(method, "putMethod");
                aa.k.e(method2, "getMethod");
                aa.k.e(method3, "removeMethod");
                aa.k.e(cls3, "clientProviderClass");
                aa.k.e(cls4, "serverProviderClass");
                return new h(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public h(Method method, Method method2, Method method3, Class cls, Class cls2) {
        aa.k.f(method, "putMethod");
        aa.k.f(method2, "getMethod");
        aa.k.f(method3, "removeMethod");
        aa.k.f(cls, "clientProviderClass");
        aa.k.f(cls2, "serverProviderClass");
        this.f27867d = method;
        this.f27868e = method2;
        this.f27869f = method3;
        this.f27870g = cls;
        this.f27871h = cls2;
    }

    @Override // fb.m
    public void b(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        try {
            this.f27869f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // fb.m
    public void e(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        try {
            this.f27867d.invoke(null, sSLSocket, Proxy.newProxyInstance(m.class.getClassLoader(), new Class[]{this.f27870g, this.f27871h}, new a(m.f27882c.b(list))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // fb.m
    public String h(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f27868e.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                m.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}

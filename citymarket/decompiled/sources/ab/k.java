package ab;

import aa.l;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import o9.n;
import o9.o;
import o9.t;
import va.f0;
import va.r;
import va.v;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: i, reason: collision with root package name */
    public static final a f642i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private List f643a;

    /* renamed from: b, reason: collision with root package name */
    private int f644b;

    /* renamed from: c, reason: collision with root package name */
    private List f645c;

    /* renamed from: d, reason: collision with root package name */
    private final List f646d;

    /* renamed from: e, reason: collision with root package name */
    private final va.a f647e;

    /* renamed from: f, reason: collision with root package name */
    private final i f648f;

    /* renamed from: g, reason: collision with root package name */
    private final va.e f649g;

    /* renamed from: h, reason: collision with root package name */
    private final r f650h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            String hostName;
            String str;
            aa.k.f(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                hostName = address.getHostAddress();
                str = "address.hostAddress";
            } else {
                hostName = inetSocketAddress.getHostName();
                str = "hostName";
            }
            aa.k.e(hostName, str);
            return hostName;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f651a;

        /* renamed from: b, reason: collision with root package name */
        private final List f652b;

        public b(List list) {
            aa.k.f(list, "routes");
            this.f652b = list;
        }

        public final List a() {
            return this.f652b;
        }

        public final boolean b() {
            return this.f651a < this.f652b.size();
        }

        public final f0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f652b;
            int i10 = this.f651a;
            this.f651a = i10 + 1;
            return (f0) list.get(i10);
        }
    }

    static final class c extends l implements z9.a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Proxy f654c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ v f655d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Proxy proxy, v vVar) {
            super(0);
            this.f654c = proxy;
            this.f655d = vVar;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            Proxy proxy = this.f654c;
            if (proxy != null) {
                return n.d(proxy);
            }
            URI r10 = this.f655d.r();
            if (r10.getHost() == null) {
                return wa.c.t(Proxy.NO_PROXY);
            }
            List<Proxy> select = k.this.f647e.i().select(r10);
            List<Proxy> list = select;
            return (list == null || list.isEmpty()) ? wa.c.t(Proxy.NO_PROXY) : wa.c.Q(select);
        }
    }

    public k(va.a aVar, i iVar, va.e eVar, r rVar) {
        aa.k.f(aVar, "address");
        aa.k.f(iVar, "routeDatabase");
        aa.k.f(eVar, "call");
        aa.k.f(rVar, "eventListener");
        this.f647e = aVar;
        this.f648f = iVar;
        this.f649g = eVar;
        this.f650h = rVar;
        this.f643a = o.h();
        this.f645c = o.h();
        this.f646d = new ArrayList();
        g(aVar.l(), aVar.g());
    }

    private final boolean c() {
        return this.f644b < this.f643a.size();
    }

    private final Proxy e() {
        if (c()) {
            List list = this.f643a;
            int i10 = this.f644b;
            this.f644b = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f647e.l().h() + "; exhausted proxy configurations: " + this.f643a);
    }

    private final void f(Proxy proxy) {
        String h10;
        int m10;
        ArrayList arrayList = new ArrayList();
        this.f645c = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            h10 = this.f647e.l().h();
            m10 = this.f647e.l().m();
        } else {
            SocketAddress address = proxy.address();
            if (!(address instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
            h10 = f642i.a(inetSocketAddress);
            m10 = inetSocketAddress.getPort();
        }
        if (1 > m10 || 65535 < m10) {
            throw new SocketException("No route to " + h10 + ':' + m10 + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(h10, m10));
            return;
        }
        this.f650h.n(this.f649g, h10);
        List a10 = this.f647e.c().a(h10);
        if (a10.isEmpty()) {
            throw new UnknownHostException(this.f647e.c() + " returned no addresses for " + h10);
        }
        this.f650h.m(this.f649g, h10, a10);
        Iterator it = a10.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), m10));
        }
    }

    private final void g(v vVar, Proxy proxy) {
        c cVar = new c(proxy, vVar);
        this.f650h.p(this.f649g, vVar);
        List b10 = cVar.b();
        this.f643a = b10;
        this.f644b = 0;
        this.f650h.o(this.f649g, vVar, b10);
    }

    public final boolean b() {
        return c() || (this.f646d.isEmpty() ^ true);
    }

    public final b d() {
        if (!b()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy e10 = e();
            Iterator it = this.f645c.iterator();
            while (it.hasNext()) {
                f0 f0Var = new f0(this.f647e, e10, (InetSocketAddress) it.next());
                if (this.f648f.c(f0Var)) {
                    this.f646d.add(f0Var);
                } else {
                    arrayList.add(f0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            t.s(arrayList, this.f646d);
            this.f646d.clear();
        }
        return new b(arrayList);
    }
}

package okhttp3.internal.authenticator;

import a6.a;
import a6.a0;
import a6.c0;
import a6.f;
import a6.u;
import a6.y;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.text.l;
import okhttp3.Authenticator;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class JavaNetAuthenticator implements Authenticator {

    @NotNull
    private final Dns defaultDns;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaNetAuthenticator() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final InetAddress connectToInetAddress(Proxy proxy, u uVar, Dns dns) {
        int i6;
        Proxy.Type type = proxy.type();
        if (type == null) {
            i6 = -1;
        } else {
            i6 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        }
        if (i6 == 1) {
            return (InetAddress) m.G(dns.a(uVar.h()));
        }
        SocketAddress address = proxy.address();
        h.d(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        h.e(address2, "getAddress(...)");
        return address2;
    }

    @Override // okhttp3.Authenticator
    @Nullable
    public y authenticate(@Nullable c0 c0Var, @NotNull a0 a0Var) {
        boolean z6;
        Proxy proxy;
        Dns dns;
        PasswordAuthentication requestPasswordAuthentication;
        String str;
        a a7;
        h.f(a0Var, "response");
        List<f> y6 = a0Var.y();
        y x02 = a0Var.x0();
        u m6 = x02.m();
        if (a0Var.B() == 407) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (c0Var == null || (proxy = c0Var.b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (f fVar : y6) {
            if (l.r("Basic", fVar.c(), true)) {
                if (c0Var == null || (a7 = c0Var.a()) == null || (dns = a7.c()) == null) {
                    dns = this.defaultDns;
                }
                if (z6) {
                    SocketAddress address = proxy.address();
                    h.d(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    h.c(proxy);
                    requestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(hostName, connectToInetAddress(proxy, m6, dns), inetSocketAddress.getPort(), m6.q(), fVar.b(), fVar.c(), m6.s(), Authenticator.RequestorType.PROXY);
                } else {
                    String h6 = m6.h();
                    h.c(proxy);
                    requestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(h6, connectToInetAddress(proxy, m6, dns), m6.m(), m6.q(), fVar.b(), fVar.c(), m6.s(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    if (z6) {
                        str = "Proxy-Authorization";
                    } else {
                        str = "Authorization";
                    }
                    String userName = requestPasswordAuthentication.getUserName();
                    h.e(userName, "getUserName(...)");
                    char[] password = requestPasswordAuthentication.getPassword();
                    h.e(password, "getPassword(...)");
                    return x02.j().k(str, a6.m.a(userName, new String(password), fVar.a())).a();
                }
            }
        }
        return null;
    }

    public JavaNetAuthenticator(@NotNull Dns dns) {
        h.f(dns, "defaultDns");
        this.defaultDns = dns;
    }

    public /* synthetic */ JavaNetAuthenticator(Dns dns, int i6, s5.f fVar) {
        this((i6 & 1) != 0 ? Dns.f14050b : dns);
    }
}

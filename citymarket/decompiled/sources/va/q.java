package va;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* loaded from: classes3.dex */
public interface q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f35100b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final q f35099a = new a.C0306a();

    public static final class a {

        /* renamed from: va.q$a$a, reason: collision with other inner class name */
        private static final class C0306a implements q {
            @Override // va.q
            public List a(String str) {
                List u10;
                aa.k.f(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    aa.k.e(allByName, "InetAddress.getAllByName(hostname)");
                    u10 = o9.k.u(allByName);
                    return u10;
                } catch (NullPointerException e10) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e10);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    List a(String str);
}

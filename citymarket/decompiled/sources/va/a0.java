package va;

import java.io.IOException;

/* loaded from: classes3.dex */
public enum a0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* renamed from: i, reason: collision with root package name */
    public static final a f34847i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f34848a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final a0 a(String str) {
            aa.k.f(str, "protocol");
            a0 a0Var = a0.HTTP_1_0;
            if (!aa.k.a(str, a0Var.f34848a)) {
                a0Var = a0.HTTP_1_1;
                if (!aa.k.a(str, a0Var.f34848a)) {
                    a0Var = a0.H2_PRIOR_KNOWLEDGE;
                    if (!aa.k.a(str, a0Var.f34848a)) {
                        a0Var = a0.HTTP_2;
                        if (!aa.k.a(str, a0Var.f34848a)) {
                            a0Var = a0.SPDY_3;
                            if (!aa.k.a(str, a0Var.f34848a)) {
                                a0Var = a0.QUIC;
                                if (!aa.k.a(str, a0Var.f34848a)) {
                                    throw new IOException("Unexpected protocol: " + str);
                                }
                            }
                        }
                    }
                }
            }
            return a0Var;
        }
    }

    a0(String str) {
        this.f34848a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f34848a;
    }
}

package a6;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f194e;

    /* renamed from: f, reason: collision with root package name */
    public static final d0 f195f = new d0("TLS_1_3", 0, "TLSv1.3");

    /* renamed from: g, reason: collision with root package name */
    public static final d0 f196g = new d0("TLS_1_2", 1, "TLSv1.2");

    /* renamed from: h, reason: collision with root package name */
    public static final d0 f197h = new d0("TLS_1_1", 2, "TLSv1.1");

    /* renamed from: i, reason: collision with root package name */
    public static final d0 f198i = new d0("TLS_1_0", 3, "TLSv1");

    /* renamed from: j, reason: collision with root package name */
    public static final d0 f199j = new d0("SSL_3_0", 4, "SSLv3");

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ d0[] f200k;

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f201l;

    /* renamed from: b, reason: collision with root package name */
    private final String f202b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final d0 a(String str) {
            s5.h.f(str, "javaName");
            int hashCode = str.hashCode();
            if (hashCode != 79201641) {
                if (hashCode != 79923350) {
                    switch (hashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return d0.f197h;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return d0.f196g;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return d0.f195f;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return d0.f198i;
                }
            } else if (str.equals("SSLv3")) {
                return d0.f199j;
            }
            throw new IllegalArgumentException("Unexpected TLS version: " + str);
        }

        private a() {
        }
    }

    static {
        d0[] a7 = a();
        f200k = a7;
        f201l = l5.a.a(a7);
        f194e = new a(null);
    }

    private d0(String str, int i6, String str2) {
        this.f202b = str2;
    }

    private static final /* synthetic */ d0[] a() {
        return new d0[]{f195f, f196g, f197h, f198i, f199j};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f200k.clone();
    }

    public final String b() {
        return this.f202b;
    }
}

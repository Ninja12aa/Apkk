package a6;

import java.io.IOException;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final a f386e;

    /* renamed from: f, reason: collision with root package name */
    public static final x f387f = new x("HTTP_1_0", 0, "http/1.0");

    /* renamed from: g, reason: collision with root package name */
    public static final x f388g = new x("HTTP_1_1", 1, "http/1.1");

    /* renamed from: h, reason: collision with root package name */
    public static final x f389h = new x("SPDY_3", 2, "spdy/3.1");

    /* renamed from: i, reason: collision with root package name */
    public static final x f390i = new x("HTTP_2", 3, "h2");

    /* renamed from: j, reason: collision with root package name */
    public static final x f391j = new x("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");

    /* renamed from: k, reason: collision with root package name */
    public static final x f392k = new x("QUIC", 5, "quic");

    /* renamed from: l, reason: collision with root package name */
    public static final x f393l = new x("HTTP_3", 6, "h3");

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ x[] f394m;

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f395n;

    /* renamed from: b, reason: collision with root package name */
    private final String f396b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final x a(String str) {
            s5.h.f(str, "protocol");
            x xVar = x.f387f;
            if (s5.h.a(str, xVar.f396b)) {
                return xVar;
            }
            x xVar2 = x.f388g;
            if (s5.h.a(str, xVar2.f396b)) {
                return xVar2;
            }
            x xVar3 = x.f391j;
            if (s5.h.a(str, xVar3.f396b)) {
                return xVar3;
            }
            x xVar4 = x.f390i;
            if (s5.h.a(str, xVar4.f396b)) {
                return xVar4;
            }
            x xVar5 = x.f389h;
            if (s5.h.a(str, xVar5.f396b)) {
                return xVar5;
            }
            x xVar6 = x.f392k;
            if (s5.h.a(str, xVar6.f396b)) {
                return xVar6;
            }
            x xVar7 = x.f393l;
            if (kotlin.text.l.C(str, xVar7.f396b, false, 2, null)) {
                return xVar7;
            }
            throw new IOException("Unexpected protocol: " + str);
        }

        private a() {
        }
    }

    static {
        x[] a7 = a();
        f394m = a7;
        f395n = l5.a.a(a7);
        f386e = new a(null);
    }

    private x(String str, int i6, String str2) {
        this.f396b = str2;
    }

    private static final /* synthetic */ x[] a() {
        return new x[]{f387f, f388g, f389h, f390i, f391j, f392k, f393l};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f394m.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f396b;
    }
}

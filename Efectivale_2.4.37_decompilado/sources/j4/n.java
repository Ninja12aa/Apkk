package j4;

import com.google.gson.ToNumberStrategy;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class n implements ToNumberStrategy {

    /* renamed from: b, reason: collision with root package name */
    public static final n f13056b;

    /* renamed from: e, reason: collision with root package name */
    public static final n f13057e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f13058f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f13059g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ n[] f13060h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum a extends n {
        a(String str, int i6) {
            super(str, i6, null);
        }

        @Override // com.google.gson.ToNumberStrategy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a(q4.a aVar) {
            return Double.valueOf(aVar.m0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f13056b = aVar;
        n nVar = new n("LAZILY_PARSED_NUMBER", 1) { // from class: j4.n.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.ToNumberStrategy
            public Number a(q4.a aVar2) {
                return new k4.g(aVar2.z0());
            }
        };
        f13057e = nVar;
        n nVar2 = new n("LONG_OR_DOUBLE", 2) { // from class: j4.n.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.ToNumberStrategy
            public Number a(q4.a aVar2) {
                String z02 = aVar2.z0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(z02));
                    } catch (NumberFormatException unused) {
                        Double valueOf = Double.valueOf(z02);
                        if (!valueOf.isInfinite()) {
                            if (valueOf.isNaN()) {
                            }
                            return valueOf;
                        }
                        if (!aVar2.W()) {
                            throw new q4.d("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar2.Z());
                        }
                        return valueOf;
                    }
                } catch (NumberFormatException e6) {
                    throw new j("Cannot parse " + z02 + "; at path " + aVar2.Z(), e6);
                }
            }
        };
        f13058f = nVar2;
        n nVar3 = new n("BIG_DECIMAL", 3) { // from class: j4.n.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.ToNumberStrategy
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(q4.a aVar2) {
                String z02 = aVar2.z0();
                try {
                    return new BigDecimal(z02);
                } catch (NumberFormatException e6) {
                    throw new j("Cannot parse " + z02 + "; at path " + aVar2.Z(), e6);
                }
            }
        };
        f13059g = nVar3;
        f13060h = new n[]{aVar, nVar, nVar2, nVar3};
    }

    private n(String str, int i6) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f13060h.clone();
    }

    /* synthetic */ n(String str, int i6, a aVar) {
        this(str, i6);
    }
}

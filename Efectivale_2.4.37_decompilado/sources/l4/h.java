package l4;

import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapterFactory;
import j4.n;
import j4.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h extends o {

    /* renamed from: b, reason: collision with root package name */
    private static final TypeAdapterFactory f13564b = f(n.f13057e);

    /* renamed from: a, reason: collision with root package name */
    private final ToNumberStrategy f13565a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements TypeAdapterFactory {
        a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            if (aVar.c() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13567a;

        static {
            int[] iArr = new int[q4.b.values().length];
            f13567a = iArr;
            try {
                iArr[q4.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13567a[q4.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13567a[q4.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(ToNumberStrategy toNumberStrategy) {
        this.f13565a = toNumberStrategy;
    }

    public static TypeAdapterFactory e(ToNumberStrategy toNumberStrategy) {
        if (toNumberStrategy == n.f13057e) {
            return f13564b;
        }
        return f(toNumberStrategy);
    }

    private static TypeAdapterFactory f(ToNumberStrategy toNumberStrategy) {
        return new a();
    }

    @Override // j4.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(q4.a aVar) {
        q4.b B0 = aVar.B0();
        int i6 = b.f13567a[B0.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                throw new j4.l("Expecting number, got: " + B0);
            }
            return this.f13565a.a(aVar);
        }
        aVar.x0();
        return null;
    }

    @Override // j4.o
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(q4.c cVar, Number number) {
        cVar.D0(number);
    }
}

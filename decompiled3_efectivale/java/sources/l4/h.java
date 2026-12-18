package l4;

import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapterFactory;
import j4.n;
import j4.o;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class h extends o {

    /* renamed from: b, reason: collision with root package name */
    private static final TypeAdapterFactory f13561b = f(n.f13054e);

    /* renamed from: a, reason: collision with root package name */
    private final ToNumberStrategy f13562a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13564a;

        static {
            int[] iArr = new int[q4.b.values().length];
            f13564a = iArr;
            try {
                iArr[q4.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13564a[q4.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13564a[q4.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(ToNumberStrategy toNumberStrategy) {
        this.f13562a = toNumberStrategy;
    }

    public static TypeAdapterFactory e(ToNumberStrategy toNumberStrategy) {
        if (toNumberStrategy == n.f13054e) {
            return f13561b;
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
        int i6 = b.f13564a[B0.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                throw new j4.l("Expecting number, got: " + B0);
            }
            return this.f13562a.a(aVar);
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

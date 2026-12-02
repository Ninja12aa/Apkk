package l4;

import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapterFactory;
import j4.n;
import j4.o;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i extends o {

    /* renamed from: c, reason: collision with root package name */
    private static final TypeAdapterFactory f13568c = f(n.f13056b);

    /* renamed from: a, reason: collision with root package name */
    private final j4.c f13569a;

    /* renamed from: b, reason: collision with root package name */
    private final ToNumberStrategy f13570b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements TypeAdapterFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ToNumberStrategy f13571b;

        a(ToNumberStrategy toNumberStrategy) {
            this.f13571b = toNumberStrategy;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            a aVar2 = null;
            if (aVar.c() != Object.class) {
                return null;
            }
            return new i(cVar, this.f13571b, aVar2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13572a;

        static {
            int[] iArr = new int[q4.b.values().length];
            f13572a = iArr;
            try {
                iArr[q4.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13572a[q4.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13572a[q4.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13572a[q4.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13572a[q4.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13572a[q4.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ i(j4.c cVar, ToNumberStrategy toNumberStrategy, a aVar) {
        this(cVar, toNumberStrategy);
    }

    public static TypeAdapterFactory e(ToNumberStrategy toNumberStrategy) {
        if (toNumberStrategy == n.f13056b) {
            return f13568c;
        }
        return f(toNumberStrategy);
    }

    private static TypeAdapterFactory f(ToNumberStrategy toNumberStrategy) {
        return new a(toNumberStrategy);
    }

    @Override // j4.o
    public Object b(q4.a aVar) {
        switch (b.f13572a[aVar.B0().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.b();
                while (aVar.T()) {
                    arrayList.add(b(aVar));
                }
                aVar.B();
                return arrayList;
            case 2:
                k4.h hVar = new k4.h();
                aVar.c();
                while (aVar.T()) {
                    hVar.put(aVar.v0(), b(aVar));
                }
                aVar.R();
                return hVar;
            case 3:
                return aVar.z0();
            case 4:
                return this.f13570b.a(aVar);
            case 5:
                return Boolean.valueOf(aVar.f0());
            case 6:
                aVar.x0();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        if (obj == null) {
            cVar.f0();
            return;
        }
        o k6 = this.f13569a.k(obj.getClass());
        if (k6 instanceof i) {
            cVar.m();
            cVar.R();
        } else {
            k6.d(cVar, obj);
        }
    }

    private i(j4.c cVar, ToNumberStrategy toNumberStrategy) {
        this.f13569a = cVar;
        this.f13570b = toNumberStrategy;
    }
}

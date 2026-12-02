package W0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: M, reason: collision with root package name */
    public static final b f4786M;

    /* renamed from: Q, reason: collision with root package name */
    public static final b f4787Q;

    /* renamed from: X, reason: collision with root package name */
    public static final b f4788X;

    /* renamed from: Y, reason: collision with root package name */
    public static final b f4789Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final b f4790Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final b f4791a0;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4792H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f4793L;

    static {
        int i6 = 0;
        f4786M = new b("NONE", i6);
        f4787Q = new b("FULL", i6);
        int i7 = 1;
        f4788X = new b("FLAT", i7);
        f4789Y = new b("HALF_OPENED", i7);
        int i8 = 2;
        f4790Z = new b("FOLD", i8);
        f4791a0 = new b("HINGE", i8);
    }

    public /* synthetic */ b(String str, int i6) {
        this.f4792H = i6;
        this.f4793L = str;
    }

    public String toString() {
        switch (this.f4792H) {
            case 0:
                return (String) this.f4793L;
            case 1:
                return (String) this.f4793L;
            case 2:
                return (String) this.f4793L;
            default:
                return super.toString();
        }
    }

    public b(X0.a aVar) {
        this.f4792H = 3;
        int i6 = m.f4813b;
        this.f4793L = aVar;
    }
}

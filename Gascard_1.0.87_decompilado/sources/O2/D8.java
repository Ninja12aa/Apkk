package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class D8 implements H3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b2.o f2370b;

    public /* synthetic */ D8(b2.o oVar, int i6) {
        this.f2369a = i6;
        this.f2370b = oVar;
    }

    @Override // H3.a
    public final Object get() {
        switch (this.f2369a) {
            case 0:
                return this.f2370b.a("FIREBASE_ML_SDK", new Y1.c("json"), new G8(3));
            case 1:
                return this.f2370b.a("FIREBASE_ML_SDK", new Y1.c("proto"), new G8(2));
            case 2:
                return this.f2370b.a("FIREBASE_ML_SDK", new Y1.c("json"), P2.R4.f3470X);
            default:
                return this.f2370b.a("FIREBASE_ML_SDK", new Y1.c("proto"), P2.R4.f3469Q);
        }
    }
}

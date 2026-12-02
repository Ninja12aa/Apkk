package H;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1345a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1346b;

    public C0086l0() {
        this.f1345a = 1;
        this.f1346b = new Object();
    }

    public String toString() {
        switch (this.f1345a) {
            case 0:
                StringBuilder sb = new StringBuilder("[Result: <");
                sb.append("Value: " + this.f1346b);
                sb.append(">]");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0086l0(Object obj) {
        this.f1345a = 0;
        this.f1346b = obj;
    }
}

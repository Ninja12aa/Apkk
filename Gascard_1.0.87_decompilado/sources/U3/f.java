package U3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements p {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4441H;

    /* renamed from: L, reason: collision with root package name */
    public final String f4442L;

    public /* synthetic */ f(String str, int i6) {
        this.f4441H = i6;
        this.f4442L = str;
    }

    @Override // U3.p
    public Object n() {
        switch (this.f4441H) {
            case 0:
                throw new RuntimeException(this.f4442L);
            default:
                throw new RuntimeException(this.f4442L);
        }
    }

    public String toString() {
        switch (this.f4441H) {
            case 2:
                return "<" + this.f4442L + '>';
            default:
                return super.toString();
        }
    }
}

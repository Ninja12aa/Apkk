package W2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends p {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f4846M;

    /* renamed from: Q, reason: collision with root package name */
    public final float f4847Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(float f2, int i6) {
        super(0, Float.valueOf(Math.max(f2, 0.0f)));
        this.f4846M = i6;
        switch (i6) {
            case 1:
                super(2, Float.valueOf(Math.max(f2, 0.0f)));
                this.f4847Q = Math.max(f2, 0.0f);
                return;
            default:
                this.f4847Q = Math.max(f2, 0.0f);
                return;
        }
    }

    @Override // W2.p
    public final String toString() {
        switch (this.f4846M) {
            case 0:
                return "[Dash: length=" + this.f4847Q + "]";
            default:
                return "[Gap: length=" + this.f4847Q + "]";
        }
    }
}

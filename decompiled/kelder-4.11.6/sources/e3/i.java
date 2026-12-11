package e3;

/* loaded from: classes.dex */
public final class i extends q {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f8657U;

    /* renamed from: V, reason: collision with root package name */
    public final float f8658V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(float f6, int i5) {
        super(0, Float.valueOf(Math.max(f6, 0.0f)));
        this.f8657U = i5;
        switch (i5) {
            case 1:
                super(2, Float.valueOf(Math.max(f6, 0.0f)));
                this.f8658V = Math.max(f6, 0.0f);
                break;
            default:
                this.f8658V = Math.max(f6, 0.0f);
                break;
        }
    }

    @Override // e3.q
    public final String toString() {
        switch (this.f8657U) {
            case 0:
                return "[Dash: length=" + this.f8658V + "]";
            default:
                return "[Gap: length=" + this.f8658V + "]";
        }
    }
}

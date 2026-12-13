package N1;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public int f4472a;

    /* renamed from: b, reason: collision with root package name */
    public int f4473b;

    /* renamed from: c, reason: collision with root package name */
    public int f4474c;

    /* renamed from: d, reason: collision with root package name */
    public int f4475d;

    /* renamed from: e, reason: collision with root package name */
    public int f4476e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4477f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4478g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4479h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4480i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f4481j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4482k;
    public int l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public int f4483n;

    public final void a(int i9) {
        if ((this.f4475d & i9) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i9) + " but it is " + Integer.toBinaryString(this.f4475d));
    }

    public final int b() {
        return this.f4478g ? this.f4473b - this.f4474c : this.f4476e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f4472a + ", mData=null, mItemCount=" + this.f4476e + ", mIsMeasuring=" + this.f4480i + ", mPreviousLayoutItemCount=" + this.f4473b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f4474c + ", mStructureChanged=" + this.f4477f + ", mInPreLayout=" + this.f4478g + ", mRunSimpleAnimations=" + this.f4481j + ", mRunPredictiveAnimations=" + this.f4482k + '}';
    }
}

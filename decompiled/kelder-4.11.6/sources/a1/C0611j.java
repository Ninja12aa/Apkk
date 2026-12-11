package a1;

/* renamed from: a1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0611j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5207a;

    /* renamed from: b, reason: collision with root package name */
    public int f5208b;

    /* renamed from: c, reason: collision with root package name */
    public int f5209c;

    public C0611j(int i5) {
        this.f5207a = 1;
        this.f5208b = 2;
        this.f5209c = i5;
    }

    public String toString() {
        switch (this.f5207a) {
            case 0:
                return "LayoutState{mAvailable=0, mCurrentPosition=0, mItemDirection=0, mLayoutDirection=0, mStartLine=" + this.f5208b + ", mEndLine=" + this.f5209c + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0611j(int i5, int i6, int i7) {
        this.f5207a = i7;
        this.f5208b = i5;
        this.f5209c = i6;
    }

    public C0611j(int i5, byte b2) {
        this.f5207a = i5;
        switch (i5) {
            case 4:
                break;
            default:
                this.f5208b = -1;
                this.f5209c = -1;
                break;
        }
    }
}

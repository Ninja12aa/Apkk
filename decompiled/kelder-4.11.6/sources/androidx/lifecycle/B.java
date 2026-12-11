package androidx.lifecycle;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: S, reason: collision with root package name */
    public final F f6116S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f6117T;

    /* renamed from: U, reason: collision with root package name */
    public int f6118U = -1;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C f6119V;

    public B(C c6, F f6) {
        this.f6119V = c6;
        this.f6116S = f6;
    }

    public final void a(boolean z2) {
        if (z2 == this.f6117T) {
            return;
        }
        this.f6117T = z2;
        int i5 = z2 ? 1 : -1;
        C c6 = this.f6119V;
        c6.changeActiveCounter(i5);
        if (this.f6117T) {
            c6.dispatchingValue(this);
        }
    }

    public void b() {
    }

    public boolean d(InterfaceC0695u interfaceC0695u) {
        return false;
    }

    public abstract boolean e();
}

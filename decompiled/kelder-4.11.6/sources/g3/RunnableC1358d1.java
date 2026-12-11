package g3;

import java.util.Objects;

/* renamed from: g3.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1358d1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9513S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1361e1 f9514T;

    public RunnableC1358d1(C1361e1 c1361e1, int i5) {
        this.f9513S = i5;
        switch (i5) {
            case 1:
                Objects.requireNonNull(c1361e1);
                this.f9514T = c1361e1;
                break;
            default:
                Objects.requireNonNull(c1361e1);
                this.f9514T = c1361e1;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9513S) {
            case 0:
                C1361e1 c1361e1 = this.f9514T;
                c1361e1.f9533W = c1361e1.f9538b0;
                break;
            default:
                this.f9514T.f9538b0 = null;
                break;
        }
    }
}

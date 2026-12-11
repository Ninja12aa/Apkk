package androidx.fragment.app;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class D0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5828S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0666p f5829T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ F0 f5830U;

    public /* synthetic */ D0(C0666p c0666p, F0 f02, int i5) {
        this.f5828S = i5;
        this.f5829T = c0666p;
        this.f5830U = f02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5828S) {
            case 0:
                C0666p this$0 = this.f5829T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                F0 f02 = this.f5830U;
                if (this$0.f6047b.contains(f02)) {
                    int i5 = f02.f5851a;
                    View view = f02.f5853c.mView;
                    kotlin.jvm.internal.l.e(view, "operation.fragment.mView");
                    android.support.v4.media.session.a.a(i5, view, this$0.f6046a);
                    break;
                }
                break;
            case 1:
                C0666p this$02 = this.f5829T;
                kotlin.jvm.internal.l.f(this$02, "this$0");
                F0 operation = this.f5830U;
                kotlin.jvm.internal.l.f(operation, "$operation");
                this$02.a(operation);
                break;
            default:
                C0666p this$03 = this.f5829T;
                kotlin.jvm.internal.l.f(this$03, "this$0");
                F0 f03 = this.f5830U;
                this$03.f6047b.remove(f03);
                this$03.f6048c.remove(f03);
                break;
        }
    }
}

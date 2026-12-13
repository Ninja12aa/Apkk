package l0;

import android.view.View;

/* renamed from: l0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0945d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13899a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0954m f13900b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f13901c;

    public /* synthetic */ RunnableC0945d(C0954m c0954m, a0 a0Var, int i9) {
        this.f13899a = i9;
        this.f13900b = c0954m;
        this.f13901c = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13899a) {
            case 0:
                C0954m this$0 = this.f13900b;
                kotlin.jvm.internal.k.f(this$0, "this$0");
                a0 operation = this.f13901c;
                kotlin.jvm.internal.k.f(operation, "$operation");
                this$0.a(operation);
                break;
            case 1:
                C0954m this$02 = this.f13900b;
                kotlin.jvm.internal.k.f(this$02, "this$0");
                a0 a0Var = this.f13901c;
                if (this$02.f13920b.contains(a0Var)) {
                    int i9 = a0Var.f13871a;
                    View view = a0Var.f13873c.f13984U;
                    kotlin.jvm.internal.k.e(view, "operation.fragment.mView");
                    h.e.a(i9, view, this$02.f13919a);
                    break;
                }
                break;
            default:
                C0954m this$03 = this.f13900b;
                kotlin.jvm.internal.k.f(this$03, "this$0");
                a0 a0Var2 = this.f13901c;
                this$03.f13920b.remove(a0Var2);
                this$03.f13921c.remove(a0Var2);
                break;
        }
    }
}

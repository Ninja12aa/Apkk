package androidx.fragment.app;

import android.view.View;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController f14958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f14959c;

    public /* synthetic */ L(SpecialEffectsController specialEffectsController, SpecialEffectsController.Operation operation, int i10) {
        this.f14957a = i10;
        this.f14958b = specialEffectsController;
        this.f14959c = operation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SpecialEffectsController.Operation operation = this.f14959c;
        SpecialEffectsController this$0 = this.f14958b;
        switch (this.f14957a) {
            case 0:
                SpecialEffectsController.a aVar = SpecialEffectsController.f14960g;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                SpecialEffectsController.c operation2 = (SpecialEffectsController.c) operation;
                Intrinsics.checkNotNullParameter(operation2, "$operation");
                if (this$0.f14962b.contains(operation2)) {
                    SpecialEffectsController.Operation.State state = operation2.f14967a;
                    View view = operation2.f14969c.mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    state.applyState(view, this$0.f14961a);
                }
                break;
            default:
                int i10 = C1467d.f15003h;
                C1467d this$1 = (C1467d) this$0;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                Intrinsics.checkNotNullParameter(operation, "$operation");
                this$1.a(operation);
                break;
        }
    }
}

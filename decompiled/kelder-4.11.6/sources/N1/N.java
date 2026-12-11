package N1;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements View.OnClickListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2602S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f2603T;

    public /* synthetic */ N(View.OnCreateContextMenuListener onCreateContextMenuListener, int i5) {
        this.f2602S = i5;
        this.f2603T = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2602S) {
            case 0:
                V this$0 = (V) this.f2603T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                this$0.cancel();
                break;
            default:
                V1.h this$02 = (V1.h) this.f2603T;
                kotlin.jvm.internal.l.f(this$02, "this$0");
                this$02.m();
                break;
        }
    }
}

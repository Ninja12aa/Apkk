package M1;

import U1.C0622l;
import android.view.View;
import io.sentry.android.core.E0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class W implements View.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2033H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f2034L;

    public /* synthetic */ W(View.OnCreateContextMenuListener onCreateContextMenuListener, int i6) {
        this.f2033H = i6;
        this.f2034L = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2033H) {
            case 0:
                d0 d0Var = (d0) this.f2034L;
                G5.i.f("this$0", d0Var);
                d0Var.cancel();
                return;
            case 1:
                C0622l c0622l = (C0622l) this.f2034L;
                G5.i.f("this$0", c0622l);
                c0622l.V();
                return;
            default:
                ((E0) this.f2034L).cancel();
                return;
        }
    }
}

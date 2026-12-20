package E0;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: E0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0604z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1617b;

    public /* synthetic */ RunnableC0604z(View view, int i10) {
        this.f1616a = i10;
        this.f1617b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1616a) {
            case 0:
                View view = this.f1617b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            default:
                View view2 = this.f1617b;
                ((InputMethodManager) r0.a.b.b(view2.getContext(), InputMethodManager.class)).showSoftInput(view2, 1);
                break;
        }
    }
}

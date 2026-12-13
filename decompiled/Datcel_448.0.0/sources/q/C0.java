package q;

import android.database.DataSetObserver;

/* loaded from: classes.dex */
public final class C0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f15115a;

    public C0(F0 f02) {
        this.f15115a = f02;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        F0 f02 = this.f15115a;
        if (f02.f15139M.isShowing()) {
            f02.c();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f15115a.dismiss();
    }
}

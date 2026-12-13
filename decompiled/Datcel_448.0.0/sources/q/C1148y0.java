package q;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: q.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1148y0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f15420a;

    public C1148y0(F0 f02) {
        this.f15420a = f02;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i9, long j9) {
        C1136s0 c1136s0;
        if (i9 == -1 || (c1136s0 = this.f15420a.f15142c) == null) {
            return;
        }
        c1136s0.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}

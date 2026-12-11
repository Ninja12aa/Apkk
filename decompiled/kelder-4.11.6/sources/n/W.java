package n;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class W implements AdapterView.OnItemSelectedListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ AbstractC1596d0 f11102S;

    public W(AbstractC1596d0 abstractC1596d0) {
        this.f11102S = abstractC1596d0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i5, long j) {
        C1604h0 c1604h0;
        if (i5 == -1 || (c1604h0 = this.f11102S.f11114U) == null) {
            return;
        }
        c1604h0.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}

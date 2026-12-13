package l4;

import android.view.View;
import android.widget.AdapterView;
import q.F0;
import q.L;
import q.O;

/* loaded from: classes.dex */
public final class s implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14133a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14134b;

    public /* synthetic */ s(Object obj, int i9) {
        this.f14133a = i9;
        this.f14134b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        Object item;
        switch (this.f14133a) {
            case 0:
                u uVar = (u) this.f14134b;
                if (i9 < 0) {
                    F0 f02 = uVar.f14138e;
                    item = !f02.f15139M.isShowing() ? null : f02.f15142c.getSelectedItem();
                } else {
                    item = uVar.getAdapter().getItem(i9);
                }
                u.a(uVar, item);
                AdapterView.OnItemClickListener onItemClickListener = uVar.getOnItemClickListener();
                F0 f03 = uVar.f14138e;
                if (onItemClickListener != null) {
                    if (view == null || i9 < 0) {
                        view = f03.f15139M.isShowing() ? f03.f15142c.getSelectedView() : null;
                        i9 = !f03.f15139M.isShowing() ? -1 : f03.f15142c.getSelectedItemPosition();
                        j9 = !f03.f15139M.isShowing() ? Long.MIN_VALUE : f03.f15142c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(f03.f15142c, view, i9, j9);
                }
                f03.dismiss();
                break;
            default:
                L l = (L) this.f14134b;
                l.f15171T.setSelection(i9);
                O o8 = l.f15171T;
                if (o8.getOnItemClickListener() != null) {
                    o8.performItemClick(view, i9, l.f15168Q.getItemId(i9));
                }
                l.dismiss();
                break;
        }
    }
}

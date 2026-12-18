package androidx.core.widget;

import android.widget.ListView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: v, reason: collision with root package name */
    private final ListView f3121v;

    public f(ListView listView) {
        super(listView);
        this.f3121v = listView;
    }

    @Override // androidx.core.widget.a
    public boolean a(int i6) {
        return false;
    }

    @Override // androidx.core.widget.a
    public boolean b(int i6) {
        ListView listView = this.f3121v;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i7 = firstVisiblePosition + childCount;
        if (i6 > 0) {
            if (i7 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i6 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.a
    public void j(int i6, int i7) {
        g.b(this.f3121v, i7);
    }
}

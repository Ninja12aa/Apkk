package K0;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ListViewAutoScrollHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ListView f4131r;

    public f(@NonNull ListView listView) {
        super(listView);
        this.f4131r = listView;
    }

    @Override // K0.a
    public final boolean a(int i10) {
        ListView listView = this.f4131r;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // K0.a
    public final void f(int i10) {
        this.f4131r.scrollListBy(i10);
    }
}

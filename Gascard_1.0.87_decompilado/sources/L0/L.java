package L0;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1775a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f1776b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f1777c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final int f1778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1779e;

    public L(StaggeredGridLayoutManager staggeredGridLayoutManager, int i6) {
        this.f1779e = staggeredGridLayoutManager;
        this.f1778d = i6;
    }

    public final int a(int i6) {
        int i7 = this.f1777c;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        if (this.f1775a.size() == 0) {
            return i6;
        }
        View view = (View) this.f1775a.get(r3.size() - 1);
        H h6 = (H) view.getLayoutParams();
        this.f1777c = this.f1779e.j.e(view);
        h6.getClass();
        return this.f1777c;
    }
}

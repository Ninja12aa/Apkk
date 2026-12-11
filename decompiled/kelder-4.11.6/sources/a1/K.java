package a1;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5147a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f5148b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f5149c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final int f5150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f5151e;

    public K(StaggeredGridLayoutManager staggeredGridLayoutManager, int i5) {
        this.f5151e = staggeredGridLayoutManager;
        this.f5150d = i5;
    }

    public final int a(int i5) {
        int i6 = this.f5149c;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        if (this.f5147a.size() == 0) {
            return i5;
        }
        View view = (View) this.f5147a.get(r3.size() - 1);
        H h6 = (H) view.getLayoutParams();
        this.f5149c = this.f5151e.j.v(view);
        h6.getClass();
        return this.f5149c;
    }
}

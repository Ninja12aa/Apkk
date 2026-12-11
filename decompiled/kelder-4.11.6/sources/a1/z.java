package a1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5236a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f5237b;

    /* renamed from: c, reason: collision with root package name */
    public int f5238c;

    /* renamed from: d, reason: collision with root package name */
    public int f5239d;

    /* renamed from: e, reason: collision with root package name */
    public y f5240e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5241f;

    public z(RecyclerView recyclerView) {
        this.f5241f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f5236a = arrayList;
        this.f5237b = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f5238c = 2;
        this.f5239d = 2;
    }

    public final void a(int i5) {
        RecyclerView recyclerView = this.f5241f;
        C c6 = recyclerView.f6254P0;
        if (i5 < 0 || i5 >= c6.a()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i5 + "(" + i5 + "). Item count:" + c6.a() + recyclerView.h());
        }
        boolean z2 = c6.f5121c;
        ArrayList arrayList = this.f5236a;
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList2 = (ArrayList) recyclerView.f6263V.f65V;
        if (arrayList2.size() > 0) {
            RecyclerView.j((View) arrayList2.get(0));
            throw null;
        }
        ArrayList arrayList3 = this.f5237b;
        if (arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            throw new ClassCastException();
        }
        int j = recyclerView.f6261U.j(i5, 0);
        if (j >= 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i5 + "(offset:" + j + ").state:" + c6.a() + recyclerView.h());
    }

    public final void b() {
        this.f5239d = this.f5238c;
        ArrayList arrayList = this.f5237b;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.size() <= this.f5239d) {
            return;
        }
        if (arrayList.get(size) != null) {
            throw new ClassCastException();
        }
        int[] iArr = RecyclerView.f6236Z0;
        throw null;
    }
}

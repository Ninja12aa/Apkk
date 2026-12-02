package L0;

import B.AbstractC0025m0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1861a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1862b;

    /* renamed from: c, reason: collision with root package name */
    public int f1863c;

    /* renamed from: d, reason: collision with root package name */
    public int f1864d;

    /* renamed from: e, reason: collision with root package name */
    public x f1865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1866f;

    public y(RecyclerView recyclerView) {
        this.f1866f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1861a = arrayList;
        this.f1862b = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f1863c = 2;
        this.f1864d = 2;
    }

    public final void a(int i6) {
        RecyclerView recyclerView = this.f1866f;
        C c6 = recyclerView.f6121Q0;
        if (i6 >= 0 && i6 < c6.a()) {
            boolean z3 = c6.f1748c;
            ArrayList arrayList = this.f1861a;
            if (arrayList.size() <= 0) {
                ArrayList arrayList2 = (ArrayList) recyclerView.f6120Q.f12440Q;
                if (arrayList2.size() <= 0) {
                    ArrayList arrayList3 = this.f1862b;
                    if (arrayList3.size() <= 0) {
                        int m6 = recyclerView.f6115M.m(i6, 0);
                        if (m6 >= 0) {
                            throw null;
                        }
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i6 + "(offset:" + m6 + ").state:" + c6.a() + recyclerView.h());
                    }
                    throw AbstractC0025m0.g(arrayList3, 0);
                }
                RecyclerView.j((View) arrayList2.get(0));
                throw null;
            }
            throw AbstractC0025m0.g(arrayList, 0);
        }
        throw new IndexOutOfBoundsException("Invalid item position " + i6 + "(" + i6 + "). Item count:" + c6.a() + recyclerView.h());
    }

    public final void b() {
        this.f1864d = this.f1863c;
        ArrayList arrayList = this.f1862b;
        int size = arrayList.size() - 1;
        if (size >= 0 && arrayList.size() > this.f1864d) {
            if (arrayList.get(size) == null) {
                int[] iArr = RecyclerView.f6098a1;
                throw null;
            }
            throw new ClassCastException();
        }
    }
}

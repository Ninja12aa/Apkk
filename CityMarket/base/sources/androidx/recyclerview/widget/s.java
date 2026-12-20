package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: RecyclerView.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements a.InterfaceC0197a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f15892a;

    public s(RecyclerView recyclerView) {
        this.f15892a = recyclerView;
    }

    public final void a(a.b bVar) {
        int i10 = bVar.f15757a;
        RecyclerView recyclerView = this.f15892a;
        if (i10 == 1) {
            recyclerView.f15557l.V(bVar.f15758b, bVar.f15760d);
            return;
        }
        if (i10 == 2) {
            recyclerView.f15557l.Y(bVar.f15758b, bVar.f15760d);
        } else if (i10 == 4) {
            recyclerView.f15557l.Z(bVar.f15758b, bVar.f15760d);
        } else {
            if (i10 != 8) {
                return;
            }
            recyclerView.f15557l.X(bVar.f15758b, bVar.f15760d);
        }
    }

    public final RecyclerView.A b(int i10) {
        RecyclerView recyclerView = this.f15892a;
        int iH = recyclerView.f15543e.h();
        RecyclerView.A a10 = null;
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f15543e.g(i11));
            if (aI != null && !aI.i() && aI.f15587c == i10) {
                if (!recyclerView.f15543e.f15763c.contains(aI.f15585a)) {
                    a10 = aI;
                    break;
                }
                a10 = aI;
            }
        }
        if (a10 == null || recyclerView.f15543e.f15763c.contains(a10.f15585a)) {
            return null;
        }
        return a10;
    }

    public final void c(Object obj, int i10, int i11) {
        int i12;
        int i13;
        RecyclerView recyclerView = this.f15892a;
        int iH = recyclerView.f15543e.h();
        int i14 = i11 + i10;
        for (int i15 = 0; i15 < iH; i15++) {
            View viewG = recyclerView.f15543e.g(i15);
            RecyclerView.A aI = RecyclerView.I(viewG);
            if (aI != null && !aI.p() && (i13 = aI.f15587c) >= i10 && i13 < i14) {
                aI.a(2);
                if (obj == null) {
                    aI.a(1024);
                } else if ((1024 & aI.f15594j) == 0) {
                    if (aI.f15595k == null) {
                        ArrayList arrayList = new ArrayList();
                        aI.f15595k = arrayList;
                        aI.f15596l = Collections.unmodifiableList(arrayList);
                    }
                    aI.f15595k.add(obj);
                }
                ((RecyclerView.n) viewG.getLayoutParams()).f15643c = true;
            }
        }
        RecyclerView.s sVar = recyclerView.f15537b;
        ArrayList<RecyclerView.A> arrayList2 = sVar.f15653c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.A a10 = arrayList2.get(size);
            if (a10 != null && (i12 = a10.f15587c) >= i10 && i12 < i14) {
                a10.a(2);
                sVar.e(size);
            }
        }
        recyclerView.f15552i0 = true;
    }

    public final void d(int i10, int i11) {
        RecyclerView recyclerView = this.f15892a;
        int iH = recyclerView.f15543e.h();
        for (int i12 = 0; i12 < iH; i12++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f15543e.g(i12));
            if (aI != null && !aI.p() && aI.f15587c >= i10) {
                aI.m(i11, false);
                recyclerView.f15544e0.f15682f = true;
            }
        }
        ArrayList<RecyclerView.A> arrayList = recyclerView.f15537b.f15653c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.A a10 = arrayList.get(i13);
            if (a10 != null && a10.f15587c >= i10) {
                a10.m(i11, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f15550h0 = true;
    }

    public final void e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        RecyclerView recyclerView = this.f15892a;
        int iH = recyclerView.f15543e.h();
        int i19 = -1;
        if (i10 < i11) {
            i13 = i10;
            i12 = i11;
            i14 = -1;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i20 = 0; i20 < iH; i20++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f15543e.g(i20));
            if (aI != null && (i18 = aI.f15587c) >= i13 && i18 <= i12) {
                if (i18 == i10) {
                    aI.m(i11 - i10, false);
                } else {
                    aI.m(i14, false);
                }
                recyclerView.f15544e0.f15682f = true;
            }
        }
        RecyclerView.s sVar = recyclerView.f15537b;
        sVar.getClass();
        if (i10 < i11) {
            i16 = i10;
            i15 = i11;
        } else {
            i15 = i10;
            i16 = i11;
            i19 = 1;
        }
        ArrayList<RecyclerView.A> arrayList = sVar.f15653c;
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            RecyclerView.A a10 = arrayList.get(i21);
            if (a10 != null && (i17 = a10.f15587c) >= i16 && i17 <= i15) {
                if (i17 == i10) {
                    a10.m(i11 - i10, false);
                } else {
                    a10.m(i19, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f15550h0 = true;
    }
}

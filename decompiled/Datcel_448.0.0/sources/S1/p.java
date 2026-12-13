package S1;

import J5.B;
import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import x.C1427e;
import x.C1429g;

/* loaded from: classes.dex */
public final class p implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public m f6259a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f6260b;

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e2 A[EDGE_INSN: B:117:0x01e2->B:118:0x01e2 BREAK  A[LOOP:1: B:17:0x0087->B:29:0x01d9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        ArrayList arrayList;
        m mVar;
        int i9;
        C1427e c1427e;
        C1427e c1427e2;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        k kVar;
        View view;
        boolean z8;
        s sVar;
        View view2;
        boolean z9;
        boolean z10 = true;
        FrameLayout frameLayout = this.f6260b;
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        frameLayout.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = q.f6263c;
        FrameLayout frameLayout2 = this.f6260b;
        if (!arrayList2.remove(frameLayout2)) {
            return true;
        }
        C1427e b9 = q.b();
        ArrayList arrayList3 = (ArrayList) b9.get(frameLayout2);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            b9.put(frameLayout2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList = new ArrayList(arrayList3);
            mVar = this.f6259a;
            arrayList3.add(mVar);
            mVar.a(new o(this, b9));
            i9 = 0;
            mVar.h(frameLayout2, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).w(frameLayout2);
                }
            }
            mVar.f6254x = new ArrayList();
            mVar.f6255y = new ArrayList();
            B b10 = mVar.f6250t;
            B b11 = mVar.f6251u;
            c1427e = new C1427e((C1427e) b10.f3830b);
            c1427e2 = new C1427e((C1427e) b11.f3830b);
            i10 = 0;
            while (true) {
                iArr = mVar.f6253w;
                if (i10 < iArr.length) {
                    break;
                }
                int i14 = iArr[i10];
                if (i14 == z10) {
                    z8 = z10;
                    for (int i15 = c1427e.f17364c - 1; i15 >= 0; i15--) {
                        View view3 = (View) c1427e.f(i15);
                        if (view3 != null && mVar.s(view3) && (sVar = (s) c1427e2.remove(view3)) != null && mVar.s(sVar.f6268b)) {
                            mVar.f6254x.add((s) c1427e.g(i15));
                            mVar.f6255y.add(sVar);
                        }
                    }
                } else if (i14 == 2) {
                    z8 = z10;
                    C1427e c1427e3 = (C1427e) b10.f3833e;
                    int i16 = c1427e3.f17364c;
                    for (int i17 = 0; i17 < i16; i17++) {
                        View view4 = (View) c1427e3.j(i17);
                        if (view4 != null && mVar.s(view4)) {
                            View view5 = (View) ((C1427e) b11.f3833e).get(c1427e3.f(i17));
                            if (view5 != null && mVar.s(view5)) {
                                s sVar2 = (s) c1427e.get(view4);
                                s sVar3 = (s) c1427e2.get(view5);
                                if (sVar2 != null && sVar3 != null) {
                                    mVar.f6254x.add(sVar2);
                                    mVar.f6255y.add(sVar3);
                                    c1427e.remove(view4);
                                    c1427e2.remove(view5);
                                }
                            }
                        }
                    }
                } else if (i14 != 3) {
                    if (i14 == 4) {
                        C1429g c1429g = (C1429g) b10.f3832d;
                        int e9 = c1429g.e();
                        int i18 = i9;
                        while (i18 < e9) {
                            View view6 = (View) c1429g.f(i18);
                            if (view6 == null || !mVar.s(view6)) {
                                z9 = z10;
                            } else {
                                z9 = z10;
                                View view7 = (View) ((C1429g) b11.f3832d).b(c1429g.c(i18));
                                if (view7 != null && mVar.s(view7)) {
                                    s sVar4 = (s) c1427e.get(view6);
                                    s sVar5 = (s) c1427e2.get(view7);
                                    if (sVar4 != null && sVar5 != null) {
                                        mVar.f6254x.add(sVar4);
                                        mVar.f6255y.add(sVar5);
                                        c1427e.remove(view6);
                                        c1427e2.remove(view7);
                                    }
                                }
                            }
                            i18++;
                            z10 = z9;
                        }
                    }
                    z8 = z10;
                } else {
                    z8 = z10;
                    SparseArray sparseArray = (SparseArray) b10.f3831c;
                    SparseArray sparseArray2 = (SparseArray) b11.f3831c;
                    int size = sparseArray.size();
                    for (int i19 = 0; i19 < size; i19++) {
                        View view8 = (View) sparseArray.valueAt(i19);
                        if (view8 != null && mVar.s(view8) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i19))) != null && mVar.s(view2)) {
                            s sVar6 = (s) c1427e.get(view8);
                            s sVar7 = (s) c1427e2.get(view2);
                            if (sVar6 != null && sVar7 != null) {
                                mVar.f6254x.add(sVar6);
                                mVar.f6255y.add(sVar7);
                                c1427e.remove(view8);
                                c1427e2.remove(view2);
                            }
                        }
                    }
                }
                i10++;
                z10 = z8;
                i9 = 0;
            }
            boolean z11 = z10;
            for (i11 = 0; i11 < c1427e.f17364c; i11++) {
                s sVar8 = (s) c1427e.j(i11);
                if (mVar.s(sVar8.f6268b)) {
                    mVar.f6254x.add(sVar8);
                    mVar.f6255y.add(null);
                }
            }
            for (i12 = 0; i12 < c1427e2.f17364c; i12++) {
                s sVar9 = (s) c1427e2.j(i12);
                if (mVar.s(sVar9.f6268b)) {
                    mVar.f6255y.add(sVar9);
                    mVar.f6254x.add(null);
                }
            }
            C1427e o8 = m.o();
            int i20 = o8.f17364c;
            u uVar = t.f6270a;
            WindowId windowId = frameLayout2.getWindowId();
            i13 = i20 - 1;
            while (i13 >= 0) {
                Animator animator = (Animator) o8.f(i13);
                if (animator != null && (kVar = (k) o8.get(animator)) != null && (view = kVar.f6230a) != null && kVar.f6233d.f6286a.equals(windowId)) {
                    boolean z12 = z11;
                    s q4 = mVar.q(view, z12);
                    s n2 = mVar.n(view, z12);
                    if (q4 == null && n2 == null) {
                        n2 = (s) ((C1427e) mVar.f6251u.f3830b).get(view);
                    }
                    if ((q4 != null || n2 != null) && kVar.f6234e.r(kVar.f6232c, n2)) {
                        if (animator.isRunning() || animator.isStarted()) {
                            animator.cancel();
                        } else {
                            o8.remove(animator);
                        }
                    }
                }
                i13--;
                z11 = true;
            }
            mVar.l(frameLayout2, mVar.f6250t, mVar.f6251u, mVar.f6254x, mVar.f6255y);
            mVar.x();
            return true;
        }
        arrayList = null;
        mVar = this.f6259a;
        arrayList3.add(mVar);
        mVar.a(new o(this, b9));
        i9 = 0;
        mVar.h(frameLayout2, false);
        if (arrayList != null) {
        }
        mVar.f6254x = new ArrayList();
        mVar.f6255y = new ArrayList();
        B b102 = mVar.f6250t;
        B b112 = mVar.f6251u;
        c1427e = new C1427e((C1427e) b102.f3830b);
        c1427e2 = new C1427e((C1427e) b112.f3830b);
        i10 = 0;
        while (true) {
            iArr = mVar.f6253w;
            if (i10 < iArr.length) {
            }
            i10++;
            z10 = z8;
            i9 = 0;
        }
        boolean z112 = z10;
        while (i11 < c1427e.f17364c) {
        }
        while (i12 < c1427e2.f17364c) {
        }
        C1427e o82 = m.o();
        int i202 = o82.f17364c;
        u uVar2 = t.f6270a;
        WindowId windowId2 = frameLayout2.getWindowId();
        i13 = i202 - 1;
        while (i13 >= 0) {
        }
        mVar.l(frameLayout2, mVar.f6250t, mVar.f6251u, mVar.f6254x, mVar.f6255y);
        mVar.x();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        FrameLayout frameLayout = this.f6260b;
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        frameLayout.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = q.f6263c;
        FrameLayout frameLayout2 = this.f6260b;
        arrayList.remove(frameLayout2);
        ArrayList arrayList2 = (ArrayList) q.b().get(frameLayout2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((m) it.next()).w(frameLayout2);
            }
        }
        this.f6259a.i(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}

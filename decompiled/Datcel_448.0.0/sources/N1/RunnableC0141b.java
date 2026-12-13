package N1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: N1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0141b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0147h f4519c;

    public /* synthetic */ RunnableC0141b(C0147h c0147h, ArrayList arrayList, int i9) {
        this.f4517a = i9;
        this.f4519c = c0147h;
        this.f4518b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4517a) {
            case 0:
                ArrayList arrayList = this.f4518b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    C0147h c0147h = this.f4519c;
                    if (!hasNext) {
                        arrayList.clear();
                        c0147h.m.remove(arrayList);
                        break;
                    } else {
                        C0146g c0146g = (C0146g) it.next();
                        X x8 = c0146g.f4570a;
                        c0147h.getClass();
                        View view = x8.f4492a;
                        int i9 = c0146g.f4573d - c0146g.f4571b;
                        int i10 = c0146g.f4574e - c0146g.f4572c;
                        if (i9 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i10 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        c0147h.f4589p.add(x8);
                        animate.setDuration(c0147h.f4427e).setListener(new C0143d(c0147h, x8, i9, view, i10, animate)).start();
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f4518b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    C0147h c0147h2 = this.f4519c;
                    if (!hasNext2) {
                        arrayList2.clear();
                        c0147h2.f4587n.remove(arrayList2);
                        break;
                    } else {
                        C0145f c0145f = (C0145f) it2.next();
                        c0147h2.getClass();
                        X x9 = c0145f.f4558a;
                        View view2 = x9 == null ? null : x9.f4492a;
                        X x10 = c0145f.f4559b;
                        View view3 = x10 != null ? x10.f4492a : null;
                        ArrayList arrayList3 = c0147h2.f4591r;
                        long j9 = c0147h2.f4428f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j9);
                            arrayList3.add(c0145f.f4558a);
                            duration.translationX(c0145f.f4562e - c0145f.f4560c);
                            duration.translationY(c0145f.f4563f - c0145f.f4561d);
                            duration.alpha(0.0f).setListener(new C0144e(c0147h2, c0145f, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList3.add(c0145f.f4559b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j9).alpha(1.0f).setListener(new C0144e(c0147h2, c0145f, animate2, view3, 1)).start();
                        }
                    }
                }
            default:
                ArrayList arrayList4 = this.f4518b;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it3.hasNext();
                    C0147h c0147h3 = this.f4519c;
                    if (!hasNext3) {
                        arrayList4.clear();
                        c0147h3.l.remove(arrayList4);
                        break;
                    } else {
                        X x11 = (X) it3.next();
                        c0147h3.getClass();
                        View view4 = x11.f4492a;
                        ViewPropertyAnimator animate3 = view4.animate();
                        c0147h3.f4588o.add(x11);
                        animate3.alpha(1.0f).setDuration(c0147h3.f4425c).setListener(new C0142c(c0147h3, x11, view4, animate3)).start();
                    }
                }
        }
    }
}

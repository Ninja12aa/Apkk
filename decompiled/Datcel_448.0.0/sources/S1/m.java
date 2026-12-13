package S1;

import J5.B;
import U.D;
import U.L;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;
import u7.AbstractC1330t;
import x.AbstractC1430h;
import x.C1427e;
import x.C1429g;
import y.AbstractC1503a;
import z5.C1563d;

/* loaded from: classes.dex */
public abstract class m implements Cloneable {

    /* renamed from: G, reason: collision with root package name */
    public static final int[] f6235G = {2, 1, 3, 4};

    /* renamed from: H, reason: collision with root package name */
    public static final C1563d f6236H = new C1563d(19);

    /* renamed from: I, reason: collision with root package name */
    public static final ThreadLocal f6237I = new ThreadLocal();

    /* renamed from: x, reason: collision with root package name */
    public ArrayList f6254x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f6255y;

    /* renamed from: a, reason: collision with root package name */
    public final String f6244a = getClass().getName();

    /* renamed from: b, reason: collision with root package name */
    public long f6245b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f6246c = -1;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f6247d = null;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f6248e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f6249f = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public B f6250t = new B(10);

    /* renamed from: u, reason: collision with root package name */
    public B f6251u = new B(10);

    /* renamed from: v, reason: collision with root package name */
    public a f6252v = null;

    /* renamed from: w, reason: collision with root package name */
    public final int[] f6253w = f6235G;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f6256z = new ArrayList();

    /* renamed from: A, reason: collision with root package name */
    public int f6238A = 0;

    /* renamed from: B, reason: collision with root package name */
    public boolean f6239B = false;

    /* renamed from: C, reason: collision with root package name */
    public boolean f6240C = false;

    /* renamed from: D, reason: collision with root package name */
    public ArrayList f6241D = null;

    /* renamed from: E, reason: collision with root package name */
    public ArrayList f6242E = new ArrayList();

    /* renamed from: F, reason: collision with root package name */
    public C1563d f6243F = f6236H;

    public static void b(B b9, View view, s sVar) {
        ((C1427e) b9.f3830b).put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) b9.f3831c;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = L.f6624a;
        String f9 = D.f(view);
        if (f9 != null) {
            C1427e c1427e = (C1427e) b9.f3833e;
            if (c1427e.containsKey(f9)) {
                c1427e.put(f9, null);
            } else {
                c1427e.put(f9, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C1429g c1429g = (C1429g) b9.f3832d;
                if (c1429g.f17356a) {
                    int i9 = c1429g.f17359d;
                    long[] jArr = c1429g.f17357b;
                    Object[] objArr = c1429g.f17358c;
                    int i10 = 0;
                    for (int i11 = 0; i11 < i9; i11++) {
                        Object obj = objArr[i11];
                        if (obj != AbstractC1430h.f17360a) {
                            if (i11 != i10) {
                                jArr[i10] = jArr[i11];
                                objArr[i10] = obj;
                                objArr[i11] = null;
                            }
                            i10++;
                        }
                    }
                    c1429g.f17356a = false;
                    c1429g.f17359d = i10;
                }
                if (AbstractC1503a.b(c1429g.f17357b, c1429g.f17359d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c1429g.d(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) c1429g.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c1429g.d(null, itemIdAtPosition);
                }
            }
        }
    }

    public static C1427e o() {
        ThreadLocal threadLocal = f6237I;
        C1427e c1427e = (C1427e) threadLocal.get();
        if (c1427e != null) {
            return c1427e;
        }
        C1427e c1427e2 = new C1427e(0);
        threadLocal.set(c1427e2);
        return c1427e2;
    }

    public static boolean t(s sVar, s sVar2, String str) {
        Object obj = sVar.f6267a.get(str);
        Object obj2 = sVar2.f6267a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(TimeInterpolator timeInterpolator) {
        this.f6247d = timeInterpolator;
    }

    public void B(C1563d c1563d) {
        if (c1563d == null) {
            this.f6243F = f6236H;
        } else {
            this.f6243F = c1563d;
        }
    }

    public void D(long j9) {
        this.f6245b = j9;
    }

    public final void E() {
        if (this.f6238A == 0) {
            ArrayList arrayList = this.f6241D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6241D.clone();
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((l) arrayList2.get(i9)).a(this);
                }
            }
            this.f6240C = false;
        }
        this.f6238A++;
    }

    public String F(String str) {
        StringBuilder b9 = B.j.b(str);
        b9.append(getClass().getSimpleName());
        b9.append("@");
        b9.append(Integer.toHexString(hashCode()));
        b9.append(": ");
        String sb = b9.toString();
        if (this.f6246c != -1) {
            sb = U4.e.j(B.j.c(sb, "dur("), this.f6246c, ") ");
        }
        if (this.f6245b != -1) {
            sb = U4.e.j(B.j.c(sb, "dly("), this.f6245b, ") ");
        }
        if (this.f6247d != null) {
            StringBuilder c3 = B.j.c(sb, "interp(");
            c3.append(this.f6247d);
            c3.append(") ");
            sb = c3.toString();
        }
        ArrayList arrayList = this.f6248e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6249f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return sb;
        }
        String c9 = AbstractC1330t.c(sb, "tgts(");
        if (arrayList.size() > 0) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                if (i9 > 0) {
                    c9 = AbstractC1330t.c(c9, ", ");
                }
                StringBuilder b10 = B.j.b(c9);
                b10.append(arrayList.get(i9));
                c9 = b10.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                if (i10 > 0) {
                    c9 = AbstractC1330t.c(c9, ", ");
                }
                StringBuilder b11 = B.j.b(c9);
                b11.append(arrayList2.get(i10));
                c9 = b11.toString();
            }
        }
        return AbstractC1330t.c(c9, ")");
    }

    public void a(l lVar) {
        if (this.f6241D == null) {
            this.f6241D = new ArrayList();
        }
        this.f6241D.add(lVar);
    }

    public void c() {
        ArrayList arrayList = this.f6256z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.f6241D;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.f6241D.clone();
        int size2 = arrayList3.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((l) arrayList3.get(i9)).e();
        }
    }

    public abstract void d(s sVar);

    public final void e(View view, boolean z8) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s sVar = new s(view);
            if (z8) {
                g(sVar);
            } else {
                d(sVar);
            }
            sVar.f6269c.add(this);
            f(sVar);
            if (z8) {
                b(this.f6250t, view, sVar);
            } else {
                b(this.f6251u, view, sVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                e(viewGroup.getChildAt(i9), z8);
            }
        }
    }

    public abstract void g(s sVar);

    public final void h(FrameLayout frameLayout, boolean z8) {
        i(z8);
        ArrayList arrayList = this.f6248e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6249f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(frameLayout, z8);
            return;
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            View findViewById = frameLayout.findViewById(((Integer) arrayList.get(i9)).intValue());
            if (findViewById != null) {
                s sVar = new s(findViewById);
                if (z8) {
                    g(sVar);
                } else {
                    d(sVar);
                }
                sVar.f6269c.add(this);
                f(sVar);
                if (z8) {
                    b(this.f6250t, findViewById, sVar);
                } else {
                    b(this.f6251u, findViewById, sVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            View view = (View) arrayList2.get(i10);
            s sVar2 = new s(view);
            if (z8) {
                g(sVar2);
            } else {
                d(sVar2);
            }
            sVar2.f6269c.add(this);
            f(sVar2);
            if (z8) {
                b(this.f6250t, view, sVar2);
            } else {
                b(this.f6251u, view, sVar2);
            }
        }
    }

    public final void i(boolean z8) {
        if (z8) {
            ((C1427e) this.f6250t.f3830b).clear();
            ((SparseArray) this.f6250t.f3831c).clear();
            ((C1429g) this.f6250t.f3832d).a();
        } else {
            ((C1427e) this.f6251u.f3830b).clear();
            ((SparseArray) this.f6251u.f3831c).clear();
            ((C1429g) this.f6251u.f3832d).a();
        }
    }

    @Override // 
    /* renamed from: j */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.f6242E = new ArrayList();
            mVar.f6250t = new B(10);
            mVar.f6251u = new B(10);
            mVar.f6254x = null;
            mVar.f6255y = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(FrameLayout frameLayout, s sVar, s sVar2) {
        return null;
    }

    public void l(FrameLayout frameLayout, B b9, B b10, ArrayList arrayList, ArrayList arrayList2) {
        Animator k2;
        int i9;
        int i10;
        View view;
        s sVar;
        Animator animator;
        s sVar2;
        C1427e o8 = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            s sVar3 = (s) arrayList.get(i11);
            s sVar4 = (s) arrayList2.get(i11);
            if (sVar3 != null && !sVar3.f6269c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f6269c.contains(this)) {
                sVar4 = null;
            }
            if (!(sVar3 == null && sVar4 == null) && ((sVar3 == null || sVar4 == null || r(sVar3, sVar4)) && (k2 = k(frameLayout, sVar3, sVar4)) != null)) {
                String str = this.f6244a;
                if (sVar4 != null) {
                    String[] p9 = p();
                    view = sVar4.f6268b;
                    if (p9 != null && p9.length > 0) {
                        sVar2 = new s(view);
                        s sVar5 = (s) ((C1427e) b10.f3830b).get(view);
                        i9 = size;
                        if (sVar5 != null) {
                            int i12 = 0;
                            while (i12 < p9.length) {
                                HashMap hashMap = sVar2.f6267a;
                                int i13 = i11;
                                String str2 = p9[i12];
                                hashMap.put(str2, sVar5.f6267a.get(str2));
                                i12++;
                                i11 = i13;
                            }
                        }
                        i10 = i11;
                        int i14 = o8.f17364c;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                animator = k2;
                                break;
                            }
                            k kVar = (k) o8.get((Animator) o8.f(i15));
                            if (kVar.f6232c != null && kVar.f6230a == view && kVar.f6231b.equals(str) && kVar.f6232c.equals(sVar2)) {
                                animator = null;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        i9 = size;
                        i10 = i11;
                        animator = k2;
                        sVar2 = null;
                    }
                    k2 = animator;
                    sVar = sVar2;
                } else {
                    i9 = size;
                    i10 = i11;
                    view = sVar3.f6268b;
                    sVar = null;
                }
                if (k2 != null) {
                    u uVar = t.f6270a;
                    y yVar = new y(frameLayout);
                    k kVar2 = new k();
                    kVar2.f6230a = view;
                    kVar2.f6231b = str;
                    kVar2.f6232c = sVar;
                    kVar2.f6233d = yVar;
                    kVar2.f6234e = this;
                    o8.put(k2, kVar2);
                    this.f6242E.add(k2);
                }
            } else {
                i9 = size;
                i10 = i11;
            }
            i11 = i10 + 1;
            size = i9;
        }
        if (sparseIntArray.size() != 0) {
            for (int i16 = 0; i16 < sparseIntArray.size(); i16++) {
                Animator animator2 = (Animator) this.f6242E.get(sparseIntArray.keyAt(i16));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i16) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i9 = this.f6238A - 1;
        this.f6238A = i9;
        if (i9 == 0) {
            ArrayList arrayList = this.f6241D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6241D.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((l) arrayList2.get(i10)).c(this);
                }
            }
            for (int i11 = 0; i11 < ((C1429g) this.f6250t.f3832d).e(); i11++) {
                View view = (View) ((C1429g) this.f6250t.f3832d).f(i11);
                if (view != null) {
                    WeakHashMap weakHashMap = L.f6624a;
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < ((C1429g) this.f6251u.f3832d).e(); i12++) {
                View view2 = (View) ((C1429g) this.f6251u.f3832d).f(i12);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = L.f6624a;
                    view2.setHasTransientState(false);
                }
            }
            this.f6240C = true;
        }
    }

    public final s n(View view, boolean z8) {
        a aVar = this.f6252v;
        if (aVar != null) {
            return aVar.n(view, z8);
        }
        ArrayList arrayList = z8 ? this.f6254x : this.f6255y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            }
            s sVar = (s) arrayList.get(i9);
            if (sVar == null) {
                return null;
            }
            if (sVar.f6268b == view) {
                break;
            }
            i9++;
        }
        if (i9 >= 0) {
            return (s) (z8 ? this.f6255y : this.f6254x).get(i9);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public final s q(View view, boolean z8) {
        a aVar = this.f6252v;
        if (aVar != null) {
            return aVar.q(view, z8);
        }
        return (s) ((C1427e) (z8 ? this.f6250t : this.f6251u).f3830b).get(view);
    }

    public boolean r(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] p9 = p();
            if (p9 != null) {
                for (String str : p9) {
                    if (t(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = sVar.f6267a.keySet().iterator();
                while (it.hasNext()) {
                    if (t(sVar, sVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f6248e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6249f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return F(StringUtils.EMPTY);
    }

    public void u(ViewGroup viewGroup) {
        if (this.f6240C) {
            return;
        }
        ArrayList arrayList = this.f6256z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).pause();
        }
        ArrayList arrayList2 = this.f6241D;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.f6241D.clone();
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ((l) arrayList3.get(i9)).b();
            }
        }
        this.f6239B = true;
    }

    public void v(l lVar) {
        ArrayList arrayList = this.f6241D;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(lVar);
        if (this.f6241D.size() == 0) {
            this.f6241D = null;
        }
    }

    public void w(FrameLayout frameLayout) {
        if (this.f6239B) {
            if (!this.f6240C) {
                ArrayList arrayList = this.f6256z;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.f6241D;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.f6241D.clone();
                    int size2 = arrayList3.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        ((l) arrayList3.get(i9)).d();
                    }
                }
            }
            this.f6239B = false;
        }
    }

    public void x() {
        E();
        C1427e o8 = o();
        Iterator it = this.f6242E.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (o8.containsKey(animator)) {
                E();
                if (animator != null) {
                    animator.addListener(new j(this, o8));
                    long j9 = this.f6246c;
                    if (j9 >= 0) {
                        animator.setDuration(j9);
                    }
                    long j10 = this.f6245b;
                    if (j10 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j10);
                    }
                    TimeInterpolator timeInterpolator = this.f6247d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new R3.a(this, 1));
                    animator.start();
                }
            }
        }
        this.f6242E.clear();
        m();
    }

    public void y(long j9) {
        this.f6246c = j9;
    }

    public void C() {
    }

    public void f(s sVar) {
    }

    public void z(AbstractC1195i abstractC1195i) {
    }
}

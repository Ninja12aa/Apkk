package e1;

import B.AbstractC0020i;
import C0.C0058o;
import android.animation.Animator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h0.AbstractC1437h;
import h0.C1434e;
import h0.C1436g;
import i0.AbstractC1450a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import w0.I;

/* loaded from: classes.dex */
public abstract class s implements Cloneable {

    /* renamed from: k0, reason: collision with root package name */
    public static final int[] f8582k0 = {2, 1, 3, 4};

    /* renamed from: l0, reason: collision with root package name */
    public static final W2.u f8583l0 = new W2.u(17);
    public static final ThreadLocal m0 = new ThreadLocal();

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f8592a0;

    /* renamed from: b0, reason: collision with root package name */
    public ArrayList f8593b0;

    /* renamed from: i0, reason: collision with root package name */
    public C1297j f8600i0;

    /* renamed from: S, reason: collision with root package name */
    public final String f8584S = getClass().getName();

    /* renamed from: T, reason: collision with root package name */
    public long f8585T = -1;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f8586U = new ArrayList();

    /* renamed from: V, reason: collision with root package name */
    public final ArrayList f8587V = new ArrayList();

    /* renamed from: W, reason: collision with root package name */
    public C0058o f8588W = new C0058o(9);

    /* renamed from: X, reason: collision with root package name */
    public C0058o f8589X = new C0058o(9);

    /* renamed from: Y, reason: collision with root package name */
    public x f8590Y = null;

    /* renamed from: Z, reason: collision with root package name */
    public final int[] f8591Z = f8582k0;

    /* renamed from: c0, reason: collision with root package name */
    public final ArrayList f8594c0 = new ArrayList();

    /* renamed from: d0, reason: collision with root package name */
    public int f8595d0 = 0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f8596e0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f8597f0 = false;

    /* renamed from: g0, reason: collision with root package name */
    public ArrayList f8598g0 = null;

    /* renamed from: h0, reason: collision with root package name */
    public ArrayList f8599h0 = new ArrayList();

    /* renamed from: j0, reason: collision with root package name */
    public W2.u f8601j0 = f8583l0;

    public static void f(C0058o c0058o, View view, z zVar) {
        ((C1434e) c0058o.f700S).put(view, zVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) c0058o.f701T;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        Field field = I.f12291a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            C1434e c1434e = (C1434e) c0058o.f703V;
            if (c1434e.containsKey(transitionName)) {
                c1434e.put(transitionName, null);
            } else {
                c1434e.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C1436g c1436g = (C1436g) c0058o.f702U;
                if (c1436g.f9885S) {
                    int i5 = c1436g.f9888V;
                    long[] jArr = c1436g.f9886T;
                    Object[] objArr = c1436g.f9887U;
                    int i6 = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        Object obj = objArr[i7];
                        if (obj != AbstractC1437h.f9889a) {
                            if (i7 != i6) {
                                jArr[i6] = jArr[i7];
                                objArr[i6] = obj;
                                objArr[i7] = null;
                            }
                            i6++;
                        }
                    }
                    c1436g.f9885S = false;
                    c1436g.f9888V = i6;
                }
                if (AbstractC1450a.b(c1436g.f9886T, c1436g.f9888V, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c1436g.g(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c1436g.e(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c1436g.g(itemIdAtPosition, null);
                }
            }
        }
    }

    public static C1434e s() {
        ThreadLocal threadLocal = m0;
        C1434e c1434e = (C1434e) threadLocal.get();
        if (c1434e != null) {
            return c1434e;
        }
        C1434e c1434e2 = new C1434e(0);
        threadLocal.set(c1434e2);
        return c1434e2;
    }

    public static boolean x(z zVar, z zVar2, String str) {
        Object obj = zVar.f8615a.get(str);
        Object obj2 = zVar2.f8615a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        this.f8587V.remove(view);
    }

    public void B(View view) {
        if (this.f8596e0) {
            if (!this.f8597f0) {
                ArrayList arrayList = this.f8594c0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.f8598g0;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.f8598g0.clone();
                    int size2 = arrayList3.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((r) arrayList3.get(i5)).b();
                    }
                }
            }
            this.f8596e0 = false;
        }
    }

    public void C() {
        I();
        C1434e s6 = s();
        Iterator it = this.f8599h0.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (s6.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new C1302o(this, s6));
                    long j = this.f8585T;
                    if (j >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j);
                    }
                    animator.addListener(new p(0, this));
                    animator.start();
                }
            }
        }
        this.f8599h0.clear();
        q();
    }

    public void D(C1297j c1297j) {
        this.f8600i0 = c1297j;
    }

    public void F(W2.u uVar) {
        if (uVar == null) {
            this.f8601j0 = f8583l0;
        } else {
            this.f8601j0 = uVar;
        }
    }

    public void H(long j) {
        this.f8585T = j;
    }

    public final void I() {
        if (this.f8595d0 == 0) {
            ArrayList arrayList = this.f8598g0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f8598g0.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((r) arrayList2.get(i5)).d(this);
                }
            }
            this.f8597f0 = false;
        }
        this.f8595d0++;
    }

    public String J(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f8585T != -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("dly(");
            str2 = android.support.v4.media.session.a.o(sb, this.f8585T, ") ");
        }
        ArrayList arrayList = this.f8586U;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f8587V;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String i5 = AbstractC0020i.i(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (i6 > 0) {
                    i5 = AbstractC0020i.i(i5, ", ");
                }
                i5 = i5 + arrayList.get(i6);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                if (i7 > 0) {
                    i5 = AbstractC0020i.i(i5, ", ");
                }
                i5 = i5 + arrayList2.get(i7);
            }
        }
        return AbstractC0020i.i(i5, ")");
    }

    public void b(r rVar) {
        if (this.f8598g0 == null) {
            this.f8598g0 = new ArrayList();
        }
        this.f8598g0.add(rVar);
    }

    public void e(View view) {
        this.f8587V.add(view);
    }

    public void g() {
        ArrayList arrayList = this.f8594c0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.f8598g0;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.f8598g0.clone();
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((r) arrayList3.get(i5)).c();
        }
    }

    public abstract void h(z zVar);

    public final void i(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            z zVar = new z(view);
            if (z2) {
                k(zVar);
            } else {
                h(zVar);
            }
            zVar.f8617c.add(this);
            j(zVar);
            if (z2) {
                f(this.f8588W, view, zVar);
            } else {
                f(this.f8589X, view, zVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                i(viewGroup.getChildAt(i5), z2);
            }
        }
    }

    public abstract void k(z zVar);

    public final void l(ViewGroup viewGroup, boolean z2) {
        m(z2);
        ArrayList arrayList = this.f8586U;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f8587V;
        if (size <= 0 && arrayList2.size() <= 0) {
            i(viewGroup, z2);
            return;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i5)).intValue());
            if (findViewById != null) {
                z zVar = new z(findViewById);
                if (z2) {
                    k(zVar);
                } else {
                    h(zVar);
                }
                zVar.f8617c.add(this);
                j(zVar);
                if (z2) {
                    f(this.f8588W, findViewById, zVar);
                } else {
                    f(this.f8589X, findViewById, zVar);
                }
            }
        }
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            View view = (View) arrayList2.get(i6);
            z zVar2 = new z(view);
            if (z2) {
                k(zVar2);
            } else {
                h(zVar2);
            }
            zVar2.f8617c.add(this);
            j(zVar2);
            if (z2) {
                f(this.f8588W, view, zVar2);
            } else {
                f(this.f8589X, view, zVar2);
            }
        }
    }

    public final void m(boolean z2) {
        if (z2) {
            ((C1434e) this.f8588W.f700S).clear();
            ((SparseArray) this.f8588W.f701T).clear();
            ((C1436g) this.f8588W.f702U).b();
        } else {
            ((C1434e) this.f8589X.f700S).clear();
            ((SparseArray) this.f8589X.f701T).clear();
            ((C1436g) this.f8589X.f702U).b();
        }
    }

    @Override // 
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public s clone() {
        try {
            s sVar = (s) super.clone();
            sVar.f8599h0 = new ArrayList();
            sVar.f8588W = new C0058o(9);
            sVar.f8589X = new C0058o(9);
            sVar.f8592a0 = null;
            sVar.f8593b0 = null;
            return sVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator o(ViewGroup viewGroup, z zVar, z zVar2) {
        return null;
    }

    public void p(ViewGroup viewGroup, C0058o c0058o, C0058o c0058o2, ArrayList arrayList, ArrayList arrayList2) {
        Animator o6;
        int i5;
        int i6;
        View view;
        z zVar;
        Animator animator;
        z zVar2;
        C1434e s6 = s();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            z zVar3 = (z) arrayList.get(i7);
            z zVar4 = (z) arrayList2.get(i7);
            if (zVar3 != null && !zVar3.f8617c.contains(this)) {
                zVar3 = null;
            }
            if (zVar4 != null && !zVar4.f8617c.contains(this)) {
                zVar4 = null;
            }
            if (!(zVar3 == null && zVar4 == null) && ((zVar3 == null || zVar4 == null || v(zVar3, zVar4)) && (o6 = o(viewGroup, zVar3, zVar4)) != null)) {
                String str = this.f8584S;
                if (zVar4 != null) {
                    String[] t3 = t();
                    view = zVar4.f8616b;
                    if (t3 != null && t3.length > 0) {
                        zVar2 = new z(view);
                        z zVar5 = (z) ((C1434e) c0058o2.f700S).get(view);
                        i5 = size;
                        if (zVar5 != null) {
                            int i8 = 0;
                            while (i8 < t3.length) {
                                HashMap hashMap = zVar2.f8615a;
                                int i9 = i7;
                                String str2 = t3[i8];
                                hashMap.put(str2, zVar5.f8615a.get(str2));
                                i8++;
                                i7 = i9;
                            }
                        }
                        i6 = i7;
                        int i10 = s6.f9899U;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= i10) {
                                animator = o6;
                                break;
                            }
                            q qVar = (q) s6.get((Animator) s6.f(i11));
                            if (qVar.f8579c != null && qVar.f8577a == view && qVar.f8578b.equals(str) && qVar.f8579c.equals(zVar2)) {
                                animator = null;
                                break;
                            }
                            i11++;
                        }
                    } else {
                        i5 = size;
                        i6 = i7;
                        animator = o6;
                        zVar2 = null;
                    }
                    o6 = animator;
                    zVar = zVar2;
                } else {
                    i5 = size;
                    i6 = i7;
                    view = zVar3.f8616b;
                    zVar = null;
                }
                if (o6 != null) {
                    C1282B c1282b = AbstractC1281A.f8523a;
                    C1287G c1287g = new C1287G(viewGroup);
                    q qVar2 = new q();
                    qVar2.f8577a = view;
                    qVar2.f8578b = str;
                    qVar2.f8579c = zVar;
                    qVar2.f8580d = c1287g;
                    qVar2.f8581e = this;
                    s6.put(o6, qVar2);
                    this.f8599h0.add(o6);
                }
            } else {
                i5 = size;
                i6 = i7;
            }
            i7 = i6 + 1;
            size = i5;
        }
        if (sparseIntArray.size() != 0) {
            for (int i12 = 0; i12 < sparseIntArray.size(); i12++) {
                Animator animator2 = (Animator) this.f8599h0.get(sparseIntArray.keyAt(i12));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i12) - Long.MAX_VALUE));
            }
        }
    }

    public final void q() {
        int i5 = this.f8595d0 - 1;
        this.f8595d0 = i5;
        if (i5 == 0) {
            ArrayList arrayList = this.f8598g0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f8598g0.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((r) arrayList2.get(i6)).e(this);
                }
            }
            for (int i7 = 0; i7 < ((C1436g) this.f8588W.f702U).h(); i7++) {
                View view = (View) ((C1436g) this.f8588W.f702U).i(i7);
                if (view != null) {
                    Field field = I.f12291a;
                    view.setHasTransientState(false);
                }
            }
            for (int i8 = 0; i8 < ((C1436g) this.f8589X.f702U).h(); i8++) {
                View view2 = (View) ((C1436g) this.f8589X.f702U).i(i8);
                if (view2 != null) {
                    Field field2 = I.f12291a;
                    view2.setHasTransientState(false);
                }
            }
            this.f8597f0 = true;
        }
    }

    public final z r(View view, boolean z2) {
        x xVar = this.f8590Y;
        if (xVar != null) {
            return xVar.r(view, z2);
        }
        ArrayList arrayList = z2 ? this.f8592a0 : this.f8593b0;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            }
            z zVar = (z) arrayList.get(i5);
            if (zVar == null) {
                return null;
            }
            if (zVar.f8616b == view) {
                break;
            }
            i5++;
        }
        if (i5 >= 0) {
            return (z) (z2 ? this.f8593b0 : this.f8592a0).get(i5);
        }
        return null;
    }

    public String[] t() {
        return null;
    }

    public final String toString() {
        return J(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public final z u(View view, boolean z2) {
        x xVar = this.f8590Y;
        if (xVar != null) {
            return xVar.u(view, z2);
        }
        return (z) ((C1434e) (z2 ? this.f8588W : this.f8589X).f700S).get(view);
    }

    public boolean v(z zVar, z zVar2) {
        if (zVar != null && zVar2 != null) {
            String[] t3 = t();
            if (t3 != null) {
                for (String str : t3) {
                    if (x(zVar, zVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = zVar.f8615a.keySet().iterator();
                while (it.hasNext()) {
                    if (x(zVar, zVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean w(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f8586U;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f8587V;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public void y(ViewGroup viewGroup) {
        if (this.f8597f0) {
            return;
        }
        ArrayList arrayList = this.f8594c0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).pause();
        }
        ArrayList arrayList2 = this.f8598g0;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.f8598g0.clone();
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((r) arrayList3.get(i5)).a();
            }
        }
        this.f8596e0 = true;
    }

    public void z(r rVar) {
        ArrayList arrayList = this.f8598g0;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(rVar);
        if (this.f8598g0.size() == 0) {
            this.f8598g0 = null;
        }
    }

    public void E() {
    }

    public void G() {
    }

    public void j(z zVar) {
    }
}

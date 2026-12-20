package p382y1;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p080f0.e;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3354a f37765a = new C3354a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<p080f0.a<ViewGroup, ArrayList<n>>>> f37766b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f37767c = new ArrayList<>();

    /* JADX INFO: compiled from: TransitionManager.java */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f37768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ViewGroup f37769b;

        /* JADX INFO: renamed from: y1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        public class C0501a extends q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p080f0.a f37770a;

            public C0501a(p080f0.a aVar) {
                this.f37770a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p382y1.q, y1.n.d
            public final void c(@NonNull n nVar) {
                ((ArrayList) this.f37770a.get(a.this.f37769b)).remove(nVar);
                nVar.w(this);
            }
        }

        public a(n nVar, ViewGroup viewGroup) {
            this.f37768a = nVar;
            this.f37769b = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:103:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:107:0x0212  */
        /* JADX WARN: Code duplicated, block: B:134:0x01ba A[EDGE_INSN: B:134:0x01ba->B:89:0x01ba BREAK  A[LOOP:1: B:19:0x0081->B:88:0x01b6], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x01b6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004c  */
        /* JADX WARN: Code duplicated, block: B:169:0x01d8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0056 A[LOOP:0: B:15:0x0050->B:17:0x0056, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:21:0x0086  */
        /* JADX WARN: Code duplicated, block: B:23:0x008a  */
        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        /* JADX WARN: Code duplicated, block: B:27:0x0090  */
        /* JADX WARN: Code duplicated, block: B:30:0x0095  */
        /* JADX WARN: Code duplicated, block: B:32:0x009e  */
        /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:60:0x0131  */
        /* JADX WARN: Code duplicated, block: B:62:0x0138  */
        /* JADX WARN: Code duplicated, block: B:76:0x017f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0185  */
        /* JADX WARN: Code duplicated, block: B:92:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:94:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:99:0x01e0  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            n nVar;
            int i10;
            v vVar;
            v vVar2;
            p080f0.a aVar;
            p080f0.a aVar2;
            int i11;
            int[] iArr;
            int i12;
            int i13;
            p080f0.a<Animator, n.b> aVarQ;
            int i14;
            Animator animatorG;
            n.b bVar;
            View view;
            u uVar;
            u uVar2;
            int i15;
            int i16;
            View view2;
            u uVar3;
            p080f0.a<String, View> aVar3;
            int i17;
            int i18;
            View viewJ;
            SparseArray<View> sparseArray;
            int size;
            int i19;
            View viewValueAt;
            View view3;
            e<View> eVar;
            int iG;
            int i20;
            View viewH;
            Iterator it;
            ViewGroup viewGroup = this.f37769b;
            int i21 = 1;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            if (!r.f37767c.remove(viewGroup)) {
                return true;
            }
            p080f0.a<ViewGroup, ArrayList<n>> aVarB = r.b();
            ArrayList<n> arrayList2 = aVarB.get(viewGroup);
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                nVar = this.f37768a;
                arrayList2.add(nVar);
                nVar.a(new C0501a(aVarB));
                i10 = 0;
                nVar.j(viewGroup, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((n) it.next()).y(viewGroup);
                    }
                }
                nVar.f37747k = new ArrayList<>();
                nVar.f37748l = new ArrayList<>();
                vVar = nVar.f37743g;
                vVar2 = nVar.f37744h;
                aVar = new p080f0.a(vVar.f37785a);
                aVar2 = new p080f0.a(vVar2.f37785a);
                i11 = 0;
                while (true) {
                    iArr = nVar.f37746j;
                    if (i11 < iArr.length) {
                        break;
                    }
                    i15 = iArr[i11];
                    if (i15 != i21) {
                        if (i15 != 2) {
                            aVar3 = vVar.f37788d;
                            i17 = aVar3.f27214c;
                            for (i18 = 0; i18 < i17; i18++) {
                                viewJ = aVar3.j(i18);
                                if (viewJ == null && nVar.u(viewJ)) {
                                    View view4 = vVar2.f37788d.get(aVar3.g(i18));
                                    if (view4 != null && nVar.u(view4)) {
                                        u uVar4 = (u) aVar.get(viewJ);
                                        u uVar5 = (u) aVar2.get(view4);
                                        if (uVar4 != null && uVar5 != null) {
                                            nVar.f37747k.add(uVar4);
                                            nVar.f37748l.add(uVar5);
                                            aVar.remove(viewJ);
                                            aVar2.remove(view4);
                                        }
                                    }
                                }
                            }
                        } else if (i15 != 3) {
                            sparseArray = vVar.f37786b;
                            SparseArray<View> sparseArray2 = vVar2.f37786b;
                            size = sparseArray.size();
                            for (i19 = 0; i19 < size; i19 += i21) {
                                viewValueAt = sparseArray.valueAt(i19);
                                if (viewValueAt == null && nVar.u(viewValueAt) && (view3 = sparseArray2.get(sparseArray.keyAt(i19))) != null && nVar.u(view3)) {
                                    u uVar6 = (u) aVar.get(viewValueAt);
                                    u uVar7 = (u) aVar2.get(view3);
                                    if (uVar6 != null && uVar7 != null) {
                                        nVar.f37747k.add(uVar6);
                                        nVar.f37748l.add(uVar7);
                                        aVar.remove(viewValueAt);
                                        aVar2.remove(view3);
                                        i21 = 1;
                                    }
                                }
                            }
                        } else if (i15 != 4) {
                            eVar = vVar.f37787c;
                            iG = eVar.g();
                            for (i20 = i10; i20 < iG; i20 += i21) {
                                viewH = eVar.h(i20);
                                if (viewH == null && nVar.u(viewH)) {
                                    View viewC = vVar2.f37787c.c(eVar.d(i20));
                                    if (viewC != null && nVar.u(viewC)) {
                                        u uVar8 = (u) aVar.get(viewH);
                                        u uVar9 = (u) aVar2.get(viewC);
                                        if (uVar8 != null && uVar9 != null) {
                                            nVar.f37747k.add(uVar8);
                                            nVar.f37748l.add(uVar9);
                                            aVar.remove(viewH);
                                            aVar2.remove(viewC);
                                        }
                                    }
                                }
                            }
                        }
                        i11 += i21;
                        i10 = 0;
                    } else {
                        for (i16 = aVar.f27214c - i21; i16 >= 0; i16--) {
                            view2 = (View) aVar.g(i16);
                            if (view2 == null && nVar.u(view2) && (uVar3 = (u) aVar2.remove(view2)) != null && nVar.u(uVar3.f37783b)) {
                                nVar.f37747k.add((u) aVar.h(i16));
                                nVar.f37748l.add(uVar3);
                            }
                        }
                    }
                    i21 = 1;
                    i11 += i21;
                    i10 = 0;
                }
                for (i12 = 0; i12 < aVar.f27214c; i12++) {
                    uVar2 = (u) aVar.j(i12);
                    if (nVar.u(uVar2.f37783b)) {
                        nVar.f37747k.add(uVar2);
                        nVar.f37748l.add(null);
                    }
                }
                for (i13 = 0; i13 < aVar2.f27214c; i13++) {
                    uVar = (u) aVar2.j(i13);
                    if (nVar.u(uVar.f37783b)) {
                        nVar.f37748l.add(uVar);
                        nVar.f37747k.add(null);
                    }
                }
                aVarQ = n.q();
                int i22 = aVarQ.f27214c;
                C c10 = y.f37791a;
                ViewGroup viewGroup2 = this.f37769b;
                H h10 = new H(viewGroup2);
                for (i14 = i22 - 1; i14 >= 0; i14--) {
                    animatorG = aVarQ.g(i14);
                    if (animatorG == null && (bVar = aVarQ.get(animatorG)) != null && (view = bVar.f37757a) != null && h10.equals(bVar.f37760d)) {
                        u uVarS = nVar.s(view, true);
                        u uVarP = nVar.p(view, true);
                        if (uVarS == null && uVarP == null) {
                            uVarP = nVar.f37744h.f37785a.get(view);
                        }
                        if ((uVarS != null || uVarP != null) && bVar.f37761e.t(bVar.f37759c, uVarP)) {
                            if (animatorG.isRunning() || animatorG.isStarted()) {
                                animatorG.cancel();
                            } else {
                                aVarQ.remove(animatorG);
                            }
                        }
                    }
                }
                nVar.n(viewGroup2, nVar.f37743g, nVar.f37744h, nVar.f37747k, nVar.f37748l);
                nVar.z();
                return true;
            }
            arrayList2 = new ArrayList<>();
            aVarB.put(viewGroup, arrayList2);
            nVar = this.f37768a;
            arrayList2.add(nVar);
            nVar.a(new C0501a(aVarB));
            i10 = 0;
            nVar.j(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).y(viewGroup);
                }
            }
            nVar.f37747k = new ArrayList<>();
            nVar.f37748l = new ArrayList<>();
            vVar = nVar.f37743g;
            vVar2 = nVar.f37744h;
            aVar = new p080f0.a(vVar.f37785a);
            aVar2 = new p080f0.a(vVar2.f37785a);
            i11 = 0;
            while (true) {
                iArr = nVar.f37746j;
                if (i11 < iArr.length) {
                    break;
                    break;
                }
                i15 = iArr[i11];
                if (i15 != i21) {
                    if (i15 != 2) {
                        aVar3 = vVar.f37788d;
                        i17 = aVar3.f27214c;
                        while (i18 < i17) {
                            viewJ = aVar3.j(i18);
                            if (viewJ == null) {
                            }
                        }
                    } else if (i15 != 3) {
                        sparseArray = vVar.f37786b;
                        SparseArray<View> sparseArray3 = vVar2.f37786b;
                        size = sparseArray.size();
                        while (i19 < size) {
                            viewValueAt = sparseArray.valueAt(i19);
                            if (viewValueAt == null) {
                            }
                        }
                    } else if (i15 != 4) {
                        eVar = vVar.f37787c;
                        iG = eVar.g();
                        while (i20 < iG) {
                            viewH = eVar.h(i20);
                            if (viewH == null) {
                            }
                        }
                    }
                    i11 += i21;
                    i10 = 0;
                } else {
                    while (i16 >= 0) {
                        view2 = (View) aVar.g(i16);
                        if (view2 == null) {
                        }
                    }
                }
                i21 = 1;
                i11 += i21;
                i10 = 0;
            }
            while (i12 < aVar.f27214c) {
                uVar2 = (u) aVar.j(i12);
                if (nVar.u(uVar2.f37783b)) {
                    nVar.f37747k.add(uVar2);
                    nVar.f37748l.add(null);
                }
            }
            while (i13 < aVar2.f27214c) {
                uVar = (u) aVar2.j(i13);
                if (nVar.u(uVar.f37783b)) {
                    nVar.f37748l.add(uVar);
                    nVar.f37747k.add(null);
                }
            }
            aVarQ = n.q();
            int i23 = aVarQ.f27214c;
            C c11 = y.f37791a;
            ViewGroup viewGroup3 = this.f37769b;
            H h11 = new H(viewGroup3);
            while (i14 >= 0) {
                animatorG = aVarQ.g(i14);
                if (animatorG == null) {
                }
            }
            nVar.n(viewGroup3, nVar.f37743g, nVar.f37744h, nVar.f37747k, nVar.f37748l);
            nVar.z();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f37769b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList = r.f37767c;
            ViewGroup viewGroup2 = this.f37769b;
            arrayList.remove(viewGroup2);
            ArrayList<n> arrayList2 = r.b().get(viewGroup2);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<n> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().y(viewGroup2);
                }
            }
            this.f37768a.k(true);
        }
    }

    public r() {
        new p080f0.a();
        new p080f0.a();
    }

    public static void a(n nVar, @NonNull ViewGroup viewGroup) {
        ArrayList<ViewGroup> arrayList = f37767c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (nVar == null) {
                nVar = f37765a;
            }
            n nVarClone = nVar.clone();
            ArrayList<n> arrayList2 = b().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<n> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().v(viewGroup);
                }
            }
            if (nVarClone != null) {
                nVarClone.j(viewGroup, true);
            }
            l lVar = (l) viewGroup.getTag(R.id.transition_current_scene);
            if (lVar != null) {
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (nVarClone != null) {
                a aVar = new a(nVarClone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    public static p080f0.a<ViewGroup, ArrayList<n>> b() {
        p080f0.a<ViewGroup, ArrayList<n>> aVar;
        ThreadLocal<WeakReference<p080f0.a<ViewGroup, ArrayList<n>>>> threadLocal = f37766b;
        WeakReference<p080f0.a<ViewGroup, ArrayList<n>>> weakReference = threadLocal.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        p080f0.a<ViewGroup, ArrayList<n>> aVar2 = new p080f0.a<>();
        threadLocal.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}

package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.g0;
import androidx.core.view.k0;
import androidx.fragment.app.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f3745a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b, reason: collision with root package name */
    static final z f3746b = new y();

    /* renamed from: c, reason: collision with root package name */
    static final z f3747c = w();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f3748a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f3749b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.e f3750c;

        a(g gVar, Fragment fragment, androidx.core.os.e eVar) {
            this.f3748a = gVar;
            this.f3749b = fragment;
            this.f3750c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3748a.a(this.f3749b, this.f3750c);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f3751a;

        b(ArrayList arrayList) {
            this.f3751a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.A(this.f3751a, 4);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f3752a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f3753b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.e f3754c;

        c(g gVar, Fragment fragment, androidx.core.os.e eVar) {
            this.f3752a = gVar;
            this.f3753b = fragment;
            this.f3754c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3752a.a(this.f3753b, this.f3754c);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f3755a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f3756b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f3757c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Fragment f3758d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList f3759e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f3760f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f3761g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f3762h;

        d(Object obj, z zVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f3755a = obj;
            this.f3756b = zVar;
            this.f3757c = view;
            this.f3758d = fragment;
            this.f3759e = arrayList;
            this.f3760f = arrayList2;
            this.f3761g = arrayList3;
            this.f3762h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f3755a;
            if (obj != null) {
                this.f3756b.p(obj, this.f3757c);
                this.f3760f.addAll(x.k(this.f3756b, this.f3755a, this.f3758d, this.f3759e, this.f3757c));
            }
            if (this.f3761g != null) {
                if (this.f3762h != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f3757c);
                    this.f3756b.q(this.f3762h, this.f3761g, arrayList);
                }
                this.f3761g.clear();
                this.f3761g.add(this.f3757c);
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f3763a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f3764b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3765c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f3766d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f3767e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ z f3768f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Rect f3769g;

        e(Fragment fragment, Fragment fragment2, boolean z10, androidx.collection.a aVar, View view, z zVar, Rect rect) {
            this.f3763a = fragment;
            this.f3764b = fragment2;
            this.f3765c = z10;
            this.f3766d = aVar;
            this.f3767e = view;
            this.f3768f = zVar;
            this.f3769g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.f3763a, this.f3764b, this.f3765c, this.f3766d, false);
            View view = this.f3767e;
            if (view != null) {
                this.f3768f.k(view, this.f3769g);
            }
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f3770a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f3771b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f3772c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f3773d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList f3774e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f3775f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Fragment f3776g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f3777h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f3778i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ ArrayList f3779j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ Object f3780k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ Rect f3781l;

        f(z zVar, androidx.collection.a aVar, Object obj, h hVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z10, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f3770a = zVar;
            this.f3771b = aVar;
            this.f3772c = obj;
            this.f3773d = hVar;
            this.f3774e = arrayList;
            this.f3775f = view;
            this.f3776g = fragment;
            this.f3777h = fragment2;
            this.f3778i = z10;
            this.f3779j = arrayList2;
            this.f3780k = obj2;
            this.f3781l = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.collection.a h10 = x.h(this.f3770a, this.f3771b, this.f3772c, this.f3773d);
            if (h10 != null) {
                this.f3774e.addAll(h10.values());
                this.f3774e.add(this.f3775f);
            }
            x.f(this.f3776g, this.f3777h, this.f3778i, h10, false);
            Object obj = this.f3772c;
            if (obj != null) {
                this.f3770a.A(obj, this.f3779j, this.f3774e);
                View s10 = x.s(h10, this.f3773d, this.f3780k, this.f3778i);
                if (s10 != null) {
                    this.f3770a.k(s10, this.f3781l);
                }
            }
        }
    }

    interface g {
        void a(Fragment fragment, androidx.core.os.e eVar);

        void b(Fragment fragment, androidx.core.os.e eVar);
    }

    static class h {

        /* renamed from: a, reason: collision with root package name */
        public Fragment f3782a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3783b;

        /* renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f3784c;

        /* renamed from: d, reason: collision with root package name */
        public Fragment f3785d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3786e;

        /* renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f3787f;

        h() {
        }
    }

    static void A(ArrayList arrayList, int i10) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i10);
        }
    }

    static void B(Context context, androidx.fragment.app.g gVar, ArrayList arrayList, ArrayList arrayList2, int i10, int i11, boolean z10, g gVar2) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i12);
            if (((Boolean) arrayList2.get(i12)).booleanValue()) {
                e(aVar, sparseArray, z10);
            } else {
                c(aVar, sparseArray, z10);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                int keyAt = sparseArray.keyAt(i13);
                androidx.collection.a d10 = d(keyAt, arrayList, arrayList2, i10, i11);
                h hVar = (h) sparseArray.valueAt(i13);
                if (gVar.d() && (viewGroup = (ViewGroup) gVar.c(keyAt)) != null) {
                    if (z10) {
                        o(viewGroup, hVar, view, d10, gVar2);
                    } else {
                        n(viewGroup, hVar, view, d10, gVar2);
                    }
                }
            }
        }
    }

    private static void a(ArrayList arrayList, androidx.collection.a aVar, Collection collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.m(size);
            if (collection.contains(k0.N(view))) {
                arrayList.add(view);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0039, code lost:
    
        if (r0.mAdded != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x003b, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0052, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x008d, code lost:
    
        if (r0.mHidden == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(androidx.fragment.app.a aVar, w.a aVar2, SparseArray sparseArray, boolean z10, boolean z11) {
        int i10;
        boolean z12;
        boolean z13;
        boolean z14;
        h hVar;
        Fragment fragment = aVar2.f3738b;
        if (fragment == null || (i10 = fragment.mContainerId) == 0) {
            return;
        }
        int i11 = z10 ? f3745a[aVar2.f3737a] : aVar2.f3737a;
        boolean z15 = false;
        boolean z16 = true;
        if (i11 != 1) {
            if (i11 != 3) {
                if (i11 == 4) {
                    boolean z17 = !z11 ? false : false;
                    z14 = z17;
                    z13 = true;
                    z16 = false;
                    hVar = (h) sparseArray.get(i10);
                    if (z15) {
                    }
                    if (!z11) {
                    }
                    if (z14) {
                    }
                    if (z11) {
                    }
                } else if (i11 != 5) {
                    if (i11 != 6) {
                        if (i11 != 7) {
                            z13 = false;
                            z16 = false;
                            z14 = false;
                            hVar = (h) sparseArray.get(i10);
                            if (z15) {
                                hVar = p(hVar, sparseArray, i10);
                                hVar.f3782a = fragment;
                                hVar.f3783b = z10;
                                hVar.f3784c = aVar;
                            }
                            if (!z11 && z16) {
                                if (hVar != null && hVar.f3785d == fragment) {
                                    hVar.f3785d = null;
                                }
                                if (!aVar.f3735r) {
                                    n nVar = aVar.f3485t;
                                    nVar.r0().p(nVar.v(fragment));
                                    nVar.R0(fragment);
                                }
                            }
                            if (z14 && (hVar == null || hVar.f3785d == null)) {
                                hVar = p(hVar, sparseArray, i10);
                                hVar.f3785d = fragment;
                                hVar.f3786e = z10;
                                hVar.f3787f = aVar;
                            }
                            if (z11 || !z13 || hVar == null || hVar.f3782a != fragment) {
                                return;
                            }
                            hVar.f3782a = null;
                            return;
                        }
                    }
                } else {
                    if (z11) {
                        if (fragment.mHiddenChanged) {
                            if (!fragment.mHidden) {
                            }
                        }
                        z12 = false;
                        z15 = z12;
                        z13 = false;
                        z14 = false;
                        hVar = (h) sparseArray.get(i10);
                        if (z15) {
                        }
                        if (!z11) {
                            if (hVar != null) {
                                hVar.f3785d = null;
                            }
                            if (!aVar.f3735r) {
                            }
                        }
                        if (z14) {
                            hVar = p(hVar, sparseArray, i10);
                            hVar.f3785d = fragment;
                            hVar.f3786e = z10;
                            hVar.f3787f = aVar;
                        }
                        if (z11) {
                            return;
                        } else {
                            return;
                        }
                    }
                    z12 = fragment.mHidden;
                    z15 = z12;
                    z13 = false;
                    z14 = false;
                    hVar = (h) sparseArray.get(i10);
                    if (z15) {
                    }
                    if (!z11) {
                    }
                    if (z14) {
                    }
                    if (z11) {
                    }
                }
            }
            boolean z18 = fragment.mAdded;
            if (!z11) {
            }
            z14 = z17;
            z13 = true;
            z16 = false;
            hVar = (h) sparseArray.get(i10);
            if (z15) {
            }
            if (!z11) {
            }
            if (z14) {
            }
            if (z11) {
            }
        }
        if (z11) {
            z12 = fragment.mIsNewlyAdded;
            z15 = z12;
            z13 = false;
            z14 = false;
            hVar = (h) sparseArray.get(i10);
            if (z15) {
            }
            if (!z11) {
            }
            if (z14) {
            }
            if (z11) {
            }
        } else {
            if (!fragment.mAdded) {
            }
            z12 = false;
            z15 = z12;
            z13 = false;
            z14 = false;
            hVar = (h) sparseArray.get(i10);
            if (z15) {
            }
            if (!z11) {
            }
            if (z14) {
            }
            if (z11) {
            }
        }
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray sparseArray, boolean z10) {
        int size = aVar.f3720c.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(aVar, (w.a) aVar.f3720c.get(i10), sparseArray, false, z10);
        }
    }

    private static androidx.collection.a d(int i10, ArrayList arrayList, ArrayList arrayList2, int i11, int i12) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        androidx.collection.a aVar = new androidx.collection.a();
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i13);
            if (aVar2.D(i10)) {
                boolean booleanValue = ((Boolean) arrayList2.get(i13)).booleanValue();
                ArrayList arrayList5 = aVar2.f3733p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = aVar2.f3733p;
                        arrayList4 = aVar2.f3734q;
                    } else {
                        ArrayList arrayList6 = aVar2.f3733p;
                        arrayList3 = aVar2.f3734q;
                        arrayList4 = arrayList6;
                    }
                    for (int i14 = 0; i14 < size; i14++) {
                        String str = (String) arrayList4.get(i14);
                        String str2 = (String) arrayList3.get(i14);
                        String str3 = (String) aVar.remove(str2);
                        if (str3 != null) {
                            aVar.put(str, str3);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray sparseArray, boolean z10) {
        if (aVar.f3485t.o0().d()) {
            for (int size = aVar.f3720c.size() - 1; size >= 0; size--) {
                b(aVar, (w.a) aVar.f3720c.get(size), sparseArray, true, z10);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z10, androidx.collection.a aVar, boolean z11) {
        if (z10) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    private static boolean g(z zVar, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!zVar.e(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    static androidx.collection.a h(z zVar, androidx.collection.a aVar, Object obj, h hVar) {
        ArrayList arrayList;
        Fragment fragment = hVar.f3782a;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        zVar.j(aVar2, view);
        androidx.fragment.app.a aVar3 = hVar.f3784c;
        if (hVar.f3783b) {
            fragment.getExitTransitionCallback();
            arrayList = aVar3.f3733p;
        } else {
            fragment.getEnterTransitionCallback();
            arrayList = aVar3.f3734q;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static androidx.collection.a i(z zVar, androidx.collection.a aVar, Object obj, h hVar) {
        ArrayList arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = hVar.f3785d;
        androidx.collection.a aVar2 = new androidx.collection.a();
        zVar.j(aVar2, fragment.requireView());
        androidx.fragment.app.a aVar3 = hVar.f3787f;
        if (hVar.f3786e) {
            fragment.getEnterTransitionCallback();
            arrayList = aVar3.f3734q;
        } else {
            fragment.getExitTransitionCallback();
            arrayList = aVar3.f3733p;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
        }
        aVar.o(aVar2.keySet());
        return aVar2;
    }

    private static z j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        z zVar = f3746b;
        if (zVar != null && g(zVar, arrayList)) {
            return zVar;
        }
        z zVar2 = f3747c;
        if (zVar2 != null && g(zVar2, arrayList)) {
            return zVar2;
        }
        if (zVar == null && zVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList k(z zVar, Object obj, Fragment fragment, ArrayList arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        View view2 = fragment.getView();
        if (view2 != null) {
            zVar.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        zVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(z zVar, ViewGroup viewGroup, View view, androidx.collection.a aVar, h hVar, ArrayList arrayList, ArrayList arrayList2, Object obj, Object obj2) {
        Object t10;
        androidx.collection.a aVar2;
        Object obj3;
        Rect rect;
        Fragment fragment = hVar.f3782a;
        Fragment fragment2 = hVar.f3785d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z10 = hVar.f3783b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            t10 = null;
        } else {
            t10 = t(zVar, fragment, fragment2, z10);
            aVar2 = aVar;
        }
        androidx.collection.a i10 = i(zVar, aVar2, t10, hVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(i10.values());
            obj3 = t10;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z10, i10, true);
        if (obj3 != null) {
            rect = new Rect();
            zVar.z(obj3, view, arrayList);
            z(zVar, obj3, obj2, i10, hVar.f3786e, hVar.f3787f);
            if (obj != null) {
                zVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        g0.a(viewGroup, new f(zVar, aVar, obj3, hVar, arrayList2, view, fragment, fragment2, z10, arrayList, obj, rect));
        return obj3;
    }

    private static Object m(z zVar, ViewGroup viewGroup, View view, androidx.collection.a aVar, h hVar, ArrayList arrayList, ArrayList arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = hVar.f3782a;
        Fragment fragment2 = hVar.f3785d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z10 = hVar.f3783b;
        Object t10 = aVar.isEmpty() ? null : t(zVar, fragment, fragment2, z10);
        androidx.collection.a i10 = i(zVar, aVar, t10, hVar);
        androidx.collection.a h10 = h(zVar, aVar, t10, hVar);
        if (aVar.isEmpty()) {
            if (i10 != null) {
                i10.clear();
            }
            if (h10 != null) {
                h10.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, i10, aVar.keySet());
            a(arrayList2, h10, aVar.values());
            obj3 = t10;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z10, i10, true);
        if (obj3 != null) {
            arrayList2.add(view);
            zVar.z(obj3, view, arrayList);
            z(zVar, obj3, obj2, i10, hVar.f3786e, hVar.f3787f);
            Rect rect2 = new Rect();
            View s10 = s(h10, hVar, obj, z10);
            if (s10 != null) {
                zVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = s10;
        } else {
            view2 = null;
            rect = null;
        }
        g0.a(viewGroup, new e(fragment, fragment2, z10, h10, view2, zVar, rect));
        return obj3;
    }

    private static void n(ViewGroup viewGroup, h hVar, View view, androidx.collection.a aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f3782a;
        Fragment fragment2 = hVar.f3785d;
        z j10 = j(fragment2, fragment);
        if (j10 == null) {
            return;
        }
        boolean z10 = hVar.f3783b;
        boolean z11 = hVar.f3786e;
        Object q10 = q(j10, fragment, z10);
        Object r10 = r(j10, fragment2, z11);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object l10 = l(j10, viewGroup, view, aVar, hVar, arrayList, arrayList2, q10, r10);
        if (q10 == null && l10 == null) {
            obj = r10;
            if (obj == null) {
                return;
            }
        } else {
            obj = r10;
        }
        ArrayList k10 = k(j10, obj, fragment2, arrayList, view);
        if (k10 == null || k10.isEmpty()) {
            obj = null;
        }
        Object obj2 = obj;
        j10.a(q10, view);
        Object u10 = u(j10, q10, obj2, l10, fragment, hVar.f3783b);
        if (fragment2 != null && k10 != null && (k10.size() > 0 || arrayList.size() > 0)) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            gVar.b(fragment2, eVar);
            j10.w(fragment2, u10, eVar, new c(gVar, fragment2, eVar));
        }
        if (u10 != null) {
            ArrayList arrayList3 = new ArrayList();
            j10.t(u10, q10, arrayList3, obj2, k10, l10, arrayList2);
            y(j10, viewGroup, fragment, view, arrayList2, q10, arrayList3, obj2, k10);
            j10.x(viewGroup, arrayList2, aVar);
            j10.c(viewGroup, u10);
            j10.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(ViewGroup viewGroup, h hVar, View view, androidx.collection.a aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f3782a;
        Fragment fragment2 = hVar.f3785d;
        z j10 = j(fragment2, fragment);
        if (j10 == null) {
            return;
        }
        boolean z10 = hVar.f3783b;
        boolean z11 = hVar.f3786e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object q10 = q(j10, fragment, z10);
        Object r10 = r(j10, fragment2, z11);
        Object m10 = m(j10, viewGroup, view, aVar, hVar, arrayList2, arrayList, q10, r10);
        if (q10 == null && m10 == null) {
            obj = r10;
            if (obj == null) {
                return;
            }
        } else {
            obj = r10;
        }
        ArrayList k10 = k(j10, obj, fragment2, arrayList2, view);
        ArrayList k11 = k(j10, q10, fragment, arrayList, view);
        A(k11, 4);
        Object u10 = u(j10, q10, obj, m10, fragment, z10);
        if (fragment2 != null && k10 != null && (k10.size() > 0 || arrayList2.size() > 0)) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            gVar.b(fragment2, eVar);
            j10.w(fragment2, u10, eVar, new a(gVar, fragment2, eVar));
        }
        if (u10 != null) {
            v(j10, obj, fragment2, k10);
            ArrayList o10 = j10.o(arrayList);
            j10.t(u10, q10, k11, obj, k10, m10, arrayList);
            j10.c(viewGroup, u10);
            j10.y(viewGroup, arrayList2, arrayList, o10, aVar);
            A(k11, 0);
            j10.A(m10, arrayList2, arrayList);
        }
    }

    private static h p(h hVar, SparseArray sparseArray, int i10) {
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        sparseArray.put(i10, hVar2);
        return hVar2;
    }

    private static Object q(z zVar, Fragment fragment, boolean z10) {
        if (fragment == null) {
            return null;
        }
        return zVar.g(z10 ? fragment.getReenterTransition() : fragment.getEnterTransition());
    }

    private static Object r(z zVar, Fragment fragment, boolean z10) {
        if (fragment == null) {
            return null;
        }
        return zVar.g(z10 ? fragment.getReturnTransition() : fragment.getExitTransition());
    }

    static View s(androidx.collection.a aVar, h hVar, Object obj, boolean z10) {
        ArrayList arrayList;
        androidx.fragment.app.a aVar2 = hVar.f3784c;
        if (obj == null || aVar == null || (arrayList = aVar2.f3733p) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) aVar.get((String) (z10 ? aVar2.f3733p : aVar2.f3734q).get(0));
    }

    private static Object t(z zVar, Fragment fragment, Fragment fragment2, boolean z10) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return zVar.B(zVar.g(z10 ? fragment2.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition()));
    }

    private static Object u(z zVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z10) {
        if (obj != null && obj2 != null && fragment != null) {
            if (!(z10 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap())) {
                return zVar.m(obj2, obj, obj3);
            }
        }
        return zVar.n(obj2, obj, obj3);
    }

    private static void v(z zVar, Object obj, Fragment fragment, ArrayList arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            zVar.r(obj, fragment.getView(), arrayList);
            g0.a(fragment.mContainer, new b(arrayList));
        }
    }

    private static z w() {
        try {
            return (z) androidx.transition.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static void x(androidx.collection.a aVar, androidx.collection.a aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey((String) aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void y(z zVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList arrayList, Object obj, ArrayList arrayList2, Object obj2, ArrayList arrayList3) {
        g0.a(viewGroup, new d(obj, zVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(z zVar, Object obj, Object obj2, androidx.collection.a aVar, boolean z10, androidx.fragment.app.a aVar2) {
        ArrayList arrayList = aVar2.f3733p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = (View) aVar.get((String) (z10 ? aVar2.f3734q : aVar2.f3733p).get(0));
        zVar.v(obj, view);
        if (obj2 != null) {
            zVar.v(obj2, view);
        }
    }
}

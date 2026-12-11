package androidx.fragment.app;

import B.AbstractC0020i;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0695u;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import g.AbstractC1337h;
import g.C1336g;
import g.InterfaceC1338i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import k0.C1485f;
import mx.kelder.R;
import u.AbstractC1781v;
import w0.InterfaceC1823h;

/* loaded from: classes.dex */
public abstract class j0 {

    /* renamed from: A, reason: collision with root package name */
    public final K3.b f5955A;

    /* renamed from: B, reason: collision with root package name */
    public C1336g f5956B;

    /* renamed from: C, reason: collision with root package name */
    public C1336g f5957C;

    /* renamed from: D, reason: collision with root package name */
    public C1336g f5958D;

    /* renamed from: E, reason: collision with root package name */
    public ArrayDeque f5959E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f5960F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f5961G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f5962H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f5963I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5964J;

    /* renamed from: K, reason: collision with root package name */
    public ArrayList f5965K;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f5966L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f5967M;

    /* renamed from: N, reason: collision with root package name */
    public m0 f5968N;

    /* renamed from: O, reason: collision with root package name */
    public final RunnableC0667q f5969O;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5971b;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f5974e;

    /* renamed from: g, reason: collision with root package name */
    public e.w f5976g;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f5981m;

    /* renamed from: n, reason: collision with root package name */
    public final N f5982n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f5983o;

    /* renamed from: p, reason: collision with root package name */
    public final X f5984p;

    /* renamed from: q, reason: collision with root package name */
    public final X f5985q;

    /* renamed from: r, reason: collision with root package name */
    public final X f5986r;

    /* renamed from: s, reason: collision with root package name */
    public final X f5987s;

    /* renamed from: t, reason: collision with root package name */
    public final C0644a0 f5988t;

    /* renamed from: u, reason: collision with root package name */
    public int f5989u;

    /* renamed from: v, reason: collision with root package name */
    public T f5990v;

    /* renamed from: w, reason: collision with root package name */
    public P f5991w;

    /* renamed from: x, reason: collision with root package name */
    public H f5992x;

    /* renamed from: y, reason: collision with root package name */
    public H f5993y;

    /* renamed from: z, reason: collision with root package name */
    public final C0646b0 f5994z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5970a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final r0 f5972c = new r0();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f5973d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final V f5975f = new V(this);

    /* renamed from: h, reason: collision with root package name */
    public C0643a f5977h = null;

    /* renamed from: i, reason: collision with root package name */
    public final Z f5978i = new Z(this);
    public final AtomicInteger j = new AtomicInteger();

    /* renamed from: k, reason: collision with root package name */
    public final Map f5979k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    public final Map f5980l = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.fragment.app.X] */
    public j0() {
        Collections.synchronizedMap(new HashMap());
        this.f5981m = new ArrayList();
        this.f5982n = new N(this);
        this.f5983o = new CopyOnWriteArrayList();
        final int i5 = 0;
        this.f5984p = new v0.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j0 f5891b;

            {
                this.f5891b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        j0 j0Var = this.f5891b;
                        if (j0Var.L()) {
                            j0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        j0 j0Var2 = this.f5891b;
                        if (j0Var2.L() && num.intValue() == 80) {
                            j0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C1485f c1485f = (C1485f) obj;
                        j0 j0Var3 = this.f5891b;
                        if (j0Var3.L()) {
                            j0Var3.n(c1485f.f10404a, false);
                            break;
                        }
                        break;
                    default:
                        k0.u uVar = (k0.u) obj;
                        j0 j0Var4 = this.f5891b;
                        if (j0Var4.L()) {
                            j0Var4.s(uVar.f10455a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i6 = 1;
        this.f5985q = new v0.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j0 f5891b;

            {
                this.f5891b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        j0 j0Var = this.f5891b;
                        if (j0Var.L()) {
                            j0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        j0 j0Var2 = this.f5891b;
                        if (j0Var2.L() && num.intValue() == 80) {
                            j0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C1485f c1485f = (C1485f) obj;
                        j0 j0Var3 = this.f5891b;
                        if (j0Var3.L()) {
                            j0Var3.n(c1485f.f10404a, false);
                            break;
                        }
                        break;
                    default:
                        k0.u uVar = (k0.u) obj;
                        j0 j0Var4 = this.f5891b;
                        if (j0Var4.L()) {
                            j0Var4.s(uVar.f10455a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i7 = 2;
        this.f5986r = new v0.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j0 f5891b;

            {
                this.f5891b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        j0 j0Var = this.f5891b;
                        if (j0Var.L()) {
                            j0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        j0 j0Var2 = this.f5891b;
                        if (j0Var2.L() && num.intValue() == 80) {
                            j0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C1485f c1485f = (C1485f) obj;
                        j0 j0Var3 = this.f5891b;
                        if (j0Var3.L()) {
                            j0Var3.n(c1485f.f10404a, false);
                            break;
                        }
                        break;
                    default:
                        k0.u uVar = (k0.u) obj;
                        j0 j0Var4 = this.f5891b;
                        if (j0Var4.L()) {
                            j0Var4.s(uVar.f10455a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i8 = 3;
        this.f5987s = new v0.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j0 f5891b;

            {
                this.f5891b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i8) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        j0 j0Var = this.f5891b;
                        if (j0Var.L()) {
                            j0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        j0 j0Var2 = this.f5891b;
                        if (j0Var2.L() && num.intValue() == 80) {
                            j0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C1485f c1485f = (C1485f) obj;
                        j0 j0Var3 = this.f5891b;
                        if (j0Var3.L()) {
                            j0Var3.n(c1485f.f10404a, false);
                            break;
                        }
                        break;
                    default:
                        k0.u uVar = (k0.u) obj;
                        j0 j0Var4 = this.f5891b;
                        if (j0Var4.L()) {
                            j0Var4.s(uVar.f10455a, false);
                            break;
                        }
                        break;
                }
            }
        };
        this.f5988t = new C0644a0(this);
        this.f5989u = -1;
        this.f5994z = new C0646b0(this);
        this.f5955A = new K3.b(16);
        this.f5959E = new ArrayDeque();
        this.f5969O = new RunnableC0667q(2, this);
    }

    public static HashSet E(C0643a c0643a) {
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < c0643a.f5895a.size(); i5++) {
            H h6 = ((s0) c0643a.f5895a.get(i5)).f6066b;
            if (h6 != null && c0643a.f5901g) {
                hashSet.add(h6);
            }
        }
        return hashSet;
    }

    public static boolean J(int i5) {
        return Log.isLoggable("FragmentManager", i5);
    }

    public static boolean K(H h6) {
        if (h6.mHasMenu && h6.mMenuVisible) {
            return true;
        }
        Iterator it = h6.mChildFragmentManager.f5972c.e().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            H h7 = (H) it.next();
            if (h7 != null) {
                z2 = K(h7);
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(H h6) {
        if (h6 == null) {
            return true;
        }
        j0 j0Var = h6.mFragmentManager;
        return h6.equals(j0Var.f5993y) && M(j0Var.f5992x);
    }

    public static void a0(H h6) {
        if (J(2)) {
            Log.v("FragmentManager", "show: " + h6);
        }
        if (h6.mHidden) {
            h6.mHidden = false;
            h6.mHiddenChanged = !h6.mHiddenChanged;
        }
    }

    public final void A(ArrayList arrayList, ArrayList arrayList2, int i5, int i6) {
        int i7;
        boolean z2;
        int i8;
        boolean z6;
        int i9;
        int i10;
        boolean z7;
        int i11;
        int i12;
        int i13 = i5;
        boolean z8 = ((C0643a) arrayList.get(i13)).f5908o;
        ArrayList arrayList3 = this.f5967M;
        if (arrayList3 == null) {
            this.f5967M = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f5967M;
        r0 r0Var = this.f5972c;
        arrayList4.addAll(r0Var.f());
        H h6 = this.f5993y;
        int i14 = i13;
        boolean z9 = false;
        while (true) {
            int i15 = 1;
            if (i14 >= i6) {
                boolean z10 = z8;
                boolean z11 = z9;
                this.f5967M.clear();
                if (!z10 && this.f5989u >= 1) {
                    for (int i16 = i13; i16 < i6; i16++) {
                        Iterator it = ((C0643a) arrayList.get(i16)).f5895a.iterator();
                        while (it.hasNext()) {
                            H h7 = ((s0) it.next()).f6066b;
                            if (h7 != null && h7.mFragmentManager != null) {
                                r0Var.g(g(h7));
                            }
                        }
                    }
                }
                int i17 = i13;
                while (i17 < i6) {
                    C0643a c0643a = (C0643a) arrayList.get(i17);
                    if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                        c0643a.c(-1);
                        ArrayList arrayList5 = c0643a.f5895a;
                        boolean z12 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            s0 s0Var = (s0) arrayList5.get(size);
                            H h8 = s0Var.f6066b;
                            if (h8 != null) {
                                h8.mBeingSaved = false;
                                h8.setPopDirection(z12);
                                int i18 = c0643a.f5900f;
                                int i19 = 8194;
                                int i20 = 4097;
                                if (i18 != 4097) {
                                    if (i18 != 8194) {
                                        i19 = 4100;
                                        i20 = 8197;
                                        if (i18 != 8197) {
                                            if (i18 == 4099) {
                                                i19 = 4099;
                                            } else if (i18 != 4100) {
                                                i19 = 0;
                                            }
                                        }
                                    }
                                    i19 = i20;
                                }
                                h8.setNextTransition(i19);
                                h8.setSharedElementNames(c0643a.f5907n, c0643a.f5906m);
                            }
                            int i21 = s0Var.f6065a;
                            j0 j0Var = c0643a.f5909p;
                            switch (i21) {
                                case 1:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    z12 = true;
                                    j0Var.W(h8, true);
                                    j0Var.R(h8);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + s0Var.f6065a);
                                case 3:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    j0Var.a(h8);
                                    z12 = true;
                                case 4:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    j0Var.getClass();
                                    a0(h8);
                                    z12 = true;
                                case 5:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    j0Var.W(h8, true);
                                    j0Var.I(h8);
                                    z12 = true;
                                case 6:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    j0Var.c(h8);
                                    z12 = true;
                                case 7:
                                    h8.setAnimations(s0Var.f6068d, s0Var.f6069e, s0Var.f6070f, s0Var.f6071g);
                                    j0Var.W(h8, true);
                                    j0Var.h(h8);
                                    z12 = true;
                                case 8:
                                    j0Var.Y(null);
                                    z12 = true;
                                case 9:
                                    j0Var.Y(h8);
                                    z12 = true;
                                case 10:
                                    j0Var.X(h8, s0Var.f6072h);
                                    z12 = true;
                            }
                        }
                    } else {
                        c0643a.c(1);
                        ArrayList arrayList6 = c0643a.f5895a;
                        int size2 = arrayList6.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            s0 s0Var2 = (s0) arrayList6.get(i22);
                            H h9 = s0Var2.f6066b;
                            if (h9 != null) {
                                h9.mBeingSaved = false;
                                h9.setPopDirection(false);
                                h9.setNextTransition(c0643a.f5900f);
                                h9.setSharedElementNames(c0643a.f5906m, c0643a.f5907n);
                            }
                            int i23 = s0Var2.f6065a;
                            j0 j0Var2 = c0643a.f5909p;
                            switch (i23) {
                                case 1:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.W(h9, false);
                                    j0Var2.a(h9);
                                    i22++;
                                    i17 = i7;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + s0Var2.f6065a);
                                case 3:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.R(h9);
                                    i22++;
                                    i17 = i7;
                                case 4:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.I(h9);
                                    i22++;
                                    i17 = i7;
                                case 5:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.W(h9, false);
                                    a0(h9);
                                    i22++;
                                    i17 = i7;
                                case 6:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.h(h9);
                                    i22++;
                                    i17 = i7;
                                case 7:
                                    i7 = i17;
                                    h9.setAnimations(s0Var2.f6068d, s0Var2.f6069e, s0Var2.f6070f, s0Var2.f6071g);
                                    j0Var2.W(h9, false);
                                    j0Var2.c(h9);
                                    i22++;
                                    i17 = i7;
                                case 8:
                                    j0Var2.Y(h9);
                                    i7 = i17;
                                    i22++;
                                    i17 = i7;
                                case 9:
                                    j0Var2.Y(null);
                                    i7 = i17;
                                    i22++;
                                    i17 = i7;
                                case 10:
                                    j0Var2.X(h9, s0Var2.f6073i);
                                    i7 = i17;
                                    i22++;
                                    i17 = i7;
                            }
                        }
                    }
                    i17++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i6 - 1)).booleanValue();
                ArrayList arrayList7 = this.f5981m;
                if (z11 && !arrayList7.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(E((C0643a) it2.next()));
                    }
                    if (this.f5977h == null) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() != null) {
                                throw new ClassCastException();
                            }
                            Iterator it4 = linkedHashSet.iterator();
                            if (it4.hasNext()) {
                                throw null;
                            }
                        }
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            if (it5.next() != null) {
                                throw new ClassCastException();
                            }
                            Iterator it6 = linkedHashSet.iterator();
                            if (it6.hasNext()) {
                                throw null;
                            }
                        }
                    }
                }
                for (int i24 = i13; i24 < i6; i24++) {
                    C0643a c0643a2 = (C0643a) arrayList.get(i24);
                    if (booleanValue) {
                        for (int size3 = c0643a2.f5895a.size() - 1; size3 >= 0; size3--) {
                            H h10 = ((s0) c0643a2.f5895a.get(size3)).f6066b;
                            if (h10 != null) {
                                g(h10).k();
                            }
                        }
                    } else {
                        Iterator it7 = c0643a2.f5895a.iterator();
                        while (it7.hasNext()) {
                            H h11 = ((s0) it7.next()).f6066b;
                            if (h11 != null) {
                                g(h11).k();
                            }
                        }
                    }
                }
                N(this.f5989u, true);
                Iterator it8 = f(arrayList, i13, i6).iterator();
                while (it8.hasNext()) {
                    C0666p c0666p = (C0666p) it8.next();
                    c0666p.f6049d = booleanValue;
                    c0666p.k();
                    c0666p.e();
                }
                while (i13 < i6) {
                    C0643a c0643a3 = (C0643a) arrayList.get(i13);
                    if (((Boolean) arrayList2.get(i13)).booleanValue() && c0643a3.f5911r >= 0) {
                        c0643a3.f5911r = -1;
                    }
                    c0643a3.getClass();
                    i13++;
                }
                if (!z11 || arrayList7.size() <= 0) {
                    return;
                }
                arrayList7.get(0).getClass();
                throw new ClassCastException();
            }
            C0643a c0643a4 = (C0643a) arrayList.get(i14);
            if (((Boolean) arrayList2.get(i14)).booleanValue()) {
                z2 = z8;
                i8 = i14;
                z6 = z9;
                int i25 = 1;
                ArrayList arrayList8 = this.f5967M;
                ArrayList arrayList9 = c0643a4.f5895a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    s0 s0Var3 = (s0) arrayList9.get(size4);
                    int i26 = s0Var3.f6065a;
                    if (i26 != i25) {
                        if (i26 != 3) {
                            switch (i26) {
                                case 8:
                                    h6 = null;
                                    break;
                                case 9:
                                    h6 = s0Var3.f6066b;
                                    break;
                                case 10:
                                    s0Var3.f6073i = s0Var3.f6072h;
                                    break;
                            }
                            size4--;
                            i25 = 1;
                        }
                        arrayList8.add(s0Var3.f6066b);
                        size4--;
                        i25 = 1;
                    }
                    arrayList8.remove(s0Var3.f6066b);
                    size4--;
                    i25 = 1;
                }
            } else {
                ArrayList arrayList10 = this.f5967M;
                int i27 = 0;
                while (true) {
                    ArrayList arrayList11 = c0643a4.f5895a;
                    if (i27 < arrayList11.size()) {
                        s0 s0Var4 = (s0) arrayList11.get(i27);
                        boolean z13 = z8;
                        int i28 = s0Var4.f6065a;
                        if (i28 != i15) {
                            i9 = i14;
                            if (i28 != 2) {
                                if (i28 == 3 || i28 == 6) {
                                    arrayList10.remove(s0Var4.f6066b);
                                    H h12 = s0Var4.f6066b;
                                    if (h12 == h6) {
                                        arrayList11.add(i27, new s0(h12, 9));
                                        i27++;
                                        z7 = z9;
                                        h6 = null;
                                        i10 = 1;
                                    }
                                } else if (i28 == 7) {
                                    i10 = 1;
                                } else if (i28 == 8) {
                                    arrayList11.add(i27, new s0(9, h6, 0));
                                    s0Var4.f6067c = true;
                                    i27++;
                                    h6 = s0Var4.f6066b;
                                }
                                z7 = z9;
                                i10 = 1;
                            } else {
                                H h13 = s0Var4.f6066b;
                                int i29 = h13.mContainerId;
                                int size5 = arrayList10.size() - 1;
                                boolean z14 = false;
                                while (size5 >= 0) {
                                    int i30 = size5;
                                    H h14 = (H) arrayList10.get(size5);
                                    boolean z15 = z9;
                                    if (h14.mContainerId != i29) {
                                        i11 = i29;
                                    } else if (h14 == h13) {
                                        i11 = i29;
                                        z14 = true;
                                    } else {
                                        if (h14 == h6) {
                                            i11 = i29;
                                            i12 = 0;
                                            arrayList11.add(i27, new s0(9, h14, 0));
                                            i27++;
                                            h6 = null;
                                        } else {
                                            i11 = i29;
                                            i12 = 0;
                                        }
                                        s0 s0Var5 = new s0(3, h14, i12);
                                        s0Var5.f6068d = s0Var4.f6068d;
                                        s0Var5.f6070f = s0Var4.f6070f;
                                        s0Var5.f6069e = s0Var4.f6069e;
                                        s0Var5.f6071g = s0Var4.f6071g;
                                        arrayList11.add(i27, s0Var5);
                                        arrayList10.remove(h14);
                                        i27++;
                                        h6 = h6;
                                    }
                                    size5 = i30 - 1;
                                    i29 = i11;
                                    z9 = z15;
                                }
                                z7 = z9;
                                i10 = 1;
                                if (z14) {
                                    arrayList11.remove(i27);
                                    i27--;
                                } else {
                                    s0Var4.f6065a = 1;
                                    s0Var4.f6067c = true;
                                    arrayList10.add(h13);
                                }
                            }
                            i27 += i10;
                            i15 = i10;
                            z8 = z13;
                            i14 = i9;
                            z9 = z7;
                        } else {
                            i9 = i14;
                            i10 = i15;
                        }
                        z7 = z9;
                        arrayList10.add(s0Var4.f6066b);
                        i27 += i10;
                        i15 = i10;
                        z8 = z13;
                        i14 = i9;
                        z9 = z7;
                    } else {
                        z2 = z8;
                        i8 = i14;
                        z6 = z9;
                    }
                }
            }
            z9 = z6 || c0643a4.f5901g;
            i14 = i8 + 1;
            z8 = z2;
        }
    }

    public final H B(int i5) {
        r0 r0Var = this.f5972c;
        ArrayList arrayList = r0Var.f6060a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H h6 = (H) arrayList.get(size);
            if (h6 != null && h6.mFragmentId == i5) {
                return h6;
            }
        }
        for (q0 q0Var : r0Var.f6061b.values()) {
            if (q0Var != null) {
                H h7 = q0Var.f6056c;
                if (h7.mFragmentId == i5) {
                    return h7;
                }
            }
        }
        return null;
    }

    public final H C(String str) {
        r0 r0Var = this.f5972c;
        ArrayList arrayList = r0Var.f6060a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H h6 = (H) arrayList.get(size);
            if (h6 != null && str.equals(h6.mTag)) {
                return h6;
            }
        }
        for (q0 q0Var : r0Var.f6061b.values()) {
            if (q0Var != null) {
                H h7 = q0Var.f6056c;
                if (str.equals(h7.mTag)) {
                    return h7;
                }
            }
        }
        return null;
    }

    public final void D() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            C0666p c0666p = (C0666p) it.next();
            if (c0666p.f6050e) {
                if (J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0666p.f6050e = false;
                c0666p.e();
            }
        }
    }

    public final ViewGroup F(H h6) {
        ViewGroup viewGroup = h6.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (h6.mContainerId <= 0 || !this.f5991w.c()) {
            return null;
        }
        View b2 = this.f5991w.b(h6.mContainerId);
        if (b2 instanceof ViewGroup) {
            return (ViewGroup) b2;
        }
        return null;
    }

    public final C0646b0 G() {
        H h6 = this.f5992x;
        return h6 != null ? h6.mFragmentManager.G() : this.f5994z;
    }

    public final K3.b H() {
        H h6 = this.f5992x;
        return h6 != null ? h6.mFragmentManager.H() : this.f5955A;
    }

    public final void I(H h6) {
        if (J(2)) {
            Log.v("FragmentManager", "hide: " + h6);
        }
        if (h6.mHidden) {
            return;
        }
        h6.mHidden = true;
        h6.mHiddenChanged = true ^ h6.mHiddenChanged;
        Z(h6);
    }

    public final boolean L() {
        H h6 = this.f5992x;
        if (h6 == null) {
            return true;
        }
        return h6.isAdded() && this.f5992x.getParentFragmentManager().L();
    }

    public final void N(int i5, boolean z2) {
        HashMap hashMap;
        T t3;
        if (this.f5990v == null && i5 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i5 != this.f5989u) {
            this.f5989u = i5;
            r0 r0Var = this.f5972c;
            Iterator it = r0Var.f6060a.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = r0Var.f6061b;
                if (!hasNext) {
                    break;
                }
                q0 q0Var = (q0) hashMap.get(((H) it.next()).mWho);
                if (q0Var != null) {
                    q0Var.k();
                }
            }
            for (q0 q0Var2 : hashMap.values()) {
                if (q0Var2 != null) {
                    q0Var2.k();
                    H h6 = q0Var2.f6056c;
                    if (h6.mRemoving && !h6.isInBackStack()) {
                        if (h6.mBeingSaved && !r0Var.f6062c.containsKey(h6.mWho)) {
                            r0Var.i(q0Var2.n(), h6.mWho);
                        }
                        r0Var.h(q0Var2);
                    }
                }
            }
            Iterator it2 = r0Var.d().iterator();
            while (it2.hasNext()) {
                q0 q0Var3 = (q0) it2.next();
                H h7 = q0Var3.f6056c;
                if (h7.mDeferStart) {
                    if (this.f5971b) {
                        this.f5964J = true;
                    } else {
                        h7.mDeferStart = false;
                        q0Var3.k();
                    }
                }
            }
            if (this.f5960F && (t3 = this.f5990v) != null && this.f5989u == 7) {
                ((L) t3).f5869W.invalidateMenu();
                this.f5960F = false;
            }
        }
    }

    public final void O() {
        if (this.f5990v == null) {
            return;
        }
        this.f5961G = false;
        this.f5962H = false;
        this.f5968N.f6015i = false;
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.noteStateNotSaved();
            }
        }
    }

    public final boolean P() {
        z(false);
        y(true);
        H h6 = this.f5993y;
        if (h6 != null && h6.getChildFragmentManager().P()) {
            return true;
        }
        boolean Q4 = Q(this.f5965K, this.f5966L, -1, 0);
        if (Q4) {
            this.f5971b = true;
            try {
                S(this.f5965K, this.f5966L);
            } finally {
                d();
            }
        }
        c0();
        boolean z2 = this.f5964J;
        r0 r0Var = this.f5972c;
        if (z2) {
            this.f5964J = false;
            Iterator it = r0Var.d().iterator();
            while (it.hasNext()) {
                q0 q0Var = (q0) it.next();
                H h7 = q0Var.f6056c;
                if (h7.mDeferStart) {
                    if (this.f5971b) {
                        this.f5964J = true;
                    } else {
                        h7.mDeferStart = false;
                        q0Var.k();
                    }
                }
            }
        }
        r0Var.f6061b.values().removeAll(Collections.singleton(null));
        return Q4;
    }

    public final boolean Q(ArrayList arrayList, ArrayList arrayList2, int i5, int i6) {
        boolean z2 = (i6 & 1) != 0;
        int i7 = -1;
        if (!this.f5973d.isEmpty()) {
            if (i5 < 0) {
                i7 = z2 ? 0 : this.f5973d.size() - 1;
            } else {
                int size = this.f5973d.size() - 1;
                while (size >= 0) {
                    C0643a c0643a = (C0643a) this.f5973d.get(size);
                    if (i5 >= 0 && i5 == c0643a.f5911r) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i7 = size;
                } else if (z2) {
                    i7 = size;
                    while (i7 > 0) {
                        C0643a c0643a2 = (C0643a) this.f5973d.get(i7 - 1);
                        if (i5 < 0 || i5 != c0643a2.f5911r) {
                            break;
                        }
                        i7--;
                    }
                } else if (size != this.f5973d.size() - 1) {
                    i7 = size + 1;
                }
            }
        }
        if (i7 < 0) {
            return false;
        }
        for (int size2 = this.f5973d.size() - 1; size2 >= i7; size2--) {
            arrayList.add((C0643a) this.f5973d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void R(H h6) {
        if (J(2)) {
            Log.v("FragmentManager", "remove: " + h6 + " nesting=" + h6.mBackStackNesting);
        }
        boolean isInBackStack = h6.isInBackStack();
        if (h6.mDetached && isInBackStack) {
            return;
        }
        r0 r0Var = this.f5972c;
        synchronized (r0Var.f6060a) {
            r0Var.f6060a.remove(h6);
        }
        h6.mAdded = false;
        if (K(h6)) {
            this.f5960F = true;
        }
        h6.mRemoving = true;
        Z(h6);
    }

    public final void S(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            if (!((C0643a) arrayList.get(i5)).f5908o) {
                if (i6 != i5) {
                    A(arrayList, arrayList2, i6, i5);
                }
                i6 = i5 + 1;
                if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                    while (i6 < size && ((Boolean) arrayList2.get(i6)).booleanValue() && !((C0643a) arrayList.get(i6)).f5908o) {
                        i6++;
                    }
                }
                A(arrayList, arrayList2, i5, i6);
                i5 = i6 - 1;
            }
            i5++;
        }
        if (i6 != size) {
            A(arrayList, arrayList2, i6, size);
        }
    }

    public final void T(Bundle bundle) {
        int i5;
        N n4;
        int i6;
        q0 q0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f5990v.f5883T.getClassLoader());
                this.f5980l.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f5990v.f5883T.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        r0 r0Var = this.f5972c;
        HashMap hashMap2 = r0Var.f6062c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        l0 l0Var = (l0) bundle.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
        if (l0Var == null) {
            return;
        }
        HashMap hashMap3 = r0Var.f6061b;
        hashMap3.clear();
        Iterator it = l0Var.f5999S.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i5 = 2;
            n4 = this.f5982n;
            if (!hasNext) {
                break;
            }
            Bundle i7 = r0Var.i(null, (String) it.next());
            if (i7 != null) {
                H h6 = (H) this.f5968N.f6010d.get(((o0) i7.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE)).f6033T);
                if (h6 != null) {
                    if (J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + h6);
                    }
                    q0Var = new q0(n4, r0Var, h6, i7);
                } else {
                    q0Var = new q0(this.f5982n, this.f5972c, this.f5990v.f5883T.getClassLoader(), G(), i7);
                }
                H h7 = q0Var.f6056c;
                h7.mSavedFragmentState = i7;
                h7.mFragmentManager = this;
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + h7.mWho + "): " + h7);
                }
                q0Var.l(this.f5990v.f5883T.getClassLoader());
                r0Var.g(q0Var);
                q0Var.f6058e = this.f5989u;
            }
        }
        m0 m0Var = this.f5968N;
        m0Var.getClass();
        Iterator it2 = new ArrayList(m0Var.f6010d.values()).iterator();
        while (it2.hasNext()) {
            H h8 = (H) it2.next();
            if (hashMap3.get(h8.mWho) == null) {
                if (J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + h8 + " that was not found in the set of active Fragments " + l0Var.f5999S);
                }
                this.f5968N.g(h8);
                h8.mFragmentManager = this;
                q0 q0Var2 = new q0(n4, r0Var, h8);
                q0Var2.f6058e = 1;
                q0Var2.k();
                h8.mRemoving = true;
                q0Var2.k();
            }
        }
        ArrayList<String> arrayList = l0Var.f6000T;
        r0Var.f6060a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                H b2 = r0Var.b(str3);
                if (b2 == null) {
                    throw new IllegalStateException(AbstractC0020i.j("No instantiated fragment for (", str3, ")"));
                }
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + b2);
                }
                r0Var.a(b2);
            }
        }
        if (l0Var.f6001U != null) {
            this.f5973d = new ArrayList(l0Var.f6001U.length);
            int i8 = 0;
            while (true) {
                C0645b[] c0645bArr = l0Var.f6001U;
                if (i8 >= c0645bArr.length) {
                    break;
                }
                C0645b c0645b = c0645bArr[i8];
                c0645b.getClass();
                C0643a c0643a = new C0643a(this);
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    int[] iArr = c0645b.f5913S;
                    if (i9 >= iArr.length) {
                        break;
                    }
                    s0 s0Var = new s0();
                    int i11 = i9 + 1;
                    int i12 = i5;
                    s0Var.f6065a = iArr[i9];
                    if (J(i12)) {
                        Log.v("FragmentManager", "Instantiate " + c0643a + " op #" + i10 + " base fragment #" + iArr[i11]);
                    }
                    s0Var.f6072h = EnumC0690o.values()[c0645b.f5915U[i10]];
                    s0Var.f6073i = EnumC0690o.values()[c0645b.f5916V[i10]];
                    int i13 = i9 + 2;
                    s0Var.f6067c = iArr[i11] != 0;
                    int i14 = iArr[i13];
                    s0Var.f6068d = i14;
                    int i15 = iArr[i9 + 3];
                    s0Var.f6069e = i15;
                    int i16 = i9 + 5;
                    int i17 = iArr[i9 + 4];
                    s0Var.f6070f = i17;
                    i9 += 6;
                    int i18 = iArr[i16];
                    s0Var.f6071g = i18;
                    c0643a.f5896b = i14;
                    c0643a.f5897c = i15;
                    c0643a.f5898d = i17;
                    c0643a.f5899e = i18;
                    c0643a.b(s0Var);
                    i10++;
                    i5 = i12;
                }
                int i19 = i5;
                c0643a.f5900f = c0645b.f5917W;
                c0643a.f5902h = c0645b.f5918X;
                c0643a.f5901g = true;
                c0643a.f5903i = c0645b.f5920Z;
                c0643a.j = c0645b.f5921a0;
                c0643a.f5904k = c0645b.f5922b0;
                c0643a.f5905l = c0645b.f5923c0;
                c0643a.f5906m = c0645b.f5924d0;
                c0643a.f5907n = c0645b.f5925e0;
                c0643a.f5908o = c0645b.f5926f0;
                c0643a.f5911r = c0645b.f5919Y;
                int i20 = 0;
                while (true) {
                    ArrayList arrayList2 = c0645b.f5914T;
                    if (i20 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i20);
                    if (str4 != null) {
                        ((s0) c0643a.f5895a.get(i20)).f6066b = r0Var.b(str4);
                    }
                    i20++;
                }
                c0643a.c(1);
                if (J(i19)) {
                    StringBuilder g2 = AbstractC1781v.g(i8, "restoreAllState: back stack #", " (index ");
                    g2.append(c0643a.f5911r);
                    g2.append("): ");
                    g2.append(c0643a);
                    Log.v("FragmentManager", g2.toString());
                    PrintWriter printWriter = new PrintWriter(new C0());
                    c0643a.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f5973d.add(c0643a);
                i8++;
                i5 = i19;
            }
            i6 = 0;
        } else {
            i6 = 0;
            this.f5973d = new ArrayList();
        }
        this.j.set(l0Var.f6002V);
        String str5 = l0Var.f6003W;
        if (str5 != null) {
            H b4 = r0Var.b(str5);
            this.f5993y = b4;
            r(b4);
        }
        ArrayList arrayList3 = l0Var.f6004X;
        if (arrayList3 != null) {
            for (int i21 = i6; i21 < arrayList3.size(); i21++) {
                this.f5979k.put((String) arrayList3.get(i21), (C0647c) l0Var.f6005Y.get(i21));
            }
        }
        this.f5959E = new ArrayDeque(l0Var.f6006Z);
    }

    public final Bundle U() {
        ArrayList arrayList;
        C0645b[] c0645bArr;
        Bundle bundle = new Bundle();
        D();
        w();
        z(true);
        this.f5961G = true;
        this.f5968N.f6015i = true;
        r0 r0Var = this.f5972c;
        r0Var.getClass();
        HashMap hashMap = r0Var.f6061b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (q0 q0Var : hashMap.values()) {
            if (q0Var != null) {
                H h6 = q0Var.f6056c;
                r0Var.i(q0Var.n(), h6.mWho);
                arrayList2.add(h6.mWho);
                if (J(2)) {
                    Log.v("FragmentManager", "Saved state of " + h6 + ": " + h6.mSavedFragmentState);
                }
            }
        }
        HashMap hashMap2 = this.f5972c.f6062c;
        if (!hashMap2.isEmpty()) {
            r0 r0Var2 = this.f5972c;
            synchronized (r0Var2.f6060a) {
                try {
                    if (r0Var2.f6060a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(r0Var2.f6060a.size());
                        Iterator it = r0Var2.f6060a.iterator();
                        while (it.hasNext()) {
                            H h7 = (H) it.next();
                            arrayList.add(h7.mWho);
                            if (J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + h7.mWho + "): " + h7);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.f5973d.size();
            if (size > 0) {
                c0645bArr = new C0645b[size];
                for (int i5 = 0; i5 < size; i5++) {
                    c0645bArr[i5] = new C0645b((C0643a) this.f5973d.get(i5));
                    if (J(2)) {
                        StringBuilder g2 = AbstractC1781v.g(i5, "saveAllState: adding back stack #", ": ");
                        g2.append(this.f5973d.get(i5));
                        Log.v("FragmentManager", g2.toString());
                    }
                }
            } else {
                c0645bArr = null;
            }
            l0 l0Var = new l0();
            l0Var.f6003W = null;
            ArrayList arrayList3 = new ArrayList();
            l0Var.f6004X = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            l0Var.f6005Y = arrayList4;
            l0Var.f5999S = arrayList2;
            l0Var.f6000T = arrayList;
            l0Var.f6001U = c0645bArr;
            l0Var.f6002V = this.j.get();
            H h8 = this.f5993y;
            if (h8 != null) {
                l0Var.f6003W = h8.mWho;
            }
            arrayList3.addAll(this.f5979k.keySet());
            arrayList4.addAll(this.f5979k.values());
            l0Var.f6006Z = new ArrayList(this.f5959E);
            bundle.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, l0Var);
            for (String str : this.f5980l.keySet()) {
                bundle.putBundle(AbstractC1781v.d("result_", str), (Bundle) this.f5980l.get(str));
            }
            for (String str2 : hashMap2.keySet()) {
                bundle.putBundle(AbstractC1781v.d("fragment_", str2), (Bundle) hashMap2.get(str2));
            }
        } else if (J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void V() {
        synchronized (this.f5970a) {
            try {
                if (this.f5970a.size() == 1) {
                    this.f5990v.f5884U.removeCallbacks(this.f5969O);
                    this.f5990v.f5884U.post(this.f5969O);
                    c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void W(H h6, boolean z2) {
        ViewGroup F5 = F(h6);
        if (F5 == null || !(F5 instanceof Q)) {
            return;
        }
        ((Q) F5).setDrawDisappearingViewsLast(!z2);
    }

    public final void X(H h6, EnumC0690o enumC0690o) {
        if (h6.equals(this.f5972c.b(h6.mWho)) && (h6.mHost == null || h6.mFragmentManager == this)) {
            h6.mMaxState = enumC0690o;
            return;
        }
        throw new IllegalArgumentException("Fragment " + h6 + " is not an active fragment of FragmentManager " + this);
    }

    public final void Y(H h6) {
        if (h6 != null) {
            if (!h6.equals(this.f5972c.b(h6.mWho)) || (h6.mHost != null && h6.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + h6 + " is not an active fragment of FragmentManager " + this);
            }
        }
        H h7 = this.f5993y;
        this.f5993y = h6;
        r(h7);
        r(this.f5993y);
    }

    public final void Z(H h6) {
        ViewGroup F5 = F(h6);
        if (F5 != null) {
            if (h6.getPopExitAnim() + h6.getPopEnterAnim() + h6.getExitAnim() + h6.getEnterAnim() > 0) {
                if (F5.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    F5.setTag(R.id.visible_removing_fragment_view_tag, h6);
                }
                ((H) F5.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(h6.getPopDirection());
            }
        }
    }

    public final q0 a(H h6) {
        String str = h6.mPreviousWho;
        if (str != null) {
            M0.d.c(h6, str);
        }
        if (J(2)) {
            Log.v("FragmentManager", "add: " + h6);
        }
        q0 g2 = g(h6);
        h6.mFragmentManager = this;
        r0 r0Var = this.f5972c;
        r0Var.g(g2);
        if (!h6.mDetached) {
            r0Var.a(h6);
            h6.mRemoving = false;
            if (h6.mView == null) {
                h6.mHiddenChanged = false;
            }
            if (K(h6)) {
                this.f5960F = true;
            }
        }
        return g2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(T t3, P p6, H h6) {
        if (this.f5990v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f5990v = t3;
        this.f5991w = p6;
        this.f5992x = h6;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5983o;
        if (h6 != null) {
            copyOnWriteArrayList.add(new C0648c0(h6));
        } else if (t3 instanceof n0) {
            copyOnWriteArrayList.add((n0) t3);
        }
        if (this.f5992x != null) {
            c0();
        }
        if (t3 instanceof e.x) {
            e.x xVar = (e.x) t3;
            e.w onBackPressedDispatcher = xVar.getOnBackPressedDispatcher();
            this.f5976g = onBackPressedDispatcher;
            InterfaceC0695u interfaceC0695u = xVar;
            if (h6 != null) {
                interfaceC0695u = h6;
            }
            onBackPressedDispatcher.a(interfaceC0695u, this.f5978i);
        }
        if (h6 != null) {
            m0 m0Var = h6.mFragmentManager.f5968N;
            HashMap hashMap = m0Var.f6011e;
            m0 m0Var2 = (m0) hashMap.get(h6.mWho);
            if (m0Var2 == null) {
                m0Var2 = new m0(m0Var.f6013g);
                hashMap.put(h6.mWho, m0Var2);
            }
            this.f5968N = m0Var2;
        } else if (t3 instanceof androidx.lifecycle.e0) {
            B.B0 b02 = new B.B0(((androidx.lifecycle.e0) t3).getViewModelStore(), m0.j);
            String canonicalName = m0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f5968N = (m0) b02.l(m0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            this.f5968N = new m0(false);
        }
        m0 m0Var3 = this.f5968N;
        m0Var3.f6015i = this.f5961G || this.f5962H;
        this.f5972c.f6063d = m0Var3;
        Object obj = this.f5990v;
        if ((obj instanceof b1.g) && h6 == null) {
            b1.e savedStateRegistry = ((b1.g) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new I(1, this));
            Bundle a3 = savedStateRegistry.a("android:support:fragments");
            if (a3 != null) {
                T(a3);
            }
        }
        Object obj2 = this.f5990v;
        if (obj2 instanceof InterfaceC1338i) {
            AbstractC1337h activityResultRegistry = ((InterfaceC1338i) obj2).getActivityResultRegistry();
            String d4 = AbstractC1781v.d("FragmentManager:", h6 != null ? AbstractC0020i.m(new StringBuilder(), h6.mWho, ":") : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            this.f5956B = activityResultRegistry.d(AbstractC0020i.i(d4, "StartActivityForResult"), new C0650d0(3), new Y(this, 1));
            this.f5957C = activityResultRegistry.d(AbstractC0020i.i(d4, "StartIntentSenderForResult"), new C0650d0(0), new Y(this, 2));
            this.f5958D = activityResultRegistry.d(AbstractC0020i.i(d4, "RequestPermissions"), new C0650d0(2), new Y(this, 0));
        }
        Object obj3 = this.f5990v;
        if (obj3 instanceof l0.d) {
            ((l0.d) obj3).addOnConfigurationChangedListener(this.f5984p);
        }
        Object obj4 = this.f5990v;
        if (obj4 instanceof l0.e) {
            ((l0.e) obj4).addOnTrimMemoryListener(this.f5985q);
        }
        Object obj5 = this.f5990v;
        if (obj5 instanceof k0.s) {
            ((k0.s) obj5).addOnMultiWindowModeChangedListener(this.f5986r);
        }
        Object obj6 = this.f5990v;
        if (obj6 instanceof k0.t) {
            ((k0.t) obj6).addOnPictureInPictureModeChangedListener(this.f5987s);
        }
        Object obj7 = this.f5990v;
        if ((obj7 instanceof InterfaceC1823h) && h6 == null) {
            ((InterfaceC1823h) obj7).addMenuProvider(this.f5988t);
        }
    }

    public final void b0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0());
        T t3 = this.f5990v;
        if (t3 == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e6) {
                Log.e("FragmentManager", "Failed dumping state", e6);
                throw illegalStateException;
            }
        }
        try {
            ((L) t3).f5869W.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e7) {
            Log.e("FragmentManager", "Failed dumping state", e7);
            throw illegalStateException;
        }
    }

    public final void c(H h6) {
        if (J(2)) {
            Log.v("FragmentManager", "attach: " + h6);
        }
        if (h6.mDetached) {
            h6.mDetached = false;
            if (h6.mAdded) {
                return;
            }
            this.f5972c.a(h6);
            if (J(2)) {
                Log.v("FragmentManager", "add from attach: " + h6);
            }
            if (K(h6)) {
                this.f5960F = true;
            }
        }
    }

    public final void c0() {
        synchronized (this.f5970a) {
            try {
                if (!this.f5970a.isEmpty()) {
                    this.f5978i.setEnabled(true);
                    if (J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z2 = this.f5973d.size() + (this.f5977h != null ? 1 : 0) > 0 && M(this.f5992x);
                if (J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z2);
                }
                this.f5978i.setEnabled(z2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.f5971b = false;
        this.f5966L.clear();
        this.f5965K.clear();
    }

    public final HashSet e() {
        C0666p c0666p;
        HashSet hashSet = new HashSet();
        Iterator it = this.f5972c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((q0) it.next()).f6056c.mContainer;
            if (viewGroup != null) {
                K3.b factory = H();
                kotlin.jvm.internal.l.f(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0666p) {
                    c0666p = (C0666p) tag;
                } else {
                    c0666p = new C0666p(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0666p);
                }
                hashSet.add(c0666p);
            }
        }
        return hashSet;
    }

    public final HashSet f(ArrayList arrayList, int i5, int i6) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i5 < i6) {
            Iterator it = ((C0643a) arrayList.get(i5)).f5895a.iterator();
            while (it.hasNext()) {
                H h6 = ((s0) it.next()).f6066b;
                if (h6 != null && (viewGroup = h6.mContainer) != null) {
                    hashSet.add(C0666p.j(viewGroup, this));
                }
            }
            i5++;
        }
        return hashSet;
    }

    public final q0 g(H h6) {
        String str = h6.mWho;
        r0 r0Var = this.f5972c;
        q0 q0Var = (q0) r0Var.f6061b.get(str);
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0Var2 = new q0(this.f5982n, r0Var, h6);
        q0Var2.l(this.f5990v.f5883T.getClassLoader());
        q0Var2.f6058e = this.f5989u;
        return q0Var2;
    }

    public final void h(H h6) {
        if (J(2)) {
            Log.v("FragmentManager", "detach: " + h6);
        }
        if (h6.mDetached) {
            return;
        }
        h6.mDetached = true;
        if (h6.mAdded) {
            if (J(2)) {
                Log.v("FragmentManager", "remove from detach: " + h6);
            }
            r0 r0Var = this.f5972c;
            synchronized (r0Var.f6060a) {
                r0Var.f6060a.remove(h6);
            }
            h6.mAdded = false;
            if (K(h6)) {
                this.f5960F = true;
            }
            Z(h6);
        }
    }

    public final void i(boolean z2, Configuration configuration) {
        if (z2 && (this.f5990v instanceof l0.d)) {
            b0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.performConfigurationChanged(configuration);
                if (z2) {
                    h6.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.f5989u < 1) {
            return false;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null && h6.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.f5989u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (H h6 : this.f5972c.f()) {
            if (h6 != null && h6.isMenuVisible() && h6.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(h6);
                z2 = true;
            }
        }
        if (this.f5974e != null) {
            for (int i5 = 0; i5 < this.f5974e.size(); i5++) {
                H h7 = (H) this.f5974e.get(i5);
                if (arrayList == null || !arrayList.contains(h7)) {
                    h7.onDestroyOptionsMenu();
                }
            }
        }
        this.f5974e = arrayList;
        return z2;
    }

    public final void l() {
        boolean z2 = true;
        this.f5963I = true;
        z(true);
        w();
        T t3 = this.f5990v;
        boolean z6 = t3 instanceof androidx.lifecycle.e0;
        r0 r0Var = this.f5972c;
        if (z6) {
            z2 = r0Var.f6063d.f6014h;
        } else {
            M m6 = t3.f5883T;
            if (m6 != null) {
                z2 = true ^ m6.isChangingConfigurations();
            }
        }
        if (z2) {
            Iterator it = this.f5979k.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0647c) it.next()).f5929S.iterator();
                while (it2.hasNext()) {
                    r0Var.f6063d.e((String) it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.f5990v;
        if (obj instanceof l0.e) {
            ((l0.e) obj).removeOnTrimMemoryListener(this.f5985q);
        }
        Object obj2 = this.f5990v;
        if (obj2 instanceof l0.d) {
            ((l0.d) obj2).removeOnConfigurationChangedListener(this.f5984p);
        }
        Object obj3 = this.f5990v;
        if (obj3 instanceof k0.s) {
            ((k0.s) obj3).removeOnMultiWindowModeChangedListener(this.f5986r);
        }
        Object obj4 = this.f5990v;
        if (obj4 instanceof k0.t) {
            ((k0.t) obj4).removeOnPictureInPictureModeChangedListener(this.f5987s);
        }
        Object obj5 = this.f5990v;
        if ((obj5 instanceof InterfaceC1823h) && this.f5992x == null) {
            ((InterfaceC1823h) obj5).removeMenuProvider(this.f5988t);
        }
        this.f5990v = null;
        this.f5991w = null;
        this.f5992x = null;
        if (this.f5976g != null) {
            this.f5978i.remove();
            this.f5976g = null;
        }
        C1336g c1336g = this.f5956B;
        if (c1336g != null) {
            c1336g.b();
            this.f5957C.b();
            this.f5958D.b();
        }
    }

    public final void m(boolean z2) {
        if (z2 && (this.f5990v instanceof l0.e)) {
            b0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.performLowMemory();
                if (z2) {
                    h6.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void n(boolean z2, boolean z6) {
        if (z6 && (this.f5990v instanceof k0.s)) {
            b0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.performMultiWindowModeChanged(z2);
                if (z6) {
                    h6.mChildFragmentManager.n(z2, true);
                }
            }
        }
    }

    public final void o() {
        Iterator it = this.f5972c.e().iterator();
        while (it.hasNext()) {
            H h6 = (H) it.next();
            if (h6 != null) {
                h6.onHiddenChanged(h6.isHidden());
                h6.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.f5989u < 1) {
            return false;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null && h6.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.f5989u < 1) {
            return;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(H h6) {
        if (h6 != null) {
            if (h6.equals(this.f5972c.b(h6.mWho))) {
                h6.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z2, boolean z6) {
        if (z6 && (this.f5990v instanceof k0.t)) {
            b0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null) {
                h6.performPictureInPictureModeChanged(z2);
                if (z6) {
                    h6.mChildFragmentManager.s(z2, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z2 = false;
        if (this.f5989u < 1) {
            return false;
        }
        for (H h6 : this.f5972c.f()) {
            if (h6 != null && h6.isMenuVisible() && h6.performPrepareOptionsMenu(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        H h6 = this.f5992x;
        if (h6 != null) {
            sb.append(h6.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f5992x)));
            sb.append("}");
        } else {
            T t3 = this.f5990v;
            if (t3 != null) {
                sb.append(t3.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f5990v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i5) {
        try {
            this.f5971b = true;
            for (q0 q0Var : this.f5972c.f6061b.values()) {
                if (q0Var != null) {
                    q0Var.f6058e = i5;
                }
            }
            N(i5, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0666p) it.next()).i();
            }
            this.f5971b = false;
            z(true);
        } catch (Throwable th) {
            this.f5971b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String i5 = AbstractC0020i.i(str, "    ");
        r0 r0Var = this.f5972c;
        r0Var.getClass();
        String str2 = str + "    ";
        HashMap hashMap = r0Var.f6061b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (q0 q0Var : hashMap.values()) {
                printWriter.print(str);
                if (q0Var != null) {
                    H h6 = q0Var.f6056c;
                    printWriter.println(h6);
                    h6.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = r0Var.f6060a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size2; i6++) {
                H h7 = (H) arrayList.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(h7.toString());
            }
        }
        ArrayList arrayList2 = this.f5974e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i7 = 0; i7 < size; i7++) {
                H h8 = (H) this.f5974e.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(h8.toString());
            }
        }
        int size3 = this.f5973d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i8 = 0; i8 < size3; i8++) {
                C0643a c0643a = (C0643a) this.f5973d.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(c0643a.toString());
                c0643a.f(i5, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.j.get());
        synchronized (this.f5970a) {
            try {
                int size4 = this.f5970a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i9 = 0; i9 < size4; i9++) {
                        Object obj = (InterfaceC0656g0) this.f5970a.get(i9);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i9);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5990v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5991w);
        if (this.f5992x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5992x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5989u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f5961G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5962H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f5963I);
        if (this.f5960F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f5960F);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0666p) it.next()).i();
        }
    }

    public final void x(InterfaceC0656g0 interfaceC0656g0, boolean z2) {
        if (!z2) {
            if (this.f5990v == null) {
                if (!this.f5963I) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f5961G || this.f5962H) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f5970a) {
            try {
                if (this.f5990v == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f5970a.add(interfaceC0656g0);
                    V();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z2) {
        if (this.f5971b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f5990v == null) {
            if (!this.f5963I) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f5990v.f5884U.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && (this.f5961G || this.f5962H)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f5965K == null) {
            this.f5965K = new ArrayList();
            this.f5966L = new ArrayList();
        }
    }

    public final boolean z(boolean z2) {
        boolean z6;
        y(z2);
        boolean z7 = false;
        while (true) {
            ArrayList arrayList = this.f5965K;
            ArrayList arrayList2 = this.f5966L;
            synchronized (this.f5970a) {
                if (this.f5970a.isEmpty()) {
                    z6 = false;
                } else {
                    try {
                        int size = this.f5970a.size();
                        z6 = false;
                        for (int i5 = 0; i5 < size; i5++) {
                            z6 |= ((InterfaceC0656g0) this.f5970a.get(i5)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z6) {
                break;
            }
            this.f5971b = true;
            try {
                S(this.f5965K, this.f5966L);
                d();
                z7 = true;
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        c0();
        if (this.f5964J) {
            this.f5964J = false;
            Iterator it = this.f5972c.d().iterator();
            while (it.hasNext()) {
                q0 q0Var = (q0) it.next();
                H h6 = q0Var.f6056c;
                if (h6.mDeferStart) {
                    if (this.f5971b) {
                        this.f5964J = true;
                    } else {
                        h6.mDeferStart = false;
                        q0Var.k();
                    }
                }
            }
        }
        this.f5972c.f6061b.values().removeAll(Collections.singleton(null));
        return z7;
    }
}

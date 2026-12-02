package B0;

import B.AbstractC0025m0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0717o;
import c0.C0756e;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e.InterfaceC0911c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import m0.InterfaceC1392a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y {

    /* renamed from: A, reason: collision with root package name */
    public final io.sentry.util.g f440A;

    /* renamed from: B, reason: collision with root package name */
    public g.g f441B;

    /* renamed from: C, reason: collision with root package name */
    public g.g f442C;

    /* renamed from: D, reason: collision with root package name */
    public g.g f443D;

    /* renamed from: E, reason: collision with root package name */
    public ArrayDeque f444E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f445F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f446G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f447H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f448I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f449J;

    /* renamed from: K, reason: collision with root package name */
    public ArrayList f450K;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f451L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f452M;

    /* renamed from: N, reason: collision with root package name */
    public a0 f453N;

    /* renamed from: O, reason: collision with root package name */
    public final RunnableC0053p f454O;

    /* renamed from: b, reason: collision with root package name */
    public boolean f456b;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f459e;

    /* renamed from: g, reason: collision with root package name */
    public e.w f461g;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f466m;

    /* renamed from: n, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f467n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f468o;

    /* renamed from: p, reason: collision with root package name */
    public final M f469p;

    /* renamed from: q, reason: collision with root package name */
    public final M f470q;

    /* renamed from: r, reason: collision with root package name */
    public final M f471r;

    /* renamed from: s, reason: collision with root package name */
    public final M f472s;

    /* renamed from: t, reason: collision with root package name */
    public final P f473t;

    /* renamed from: u, reason: collision with root package name */
    public int f474u;

    /* renamed from: v, reason: collision with root package name */
    public G f475v;

    /* renamed from: w, reason: collision with root package name */
    public G2.h f476w;

    /* renamed from: x, reason: collision with root package name */
    public C f477x;

    /* renamed from: y, reason: collision with root package name */
    public C f478y;

    /* renamed from: z, reason: collision with root package name */
    public final Q f479z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f455a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final O3.y f457c = new O3.y(2);

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f458d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final L f460f = new L(this);

    /* renamed from: h, reason: collision with root package name */
    public C0038a f462h = null;

    /* renamed from: i, reason: collision with root package name */
    public final O f463i = new O(this);
    public final AtomicInteger j = new AtomicInteger();

    /* renamed from: k, reason: collision with root package name */
    public final Map f464k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    public final Map f465l = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v15, types: [B0.M] */
    /* JADX WARN: Type inference failed for: r0v16, types: [B0.M] */
    /* JADX WARN: Type inference failed for: r0v17, types: [B0.M] */
    /* JADX WARN: Type inference failed for: r0v18, types: [B0.M] */
    /* JADX WARN: Type inference failed for: r0v22, types: [io.sentry.util.g, java.lang.Object] */
    public Y() {
        Collections.synchronizedMap(new HashMap());
        this.f466m = new ArrayList();
        this.f467n = new io.sentry.internal.debugmeta.b(this);
        this.f468o = new CopyOnWriteArrayList();
        final int i6 = 0;
        this.f469p = new InterfaceC1392a(this) { // from class: B0.M

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f423b;

            {
                this.f423b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        Y y2 = this.f423b;
                        if (y2.M()) {
                            y2.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        Y y6 = this.f423b;
                        if (y6.M() && num.intValue() == 80) {
                            y6.m(false);
                            return;
                        }
                        return;
                    case 2:
                        C0756e c0756e = (C0756e) obj;
                        Y y7 = this.f423b;
                        if (y7.M()) {
                            boolean z3 = c0756e.f6333a;
                            y7.n(false);
                            return;
                        }
                        return;
                    default:
                        c0.P p6 = (c0.P) obj;
                        Y y8 = this.f423b;
                        if (y8.M()) {
                            boolean z4 = p6.f6325a;
                            y8.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i7 = 1;
        this.f470q = new InterfaceC1392a(this) { // from class: B0.M

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f423b;

            {
                this.f423b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        Y y2 = this.f423b;
                        if (y2.M()) {
                            y2.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        Y y6 = this.f423b;
                        if (y6.M() && num.intValue() == 80) {
                            y6.m(false);
                            return;
                        }
                        return;
                    case 2:
                        C0756e c0756e = (C0756e) obj;
                        Y y7 = this.f423b;
                        if (y7.M()) {
                            boolean z3 = c0756e.f6333a;
                            y7.n(false);
                            return;
                        }
                        return;
                    default:
                        c0.P p6 = (c0.P) obj;
                        Y y8 = this.f423b;
                        if (y8.M()) {
                            boolean z4 = p6.f6325a;
                            y8.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i8 = 2;
        this.f471r = new InterfaceC1392a(this) { // from class: B0.M

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f423b;

            {
                this.f423b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i8) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        Y y2 = this.f423b;
                        if (y2.M()) {
                            y2.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        Y y6 = this.f423b;
                        if (y6.M() && num.intValue() == 80) {
                            y6.m(false);
                            return;
                        }
                        return;
                    case 2:
                        C0756e c0756e = (C0756e) obj;
                        Y y7 = this.f423b;
                        if (y7.M()) {
                            boolean z3 = c0756e.f6333a;
                            y7.n(false);
                            return;
                        }
                        return;
                    default:
                        c0.P p6 = (c0.P) obj;
                        Y y8 = this.f423b;
                        if (y8.M()) {
                            boolean z4 = p6.f6325a;
                            y8.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i9 = 3;
        this.f472s = new InterfaceC1392a(this) { // from class: B0.M

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f423b;

            {
                this.f423b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        Y y2 = this.f423b;
                        if (y2.M()) {
                            y2.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        Y y6 = this.f423b;
                        if (y6.M() && num.intValue() == 80) {
                            y6.m(false);
                            return;
                        }
                        return;
                    case 2:
                        C0756e c0756e = (C0756e) obj;
                        Y y7 = this.f423b;
                        if (y7.M()) {
                            boolean z3 = c0756e.f6333a;
                            y7.n(false);
                            return;
                        }
                        return;
                    default:
                        c0.P p6 = (c0.P) obj;
                        Y y8 = this.f423b;
                        if (y8.M()) {
                            boolean z4 = p6.f6325a;
                            y8.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.f473t = new P(this);
        this.f474u = -1;
        this.f479z = new Q(this);
        this.f440A = new Object();
        this.f444E = new ArrayDeque();
        this.f454O = new RunnableC0053p(2, this);
    }

    public static HashSet F(C0038a c0038a) {
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < c0038a.f488a.size(); i6++) {
            C c6 = ((g0) c0038a.f488a.get(i6)).f562b;
            if (c6 != null && c0038a.f494g) {
                hashSet.add(c6);
            }
        }
        return hashSet;
    }

    public static boolean K(int i6) {
        if (Log.isLoggable("FragmentManager", i6)) {
            return true;
        }
        return false;
    }

    public static boolean L(C c6) {
        c6.getClass();
        Iterator it = c6.f381n0.f457c.t().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            C c7 = (C) it.next();
            if (c7 != null) {
                z3 = L(c7);
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(C c6) {
        if (c6 != null) {
            if (c6.f389w0) {
                if (c6.f379l0 == null || N(c6.f382o0)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(C c6) {
        if (c6 != null) {
            Y y2 = c6.f379l0;
            if (c6.equals(y2.f478y) && O(y2.f477x)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void c0(C c6) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + c6);
        }
        if (c6.f386s0) {
            c6.f386s0 = false;
            c6.f351D0 = !c6.f351D0;
        }
    }

    public final boolean A(boolean z3) {
        boolean z4;
        z(z3);
        boolean z6 = false;
        while (true) {
            ArrayList arrayList = this.f450K;
            ArrayList arrayList2 = this.f451L;
            synchronized (this.f455a) {
                if (this.f455a.isEmpty()) {
                    z4 = false;
                } else {
                    try {
                        int size = this.f455a.size();
                        z4 = false;
                        for (int i6 = 0; i6 < size; i6++) {
                            z4 |= ((V) this.f455a.get(i6)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (z4) {
                z6 = true;
                this.f456b = true;
                try {
                    U(this.f450K, this.f451L);
                } finally {
                    d();
                }
            } else {
                f0();
                v();
                ((HashMap) this.f457c.f3285L).values().removeAll(Collections.singleton(null));
                return z6;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:142:0x024a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:176:0x0321. Please report as an issue. */
    public final void B(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        Object obj;
        String str;
        ArrayList arrayList3;
        boolean z3;
        int i8;
        boolean z4;
        boolean z6;
        ArrayList arrayList4;
        int i9;
        int i10;
        int i11 = i6;
        O3.y yVar = this.f457c;
        ArrayList arrayList5 = this.f466m;
        boolean z7 = ((C0038a) arrayList.get(i11)).f501o;
        ArrayList arrayList6 = this.f452M;
        if (arrayList6 == null) {
            this.f452M = new ArrayList();
        } else {
            arrayList6.clear();
        }
        this.f452M.addAll(yVar.u());
        C c6 = this.f478y;
        int i12 = i11;
        boolean z8 = false;
        while (i12 < i7) {
            C0038a c0038a = (C0038a) arrayList.get(i12);
            if (!((Boolean) arrayList2.get(i12)).booleanValue()) {
                ArrayList arrayList7 = this.f452M;
                ArrayList arrayList8 = c0038a.f488a;
                int i13 = 0;
                while (i13 < arrayList8.size()) {
                    g0 g0Var = (g0) arrayList8.get(i13);
                    boolean z9 = z7;
                    int i14 = g0Var.f561a;
                    int i15 = i12;
                    int i16 = 1;
                    if (i14 != 1) {
                        z6 = z8;
                        if (i14 != 2) {
                            if (i14 != 3 && i14 != 6) {
                                if (i14 != 7) {
                                    if (i14 == 8) {
                                        arrayList8.add(i13, new g0(9, c6, 0));
                                        g0Var.f563c = true;
                                        i13++;
                                        arrayList4 = arrayList5;
                                        c6 = g0Var.f562b;
                                        i16 = 1;
                                    }
                                    arrayList4 = arrayList5;
                                    i16 = 1;
                                } else {
                                    i16 = 1;
                                }
                            } else {
                                arrayList7.remove(g0Var.f562b);
                                C c7 = g0Var.f562b;
                                if (c7 == c6) {
                                    arrayList8.add(i13, new g0(9, c7));
                                    i13++;
                                    arrayList4 = arrayList5;
                                    c6 = null;
                                    i16 = 1;
                                }
                                arrayList4 = arrayList5;
                                i16 = 1;
                            }
                        } else {
                            C c8 = g0Var.f562b;
                            int i17 = c8.f384q0;
                            int size = arrayList7.size() - 1;
                            boolean z10 = false;
                            while (size >= 0) {
                                int i18 = size;
                                C c9 = (C) arrayList7.get(size);
                                ArrayList arrayList9 = arrayList5;
                                if (c9.f384q0 == i17) {
                                    if (c9 == c8) {
                                        i9 = i17;
                                        z10 = true;
                                    } else {
                                        if (c9 == c6) {
                                            i9 = i17;
                                            arrayList8.add(i13, new g0(9, c9, 0));
                                            i13++;
                                            i10 = 0;
                                            c6 = null;
                                        } else {
                                            i9 = i17;
                                            i10 = 0;
                                        }
                                        g0 g0Var2 = new g0(3, c9, i10);
                                        g0Var2.f564d = g0Var.f564d;
                                        g0Var2.f566f = g0Var.f566f;
                                        g0Var2.f565e = g0Var.f565e;
                                        g0Var2.f567g = g0Var.f567g;
                                        arrayList8.add(i13, g0Var2);
                                        arrayList7.remove(c9);
                                        i13++;
                                        c6 = c6;
                                    }
                                } else {
                                    i9 = i17;
                                }
                                size = i18 - 1;
                                i17 = i9;
                                arrayList5 = arrayList9;
                            }
                            arrayList4 = arrayList5;
                            i16 = 1;
                            if (z10) {
                                arrayList8.remove(i13);
                                i13--;
                            } else {
                                g0Var.f561a = 1;
                                g0Var.f563c = true;
                                arrayList7.add(c8);
                            }
                        }
                        i13 += i16;
                        z7 = z9;
                        i12 = i15;
                        z8 = z6;
                        arrayList5 = arrayList4;
                    } else {
                        z6 = z8;
                    }
                    arrayList4 = arrayList5;
                    arrayList7.add(g0Var.f562b);
                    i13 += i16;
                    z7 = z9;
                    i12 = i15;
                    z8 = z6;
                    arrayList5 = arrayList4;
                }
                arrayList3 = arrayList5;
                z3 = z7;
                i8 = i12;
                z4 = z8;
            } else {
                arrayList3 = arrayList5;
                z3 = z7;
                i8 = i12;
                z4 = z8;
                int i19 = 1;
                ArrayList arrayList10 = this.f452M;
                ArrayList arrayList11 = c0038a.f488a;
                int size2 = arrayList11.size() - 1;
                while (size2 >= 0) {
                    g0 g0Var3 = (g0) arrayList11.get(size2);
                    int i20 = g0Var3.f561a;
                    if (i20 != i19) {
                        if (i20 != 3) {
                            switch (i20) {
                                case 8:
                                    c6 = null;
                                    break;
                                case 9:
                                    c6 = g0Var3.f562b;
                                    break;
                                case 10:
                                    g0Var3.f569i = g0Var3.f568h;
                                    break;
                            }
                            size2--;
                            i19 = 1;
                        }
                        arrayList10.add(g0Var3.f562b);
                        size2--;
                        i19 = 1;
                    }
                    arrayList10.remove(g0Var3.f562b);
                    size2--;
                    i19 = 1;
                }
            }
            if (!z4 && !c0038a.f494g) {
                z8 = false;
            } else {
                z8 = true;
            }
            i12 = i8 + 1;
            z7 = z3;
            arrayList5 = arrayList3;
        }
        ArrayList arrayList12 = arrayList5;
        boolean z11 = z7;
        boolean z12 = z8;
        this.f452M.clear();
        if (!z11 && this.f474u >= 1) {
            for (int i21 = i11; i21 < i7; i21++) {
                Iterator it = ((C0038a) arrayList.get(i21)).f488a.iterator();
                while (it.hasNext()) {
                    C c10 = ((g0) it.next()).f562b;
                    if (c10 != null && c10.f379l0 != null) {
                        yVar.A(g(c10));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i22 = i11;
        while (i22 < i7) {
            C0038a c0038a2 = (C0038a) arrayList.get(i22);
            if (((Boolean) arrayList2.get(i22)).booleanValue()) {
                c0038a2.c(-1);
                Y y2 = c0038a2.f502p;
                ArrayList arrayList13 = c0038a2.f488a;
                boolean z13 = true;
                for (int size3 = arrayList13.size() - 1; size3 >= 0; size3--) {
                    g0 g0Var4 = (g0) arrayList13.get(size3);
                    C c11 = g0Var4.f562b;
                    if (c11 != null) {
                        if (c11.f350C0 != null) {
                            c11.k().f638a = z13;
                        }
                        int i23 = c0038a2.f493f;
                        int i24 = 8194;
                        int i25 = 4097;
                        if (i23 != 4097) {
                            if (i23 != 8194) {
                                i24 = 4100;
                                if (i23 != 8197) {
                                    i25 = 4099;
                                    if (i23 != 4099) {
                                        if (i23 != 4100) {
                                            i24 = 0;
                                        } else {
                                            i24 = 8197;
                                        }
                                    }
                                }
                            }
                            i24 = i25;
                        }
                        if (c11.f350C0 != null || i24 != 0) {
                            c11.k();
                            c11.f350C0.f643f = i24;
                        }
                        c11.k();
                        c11.f350C0.getClass();
                    }
                    switch (g0Var4.f561a) {
                        case 1:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            z13 = true;
                            y2.Y(c11, true);
                            y2.T(c11);
                        case 2:
                        default:
                            throw new IllegalArgumentException(str2 + g0Var4.f561a);
                        case 3:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            y2.a(c11);
                            z13 = true;
                        case 4:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            y2.getClass();
                            c0(c11);
                            z13 = true;
                        case 5:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            y2.Y(c11, true);
                            y2.J(c11);
                            z13 = true;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            y2.c(c11);
                            z13 = true;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            c11.P(g0Var4.f564d, g0Var4.f565e, g0Var4.f566f, g0Var4.f567g);
                            y2.Y(c11, true);
                            y2.h(c11);
                            z13 = true;
                        case 8:
                            y2.a0(null);
                            z13 = true;
                        case 9:
                            y2.a0(c11);
                            z13 = true;
                        case 10:
                            y2.Z(c11, g0Var4.f568h);
                            z13 = true;
                    }
                }
            } else {
                c0038a2.c(1);
                Y y6 = c0038a2.f502p;
                ArrayList arrayList14 = c0038a2.f488a;
                int size4 = arrayList14.size();
                int i26 = 0;
                while (i26 < size4) {
                    g0 g0Var5 = (g0) arrayList14.get(i26);
                    C c12 = g0Var5.f562b;
                    if (c12 != null) {
                        if (c12.f350C0 != null) {
                            c12.k().f638a = false;
                        }
                        int i27 = c0038a2.f493f;
                        if (c12.f350C0 != null || i27 != 0) {
                            c12.k();
                            c12.f350C0.f643f = i27;
                        }
                        c12.k();
                        c12.f350C0.getClass();
                    }
                    switch (g0Var5.f561a) {
                        case 1:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.Y(c12, false);
                            y6.a(c12);
                            i26++;
                            str2 = str;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str2 + g0Var5.f561a);
                        case 3:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.T(c12);
                            i26++;
                            str2 = str;
                        case 4:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.J(c12);
                            i26++;
                            str2 = str;
                        case 5:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.Y(c12, false);
                            c0(c12);
                            i26++;
                            str2 = str;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.h(c12);
                            i26++;
                            str2 = str;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            str = str2;
                            c12.P(g0Var5.f564d, g0Var5.f565e, g0Var5.f566f, g0Var5.f567g);
                            y6.Y(c12, false);
                            y6.c(c12);
                            i26++;
                            str2 = str;
                        case 8:
                            y6.a0(c12);
                            str = str2;
                            i26++;
                            str2 = str;
                        case 9:
                            y6.a0(null);
                            str = str2;
                            i26++;
                            str2 = str;
                        case 10:
                            y6.Z(c12, g0Var5.f569i);
                            str = str2;
                            i26++;
                            str2 = str;
                    }
                }
            }
            i22++;
            str2 = str2;
        }
        boolean booleanValue = ((Boolean) arrayList2.get(i7 - 1)).booleanValue();
        if (z12 && !arrayList12.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(F((C0038a) it2.next()));
            }
            if (this.f462h == null) {
                Iterator it3 = arrayList12.iterator();
                while (it3.hasNext()) {
                    if (it3.next() == null) {
                        Iterator it4 = linkedHashSet.iterator();
                        if (it4.hasNext()) {
                            throw null;
                        }
                    } else {
                        throw new ClassCastException();
                    }
                }
                Iterator it5 = arrayList12.iterator();
                while (it5.hasNext()) {
                    if (it5.next() == null) {
                        Iterator it6 = linkedHashSet.iterator();
                        if (it6.hasNext()) {
                            throw null;
                        }
                    } else {
                        throw new ClassCastException();
                    }
                }
            }
        }
        for (int i28 = i11; i28 < i7; i28++) {
            C0038a c0038a3 = (C0038a) arrayList.get(i28);
            if (booleanValue) {
                for (int size5 = c0038a3.f488a.size() - 1; size5 >= 0; size5--) {
                    C c13 = ((g0) c0038a3.f488a.get(size5)).f562b;
                    if (c13 != null) {
                        g(c13).k();
                    }
                }
            } else {
                Iterator it7 = c0038a3.f488a.iterator();
                while (it7.hasNext()) {
                    C c14 = ((g0) it7.next()).f562b;
                    if (c14 != null) {
                        g(c14).k();
                    }
                }
            }
        }
        P(this.f474u, true);
        Iterator it8 = f(arrayList, i11, i7).iterator();
        while (it8.hasNext()) {
            C0052o c0052o = (C0052o) it8.next();
            c0052o.f607d = booleanValue;
            synchronized (c0052o.f605b) {
                try {
                    c0052o.k();
                    ArrayList arrayList15 = c0052o.f605b;
                    ListIterator listIterator = arrayList15.listIterator(arrayList15.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj = listIterator.previous();
                            k0 k0Var = (k0) obj;
                            m0 m0Var = o0.Companion;
                            View view = k0Var.f592c.f392z0;
                            G5.i.e("operation.fragment.mView", view);
                            m0Var.getClass();
                            o0 a6 = m0.a(view);
                            o0 o0Var = k0Var.f590a;
                            o0 o0Var2 = o0.VISIBLE;
                            if (o0Var != o0Var2 || a6 == o0Var2) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    c0052o.f608e = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c0052o.e();
        }
        while (i11 < i7) {
            C0038a c0038a4 = (C0038a) arrayList.get(i11);
            if (((Boolean) arrayList2.get(i11)).booleanValue() && c0038a4.f504r >= 0) {
                c0038a4.f504r = -1;
            }
            c0038a4.getClass();
            i11++;
        }
        if (z12 && arrayList12.size() > 0) {
            throw AbstractC0025m0.g(arrayList12, 0);
        }
    }

    public final C C(int i6) {
        O3.y yVar = this.f457c;
        ArrayList arrayList = (ArrayList) yVar.f3284H;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C c6 = (C) arrayList.get(size);
            if (c6 != null && c6.f383p0 == i6) {
                return c6;
            }
        }
        for (f0 f0Var : ((HashMap) yVar.f3285L).values()) {
            if (f0Var != null) {
                C c7 = f0Var.f557c;
                if (c7.f383p0 == i6) {
                    return c7;
                }
            }
        }
        return null;
    }

    public final C D(String str) {
        O3.y yVar = this.f457c;
        ArrayList arrayList = (ArrayList) yVar.f3284H;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C c6 = (C) arrayList.get(size);
            if (c6 != null && str.equals(c6.f385r0)) {
                return c6;
            }
        }
        for (f0 f0Var : ((HashMap) yVar.f3285L).values()) {
            if (f0Var != null) {
                C c7 = f0Var.f557c;
                if (str.equals(c7.f385r0)) {
                    return c7;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            C0052o c0052o = (C0052o) it.next();
            if (c0052o.f608e) {
                if (K(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0052o.f608e = false;
                c0052o.e();
            }
        }
    }

    public final ViewGroup G(C c6) {
        ViewGroup viewGroup = c6.f391y0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (c6.f384q0 > 0 && this.f476w.i()) {
            View h6 = this.f476w.h(c6.f384q0);
            if (h6 instanceof ViewGroup) {
                return (ViewGroup) h6;
            }
            return null;
        }
        return null;
    }

    public final Q H() {
        C c6 = this.f477x;
        if (c6 != null) {
            return c6.f379l0.H();
        }
        return this.f479z;
    }

    public final io.sentry.util.g I() {
        C c6 = this.f477x;
        if (c6 != null) {
            return c6.f379l0.I();
        }
        return this.f440A;
    }

    public final void J(C c6) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + c6);
        }
        if (!c6.f386s0) {
            c6.f386s0 = true;
            c6.f351D0 = true ^ c6.f351D0;
            b0(c6);
        }
    }

    public final boolean M() {
        C c6 = this.f477x;
        if (c6 == null) {
            return true;
        }
        if (c6.t() && this.f477x.p().M()) {
            return true;
        }
        return false;
    }

    public final void P(int i6, boolean z3) {
        G g6;
        if (this.f475v == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z3 || i6 != this.f474u) {
            this.f474u = i6;
            O3.y yVar = this.f457c;
            HashMap hashMap = (HashMap) yVar.f3285L;
            Iterator it = ((ArrayList) yVar.f3284H).iterator();
            while (it.hasNext()) {
                f0 f0Var = (f0) hashMap.get(((C) it.next()).f366X);
                if (f0Var != null) {
                    f0Var.k();
                }
            }
            for (f0 f0Var2 : hashMap.values()) {
                if (f0Var2 != null) {
                    f0Var2.k();
                    C c6 = f0Var2.f557c;
                    if (c6.f373e0 && !c6.v()) {
                        yVar.B(f0Var2);
                    }
                }
            }
            d0();
            if (this.f445F && (g6 = this.f475v) != null && this.f474u == 7) {
                g6.f403Z.invalidateOptionsMenu();
                this.f445F = false;
            }
        }
    }

    public final void Q() {
        if (this.f475v != null) {
            this.f446G = false;
            this.f447H = false;
            this.f453N.f510i = false;
            for (C c6 : this.f457c.u()) {
                if (c6 != null) {
                    c6.f381n0.Q();
                }
            }
        }
    }

    public final boolean R() {
        A(false);
        z(true);
        C c6 = this.f478y;
        if (c6 != null && c6.m().R()) {
            return true;
        }
        boolean S2 = S(this.f450K, this.f451L, -1, 0);
        if (S2) {
            this.f456b = true;
            try {
                U(this.f450K, this.f451L);
            } finally {
                d();
            }
        }
        f0();
        v();
        ((HashMap) this.f457c.f3285L).values().removeAll(Collections.singleton(null));
        return S2;
    }

    public final boolean S(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        boolean z3;
        if ((i7 & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i8 = -1;
        if (!this.f458d.isEmpty()) {
            if (i6 < 0) {
                i8 = z3 ? 0 : this.f458d.size() - 1;
            } else {
                int size = this.f458d.size() - 1;
                while (size >= 0) {
                    C0038a c0038a = (C0038a) this.f458d.get(size);
                    if (i6 >= 0 && i6 == c0038a.f504r) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i8 = size;
                } else if (z3) {
                    i8 = size;
                    while (i8 > 0) {
                        C0038a c0038a2 = (C0038a) this.f458d.get(i8 - 1);
                        if (i6 < 0 || i6 != c0038a2.f504r) {
                            break;
                        }
                        i8--;
                    }
                } else if (size != this.f458d.size() - 1) {
                    i8 = size + 1;
                }
            }
        }
        if (i8 < 0) {
            return false;
        }
        for (int size2 = this.f458d.size() - 1; size2 >= i8; size2--) {
            arrayList.add((C0038a) this.f458d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(C c6) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + c6 + " nesting=" + c6.f378k0);
        }
        boolean v6 = c6.v();
        if (c6.t0 && v6) {
            return;
        }
        O3.y yVar = this.f457c;
        synchronized (((ArrayList) yVar.f3284H)) {
            ((ArrayList) yVar.f3284H).remove(c6);
        }
        c6.f372d0 = false;
        if (L(c6)) {
            this.f445F = true;
        }
        c6.f373e0 = true;
        b0(c6);
    }

    public final void U(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i6 < size) {
                    if (!((C0038a) arrayList.get(i6)).f501o) {
                        if (i7 != i6) {
                            B(arrayList, arrayList2, i7, i6);
                        }
                        i7 = i6 + 1;
                        if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                            while (i7 < size && ((Boolean) arrayList2.get(i7)).booleanValue() && !((C0038a) arrayList.get(i7)).f501o) {
                                i7++;
                            }
                        }
                        B(arrayList, arrayList2, i6, i7);
                        i6 = i7 - 1;
                    }
                    i6++;
                }
                if (i7 != size) {
                    B(arrayList, arrayList2, i7, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [B0.g0, java.lang.Object] */
    public final void V(Bundle bundle) {
        io.sentry.internal.debugmeta.b bVar;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        f0 f0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f475v.f400Q.getClassLoader());
                this.f465l.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f475v.f400Q.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        O3.y yVar = this.f457c;
        HashMap hashMap2 = (HashMap) yVar.f3286M;
        HashMap hashMap3 = (HashMap) yVar.f3285L;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        Z z6 = (Z) bundle.getParcelable("state");
        if (z6 == null) {
            return;
        }
        hashMap3.clear();
        Iterator it = z6.f480H.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            bVar = this.f467n;
            i6 = 2;
            if (!hasNext) {
                break;
            }
            Bundle K6 = yVar.K((String) it.next(), null);
            if (K6 != null) {
                C c6 = (C) this.f453N.f505d.get(((c0) K6.getParcelable("state")).f528L);
                if (c6 != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + c6);
                    }
                    f0Var = new f0(bVar, yVar, c6, K6);
                } else {
                    f0Var = new f0(this.f467n, this.f457c, this.f475v.f400Q.getClassLoader(), H(), K6);
                }
                C c7 = f0Var.f557c;
                c7.f360L = K6;
                c7.f379l0 = this;
                if (K(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + c7.f366X + "): " + c7);
                }
                f0Var.m(this.f475v.f400Q.getClassLoader());
                yVar.A(f0Var);
                f0Var.f559e = this.f474u;
            }
        }
        a0 a0Var = this.f453N;
        a0Var.getClass();
        Iterator it2 = new ArrayList(a0Var.f505d.values()).iterator();
        while (true) {
            z3 = true;
            if (!it2.hasNext()) {
                break;
            }
            C c8 = (C) it2.next();
            if (hashMap3.get(c8.f366X) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + c8 + " that was not found in the set of active Fragments " + z6.f480H);
                }
                this.f453N.g(c8);
                c8.f379l0 = this;
                f0 f0Var2 = new f0(bVar, yVar, c8);
                f0Var2.f559e = 1;
                f0Var2.k();
                c8.f373e0 = true;
                f0Var2.k();
            }
        }
        ArrayList<String> arrayList = z6.f481L;
        ((ArrayList) yVar.f3284H).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                C q6 = yVar.q(str3);
                if (q6 != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + q6);
                    }
                    yVar.j(q6);
                } else {
                    throw new IllegalStateException(AbstractC0025m0.D("No instantiated fragment for (", str3, ")"));
                }
            }
        }
        if (z6.f482M != null) {
            this.f458d = new ArrayList(z6.f482M.length);
            int i8 = 0;
            while (true) {
                C0039b[] c0039bArr = z6.f482M;
                if (i8 >= c0039bArr.length) {
                    break;
                }
                C0039b c0039b = c0039bArr[i8];
                ArrayList arrayList2 = c0039b.f512L;
                C0038a c0038a = new C0038a(this);
                int[] iArr = c0039b.f511H;
                int i9 = 0;
                int i10 = 0;
                while (i9 < iArr.length) {
                    ?? obj = new Object();
                    int i11 = i9 + 1;
                    int i12 = i6;
                    obj.f561a = iArr[i9];
                    if (K(i12)) {
                        Log.v("FragmentManager", "Instantiate " + c0038a + " op #" + i10 + " base fragment #" + iArr[i11]);
                    }
                    obj.f568h = EnumC0717o.values()[c0039b.f513M[i10]];
                    obj.f569i = EnumC0717o.values()[c0039b.f514Q[i10]];
                    int i13 = i9 + 2;
                    if (iArr[i11] != 0) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    obj.f563c = z4;
                    int i14 = iArr[i13];
                    obj.f564d = i14;
                    int i15 = iArr[i9 + 3];
                    obj.f565e = i15;
                    int i16 = i9 + 5;
                    int i17 = iArr[i9 + 4];
                    obj.f566f = i17;
                    i9 += 6;
                    int[] iArr2 = iArr;
                    int i18 = iArr2[i16];
                    obj.f567g = i18;
                    c0038a.f489b = i14;
                    c0038a.f490c = i15;
                    c0038a.f491d = i17;
                    c0038a.f492e = i18;
                    c0038a.b(obj);
                    i10++;
                    i6 = i12;
                    iArr = iArr2;
                    z3 = true;
                }
                int i19 = i6;
                c0038a.f493f = c0039b.f515X;
                c0038a.f495h = c0039b.f516Y;
                c0038a.f494g = true;
                c0038a.f496i = c0039b.f518a0;
                c0038a.j = c0039b.f519b0;
                c0038a.f497k = c0039b.f520c0;
                c0038a.f498l = c0039b.f521d0;
                c0038a.f499m = c0039b.f522e0;
                c0038a.f500n = c0039b.f523f0;
                c0038a.f501o = c0039b.f524g0;
                c0038a.f504r = c0039b.f517Z;
                for (int i20 = 0; i20 < arrayList2.size(); i20++) {
                    String str4 = (String) arrayList2.get(i20);
                    if (str4 != null) {
                        ((g0) c0038a.f488a.get(i20)).f562b = yVar.q(str4);
                    }
                }
                c0038a.c(1);
                if (K(i19)) {
                    StringBuilder p6 = AbstractC0025m0.p("restoreAllState: back stack #", i8, " (index ");
                    p6.append(c0038a.f504r);
                    p6.append("): ");
                    p6.append(c0038a);
                    Log.v("FragmentManager", p6.toString());
                    PrintWriter printWriter = new PrintWriter(new i0());
                    c0038a.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f458d.add(c0038a);
                i8++;
                i6 = i19;
                z3 = true;
            }
            i7 = 0;
        } else {
            i7 = 0;
            this.f458d = new ArrayList();
        }
        this.j.set(z6.f483Q);
        String str5 = z6.f484X;
        if (str5 != null) {
            C q7 = yVar.q(str5);
            this.f478y = q7;
            r(q7);
        }
        ArrayList arrayList3 = z6.f485Y;
        if (arrayList3 != null) {
            for (int i21 = i7; i21 < arrayList3.size(); i21++) {
                this.f464k.put((String) arrayList3.get(i21), (C0040c) z6.f486Z.get(i21));
            }
        }
        this.f444E = new ArrayDeque(z6.f487a0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.os.Parcelable, B0.Z, java.lang.Object] */
    public final Bundle W() {
        int i6;
        ArrayList arrayList;
        C0039b[] c0039bArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.f446G = true;
        this.f453N.f510i = true;
        O3.y yVar = this.f457c;
        yVar.getClass();
        HashMap hashMap = (HashMap) yVar.f3285L;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f0 f0Var = (f0) it.next();
            if (f0Var != null) {
                C c6 = f0Var.f557c;
                String str = c6.f366X;
                Bundle bundle3 = new Bundle();
                C c7 = f0Var.f557c;
                if (c7.f355H == -1 && (bundle = c7.f360L) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new c0(c7));
                if (c7.f355H > -1) {
                    Bundle bundle4 = new Bundle();
                    c7.H(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    f0Var.f555a.s(c7, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    c7.f359K0.j(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle W6 = c7.f381n0.W();
                    if (!W6.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", W6);
                    }
                    if (c7.f392z0 != null) {
                        f0Var.o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = c7.f362M;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = c7.f365Q;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = c7.f367Y;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                yVar.K(str, bundle3);
                arrayList2.add(c6.f366X);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + c6 + ": " + c6.f360L);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.f457c.f3286M;
        if (hashMap2.isEmpty()) {
            if (K(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
                return bundle2;
            }
        } else {
            O3.y yVar2 = this.f457c;
            synchronized (((ArrayList) yVar2.f3284H)) {
                try {
                    if (((ArrayList) yVar2.f3284H).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) yVar2.f3284H).size());
                        Iterator it2 = ((ArrayList) yVar2.f3284H).iterator();
                        while (it2.hasNext()) {
                            C c8 = (C) it2.next();
                            arrayList.add(c8.f366X);
                            if (K(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + c8.f366X + "): " + c8);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.f458d.size();
            if (size > 0) {
                c0039bArr = new C0039b[size];
                for (i6 = 0; i6 < size; i6++) {
                    c0039bArr[i6] = new C0039b((C0038a) this.f458d.get(i6));
                    if (K(2)) {
                        StringBuilder p6 = AbstractC0025m0.p("saveAllState: adding back stack #", i6, ": ");
                        p6.append(this.f458d.get(i6));
                        Log.v("FragmentManager", p6.toString());
                    }
                }
            } else {
                c0039bArr = null;
            }
            ?? obj = new Object();
            obj.f484X = null;
            ArrayList arrayList3 = new ArrayList();
            obj.f485Y = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            obj.f486Z = arrayList4;
            obj.f480H = arrayList2;
            obj.f481L = arrayList;
            obj.f482M = c0039bArr;
            obj.f483Q = this.j.get();
            C c9 = this.f478y;
            if (c9 != null) {
                obj.f484X = c9.f366X;
            }
            arrayList3.addAll(this.f464k.keySet());
            arrayList4.addAll(this.f464k.values());
            obj.f487a0 = new ArrayList(this.f444E);
            bundle2.putParcelable("state", obj);
            for (String str2 : this.f465l.keySet()) {
                bundle2.putBundle(AbstractC0025m0.C("result_", str2), (Bundle) this.f465l.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(AbstractC0025m0.C("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        }
        return bundle2;
    }

    public final void X() {
        synchronized (this.f455a) {
            try {
                if (this.f455a.size() == 1) {
                    this.f475v.f401X.removeCallbacks(this.f454O);
                    this.f475v.f401X.post(this.f454O);
                    f0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Y(C c6, boolean z3) {
        ViewGroup G4 = G(c6);
        if (G4 != null && (G4 instanceof J)) {
            ((J) G4).setDrawDisappearingViewsLast(!z3);
        }
    }

    public final void Z(C c6, EnumC0717o enumC0717o) {
        if (c6.equals(this.f457c.q(c6.f366X)) && (c6.f380m0 == null || c6.f379l0 == this)) {
            c6.f354G0 = enumC0717o;
            return;
        }
        throw new IllegalArgumentException("Fragment " + c6 + " is not an active fragment of FragmentManager " + this);
    }

    public final f0 a(C c6) {
        String str = c6.f353F0;
        if (str != null) {
            C0.c.c(c6, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + c6);
        }
        f0 g6 = g(c6);
        c6.f379l0 = this;
        O3.y yVar = this.f457c;
        yVar.A(g6);
        if (!c6.t0) {
            yVar.j(c6);
            c6.f373e0 = false;
            if (c6.f392z0 == null) {
                c6.f351D0 = false;
            }
            if (L(c6)) {
                this.f445F = true;
            }
        }
        return g6;
    }

    public final void a0(C c6) {
        if (c6 != null) {
            if (!c6.equals(this.f457c.q(c6.f366X)) || (c6.f380m0 != null && c6.f379l0 != this)) {
                throw new IllegalArgumentException("Fragment " + c6 + " is not an active fragment of FragmentManager " + this);
            }
        }
        C c7 = this.f478y;
        this.f478y = c6;
        r(c7);
        r(this.f478y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(G g6, G2.h hVar, C c6) {
        String str;
        G g7;
        if (this.f475v == null) {
            this.f475v = g6;
            this.f476w = hVar;
            this.f477x = c6;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f468o;
            if (c6 != 0) {
                copyOnWriteArrayList.add(new S(c6));
            } else if (g6 != null) {
                copyOnWriteArrayList.add(g6);
            }
            if (this.f477x != null) {
                f0();
            }
            if (g6 != null) {
                e.w b6 = g6.f403Z.b();
                this.f461g = b6;
                if (c6 != 0) {
                    g7 = c6;
                } else {
                    g7 = g6;
                }
                b6.getClass();
                O o6 = this.f463i;
                G5.i.f("onBackPressedCallback", o6);
                C0724w a6 = g7.a();
                if (a6.f6056c != EnumC0717o.DESTROYED) {
                    o6.f427b.add(new e.t(b6, a6, o6));
                    b6.d();
                    o6.f428c = new e.v(0, b6, e.w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 0);
                }
            }
            boolean z3 = false;
            if (c6 != 0) {
                a0 a0Var = c6.f379l0.f453N;
                HashMap hashMap = a0Var.f506e;
                a0 a0Var2 = (a0) hashMap.get(c6.f366X);
                if (a0Var2 == null) {
                    a0Var2 = new a0(a0Var.f508g);
                    hashMap.put(c6.f366X, a0Var2);
                }
                this.f453N = a0Var2;
            } else if (g6 != null) {
                C1567k c1567k = new C1567k(g6.f403Z.g(), a0.j);
                String canonicalName = a0.class.getCanonicalName();
                if (canonicalName != null) {
                    this.f453N = (a0) c1567k.n(a0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
                } else {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
            } else {
                this.f453N = new a0(false);
            }
            a0 a0Var3 = this.f453N;
            if (this.f446G || this.f447H) {
                z3 = true;
            }
            a0Var3.f510i = z3;
            this.f457c.f3287Q = a0Var3;
            G g8 = this.f475v;
            if (g8 != null && c6 == 0) {
                M0.e c7 = g8.c();
                c7.c("android:support:fragments", new N(0, this));
                Bundle a7 = c7.a("android:support:fragments");
                if (a7 != null) {
                    V(a7);
                }
            }
            G g9 = this.f475v;
            if (g9 != null) {
                e.j jVar = g9.f403Z.f7221a0;
                if (c6 != 0) {
                    str = AbstractC0025m0.o(new StringBuilder(), c6.f366X, ":");
                } else {
                    str = "";
                }
                String C6 = AbstractC0025m0.C("FragmentManager:", str);
                this.f441B = jVar.c(AbstractC0025m0.l(C6, "StartActivityForResult"), new T(3), new A2.f(3, this));
                this.f442C = jVar.c(AbstractC0025m0.l(C6, "StartIntentSenderForResult"), new T(0), new A.j(5, this));
                this.f443D = jVar.c(AbstractC0025m0.l(C6, "RequestPermissions"), new T(2), new Q3.c(4, this));
            }
            G g10 = this.f475v;
            if (g10 != null) {
                g10.d(this.f469p);
            }
            G g11 = this.f475v;
            if (g11 != null) {
                H h6 = g11.f403Z;
                h6.getClass();
                M m6 = this.f470q;
                G5.i.f("listener", m6);
                h6.f7223c0.add(m6);
            }
            G g12 = this.f475v;
            if (g12 != null) {
                H h7 = g12.f403Z;
                h7.getClass();
                M m7 = this.f471r;
                G5.i.f("listener", m7);
                h7.f7225e0.add(m7);
            }
            G g13 = this.f475v;
            if (g13 != null) {
                H h8 = g13.f403Z;
                h8.getClass();
                M m8 = this.f472s;
                G5.i.f("listener", m8);
                h8.f7226f0.add(m8);
            }
            G g14 = this.f475v;
            if (g14 != null && c6 == 0) {
                H h9 = g14.f403Z;
                h9.getClass();
                P p6 = this.f473t;
                G5.i.f("provider", p6);
                e3.m mVar = h9.f7216M;
                ((CopyOnWriteArrayList) mVar.f7338Q).add(p6);
                ((Runnable) mVar.f7337M).run();
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void b0(C c6) {
        int i6;
        int i7;
        int i8;
        int i9;
        ViewGroup G4 = G(c6);
        if (G4 != null) {
            C0062z c0062z = c6.f350C0;
            boolean z3 = false;
            if (c0062z == null) {
                i6 = 0;
            } else {
                i6 = c0062z.f639b;
            }
            if (c0062z == null) {
                i7 = 0;
            } else {
                i7 = c0062z.f640c;
            }
            int i10 = i7 + i6;
            if (c0062z == null) {
                i8 = 0;
            } else {
                i8 = c0062z.f641d;
            }
            int i11 = i8 + i10;
            if (c0062z == null) {
                i9 = 0;
            } else {
                i9 = c0062z.f642e;
            }
            if (i9 + i11 > 0) {
                if (G4.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G4.setTag(R.id.visible_removing_fragment_view_tag, c6);
                }
                C c7 = (C) G4.getTag(R.id.visible_removing_fragment_view_tag);
                C0062z c0062z2 = c6.f350C0;
                if (c0062z2 != null) {
                    z3 = c0062z2.f638a;
                }
                if (c7.f350C0 != null) {
                    c7.k().f638a = z3;
                }
            }
        }
    }

    public final void c(C c6) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + c6);
        }
        if (c6.t0) {
            c6.t0 = false;
            if (!c6.f372d0) {
                this.f457c.j(c6);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + c6);
                }
                if (L(c6)) {
                    this.f445F = true;
                }
            }
        }
    }

    public final void d() {
        this.f456b = false;
        this.f451L.clear();
        this.f450K.clear();
    }

    public final void d0() {
        Iterator it = this.f457c.s().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) it.next();
            C c6 = f0Var.f557c;
            if (c6.f348A0) {
                if (this.f456b) {
                    this.f449J = true;
                } else {
                    c6.f348A0 = false;
                    f0Var.k();
                }
            }
        }
    }

    public final HashSet e() {
        C0052o c0052o;
        HashSet hashSet = new HashSet();
        Iterator it = this.f457c.s().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((f0) it.next()).f557c.f391y0;
            if (viewGroup != null) {
                G5.i.f("factory", I());
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0052o) {
                    c0052o = (C0052o) tag;
                } else {
                    c0052o = new C0052o(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0052o);
                }
                hashSet.add(c0052o);
            }
        }
        return hashSet;
    }

    public final void e0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new i0());
        G g6 = this.f475v;
        if (g6 != null) {
            try {
                g6.f403Z.dump("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e5) {
                Log.e("FragmentManager", "Failed dumping state", e5);
                throw illegalStateException;
            }
        }
        try {
            w("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e6) {
            Log.e("FragmentManager", "Failed dumping state", e6);
            throw illegalStateException;
        }
    }

    public final HashSet f(ArrayList arrayList, int i6, int i7) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i6 < i7) {
            Iterator it = ((C0038a) arrayList.get(i6)).f488a.iterator();
            while (it.hasNext()) {
                C c6 = ((g0) it.next()).f562b;
                if (c6 != null && (viewGroup = c6.f391y0) != null) {
                    hashSet.add(C0052o.i(viewGroup, this));
                }
            }
            i6++;
        }
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [G5.g, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r2v6, types: [G5.g, kotlin.jvm.functions.Function0] */
    public final void f0() {
        int i6;
        synchronized (this.f455a) {
            try {
                boolean z3 = true;
                if (!this.f455a.isEmpty()) {
                    O o6 = this.f463i;
                    o6.f426a = true;
                    ?? r22 = o6.f428c;
                    if (r22 != 0) {
                        r22.invoke();
                    }
                    if (K(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                int size = this.f458d.size();
                if (this.f462h != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                if (size + i6 <= 0 || !O(this.f477x)) {
                    z3 = false;
                }
                if (K(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z3);
                }
                O o7 = this.f463i;
                o7.f426a = z3;
                ?? r02 = o7.f428c;
                if (r02 != 0) {
                    r02.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final f0 g(C c6) {
        String str = c6.f366X;
        O3.y yVar = this.f457c;
        f0 f0Var = (f0) ((HashMap) yVar.f3285L).get(str);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(this.f467n, yVar, c6);
        f0Var2.m(this.f475v.f400Q.getClassLoader());
        f0Var2.f559e = this.f474u;
        return f0Var2;
    }

    public final void h(C c6) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + c6);
        }
        if (!c6.t0) {
            c6.t0 = true;
            if (c6.f372d0) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + c6);
                }
                O3.y yVar = this.f457c;
                synchronized (((ArrayList) yVar.f3284H)) {
                    ((ArrayList) yVar.f3284H).remove(c6);
                }
                c6.f372d0 = false;
                if (L(c6)) {
                    this.f445F = true;
                }
                b0(c6);
            }
        }
    }

    public final void i(boolean z3, Configuration configuration) {
        if (z3 && this.f475v != null) {
            e0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (C c6 : this.f457c.u()) {
            if (c6 != null) {
                c6.onConfigurationChanged(configuration);
                if (z3) {
                    c6.f381n0.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z3;
        if (this.f474u >= 1) {
            for (C c6 : this.f457c.u()) {
                if (c6 != null) {
                    if (!c6.f386s0) {
                        z3 = c6.f381n0.j();
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final boolean k() {
        boolean z3;
        if (this.f474u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z4 = false;
        for (C c6 : this.f457c.u()) {
            if (c6 != null && N(c6)) {
                if (!c6.f386s0) {
                    z3 = c6.f381n0.k();
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c6);
                    z4 = true;
                }
            }
        }
        if (this.f459e != null) {
            for (int i6 = 0; i6 < this.f459e.size(); i6++) {
                C c7 = (C) this.f459e.get(i6);
                if (arrayList == null || !arrayList.contains(c7)) {
                    c7.getClass();
                }
            }
        }
        this.f459e = arrayList;
        return z4;
    }

    public final void l() {
        boolean z3 = true;
        this.f448I = true;
        A(true);
        x();
        G g6 = this.f475v;
        O3.y yVar = this.f457c;
        if (g6 != null) {
            z3 = ((a0) yVar.f3287Q).f509h;
        } else {
            H h6 = g6.f400Q;
            if (h6 != null) {
                z3 = true ^ h6.isChangingConfigurations();
            }
        }
        if (z3) {
            Iterator it = this.f464k.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0040c) it.next()).f525H.iterator();
                while (it2.hasNext()) {
                    ((a0) yVar.f3287Q).e((String) it2.next(), false);
                }
            }
        }
        u(-1);
        G g7 = this.f475v;
        if (g7 != null) {
            H h7 = g7.f403Z;
            h7.getClass();
            M m6 = this.f470q;
            G5.i.f("listener", m6);
            h7.f7223c0.remove(m6);
        }
        G g8 = this.f475v;
        if (g8 != null) {
            g8.e(this.f469p);
        }
        G g9 = this.f475v;
        if (g9 != null) {
            H h8 = g9.f403Z;
            h8.getClass();
            M m7 = this.f471r;
            G5.i.f("listener", m7);
            h8.f7225e0.remove(m7);
        }
        G g10 = this.f475v;
        if (g10 != null) {
            H h9 = g10.f403Z;
            h9.getClass();
            M m8 = this.f472s;
            G5.i.f("listener", m8);
            h9.f7226f0.remove(m8);
        }
        G g11 = this.f475v;
        if (g11 != null && this.f477x == null) {
            H h10 = g11.f403Z;
            h10.getClass();
            P p6 = this.f473t;
            G5.i.f("provider", p6);
            e3.m mVar = h10.f7216M;
            ((CopyOnWriteArrayList) mVar.f7338Q).remove(p6);
            if (((HashMap) mVar.f7336L).remove(p6) == null) {
                ((Runnable) mVar.f7337M).run();
            } else {
                throw new ClassCastException();
            }
        }
        this.f475v = null;
        this.f476w = null;
        this.f477x = null;
        if (this.f461g != null) {
            Iterator it3 = this.f463i.f427b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC0911c) it3.next()).cancel();
            }
            this.f461g = null;
        }
        g.g gVar = this.f441B;
        if (gVar != null) {
            gVar.b();
            this.f442C.b();
            this.f443D.b();
        }
    }

    public final void m(boolean z3) {
        if (z3 && this.f475v != null) {
            e0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (C c6 : this.f457c.u()) {
            if (c6 != null) {
                c6.f390x0 = true;
                if (z3) {
                    c6.f381n0.m(true);
                }
            }
        }
    }

    public final void n(boolean z3) {
        if (z3 && this.f475v != null) {
            e0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (C c6 : this.f457c.u()) {
            if (c6 != null && z3) {
                c6.f381n0.n(true);
            }
        }
    }

    public final void o() {
        Iterator it = this.f457c.t().iterator();
        while (it.hasNext()) {
            C c6 = (C) it.next();
            if (c6 != null) {
                c6.u();
                c6.f381n0.o();
            }
        }
    }

    public final boolean p() {
        boolean z3;
        if (this.f474u >= 1) {
            for (C c6 : this.f457c.u()) {
                if (c6 != null) {
                    if (!c6.f386s0) {
                        z3 = c6.f381n0.p();
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.f474u >= 1) {
            for (C c6 : this.f457c.u()) {
                if (c6 != null && !c6.f386s0) {
                    c6.f381n0.q();
                }
            }
        }
    }

    public final void r(C c6) {
        if (c6 != null) {
            if (c6.equals(this.f457c.q(c6.f366X))) {
                c6.f379l0.getClass();
                boolean O6 = O(c6);
                Boolean bool = c6.f371c0;
                if (bool == null || bool.booleanValue() != O6) {
                    c6.f371c0 = Boolean.valueOf(O6);
                    Y y2 = c6.f381n0;
                    y2.f0();
                    y2.r(y2.f478y);
                }
            }
        }
    }

    public final void s(boolean z3) {
        if (z3 && this.f475v != null) {
            e0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (C c6 : this.f457c.u()) {
            if (c6 != null && z3) {
                c6.f381n0.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z3;
        if (this.f474u < 1) {
            return false;
        }
        boolean z4 = false;
        for (C c6 : this.f457c.u()) {
            if (c6 != null && N(c6)) {
                if (!c6.f386s0) {
                    z3 = c6.f381n0.t();
                } else {
                    z3 = false;
                }
                if (z3) {
                    z4 = true;
                }
            }
        }
        return z4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C c6 = this.f477x;
        if (c6 != null) {
            sb.append(c6.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f477x)));
            sb.append("}");
        } else {
            G g6 = this.f475v;
            if (g6 != null) {
                sb.append(g6.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f475v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i6) {
        try {
            this.f456b = true;
            for (f0 f0Var : ((HashMap) this.f457c.f3285L).values()) {
                if (f0Var != null) {
                    f0Var.f559e = i6;
                }
            }
            P(i6, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0052o) it.next()).h();
            }
            this.f456b = false;
            A(true);
        } catch (Throwable th) {
            this.f456b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.f449J) {
            this.f449J = false;
            d0();
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String l4 = AbstractC0025m0.l(str, "    ");
        O3.y yVar = this.f457c;
        ArrayList arrayList = (ArrayList) yVar.f3284H;
        String l6 = AbstractC0025m0.l(str, "    ");
        HashMap hashMap = (HashMap) yVar.f3285L;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (f0 f0Var : hashMap.values()) {
                printWriter.print(str);
                if (f0Var != null) {
                    C c6 = f0Var.f557c;
                    printWriter.println(c6);
                    c6.j(l6, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size2; i6++) {
                C c7 = (C) arrayList.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(c7.toString());
            }
        }
        ArrayList arrayList2 = this.f459e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i7 = 0; i7 < size; i7++) {
                C c8 = (C) this.f459e.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(c8.toString());
            }
        }
        int size3 = this.f458d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i8 = 0; i8 < size3; i8++) {
                C0038a c0038a = (C0038a) this.f458d.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(c0038a.toString());
                c0038a.f(l4, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.j.get());
        synchronized (this.f455a) {
            try {
                int size4 = this.f455a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i9 = 0; i9 < size4; i9++) {
                        Object obj = (V) this.f455a.get(i9);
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
        printWriter.println(this.f475v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f476w);
        if (this.f477x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f477x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f474u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f446G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f447H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f448I);
        if (this.f445F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f445F);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0052o) it.next()).h();
        }
    }

    public final void y(V v6, boolean z3) {
        if (!z3) {
            if (this.f475v == null) {
                if (this.f448I) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (this.f446G || this.f447H) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f455a) {
            try {
                if (this.f475v == null) {
                    if (z3) {
                    } else {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f455a.add(v6);
                    X();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z3) {
        if (!this.f456b) {
            if (this.f475v == null) {
                if (this.f448I) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.f475v.f401X.getLooper()) {
                if (!z3 && (this.f446G || this.f447H)) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.f450K == null) {
                    this.f450K = new ArrayList();
                    this.f451L = new ArrayList();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }
}

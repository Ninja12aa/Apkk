package l0;

import I.C0060i;
import O6.C0207h;
import a1.C0355g;
import a7.C0363a;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.EnumC0403n;
import com.linn.datcel.R;
import i.C0794g;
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
import o0.C1020a;
import o0.C1022c;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* renamed from: l0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0930M {

    /* renamed from: A, reason: collision with root package name */
    public final C0923F f13755A;

    /* renamed from: B, reason: collision with root package name */
    public final C0355g f13756B;

    /* renamed from: C, reason: collision with root package name */
    public h.h f13757C;

    /* renamed from: D, reason: collision with root package name */
    public h.h f13758D;

    /* renamed from: E, reason: collision with root package name */
    public h.h f13759E;

    /* renamed from: F, reason: collision with root package name */
    public ArrayDeque f13760F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f13761G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f13762H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f13763I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13764J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f13765K;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f13766L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f13767M;

    /* renamed from: N, reason: collision with root package name */
    public ArrayList f13768N;

    /* renamed from: O, reason: collision with root package name */
    public C0933P f13769O;
    public final C6.c P;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13771b;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f13774e;

    /* renamed from: g, reason: collision with root package name */
    public f.v f13776g;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f13781n;

    /* renamed from: o, reason: collision with root package name */
    public final b5.m f13782o;

    /* renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f13783p;

    /* renamed from: q, reason: collision with root package name */
    public final C0921D f13784q;

    /* renamed from: r, reason: collision with root package name */
    public final C0921D f13785r;

    /* renamed from: s, reason: collision with root package name */
    public final C0921D f13786s;

    /* renamed from: t, reason: collision with root package name */
    public final C0921D f13787t;

    /* renamed from: u, reason: collision with root package name */
    public final C0922E f13788u;

    /* renamed from: v, reason: collision with root package name */
    public int f13789v;

    /* renamed from: w, reason: collision with root package name */
    public C0967z f13790w;

    /* renamed from: x, reason: collision with root package name */
    public D2.e f13791x;

    /* renamed from: y, reason: collision with root package name */
    public AbstractComponentCallbacksC0965x f13792y;

    /* renamed from: z, reason: collision with root package name */
    public AbstractComponentCallbacksC0965x f13793z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13770a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final C0938V f13772c = new C0938V();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f13773d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final LayoutInflaterFactory2C0920C f13775f = new LayoutInflaterFactory2C0920C(this);

    /* renamed from: h, reason: collision with root package name */
    public C0942a f13777h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13778i = false;

    /* renamed from: j, reason: collision with root package name */
    public final C0207h f13779j = new C0207h(this);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f13780k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [l0.D] */
    /* JADX WARN: Type inference failed for: r0v17, types: [l0.D] */
    /* JADX WARN: Type inference failed for: r0v18, types: [l0.D] */
    /* JADX WARN: Type inference failed for: r0v19, types: [l0.D] */
    public C0930M() {
        Collections.synchronizedMap(new HashMap());
        this.f13781n = new ArrayList();
        this.f13782o = new b5.m(this);
        this.f13783p = new CopyOnWriteArrayList();
        final int i9 = 0;
        this.f13784q = new T.a(this) { // from class: l0.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0930M f13744b;

            {
                this.f13744b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        C0930M c0930m = this.f13744b;
                        if (c0930m.L()) {
                            c0930m.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C0930M c0930m2 = this.f13744b;
                        if (c0930m2.L() && num.intValue() == 80) {
                            c0930m2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0060i c0060i = (C0060i) obj;
                        C0930M c0930m3 = this.f13744b;
                        if (c0930m3.L()) {
                            boolean z8 = c0060i.f2947a;
                            c0930m3.n(false);
                            break;
                        }
                        break;
                    default:
                        I.V v9 = (I.V) obj;
                        C0930M c0930m4 = this.f13744b;
                        if (c0930m4.L()) {
                            boolean z9 = v9.f2923a;
                            c0930m4.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f13785r = new T.a(this) { // from class: l0.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0930M f13744b;

            {
                this.f13744b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        C0930M c0930m = this.f13744b;
                        if (c0930m.L()) {
                            c0930m.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C0930M c0930m2 = this.f13744b;
                        if (c0930m2.L() && num.intValue() == 80) {
                            c0930m2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0060i c0060i = (C0060i) obj;
                        C0930M c0930m3 = this.f13744b;
                        if (c0930m3.L()) {
                            boolean z8 = c0060i.f2947a;
                            c0930m3.n(false);
                            break;
                        }
                        break;
                    default:
                        I.V v9 = (I.V) obj;
                        C0930M c0930m4 = this.f13744b;
                        if (c0930m4.L()) {
                            boolean z9 = v9.f2923a;
                            c0930m4.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i11 = 2;
        this.f13786s = new T.a(this) { // from class: l0.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0930M f13744b;

            {
                this.f13744b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        C0930M c0930m = this.f13744b;
                        if (c0930m.L()) {
                            c0930m.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C0930M c0930m2 = this.f13744b;
                        if (c0930m2.L() && num.intValue() == 80) {
                            c0930m2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0060i c0060i = (C0060i) obj;
                        C0930M c0930m3 = this.f13744b;
                        if (c0930m3.L()) {
                            boolean z8 = c0060i.f2947a;
                            c0930m3.n(false);
                            break;
                        }
                        break;
                    default:
                        I.V v9 = (I.V) obj;
                        C0930M c0930m4 = this.f13744b;
                        if (c0930m4.L()) {
                            boolean z9 = v9.f2923a;
                            c0930m4.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i12 = 3;
        this.f13787t = new T.a(this) { // from class: l0.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0930M f13744b;

            {
                this.f13744b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        C0930M c0930m = this.f13744b;
                        if (c0930m.L()) {
                            c0930m.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C0930M c0930m2 = this.f13744b;
                        if (c0930m2.L() && num.intValue() == 80) {
                            c0930m2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0060i c0060i = (C0060i) obj;
                        C0930M c0930m3 = this.f13744b;
                        if (c0930m3.L()) {
                            boolean z8 = c0060i.f2947a;
                            c0930m3.n(false);
                            break;
                        }
                        break;
                    default:
                        I.V v9 = (I.V) obj;
                        C0930M c0930m4 = this.f13744b;
                        if (c0930m4.L()) {
                            boolean z9 = v9.f2923a;
                            c0930m4.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.f13788u = new C0922E(this);
        this.f13789v = -1;
        this.f13755A = new C0923F(this);
        this.f13756B = new C0355g(24);
        this.f13760F = new ArrayDeque();
        this.P = new C6.c(this, 21);
    }

    public static HashSet E(C0942a c0942a) {
        HashSet hashSet = new HashSet();
        for (int i9 = 0; i9 < c0942a.f13854a.size(); i9++) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) c0942a.f13854a.get(i9)).f13837b;
            if (abstractComponentCallbacksC0965x != null && c0942a.f13860g) {
                hashSet.add(abstractComponentCallbacksC0965x);
            }
        }
        return hashSet;
    }

    public static boolean J(int i9) {
        return Log.isLoggable("FragmentManager", i9);
    }

    public static boolean K(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        abstractComponentCallbacksC0965x.getClass();
        Iterator it = abstractComponentCallbacksC0965x.f13973I.f13772c.l().iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = (AbstractComponentCallbacksC0965x) it.next();
            if (abstractComponentCallbacksC0965x2 != null) {
                z8 = K(abstractComponentCallbacksC0965x2);
            }
            if (z8) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (abstractComponentCallbacksC0965x == null) {
            return true;
        }
        if (abstractComponentCallbacksC0965x.f13981R) {
            return abstractComponentCallbacksC0965x.f13971G == null || M(abstractComponentCallbacksC0965x.f13974J);
        }
        return false;
    }

    public static boolean N(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (abstractComponentCallbacksC0965x == null) {
            return true;
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13971G;
        return abstractComponentCallbacksC0965x.equals(c0930m.f13793z) && N(c0930m.f13792y);
    }

    public static void d0(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (J(2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC0965x);
        }
        if (abstractComponentCallbacksC0965x.f13978N) {
            abstractComponentCallbacksC0965x.f13978N = false;
            abstractComponentCallbacksC0965x.f13988Y = !abstractComponentCallbacksC0965x.f13988Y;
        }
    }

    public final void A(ArrayList arrayList, ArrayList arrayList2, int i9, int i10) {
        Object obj;
        int i11;
        boolean z8;
        int i12;
        boolean z9;
        int i13;
        int i14;
        boolean z10;
        int i15;
        int i16;
        int i17 = i9;
        boolean z11 = ((C0942a) arrayList.get(i17)).f13866o;
        ArrayList arrayList3 = this.f13768N;
        if (arrayList3 == null) {
            this.f13768N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f13768N;
        C0938V c0938v = this.f13772c;
        arrayList4.addAll(c0938v.m());
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13793z;
        int i18 = i17;
        boolean z12 = false;
        while (true) {
            int i19 = 1;
            if (i18 >= i10) {
                boolean z13 = z11;
                boolean z14 = z12;
                this.f13768N.clear();
                if (!z13 && this.f13789v >= 1) {
                    for (int i20 = i17; i20 < i10; i20++) {
                        Iterator it = ((C0942a) arrayList.get(i20)).f13854a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = ((C0939W) it.next()).f13837b;
                            if (abstractComponentCallbacksC0965x2 != null && abstractComponentCallbacksC0965x2.f13971G != null) {
                                c0938v.n(g(abstractComponentCallbacksC0965x2));
                            }
                        }
                    }
                }
                int i21 = i17;
                while (i21 < i10) {
                    C0942a c0942a = (C0942a) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue()) {
                        c0942a.c(-1);
                        ArrayList arrayList5 = c0942a.f13854a;
                        boolean z15 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            C0939W c0939w = (C0939W) arrayList5.get(size);
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x3 = c0939w.f13837b;
                            if (abstractComponentCallbacksC0965x3 != null) {
                                if (abstractComponentCallbacksC0965x3.f13987X != null) {
                                    abstractComponentCallbacksC0965x3.n().f13953a = z15;
                                }
                                int i22 = c0942a.f13859f;
                                int i23 = 8194;
                                int i24 = 4097;
                                if (i22 != 4097) {
                                    if (i22 != 8194) {
                                        i23 = 4100;
                                        i24 = 8197;
                                        if (i22 != 8197) {
                                            if (i22 == 4099) {
                                                i23 = 4099;
                                            } else if (i22 != 4100) {
                                                i23 = 0;
                                            }
                                        }
                                    }
                                    i23 = i24;
                                }
                                if (abstractComponentCallbacksC0965x3.f13987X != null || i23 != 0) {
                                    abstractComponentCallbacksC0965x3.n();
                                    abstractComponentCallbacksC0965x3.f13987X.f13958f = i23;
                                }
                                abstractComponentCallbacksC0965x3.n();
                                abstractComponentCallbacksC0965x3.f13987X.getClass();
                            }
                            int i25 = c0939w.f13836a;
                            C0930M c0930m = c0942a.f13868q;
                            switch (i25) {
                                case 1:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    z15 = true;
                                    c0930m.Z(abstractComponentCallbacksC0965x3, true);
                                    c0930m.U(abstractComponentCallbacksC0965x3);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c0939w.f13836a);
                                case 3:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    c0930m.a(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 4:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    c0930m.getClass();
                                    d0(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 5:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    c0930m.Z(abstractComponentCallbacksC0965x3, true);
                                    c0930m.I(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 6:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    c0930m.c(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 7:
                                    abstractComponentCallbacksC0965x3.W(c0939w.f13839d, c0939w.f13840e, c0939w.f13841f, c0939w.f13842g);
                                    c0930m.Z(abstractComponentCallbacksC0965x3, true);
                                    c0930m.h(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 8:
                                    c0930m.b0(null);
                                    z15 = true;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    c0930m.b0(abstractComponentCallbacksC0965x3);
                                    z15 = true;
                                case 10:
                                    c0939w.f13844i = abstractComponentCallbacksC0965x3.f13993b0;
                                    c0930m.a0(abstractComponentCallbacksC0965x3, c0939w.f13843h);
                                    z15 = true;
                            }
                        }
                    } else {
                        c0942a.c(1);
                        ArrayList arrayList6 = c0942a.f13854a;
                        int size2 = arrayList6.size();
                        int i26 = 0;
                        while (i26 < size2) {
                            C0939W c0939w2 = (C0939W) arrayList6.get(i26);
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x4 = c0939w2.f13837b;
                            if (abstractComponentCallbacksC0965x4 != null) {
                                if (abstractComponentCallbacksC0965x4.f13987X != null) {
                                    abstractComponentCallbacksC0965x4.n().f13953a = false;
                                }
                                int i27 = c0942a.f13859f;
                                if (abstractComponentCallbacksC0965x4.f13987X != null || i27 != 0) {
                                    abstractComponentCallbacksC0965x4.n();
                                    abstractComponentCallbacksC0965x4.f13987X.f13958f = i27;
                                }
                                abstractComponentCallbacksC0965x4.n();
                                abstractComponentCallbacksC0965x4.f13987X.getClass();
                            }
                            int i28 = c0939w2.f13836a;
                            C0930M c0930m2 = c0942a.f13868q;
                            switch (i28) {
                                case 1:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.Z(abstractComponentCallbacksC0965x4, false);
                                    c0930m2.a(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c0939w2.f13836a);
                                case 3:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.U(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 4:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.I(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 5:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.Z(abstractComponentCallbacksC0965x4, false);
                                    d0(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 6:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.h(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 7:
                                    i11 = i21;
                                    abstractComponentCallbacksC0965x4.W(c0939w2.f13839d, c0939w2.f13840e, c0939w2.f13841f, c0939w2.f13842g);
                                    c0930m2.Z(abstractComponentCallbacksC0965x4, false);
                                    c0930m2.c(abstractComponentCallbacksC0965x4);
                                    i26++;
                                    i21 = i11;
                                case 8:
                                    c0930m2.b0(abstractComponentCallbacksC0965x4);
                                    i11 = i21;
                                    i26++;
                                    i21 = i11;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    c0930m2.b0(null);
                                    i11 = i21;
                                    i26++;
                                    i21 = i11;
                                case 10:
                                    c0939w2.f13843h = abstractComponentCallbacksC0965x4.f13993b0;
                                    c0930m2.a0(abstractComponentCallbacksC0965x4, c0939w2.f13844i);
                                    i11 = i21;
                                    i26++;
                                    i21 = i11;
                            }
                        }
                    }
                    i21++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                ArrayList arrayList7 = this.f13781n;
                if (z14 && !arrayList7.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(E((C0942a) it2.next()));
                    }
                    if (this.f13777h == null) {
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
                for (int i29 = i17; i29 < i10; i29++) {
                    C0942a c0942a2 = (C0942a) arrayList.get(i29);
                    if (booleanValue) {
                        for (int size3 = c0942a2.f13854a.size() - 1; size3 >= 0; size3--) {
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x5 = ((C0939W) c0942a2.f13854a.get(size3)).f13837b;
                            if (abstractComponentCallbacksC0965x5 != null) {
                                g(abstractComponentCallbacksC0965x5).k();
                            }
                        }
                    } else {
                        Iterator it7 = c0942a2.f13854a.iterator();
                        while (it7.hasNext()) {
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x6 = ((C0939W) it7.next()).f13837b;
                            if (abstractComponentCallbacksC0965x6 != null) {
                                g(abstractComponentCallbacksC0965x6).k();
                            }
                        }
                    }
                }
                P(this.f13789v, true);
                Iterator it8 = f(arrayList, i17, i10).iterator();
                while (it8.hasNext()) {
                    C0954m c0954m = (C0954m) it8.next();
                    c0954m.f13923e = booleanValue;
                    synchronized (c0954m.f13920b) {
                        try {
                            c0954m.l();
                            ArrayList arrayList8 = c0954m.f13920b;
                            ListIterator listIterator = arrayList8.listIterator(arrayList8.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    obj = listIterator.previous();
                                    a0 a0Var = (a0) obj;
                                    View view = a0Var.f13873c.f13984U;
                                    kotlin.jvm.internal.k.e(view, "operation.fragment.mView");
                                    char c3 = 4;
                                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                                        int visibility = view.getVisibility();
                                        if (visibility == 0) {
                                            c3 = 2;
                                        } else if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                            c3 = 3;
                                        }
                                    }
                                    if (a0Var.f13871a != 2 || c3 == 2) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            c0954m.f13924f = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c0954m.e();
                }
                while (i17 < i10) {
                    C0942a c0942a3 = (C0942a) arrayList.get(i17);
                    if (((Boolean) arrayList2.get(i17)).booleanValue() && c0942a3.f13870s >= 0) {
                        c0942a3.f13870s = -1;
                    }
                    if (c0942a3.f13867p != null) {
                        for (int i30 = 0; i30 < c0942a3.f13867p.size(); i30++) {
                            ((Runnable) c0942a3.f13867p.get(i30)).run();
                        }
                        c0942a3.f13867p = null;
                    }
                    i17++;
                }
                if (!z14 || arrayList7.size() <= 0) {
                    return;
                }
                arrayList7.get(0).getClass();
                throw new ClassCastException();
            }
            C0942a c0942a4 = (C0942a) arrayList.get(i18);
            if (((Boolean) arrayList2.get(i18)).booleanValue()) {
                z8 = z11;
                i12 = i18;
                z9 = z12;
                int i31 = 1;
                ArrayList arrayList9 = this.f13768N;
                ArrayList arrayList10 = c0942a4.f13854a;
                int size4 = arrayList10.size() - 1;
                while (size4 >= 0) {
                    C0939W c0939w3 = (C0939W) arrayList10.get(size4);
                    int i32 = c0939w3.f13836a;
                    if (i32 != i31) {
                        if (i32 != 3) {
                            switch (i32) {
                                case 8:
                                    abstractComponentCallbacksC0965x = null;
                                    break;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    abstractComponentCallbacksC0965x = c0939w3.f13837b;
                                    break;
                                case 10:
                                    c0939w3.f13844i = c0939w3.f13843h;
                                    break;
                            }
                            size4--;
                            i31 = 1;
                        }
                        arrayList9.add(c0939w3.f13837b);
                        size4--;
                        i31 = 1;
                    }
                    arrayList9.remove(c0939w3.f13837b);
                    size4--;
                    i31 = 1;
                }
            } else {
                ArrayList arrayList11 = this.f13768N;
                int i33 = 0;
                while (true) {
                    ArrayList arrayList12 = c0942a4.f13854a;
                    if (i33 < arrayList12.size()) {
                        C0939W c0939w4 = (C0939W) arrayList12.get(i33);
                        boolean z16 = z11;
                        int i34 = c0939w4.f13836a;
                        if (i34 != i19) {
                            i13 = i18;
                            if (i34 != 2) {
                                if (i34 == 3 || i34 == 6) {
                                    arrayList11.remove(c0939w4.f13837b);
                                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x7 = c0939w4.f13837b;
                                    if (abstractComponentCallbacksC0965x7 == abstractComponentCallbacksC0965x) {
                                        arrayList12.add(i33, new C0939W(9, abstractComponentCallbacksC0965x7));
                                        i33++;
                                        z10 = z12;
                                        abstractComponentCallbacksC0965x = null;
                                        i14 = 1;
                                    }
                                } else if (i34 == 7) {
                                    i14 = 1;
                                } else if (i34 == 8) {
                                    arrayList12.add(i33, new C0939W(9, abstractComponentCallbacksC0965x, 0));
                                    c0939w4.f13838c = true;
                                    i33++;
                                    abstractComponentCallbacksC0965x = c0939w4.f13837b;
                                }
                                z10 = z12;
                                i14 = 1;
                            } else {
                                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x8 = c0939w4.f13837b;
                                int i35 = abstractComponentCallbacksC0965x8.f13976L;
                                int size5 = arrayList11.size() - 1;
                                boolean z17 = false;
                                while (size5 >= 0) {
                                    int i36 = size5;
                                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x9 = (AbstractComponentCallbacksC0965x) arrayList11.get(size5);
                                    boolean z18 = z12;
                                    if (abstractComponentCallbacksC0965x9.f13976L != i35) {
                                        i15 = i35;
                                    } else if (abstractComponentCallbacksC0965x9 == abstractComponentCallbacksC0965x8) {
                                        i15 = i35;
                                        z17 = true;
                                    } else {
                                        if (abstractComponentCallbacksC0965x9 == abstractComponentCallbacksC0965x) {
                                            i15 = i35;
                                            i16 = 0;
                                            arrayList12.add(i33, new C0939W(9, abstractComponentCallbacksC0965x9, 0));
                                            i33++;
                                            abstractComponentCallbacksC0965x = null;
                                        } else {
                                            i15 = i35;
                                            i16 = 0;
                                        }
                                        C0939W c0939w5 = new C0939W(3, abstractComponentCallbacksC0965x9, i16);
                                        c0939w5.f13839d = c0939w4.f13839d;
                                        c0939w5.f13841f = c0939w4.f13841f;
                                        c0939w5.f13840e = c0939w4.f13840e;
                                        c0939w5.f13842g = c0939w4.f13842g;
                                        arrayList12.add(i33, c0939w5);
                                        arrayList11.remove(abstractComponentCallbacksC0965x9);
                                        i33++;
                                        abstractComponentCallbacksC0965x = abstractComponentCallbacksC0965x;
                                    }
                                    size5 = i36 - 1;
                                    i35 = i15;
                                    z12 = z18;
                                }
                                z10 = z12;
                                i14 = 1;
                                if (z17) {
                                    arrayList12.remove(i33);
                                    i33--;
                                } else {
                                    c0939w4.f13836a = 1;
                                    c0939w4.f13838c = true;
                                    arrayList11.add(abstractComponentCallbacksC0965x8);
                                }
                            }
                            i33 += i14;
                            i19 = i14;
                            z11 = z16;
                            i18 = i13;
                            z12 = z10;
                        } else {
                            i13 = i18;
                            i14 = i19;
                        }
                        z10 = z12;
                        arrayList11.add(c0939w4.f13837b);
                        i33 += i14;
                        i19 = i14;
                        z11 = z16;
                        i18 = i13;
                        z12 = z10;
                    } else {
                        z8 = z11;
                        i12 = i18;
                        z9 = z12;
                    }
                }
            }
            z12 = z9 || c0942a4.f13860g;
            i18 = i12 + 1;
            z11 = z8;
        }
    }

    public final AbstractComponentCallbacksC0965x B(int i9) {
        C0938V c0938v = this.f13772c;
        ArrayList arrayList = (ArrayList) c0938v.f13832a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) arrayList.get(size);
            if (abstractComponentCallbacksC0965x != null && abstractComponentCallbacksC0965x.f13975K == i9) {
                return abstractComponentCallbacksC0965x;
            }
        }
        for (C0937U c0937u : ((HashMap) c0938v.f13833b).values()) {
            if (c0937u != null) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                if (abstractComponentCallbacksC0965x2.f13975K == i9) {
                    return abstractComponentCallbacksC0965x2;
                }
            }
        }
        return null;
    }

    public final AbstractComponentCallbacksC0965x C(String str) {
        C0938V c0938v = this.f13772c;
        ArrayList arrayList = (ArrayList) c0938v.f13832a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) arrayList.get(size);
            if (abstractComponentCallbacksC0965x != null && str.equals(abstractComponentCallbacksC0965x.f13977M)) {
                return abstractComponentCallbacksC0965x;
            }
        }
        for (C0937U c0937u : ((HashMap) c0938v.f13833b).values()) {
            if (c0937u != null) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                if (str.equals(abstractComponentCallbacksC0965x2.f13977M)) {
                    return abstractComponentCallbacksC0965x2;
                }
            }
        }
        return null;
    }

    public final void D() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            C0954m c0954m = (C0954m) it.next();
            if (c0954m.f13924f) {
                if (J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0954m.f13924f = false;
                c0954m.e();
            }
        }
    }

    public final ViewGroup F(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        ViewGroup viewGroup = abstractComponentCallbacksC0965x.f13983T;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC0965x.f13976L <= 0 || !this.f13791x.v()) {
            return null;
        }
        View u6 = this.f13791x.u(abstractComponentCallbacksC0965x.f13976L);
        if (u6 instanceof ViewGroup) {
            return (ViewGroup) u6;
        }
        return null;
    }

    public final C0923F G() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13792y;
        return abstractComponentCallbacksC0965x != null ? abstractComponentCallbacksC0965x.f13971G.G() : this.f13755A;
    }

    public final C0355g H() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13792y;
        return abstractComponentCallbacksC0965x != null ? abstractComponentCallbacksC0965x.f13971G.H() : this.f13756B;
    }

    public final void I(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (J(2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC0965x);
        }
        if (abstractComponentCallbacksC0965x.f13978N) {
            return;
        }
        abstractComponentCallbacksC0965x.f13978N = true;
        abstractComponentCallbacksC0965x.f13988Y = true ^ abstractComponentCallbacksC0965x.f13988Y;
        c0(abstractComponentCallbacksC0965x);
    }

    public final boolean L() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13792y;
        if (abstractComponentCallbacksC0965x == null) {
            return true;
        }
        return abstractComponentCallbacksC0965x.x() && this.f13792y.s().L();
    }

    public final boolean O() {
        return this.f13762H || this.f13763I;
    }

    public final void P(int i9, boolean z8) {
        HashMap hashMap;
        C0967z c0967z;
        if (this.f13790w == null && i9 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z8 || i9 != this.f13789v) {
            this.f13789v = i9;
            C0938V c0938v = this.f13772c;
            Iterator it = ((ArrayList) c0938v.f13832a).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = (HashMap) c0938v.f13833b;
                if (!hasNext) {
                    break;
                }
                C0937U c0937u = (C0937U) hashMap.get(((AbstractComponentCallbacksC0965x) it.next()).f13997e);
                if (c0937u != null) {
                    c0937u.k();
                }
            }
            for (C0937U c0937u2 : hashMap.values()) {
                if (c0937u2 != null) {
                    c0937u2.k();
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u2.f13829c;
                    if (abstractComponentCallbacksC0965x.f14009y && !abstractComponentCallbacksC0965x.z()) {
                        c0938v.o(c0937u2);
                    }
                }
            }
            e0();
            if (this.f13761G && (c0967z = this.f13790w) != null && this.f13789v == 7) {
                c0967z.f14017f.invalidateOptionsMenu();
                this.f13761G = false;
            }
        }
    }

    public final void Q() {
        if (this.f13790w == null) {
            return;
        }
        this.f13762H = false;
        this.f13763I = false;
        this.f13769O.f13809g = false;
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null) {
                abstractComponentCallbacksC0965x.f13973I.Q();
            }
        }
    }

    public final boolean R() {
        return S(-1, 0);
    }

    public final boolean S(int i9, int i10) {
        z(false);
        y(true);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13793z;
        if (abstractComponentCallbacksC0965x != null && i9 < 0 && abstractComponentCallbacksC0965x.p().R()) {
            return true;
        }
        boolean T2 = T(this.f13766L, this.f13767M, i9, i10);
        if (T2) {
            this.f13771b = true;
            try {
                V(this.f13766L, this.f13767M);
            } finally {
                d();
            }
        }
        g0();
        if (this.f13765K) {
            this.f13765K = false;
            e0();
        }
        ((HashMap) this.f13772c.f13833b).values().removeAll(Collections.singleton(null));
        return T2;
    }

    public final boolean T(ArrayList arrayList, ArrayList arrayList2, int i9, int i10) {
        boolean z8 = (i10 & 1) != 0;
        int i11 = -1;
        if (!this.f13773d.isEmpty()) {
            if (i9 < 0) {
                i11 = z8 ? 0 : this.f13773d.size() - 1;
            } else {
                int size = this.f13773d.size() - 1;
                while (size >= 0) {
                    C0942a c0942a = (C0942a) this.f13773d.get(size);
                    if (i9 >= 0 && i9 == c0942a.f13870s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i11 = size;
                } else if (z8) {
                    i11 = size;
                    while (i11 > 0) {
                        C0942a c0942a2 = (C0942a) this.f13773d.get(i11 - 1);
                        if (i9 < 0 || i9 != c0942a2.f13870s) {
                            break;
                        }
                        i11--;
                    }
                } else if (size != this.f13773d.size() - 1) {
                    i11 = size + 1;
                }
            }
        }
        if (i11 < 0) {
            return false;
        }
        for (int size2 = this.f13773d.size() - 1; size2 >= i11; size2--) {
            arrayList.add((C0942a) this.f13773d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void U(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (J(2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC0965x + " nesting=" + abstractComponentCallbacksC0965x.f13970F);
        }
        boolean z8 = abstractComponentCallbacksC0965x.z();
        if (abstractComponentCallbacksC0965x.f13979O && z8) {
            return;
        }
        C0938V c0938v = this.f13772c;
        synchronized (((ArrayList) c0938v.f13832a)) {
            ((ArrayList) c0938v.f13832a).remove(abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.f14008x = false;
        if (K(abstractComponentCallbacksC0965x)) {
            this.f13761G = true;
        }
        abstractComponentCallbacksC0965x.f14009y = true;
        c0(abstractComponentCallbacksC0965x);
    }

    public final void V(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            if (!((C0942a) arrayList.get(i9)).f13866o) {
                if (i10 != i9) {
                    A(arrayList, arrayList2, i10, i9);
                }
                i10 = i9 + 1;
                if (((Boolean) arrayList2.get(i9)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((C0942a) arrayList.get(i10)).f13866o) {
                        i10++;
                    }
                }
                A(arrayList, arrayList2, i9, i10);
                i9 = i10 - 1;
            }
            i9++;
        }
        if (i10 != size) {
            A(arrayList, arrayList2, i10, size);
        }
    }

    public final void W(Bundle bundle) {
        int i9;
        b5.m mVar;
        int i10;
        C0937U c0937u;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f13790w.f14014c.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f13790w.f14014c.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        C0938V c0938v = this.f13772c;
        HashMap hashMap2 = (HashMap) c0938v.f13834c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        C0931N c0931n = (C0931N) bundle.getParcelable("state");
        if (c0931n == null) {
            return;
        }
        HashMap hashMap3 = (HashMap) c0938v.f13833b;
        hashMap3.clear();
        Iterator it = c0931n.f13794a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i9 = 2;
            mVar = this.f13782o;
            if (!hasNext) {
                break;
            }
            Bundle s5 = c0938v.s((String) it.next(), null);
            if (s5 != null) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) this.f13769O.f13804b.get(((C0935S) s5.getParcelable("state")).f13813b);
                if (abstractComponentCallbacksC0965x != null) {
                    if (J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC0965x);
                    }
                    c0937u = new C0937U(mVar, c0938v, abstractComponentCallbacksC0965x, s5);
                } else {
                    c0937u = new C0937U(this.f13782o, this.f13772c, this.f13790w.f14014c.getClassLoader(), G(), s5);
                }
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                abstractComponentCallbacksC0965x2.f13992b = s5;
                abstractComponentCallbacksC0965x2.f13971G = this;
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC0965x2.f13997e + "): " + abstractComponentCallbacksC0965x2);
                }
                c0937u.m(this.f13790w.f14014c.getClassLoader());
                c0938v.n(c0937u);
                c0937u.f13831e = this.f13789v;
            }
        }
        C0933P c0933p = this.f13769O;
        c0933p.getClass();
        Iterator it2 = new ArrayList(c0933p.f13804b.values()).iterator();
        while (it2.hasNext()) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x3 = (AbstractComponentCallbacksC0965x) it2.next();
            if (hashMap3.get(abstractComponentCallbacksC0965x3.f13997e) == null) {
                if (J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC0965x3 + " that was not found in the set of active Fragments " + c0931n.f13794a);
                }
                this.f13769O.g(abstractComponentCallbacksC0965x3);
                abstractComponentCallbacksC0965x3.f13971G = this;
                C0937U c0937u2 = new C0937U(mVar, c0938v, abstractComponentCallbacksC0965x3);
                c0937u2.f13831e = 1;
                c0937u2.k();
                abstractComponentCallbacksC0965x3.f14009y = true;
                c0937u2.k();
            }
        }
        ArrayList<String> arrayList = c0931n.f13795b;
        ((ArrayList) c0938v.f13832a).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                AbstractComponentCallbacksC0965x e9 = c0938v.e(str3);
                if (e9 == null) {
                    throw new IllegalStateException(B2.v.k("No instantiated fragment for (", str3, ")"));
                }
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + e9);
                }
                c0938v.a(e9);
            }
        }
        if (c0931n.f13796c != null) {
            this.f13773d = new ArrayList(c0931n.f13796c.length);
            int i11 = 0;
            while (true) {
                C0943b[] c0943bArr = c0931n.f13796c;
                if (i11 >= c0943bArr.length) {
                    break;
                }
                C0943b c0943b = c0943bArr[i11];
                c0943b.getClass();
                C0942a c0942a = new C0942a(this);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int[] iArr = c0943b.f13883a;
                    if (i12 >= iArr.length) {
                        break;
                    }
                    C0939W c0939w = new C0939W();
                    int i14 = i12 + 1;
                    int i15 = i9;
                    c0939w.f13836a = iArr[i12];
                    if (J(i15)) {
                        Log.v("FragmentManager", "Instantiate " + c0942a + " op #" + i13 + " base fragment #" + iArr[i14]);
                    }
                    c0939w.f13843h = EnumC0403n.values()[c0943b.f13885c[i13]];
                    c0939w.f13844i = EnumC0403n.values()[c0943b.f13886d[i13]];
                    int i16 = i12 + 2;
                    c0939w.f13838c = iArr[i14] != 0;
                    int i17 = iArr[i16];
                    c0939w.f13839d = i17;
                    int i18 = iArr[i12 + 3];
                    c0939w.f13840e = i18;
                    int i19 = i12 + 5;
                    int i20 = iArr[i12 + 4];
                    c0939w.f13841f = i20;
                    i12 += 6;
                    int i21 = iArr[i19];
                    c0939w.f13842g = i21;
                    c0942a.f13855b = i17;
                    c0942a.f13856c = i18;
                    c0942a.f13857d = i20;
                    c0942a.f13858e = i21;
                    c0942a.b(c0939w);
                    i13++;
                    i9 = i15;
                }
                int i22 = i9;
                c0942a.f13859f = c0943b.f13887e;
                c0942a.f13861h = c0943b.f13888f;
                c0942a.f13860g = true;
                c0942a.f13862i = c0943b.f13890u;
                c0942a.f13863j = c0943b.f13891v;
                c0942a.f13864k = c0943b.f13892w;
                c0942a.l = c0943b.f13893x;
                c0942a.m = c0943b.f13894y;
                c0942a.f13865n = c0943b.f13895z;
                c0942a.f13866o = c0943b.f13882A;
                c0942a.f13870s = c0943b.f13889t;
                int i23 = 0;
                while (true) {
                    ArrayList arrayList2 = c0943b.f13884b;
                    if (i23 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i23);
                    if (str4 != null) {
                        ((C0939W) c0942a.f13854a.get(i23)).f13837b = c0938v.e(str4);
                    }
                    i23++;
                }
                c0942a.c(1);
                if (J(i22)) {
                    StringBuilder k2 = U4.e.k("restoreAllState: back stack #", i11, " (index ");
                    k2.append(c0942a.f13870s);
                    k2.append("): ");
                    k2.append(c0942a);
                    Log.v("FragmentManager", k2.toString());
                    PrintWriter printWriter = new PrintWriter(new C0941Y());
                    c0942a.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.f13773d.add(c0942a);
                i11++;
                i9 = i22;
            }
            i10 = 0;
        } else {
            i10 = 0;
            this.f13773d = new ArrayList();
        }
        this.f13780k.set(c0931n.f13797d);
        String str5 = c0931n.f13798e;
        if (str5 != null) {
            AbstractComponentCallbacksC0965x e10 = c0938v.e(str5);
            this.f13793z = e10;
            r(e10);
        }
        ArrayList arrayList3 = c0931n.f13799f;
        if (arrayList3 != null) {
            for (int i24 = i10; i24 < arrayList3.size(); i24++) {
                this.l.put((String) arrayList3.get(i24), (C0944c) c0931n.f13800t.get(i24));
            }
        }
        this.f13760F = new ArrayDeque(c0931n.f13801u);
    }

    public final Bundle X() {
        int i9;
        ArrayList arrayList;
        C0943b[] c0943bArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        D();
        w();
        z(true);
        this.f13762H = true;
        this.f13769O.f13809g = true;
        C0938V c0938v = this.f13772c;
        c0938v.getClass();
        HashMap hashMap = (HashMap) c0938v.f13833b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0937U c0937u = (C0937U) it.next();
            if (c0937u != null) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
                String str = abstractComponentCallbacksC0965x.f13997e;
                Bundle bundle3 = new Bundle();
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                if (abstractComponentCallbacksC0965x2.f13990a == -1 && (bundle = abstractComponentCallbacksC0965x2.f13992b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new C0935S(abstractComponentCallbacksC0965x2));
                if (abstractComponentCallbacksC0965x2.f13990a > 0) {
                    Bundle bundle4 = new Bundle();
                    abstractComponentCallbacksC0965x2.M(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    c0937u.f13827a.G(abstractComponentCallbacksC0965x2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    abstractComponentCallbacksC0965x2.f14000f0.d(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle X6 = abstractComponentCallbacksC0965x2.f13973I.X();
                    if (!X6.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", X6);
                    }
                    if (abstractComponentCallbacksC0965x2.f13984U != null) {
                        c0937u.o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC0965x2.f13994c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = abstractComponentCallbacksC0965x2.f13996d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = abstractComponentCallbacksC0965x2.f13999f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                c0938v.s(str, bundle3);
                arrayList2.add(abstractComponentCallbacksC0965x.f13997e);
                if (J(2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC0965x + ": " + abstractComponentCallbacksC0965x.f13992b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.f13772c.f13834c;
        if (!hashMap2.isEmpty()) {
            C0938V c0938v2 = this.f13772c;
            synchronized (((ArrayList) c0938v2.f13832a)) {
                try {
                    if (((ArrayList) c0938v2.f13832a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) c0938v2.f13832a).size());
                        Iterator it2 = ((ArrayList) c0938v2.f13832a).iterator();
                        while (it2.hasNext()) {
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x3 = (AbstractComponentCallbacksC0965x) it2.next();
                            arrayList.add(abstractComponentCallbacksC0965x3.f13997e);
                            if (J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC0965x3.f13997e + "): " + abstractComponentCallbacksC0965x3);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.f13773d.size();
            if (size > 0) {
                c0943bArr = new C0943b[size];
                for (i9 = 0; i9 < size; i9++) {
                    c0943bArr[i9] = new C0943b((C0942a) this.f13773d.get(i9));
                    if (J(2)) {
                        StringBuilder k2 = U4.e.k("saveAllState: adding back stack #", i9, ": ");
                        k2.append(this.f13773d.get(i9));
                        Log.v("FragmentManager", k2.toString());
                    }
                }
            } else {
                c0943bArr = null;
            }
            C0931N c0931n = new C0931N();
            c0931n.f13798e = null;
            ArrayList arrayList3 = new ArrayList();
            c0931n.f13799f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            c0931n.f13800t = arrayList4;
            c0931n.f13794a = arrayList2;
            c0931n.f13795b = arrayList;
            c0931n.f13796c = c0943bArr;
            c0931n.f13797d = this.f13780k.get();
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x4 = this.f13793z;
            if (abstractComponentCallbacksC0965x4 != null) {
                c0931n.f13798e = abstractComponentCallbacksC0965x4.f13997e;
            }
            arrayList3.addAll(this.l.keySet());
            arrayList4.addAll(this.l.values());
            c0931n.f13801u = new ArrayList(this.f13760F);
            bundle2.putParcelable("state", c0931n);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(U4.e.h("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(U4.e.h("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        } else if (J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    public final void Y() {
        synchronized (this.f13770a) {
            try {
                if (this.f13770a.size() == 1) {
                    this.f13790w.f14015d.removeCallbacks(this.P);
                    this.f13790w.f14015d.post(this.P);
                    g0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, boolean z8) {
        ViewGroup F5 = F(abstractComponentCallbacksC0965x);
        if (F5 == null || !(F5 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) F5).setDrawDisappearingViewsLast(!z8);
    }

    public final C0937U a(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        String str = abstractComponentCallbacksC0965x.f13991a0;
        if (str != null) {
            m0.d.c(abstractComponentCallbacksC0965x, str);
        }
        if (J(2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC0965x);
        }
        C0937U g2 = g(abstractComponentCallbacksC0965x);
        abstractComponentCallbacksC0965x.f13971G = this;
        C0938V c0938v = this.f13772c;
        c0938v.n(g2);
        if (!abstractComponentCallbacksC0965x.f13979O) {
            c0938v.a(abstractComponentCallbacksC0965x);
            abstractComponentCallbacksC0965x.f14009y = false;
            if (abstractComponentCallbacksC0965x.f13984U == null) {
                abstractComponentCallbacksC0965x.f13988Y = false;
            }
            if (K(abstractComponentCallbacksC0965x)) {
                this.f13761G = true;
            }
        }
        return g2;
    }

    public final void a0(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, EnumC0403n enumC0403n) {
        if (abstractComponentCallbacksC0965x.equals(this.f13772c.e(abstractComponentCallbacksC0965x.f13997e)) && (abstractComponentCallbacksC0965x.f13972H == null || abstractComponentCallbacksC0965x.f13971G == this)) {
            abstractComponentCallbacksC0965x.f13993b0 = enumC0403n;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0965x + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(C0967z c0967z, D2.e eVar, AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (this.f13790w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f13790w = c0967z;
        this.f13791x = eVar;
        this.f13792y = abstractComponentCallbacksC0965x;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13783p;
        if (abstractComponentCallbacksC0965x != 0) {
            copyOnWriteArrayList.add(new C0924G(abstractComponentCallbacksC0965x));
        } else if (c0967z != null) {
            copyOnWriteArrayList.add(c0967z);
        }
        if (this.f13792y != null) {
            g0();
        }
        if (c0967z != null) {
            f.v a2 = c0967z.f14017f.a();
            this.f13776g = a2;
            a2.a(abstractComponentCallbacksC0965x != 0 ? abstractComponentCallbacksC0965x : c0967z, this.f13779j);
        }
        if (abstractComponentCallbacksC0965x != 0) {
            C0933P c0933p = abstractComponentCallbacksC0965x.f13971G.f13769O;
            HashMap hashMap = c0933p.f13805c;
            C0933P c0933p2 = (C0933P) hashMap.get(abstractComponentCallbacksC0965x.f13997e);
            if (c0933p2 == null) {
                c0933p2 = new C0933P(c0933p.f13807e);
                hashMap.put(abstractComponentCallbacksC0965x.f13997e, c0933p2);
            }
            this.f13769O = c0933p2;
        } else if (c0967z != null) {
            androidx.lifecycle.Z j9 = c0967z.f14017f.j();
            C0932O c0932o = C0933P.f13803h;
            C1020a defaultCreationExtras = C1020a.f14493b;
            kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
            C1022c c1022c = new C1022c(j9, (androidx.lifecycle.X) c0932o, (com.google.crypto.tink.internal.g) defaultCreationExtras);
            kotlin.jvm.internal.e a4 = kotlin.jvm.internal.s.a(C0933P.class);
            String b9 = a4.b();
            if (b9 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f13769O = (C0933P) c1022c.g(a4, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
        } else {
            this.f13769O = new C0933P(false);
        }
        this.f13769O.f13809g = O();
        this.f13772c.f13835d = this.f13769O;
        C0967z c0967z2 = this.f13790w;
        if (c0967z2 != null && abstractComponentCallbacksC0965x == 0) {
            O1.e b10 = c0967z2.b();
            b10.g("android:support:fragments", new androidx.lifecycle.L(this, 1));
            Bundle c3 = b10.c("android:support:fragments");
            if (c3 != null) {
                W(c3);
            }
        }
        C0967z c0967z3 = this.f13790w;
        if (c0967z3 != null) {
            AbstractActivityC0918A abstractActivityC0918A = c0967z3.f14017f;
            String h9 = U4.e.h("FragmentManager:", abstractComponentCallbacksC0965x != 0 ? B2.v.n(new StringBuilder(), abstractComponentCallbacksC0965x.f13997e, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER) : StringUtils.EMPTY);
            String c9 = AbstractC1330t.c(h9, "StartActivityForResult");
            C0794g c0794g = new C0794g(2);
            androidx.lifecycle.G g2 = new androidx.lifecycle.G(this, 19);
            f.k kVar = abstractActivityC0918A.f11878u;
            this.f13757C = kVar.c(c9, c0794g, g2);
            this.f13758D = kVar.c(AbstractC1330t.c(h9, "StartIntentSenderForResult"), new C0794g(3), new C0925H(this));
            this.f13759E = kVar.c(AbstractC1330t.c(h9, "RequestPermissions"), new C0794g(1), new C0363a(this, 16));
        }
        C0967z c0967z4 = this.f13790w;
        if (c0967z4 != null) {
            c0967z4.d(this.f13784q);
        }
        C0967z c0967z5 = this.f13790w;
        if (c0967z5 != null) {
            AbstractActivityC0918A abstractActivityC0918A2 = c0967z5.f14017f;
            C0921D listener = this.f13785r;
            abstractActivityC0918A2.getClass();
            kotlin.jvm.internal.k.f(listener, "listener");
            abstractActivityC0918A2.f11880w.add(listener);
        }
        C0967z c0967z6 = this.f13790w;
        if (c0967z6 != null) {
            AbstractActivityC0918A abstractActivityC0918A3 = c0967z6.f14017f;
            C0921D listener2 = this.f13786s;
            abstractActivityC0918A3.getClass();
            kotlin.jvm.internal.k.f(listener2, "listener");
            abstractActivityC0918A3.f11882y.add(listener2);
        }
        C0967z c0967z7 = this.f13790w;
        if (c0967z7 != null) {
            AbstractActivityC0918A abstractActivityC0918A4 = c0967z7.f14017f;
            C0921D listener3 = this.f13787t;
            abstractActivityC0918A4.getClass();
            kotlin.jvm.internal.k.f(listener3, "listener");
            abstractActivityC0918A4.f11883z.add(listener3);
        }
        C0967z c0967z8 = this.f13790w;
        if (c0967z8 == null || abstractComponentCallbacksC0965x != 0) {
            return;
        }
        AbstractActivityC0918A abstractActivityC0918A5 = c0967z8.f14017f;
        C0922E provider = this.f13788u;
        abstractActivityC0918A5.getClass();
        kotlin.jvm.internal.k.f(provider, "provider");
        p2.b bVar = abstractActivityC0918A5.f11873c;
        ((CopyOnWriteArrayList) bVar.f14913c).add(provider);
        ((Runnable) bVar.f14912b).run();
    }

    public final void b0(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (abstractComponentCallbacksC0965x != null) {
            if (!abstractComponentCallbacksC0965x.equals(this.f13772c.e(abstractComponentCallbacksC0965x.f13997e)) || (abstractComponentCallbacksC0965x.f13972H != null && abstractComponentCallbacksC0965x.f13971G != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0965x + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = this.f13793z;
        this.f13793z = abstractComponentCallbacksC0965x;
        r(abstractComponentCallbacksC0965x2);
        r(this.f13793z);
    }

    public final void c(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (J(2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC0965x);
        }
        if (abstractComponentCallbacksC0965x.f13979O) {
            abstractComponentCallbacksC0965x.f13979O = false;
            if (abstractComponentCallbacksC0965x.f14008x) {
                return;
            }
            this.f13772c.a(abstractComponentCallbacksC0965x);
            if (J(2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC0965x);
            }
            if (K(abstractComponentCallbacksC0965x)) {
                this.f13761G = true;
            }
        }
    }

    public final void c0(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        ViewGroup F5 = F(abstractComponentCallbacksC0965x);
        if (F5 != null) {
            C0963v c0963v = abstractComponentCallbacksC0965x.f13987X;
            if ((c0963v == null ? 0 : c0963v.f13957e) + (c0963v == null ? 0 : c0963v.f13956d) + (c0963v == null ? 0 : c0963v.f13955c) + (c0963v == null ? 0 : c0963v.f13954b) > 0) {
                if (F5.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    F5.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC0965x);
                }
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = (AbstractComponentCallbacksC0965x) F5.getTag(R.id.visible_removing_fragment_view_tag);
                C0963v c0963v2 = abstractComponentCallbacksC0965x.f13987X;
                boolean z8 = c0963v2 != null ? c0963v2.f13953a : false;
                if (abstractComponentCallbacksC0965x2.f13987X == null) {
                    return;
                }
                abstractComponentCallbacksC0965x2.n().f13953a = z8;
            }
        }
    }

    public final void d() {
        this.f13771b = false;
        this.f13767M.clear();
        this.f13766L.clear();
    }

    public final HashSet e() {
        C0954m c0954m;
        HashSet hashSet = new HashSet();
        Iterator it = this.f13772c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C0937U) it.next()).f13829c.f13983T;
            if (viewGroup != null) {
                C0355g factory = H();
                kotlin.jvm.internal.k.f(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0954m) {
                    c0954m = (C0954m) tag;
                } else {
                    c0954m = new C0954m(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0954m);
                }
                hashSet.add(c0954m);
            }
        }
        return hashSet;
    }

    public final void e0() {
        Iterator it = this.f13772c.k().iterator();
        while (it.hasNext()) {
            C0937U c0937u = (C0937U) it.next();
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
            if (abstractComponentCallbacksC0965x.f13985V) {
                if (this.f13771b) {
                    this.f13765K = true;
                } else {
                    abstractComponentCallbacksC0965x.f13985V = false;
                    c0937u.k();
                }
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i9, int i10) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i9 < i10) {
            Iterator it = ((C0942a) arrayList.get(i9)).f13854a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) it.next()).f13837b;
                if (abstractComponentCallbacksC0965x != null && (viewGroup = abstractComponentCallbacksC0965x.f13983T) != null) {
                    hashSet.add(C0954m.i(viewGroup, this));
                }
            }
            i9++;
        }
        return hashSet;
    }

    public final void f0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0941Y());
        C0967z c0967z = this.f13790w;
        if (c0967z == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e9) {
                Log.e("FragmentManager", "Failed dumping state", e9);
                throw illegalStateException;
            }
        }
        try {
            c0967z.f14017f.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e10) {
            Log.e("FragmentManager", "Failed dumping state", e10);
            throw illegalStateException;
        }
    }

    public final C0937U g(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        String str = abstractComponentCallbacksC0965x.f13997e;
        C0938V c0938v = this.f13772c;
        C0937U c0937u = (C0937U) ((HashMap) c0938v.f13833b).get(str);
        if (c0937u != null) {
            return c0937u;
        }
        C0937U c0937u2 = new C0937U(this.f13782o, c0938v, abstractComponentCallbacksC0965x);
        c0937u2.m(this.f13790w.f14014c.getClassLoader());
        c0937u2.f13831e = this.f13789v;
        return c0937u2;
    }

    public final void g0() {
        synchronized (this.f13770a) {
            try {
                if (!this.f13770a.isEmpty()) {
                    this.f13779j.c(true);
                    if (J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z8 = this.f13773d.size() + (this.f13777h != null ? 1 : 0) > 0 && N(this.f13792y);
                if (J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z8);
                }
                this.f13779j.c(z8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (J(2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC0965x);
        }
        if (abstractComponentCallbacksC0965x.f13979O) {
            return;
        }
        abstractComponentCallbacksC0965x.f13979O = true;
        if (abstractComponentCallbacksC0965x.f14008x) {
            if (J(2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC0965x);
            }
            C0938V c0938v = this.f13772c;
            synchronized (((ArrayList) c0938v.f13832a)) {
                ((ArrayList) c0938v.f13832a).remove(abstractComponentCallbacksC0965x);
            }
            abstractComponentCallbacksC0965x.f14008x = false;
            if (K(abstractComponentCallbacksC0965x)) {
                this.f13761G = true;
            }
            c0(abstractComponentCallbacksC0965x);
        }
    }

    public final void i(boolean z8, Configuration configuration) {
        if (z8 && this.f13790w != null) {
            f0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null) {
                abstractComponentCallbacksC0965x.onConfigurationChanged(configuration);
                if (z8) {
                    abstractComponentCallbacksC0965x.f13973I.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        if (this.f13789v >= 1) {
            for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
                if (abstractComponentCallbacksC0965x != null) {
                    if (!abstractComponentCallbacksC0965x.f13978N ? abstractComponentCallbacksC0965x.f13973I.j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k() {
        if (this.f13789v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z8 = false;
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null && M(abstractComponentCallbacksC0965x)) {
                if (!abstractComponentCallbacksC0965x.f13978N ? abstractComponentCallbacksC0965x.f13973I.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC0965x);
                    z8 = true;
                }
            }
        }
        if (this.f13774e != null) {
            for (int i9 = 0; i9 < this.f13774e.size(); i9++) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = (AbstractComponentCallbacksC0965x) this.f13774e.get(i9);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC0965x2)) {
                    abstractComponentCallbacksC0965x2.getClass();
                }
            }
        }
        this.f13774e = arrayList;
        return z8;
    }

    public final void l() {
        boolean z8 = true;
        this.f13764J = true;
        z(true);
        w();
        C0967z c0967z = this.f13790w;
        C0938V c0938v = this.f13772c;
        if (c0967z != null) {
            z8 = ((C0933P) c0938v.f13835d).f13808f;
        } else {
            AbstractActivityC0918A abstractActivityC0918A = c0967z.f14014c;
            if (abstractActivityC0918A != null) {
                z8 = true ^ abstractActivityC0918A.isChangingConfigurations();
            }
        }
        if (z8) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0944c) it.next()).f13897a.iterator();
                while (it2.hasNext()) {
                    ((C0933P) c0938v.f13835d).d((String) it2.next(), false);
                }
            }
        }
        u(-1);
        C0967z c0967z2 = this.f13790w;
        if (c0967z2 != null) {
            AbstractActivityC0918A abstractActivityC0918A2 = c0967z2.f14017f;
            C0921D listener = this.f13785r;
            abstractActivityC0918A2.getClass();
            kotlin.jvm.internal.k.f(listener, "listener");
            abstractActivityC0918A2.f11880w.remove(listener);
        }
        C0967z c0967z3 = this.f13790w;
        if (c0967z3 != null) {
            c0967z3.c(this.f13784q);
        }
        C0967z c0967z4 = this.f13790w;
        if (c0967z4 != null) {
            AbstractActivityC0918A abstractActivityC0918A3 = c0967z4.f14017f;
            C0921D listener2 = this.f13786s;
            abstractActivityC0918A3.getClass();
            kotlin.jvm.internal.k.f(listener2, "listener");
            abstractActivityC0918A3.f11882y.remove(listener2);
        }
        C0967z c0967z5 = this.f13790w;
        if (c0967z5 != null) {
            AbstractActivityC0918A abstractActivityC0918A4 = c0967z5.f14017f;
            C0921D listener3 = this.f13787t;
            abstractActivityC0918A4.getClass();
            kotlin.jvm.internal.k.f(listener3, "listener");
            abstractActivityC0918A4.f11883z.remove(listener3);
        }
        C0967z c0967z6 = this.f13790w;
        if (c0967z6 != null && this.f13792y == null) {
            AbstractActivityC0918A abstractActivityC0918A5 = c0967z6.f14017f;
            C0922E provider = this.f13788u;
            abstractActivityC0918A5.getClass();
            kotlin.jvm.internal.k.f(provider, "provider");
            p2.b bVar = abstractActivityC0918A5.f11873c;
            ((CopyOnWriteArrayList) bVar.f14913c).remove(provider);
            if (((HashMap) bVar.f14914d).remove(provider) != null) {
                throw new ClassCastException();
            }
            ((Runnable) bVar.f14912b).run();
        }
        this.f13790w = null;
        this.f13791x = null;
        this.f13792y = null;
        if (this.f13776g != null) {
            Iterator it3 = this.f13779j.f5088b.iterator();
            while (it3.hasNext()) {
                ((f.b) it3.next()).cancel();
            }
            this.f13776g = null;
        }
        h.h hVar = this.f13757C;
        if (hVar != null) {
            hVar.b();
            this.f13758D.b();
            this.f13759E.b();
        }
    }

    public final void m(boolean z8) {
        if (z8 && this.f13790w != null) {
            f0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null) {
                abstractComponentCallbacksC0965x.f13982S = true;
                if (z8) {
                    abstractComponentCallbacksC0965x.f13973I.m(true);
                }
            }
        }
    }

    public final void n(boolean z8) {
        if (z8 && this.f13790w != null) {
            f0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null && z8) {
                abstractComponentCallbacksC0965x.f13973I.n(true);
            }
        }
    }

    public final void o() {
        Iterator it = this.f13772c.l().iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) it.next();
            if (abstractComponentCallbacksC0965x != null) {
                abstractComponentCallbacksC0965x.y();
                abstractComponentCallbacksC0965x.f13973I.o();
            }
        }
    }

    public final boolean p() {
        if (this.f13789v >= 1) {
            for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
                if (abstractComponentCallbacksC0965x != null) {
                    if (!abstractComponentCallbacksC0965x.f13978N ? abstractComponentCallbacksC0965x.f13973I.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.f13789v < 1) {
            return;
        }
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null && !abstractComponentCallbacksC0965x.f13978N) {
                abstractComponentCallbacksC0965x.f13973I.q();
            }
        }
    }

    public final void r(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (abstractComponentCallbacksC0965x != null) {
            if (abstractComponentCallbacksC0965x.equals(this.f13772c.e(abstractComponentCallbacksC0965x.f13997e))) {
                abstractComponentCallbacksC0965x.f13971G.getClass();
                boolean N8 = N(abstractComponentCallbacksC0965x);
                Boolean bool = abstractComponentCallbacksC0965x.f14007w;
                if (bool == null || bool.booleanValue() != N8) {
                    abstractComponentCallbacksC0965x.f14007w = Boolean.valueOf(N8);
                    C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
                    c0930m.g0();
                    c0930m.r(c0930m.f13793z);
                }
            }
        }
    }

    public final void s(boolean z8) {
        if (z8 && this.f13790w != null) {
            f0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null && z8) {
                abstractComponentCallbacksC0965x.f13973I.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.f13789v < 1) {
            return false;
        }
        boolean z8 = false;
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : this.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null && M(abstractComponentCallbacksC0965x)) {
                if (!abstractComponentCallbacksC0965x.f13978N ? abstractComponentCallbacksC0965x.f13973I.t() : false) {
                    z8 = true;
                }
            }
        }
        return z8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            sb.append(abstractComponentCallbacksC0965x.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f13792y)));
            sb.append("}");
        } else {
            C0967z c0967z = this.f13790w;
            if (c0967z != null) {
                sb.append(c0967z.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f13790w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i9) {
        try {
            this.f13771b = true;
            for (C0937U c0937u : ((HashMap) this.f13772c.f13833b).values()) {
                if (c0937u != null) {
                    c0937u.f13831e = i9;
                }
            }
            P(i9, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0954m) it.next()).h();
            }
            this.f13771b = false;
            z(true);
        } catch (Throwable th) {
            this.f13771b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String c3 = AbstractC1330t.c(str, "    ");
        C0938V c0938v = this.f13772c;
        c0938v.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) c0938v.f13833b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0937U c0937u : hashMap.values()) {
                printWriter.print(str);
                if (c0937u != null) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
                    printWriter.println(abstractComponentCallbacksC0965x);
                    abstractComponentCallbacksC0965x.m(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) c0938v.f13832a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i9 = 0; i9 < size2; i9++) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = (AbstractComponentCallbacksC0965x) arrayList.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0965x2.toString());
            }
        }
        ArrayList arrayList2 = this.f13774e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x3 = (AbstractComponentCallbacksC0965x) this.f13774e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0965x3.toString());
            }
        }
        int size3 = this.f13773d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size3; i11++) {
                C0942a c0942a = (C0942a) this.f13773d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c0942a.toString());
                c0942a.g(c3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f13780k.get());
        synchronized (this.f13770a) {
            try {
                int size4 = this.f13770a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (InterfaceC0927J) this.f13770a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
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
        printWriter.println(this.f13790w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f13791x);
        if (this.f13792y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f13792y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f13789v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f13762H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f13763I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f13764J);
        if (this.f13761G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f13761G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0954m) it.next()).h();
        }
    }

    public final void x(InterfaceC0927J interfaceC0927J, boolean z8) {
        if (!z8) {
            if (this.f13790w == null) {
                if (!this.f13764J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (O()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f13770a) {
            try {
                if (this.f13790w == null) {
                    if (!z8) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f13770a.add(interfaceC0927J);
                    Y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z8) {
        if (this.f13771b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f13790w == null) {
            if (!this.f13764J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f13790w.f14015d.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z8 && O()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f13766L == null) {
            this.f13766L = new ArrayList();
            this.f13767M = new ArrayList();
        }
    }

    public final boolean z(boolean z8) {
        boolean z9;
        C0942a c0942a;
        y(z8);
        if (!this.f13778i && (c0942a = this.f13777h) != null) {
            c0942a.f13869r = false;
            c0942a.d();
            if (J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f13777h + " as part of execPendingActions for actions " + this.f13770a);
            }
            this.f13777h.e(false, false);
            this.f13770a.add(0, this.f13777h);
            Iterator it = this.f13777h.f13854a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) it.next()).f13837b;
                if (abstractComponentCallbacksC0965x != null) {
                    abstractComponentCallbacksC0965x.f14010z = false;
                }
            }
            this.f13777h = null;
        }
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = this.f13766L;
            ArrayList arrayList2 = this.f13767M;
            synchronized (this.f13770a) {
                if (this.f13770a.isEmpty()) {
                    z9 = false;
                } else {
                    try {
                        int size = this.f13770a.size();
                        z9 = false;
                        for (int i9 = 0; i9 < size; i9++) {
                            z9 |= ((InterfaceC0927J) this.f13770a.get(i9)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z9) {
                break;
            }
            z10 = true;
            this.f13771b = true;
            try {
                V(this.f13766L, this.f13767M);
            } finally {
                d();
            }
        }
        g0();
        if (this.f13765K) {
            this.f13765K = false;
            e0();
        }
        ((HashMap) this.f13772c.f13833b).values().removeAll(Collections.singleton(null));
        return z10;
    }
}

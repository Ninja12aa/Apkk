package androidx.fragment.app;

import E0.InterfaceC0590k;
import E0.InterfaceC0595p;
import N.C0909o;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import com.citymarket.nuevaapp.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ComponentCallbacksC1470g f15133A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p110h.h f15136D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public p110h.h f15137E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p110h.h f15138F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f15140H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f15141I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f15142J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f15143K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f15144L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList<C1464a> f15145M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ArrayList<Boolean> f15146N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public ArrayList<ComponentCallbacksC1470g> f15147O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public w f15148P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15151b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<ComponentCallbacksC1470g> f15154e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p079f.p f15156g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final r f15167r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0909o f15169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final r f15170u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.fragment.app.o<?> f15173x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AbstractC1475l f15174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ComponentCallbacksC1470g f15175z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<n> f15150a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f15152c = new A();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<C1464a> f15153d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.fragment.app.p f15155f = new androidx.fragment.app.p(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1464a f15157h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15158i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f15159j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f15160k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, C1466c> f15161l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map<String, Bundle> f15162m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Map<String, Object> f15163n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<m> f15164o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final q f15165p = new q(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList<x> f15166q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final H1.k f15168s = new H1.k(this, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f15171v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f15172w = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f15134B = new d();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final e f15135C = new e(this);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public ArrayDeque<l> f15139G = new ArrayDeque<>();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final f f15149Q = new f();

    /* JADX INFO: compiled from: FragmentManager.java */
    public class a implements p110h.b<Map<String, Boolean>> {
        public a() {
        }

        @Override // p110h.b
        public final void a(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            t tVar = t.this;
            l lVarPollFirst = tVar.f15139G.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            A a10 = tVar.f15152c;
            String str = lVarPollFirst.f15184a;
            ComponentCallbacksC1470g componentCallbacksC1470gC = a10.c(str);
            if (componentCallbacksC1470gC != null) {
                componentCallbacksC1470gC.onRequestPermissionsResult(lVarPollFirst.f15185b, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class b extends p079f.o {
        public b(boolean z10) {
            super(z10);
        }

        @Override // p079f.o
        public final void handleOnBackCancelled() {
            boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
            t tVar = t.this;
            if (zIsLoggable) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + tVar);
            }
            tVar.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "cancelBackStackTransition for transition " + tVar.f15157h);
            }
            C1464a c1464a = tVar.f15157h;
            if (c1464a != null) {
                c1464a.f14985r = false;
                c1464a.e();
                C1464a c1464a2 = tVar.f15157h;
                F6.m mVar = new F6.m(tVar, 17);
                if (c1464a2.f14915p == null) {
                    c1464a2.f14915p = new ArrayList<>();
                }
                c1464a2.f14915p.add(mVar);
                tVar.f15157h.f(false, true);
                tVar.f15158i = true;
                tVar.A(true);
                tVar.F();
                tVar.f15158i = false;
                tVar.f15157h = null;
            }
        }

        @Override // p079f.o
        public final void handleOnBackPressed() {
            boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
            t tVar = t.this;
            if (zIsLoggable) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + tVar);
            }
            tVar.f15158i = true;
            tVar.A(true);
            tVar.f15158i = false;
            C1464a c1464a = tVar.f15157h;
            b bVar = tVar.f15159j;
            if (c1464a == null) {
                if (bVar.getIsEnabled()) {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                    }
                    tVar.R();
                    return;
                } else {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                    }
                    tVar.f15156g.c();
                    return;
                }
            }
            ArrayList<m> arrayList = tVar.f15164o;
            if (!arrayList.isEmpty()) {
                LinkedHashSet<ComponentCallbacksC1470g> linkedHashSet = new LinkedHashSet(t.G(tVar.f15157h));
                for (m mVar : arrayList) {
                    for (ComponentCallbacksC1470g componentCallbacksC1470g : linkedHashSet) {
                        mVar.getClass();
                    }
                }
            }
            Iterator<B.a> it = tVar.f15157h.f14900a.iterator();
            while (it.hasNext()) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = it.next().f14917b;
                if (componentCallbacksC1470g2 != null) {
                    componentCallbacksC1470g2.mTransitioning = false;
                }
            }
            for (SpecialEffectsController specialEffectsController : tVar.f(new ArrayList(Collections.singletonList(tVar.f15157h)), 0, 1)) {
                specialEffectsController.getClass();
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                }
                ArrayList arrayList2 = specialEffectsController.f14963c;
                specialEffectsController.p(arrayList2);
                specialEffectsController.c(arrayList2);
            }
            Iterator<B.a> it2 = tVar.f15157h.f14900a.iterator();
            while (it2.hasNext()) {
                ComponentCallbacksC1470g componentCallbacksC1470g3 = it2.next().f14917b;
                if (componentCallbacksC1470g3 != null && componentCallbacksC1470g3.mContainer == null) {
                    tVar.g(componentCallbacksC1470g3).k();
                }
            }
            tVar.f15157h = null;
            tVar.g0();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Op is being set to null");
                Log.d("FragmentManager", "OnBackPressedCallback enabled=" + bVar.getIsEnabled() + " for  FragmentManager " + tVar);
            }
        }

        @Override // p079f.o
        public final void handleOnBackProgressed(@NonNull p079f.b backEvent) {
            boolean zIsLoggable = Log.isLoggable("FragmentManager", 2);
            t tVar = t.this;
            if (zIsLoggable) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + tVar);
            }
            if (tVar.f15157h != null) {
                for (SpecialEffectsController specialEffectsController : tVar.f(new ArrayList(Collections.singletonList(tVar.f15157h)), 0, 1)) {
                    specialEffectsController.getClass();
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f27120c);
                    }
                    ArrayList arrayList = specialEffectsController.f14963c;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        p174kotlin.collections.u.q(((SpecialEffectsController.Operation) it.next()).f14977k, arrayList2);
                    }
                    List listI0 = CollectionsKt.i0(CollectionsKt.l0(arrayList2));
                    int size = listI0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((SpecialEffectsController.b) listI0.get(i10)).d(backEvent, specialEffectsController.f14961a);
                    }
                }
                Iterator<m> it2 = tVar.f15164o.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                }
            }
        }

        @Override // p079f.o
        public final void handleOnBackStarted(@NonNull p079f.b bVar) {
            boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
            t tVar = t.this;
            if (zIsLoggable) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + tVar);
            }
            tVar.x();
            tVar.getClass();
            tVar.y(tVar.new p(), false);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class c implements InterfaceC0595p {
        public c() {
        }

        @Override // E0.InterfaceC0595p
        public final boolean a(@NonNull MenuItem menuItem) {
            return t.this.p(menuItem);
        }

        @Override // E0.InterfaceC0595p
        public final void b(@NonNull Menu menu) {
            t.this.q(menu);
        }

        @Override // E0.InterfaceC0595p
        public final void c(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            t.this.k(menu, menuInflater);
        }

        @Override // E0.InterfaceC0595p
        public final void d(@NonNull Menu menu) {
            t.this.t(menu);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class d extends C1477n {
        public d() {
        }

        @Override // androidx.fragment.app.C1477n
        @NonNull
        public final ComponentCallbacksC1470g a(@NonNull ClassLoader classLoader, @NonNull String str) {
            androidx.fragment.app.o<?> oVar = t.this.f15173x;
            Context context = oVar.f15114b;
            oVar.getClass();
            return ComponentCallbacksC1470g.instantiate(context, str, null);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class e implements M {
        public e(t tVar) {
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            t.this.A(true);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class g implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentCallbacksC1470g f15181a;

        public g(t tVar, ComponentCallbacksC1470g componentCallbacksC1470g) {
            this.f15181a = componentCallbacksC1470g;
        }

        @Override // androidx.fragment.app.x
        public final void a(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
            this.f15181a.onAttachFragment(componentCallbacksC1470g);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class h implements p110h.b<p110h.a> {
        public h() {
        }

        @Override // p110h.b
        public final void a(p110h.a aVar) {
            p110h.a aVar2 = aVar;
            t tVar = t.this;
            l lVarPollLast = tVar.f15139G.pollLast();
            if (lVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            A a10 = tVar.f15152c;
            String str = lVarPollLast.f15184a;
            ComponentCallbacksC1470g componentCallbacksC1470gC = a10.c(str);
            if (componentCallbacksC1470gC != null) {
                componentCallbacksC1470gC.onActivityResult(lVarPollLast.f15185b, aVar2.f28568a, aVar2.f28569b);
            } else {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class i implements p110h.b<p110h.a> {
        public i() {
        }

        @Override // p110h.b
        public final void a(p110h.a aVar) {
            p110h.a aVar2 = aVar;
            t tVar = t.this;
            l lVarPollFirst = tVar.f15139G.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            A a10 = tVar.f15152c;
            String str = lVarPollFirst.f15184a;
            ComponentCallbacksC1470g componentCallbacksC1470gC = a10.c(str);
            if (componentCallbacksC1470gC != null) {
                componentCallbacksC1470gC.onActivityResult(lVarPollFirst.f15185b, aVar2.f28568a, aVar2.f28569b);
            } else {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public static class j extends p126i.a<p110h.j, p110h.a> {
        @Override // p126i.a
        @NonNull
        public final Intent a(@NonNull Context context, p110h.j jVar) {
            Bundle bundleExtra;
            p110h.j jVar2 = jVar;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = jVar2.f28591b;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    h.j.a aVar = new h.j.a(jVar2.f28590a);
                    aVar.f28595b = null;
                    aVar.f28597d = jVar2.f28593d;
                    aVar.f28596c = jVar2.f28592c;
                    jVar2 = new p110h.j(aVar.f28594a, aVar.f28595b, aVar.f28596c, aVar.f28597d);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", jVar2);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p126i.a
        @NonNull
        public final p110h.a c(int i10, Intent intent) {
            return new p110h.a(i10, intent);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public static abstract class k {
        public void a(@NonNull t tVar, @NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    @SuppressLint({"BanParcelableUsage"})
    public static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15185b;

        /* JADX INFO: compiled from: FragmentManager.java */
        public class a implements Parcelable.Creator<l> {
            @Override // android.os.Parcelable.Creator
            public final l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final l[] newArray(int i10) {
                return new l[i10];
            }
        }

        public l(@NonNull Parcel parcel) {
            this.f15184a = parcel.readString();
            this.f15185b = parcel.readInt();
        }

        public l(@NonNull String str, int i10) {
            this.f15184a = str;
            this.f15185b = i10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f15184a);
            parcel.writeInt(this.f15185b);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface m {
        void a();
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface n {
        boolean a(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class o implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15188c;

        public o(String str, int i10, int i11) {
            this.f15186a = str;
            this.f15187b = i10;
            this.f15188c = i11;
        }

        @Override // androidx.fragment.app.t.n
        public final boolean a(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            ComponentCallbacksC1470g componentCallbacksC1470g = t.this.f15133A;
            if (componentCallbacksC1470g == null || this.f15187b >= 0 || this.f15186a != null || !componentCallbacksC1470g.getChildFragmentManager().S(-1, 0)) {
                return t.this.T(arrayList, arrayList2, this.f15186a, this.f15187b, this.f15188c);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class p implements n {
        public p() {
        }

        @Override // androidx.fragment.app.t.n
        public final boolean a(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            boolean zT;
            t tVar = t.this;
            tVar.getClass();
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + tVar.f15150a);
            }
            if (tVar.f15153d.isEmpty()) {
                Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
                zT = false;
            } else {
                ArrayList<C1464a> arrayList3 = tVar.f15153d;
                C1464a c1464a = arrayList3.get(arrayList3.size() - 1);
                tVar.f15157h = c1464a;
                Iterator<B.a> it = c1464a.f14900a.iterator();
                while (it.hasNext()) {
                    ComponentCallbacksC1470g componentCallbacksC1470g = it.next().f14917b;
                    if (componentCallbacksC1470g != null) {
                        componentCallbacksC1470g.mTransitioning = true;
                    }
                }
                zT = tVar.T(arrayList, arrayList2, null, -1, 0);
            }
            if (!tVar.f15164o.isEmpty() && arrayList.size() > 0) {
                arrayList2.get(arrayList.size() - 1).getClass();
                LinkedHashSet<ComponentCallbacksC1470g> linkedHashSet = new LinkedHashSet();
                Iterator<C1464a> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.addAll(t.G(it2.next()));
                }
                for (m mVar : tVar.f15164o) {
                    for (ComponentCallbacksC1470g componentCallbacksC1470g2 : linkedHashSet) {
                        mVar.getClass();
                    }
                }
            }
            return zT;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.r] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.fragment.app.r] */
    public t() {
        final int i10 = 0;
        this.f15167r = new D0.a(this) { // from class: androidx.fragment.app.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f15125b;

            {
                this.f15125b = this;
            }

            @Override // D0.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        t tVar = this.f15125b;
                        if (tVar.M()) {
                            tVar.i(false, configuration);
                        }
                        break;
                    default:
                        p238p0.I i11 = (p238p0.I) obj;
                        t tVar2 = this.f15125b;
                        if (tVar2.M()) {
                            tVar2.s(i11.f34217a, false);
                        }
                        break;
                }
            }
        };
        final int i11 = 1;
        this.f15169t = new C0909o(this, i11);
        this.f15170u = new D0.a(this) { // from class: androidx.fragment.app.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f15125b;

            {
                this.f15125b = this;
            }

            @Override // D0.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        t tVar = this.f15125b;
                        if (tVar.M()) {
                            tVar.i(false, configuration);
                        }
                        break;
                    default:
                        p238p0.I i12 = (p238p0.I) obj;
                        t tVar2 = this.f15125b;
                        if (tVar2.M()) {
                            tVar2.s(i12.f34217a, false);
                        }
                        break;
                }
            }
        };
    }

    public static HashSet G(@NonNull C1464a c1464a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c1464a.f14900a.size(); i10++) {
            ComponentCallbacksC1470g componentCallbacksC1470g = c1464a.f14900a.get(i10).f14917b;
            if (componentCallbacksC1470g != null && c1464a.f14906g) {
                hashSet.add(componentCallbacksC1470g);
            }
        }
        return hashSet;
    }

    public static boolean L(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (!componentCallbacksC1470g.mHasMenu || !componentCallbacksC1470g.mMenuVisible) {
            boolean zL = false;
            for (ComponentCallbacksC1470g componentCallbacksC1470g2 : componentCallbacksC1470g.mChildFragmentManager.f15152c.e()) {
                if (componentCallbacksC1470g2 != null) {
                    zL = L(componentCallbacksC1470g2);
                }
                if (zL) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean N(ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (componentCallbacksC1470g == null) {
            return true;
        }
        t tVar = componentCallbacksC1470g.mFragmentManager;
        return componentCallbacksC1470g.equals(tVar.f15133A) && N(tVar.f15175z);
    }

    public static void d0(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + componentCallbacksC1470g);
        }
        if (componentCallbacksC1470g.mHidden) {
            componentCallbacksC1470g.mHidden = false;
            componentCallbacksC1470g.mHiddenChanged = !componentCallbacksC1470g.mHiddenChanged;
        }
    }

    public final boolean A(boolean z10) {
        boolean zA;
        C1464a c1464a;
        z(z10);
        if (!this.f15158i && (c1464a = this.f15157h) != null) {
            c1464a.f14985r = false;
            c1464a.e();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f15157h + " as part of execPendingActions for actions " + this.f15150a);
            }
            this.f15157h.f(false, false);
            this.f15150a.add(0, this.f15157h);
            Iterator<B.a> it = this.f15157h.f14900a.iterator();
            while (it.hasNext()) {
                ComponentCallbacksC1470g componentCallbacksC1470g = it.next().f14917b;
                if (componentCallbacksC1470g != null) {
                    componentCallbacksC1470g.mTransitioning = false;
                }
            }
            this.f15157h = null;
        }
        boolean z11 = false;
        while (true) {
            ArrayList<C1464a> arrayList = this.f15145M;
            ArrayList<Boolean> arrayList2 = this.f15146N;
            synchronized (this.f15150a) {
                if (this.f15150a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f15150a.size();
                        zA = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            zA |= this.f15150a.get(i10).a(arrayList, arrayList2);
                        }
                        this.f15150a.clear();
                        this.f15173x.f15115c.removeCallbacks(this.f15149Q);
                    } catch (Throwable th) {
                        this.f15150a.clear();
                        this.f15173x.f15115c.removeCallbacks(this.f15149Q);
                        throw th;
                    }
                }
            }
            if (!zA) {
                g0();
                v();
                this.f15152c.f14897b.values().removeAll(Collections.singleton(null));
                return z11;
            }
            z11 = true;
            this.f15151b = true;
            try {
                V(this.f15145M, this.f15146N);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    public final void B(@NonNull C1464a c1464a, boolean z10) {
        if (z10 && (this.f15173x == null || this.f15143K)) {
            return;
        }
        z(z10);
        C1464a c1464a2 = this.f15157h;
        if (c1464a2 != null) {
            c1464a2.f14985r = false;
            c1464a2.e();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f15157h + " as part of execSingleAction for action " + c1464a);
            }
            this.f15157h.f(false, false);
            this.f15157h.a(this.f15145M, this.f15146N);
            Iterator<B.a> it = this.f15157h.f14900a.iterator();
            while (it.hasNext()) {
                ComponentCallbacksC1470g componentCallbacksC1470g = it.next().f14917b;
                if (componentCallbacksC1470g != null) {
                    componentCallbacksC1470g.mTransitioning = false;
                }
            }
            this.f15157h = null;
        }
        c1464a.a(this.f15145M, this.f15146N);
        this.f15151b = true;
        try {
            V(this.f15145M, this.f15146N);
            d();
            g0();
            v();
            this.f15152c.f14897b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x021f A[PHI: r14
      0x021f: PHI (r14v9 int) = (r14v8 int), (r14v10 int) binds: [B:103:0x020f, B:108:0x021b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x015f  */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    public final void C(int i10, int i11, @NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        A a10;
        A a11;
        int i12;
        ?? r10;
        ArrayList arrayList3 = arrayList;
        boolean z10 = ((C1464a) arrayList3.get(i10)).f14914o;
        ArrayList<ComponentCallbacksC1470g> arrayList4 = this.f15147O;
        if (arrayList4 == null) {
            this.f15147O = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        ArrayList<ComponentCallbacksC1470g> arrayList5 = this.f15147O;
        A a12 = this.f15152c;
        arrayList5.addAll(a12.f());
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15133A;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int i14 = 1;
            if (i13 >= i11) {
                A a13 = a12;
                this.f15147O.clear();
                if (!z10 && this.f15172w >= 1) {
                    for (int i15 = i10; i15 < i11; i15++) {
                        Iterator<B.a> it = ((C1464a) arrayList.get(i15)).f14900a.iterator();
                        while (it.hasNext()) {
                            ComponentCallbacksC1470g componentCallbacksC1470g2 = it.next().f14917b;
                            if (componentCallbacksC1470g2 == null || componentCallbacksC1470g2.mFragmentManager == null) {
                                a10 = a13;
                            } else {
                                a10 = a13;
                                a10.g(g(componentCallbacksC1470g2));
                            }
                            a13 = a10;
                        }
                    }
                }
                for (int i16 = i10; i16 < i11; i16++) {
                    C1464a c1464a = (C1464a) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                        c1464a.d(-1);
                        ArrayList<B.a> arrayList6 = c1464a.f14900a;
                        boolean z12 = true;
                        for (int size = arrayList6.size() - 1; size >= 0; size--) {
                            B.a aVar = arrayList6.get(size);
                            ComponentCallbacksC1470g componentCallbacksC1470g3 = aVar.f14917b;
                            if (componentCallbacksC1470g3 != null) {
                                componentCallbacksC1470g3.mBeingSaved = false;
                                componentCallbacksC1470g3.setPopDirection(z12);
                                int i17 = c1464a.f14905f;
                                int i18 = 8194;
                                int i19 = 4097;
                                if (i17 != 4097) {
                                    if (i17 != 8194) {
                                        i18 = 4100;
                                        i19 = 8197;
                                        if (i17 != 8197) {
                                            if (i17 == 4099) {
                                                i18 = 4099;
                                            } else if (i17 != 4100) {
                                                i18 = 0;
                                            } else {
                                                i18 = i19;
                                            }
                                        }
                                    } else {
                                        i18 = i19;
                                    }
                                }
                                componentCallbacksC1470g3.setNextTransition(i18);
                                componentCallbacksC1470g3.setSharedElementNames(c1464a.f14913n, c1464a.f14912m);
                            }
                            int i20 = aVar.f14916a;
                            t tVar = c1464a.f14984q;
                            switch (i20) {
                                case 1:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    z12 = true;
                                    tVar.Z(componentCallbacksC1470g3, true);
                                    tVar.U(componentCallbacksC1470g3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f14916a);
                                case 3:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    tVar.a(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 4:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    tVar.getClass();
                                    d0(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 5:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    tVar.Z(componentCallbacksC1470g3, true);
                                    tVar.K(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 6:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    tVar.c(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 7:
                                    componentCallbacksC1470g3.setAnimations(aVar.f14919d, aVar.f14920e, aVar.f14921f, aVar.f14922g);
                                    tVar.Z(componentCallbacksC1470g3, true);
                                    tVar.h(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 8:
                                    tVar.b0(null);
                                    z12 = true;
                                    break;
                                case 9:
                                    tVar.b0(componentCallbacksC1470g3);
                                    z12 = true;
                                    break;
                                case 10:
                                    aVar.f14924i = componentCallbacksC1470g3.mMaxState;
                                    tVar.a0(componentCallbacksC1470g3, aVar.f14923h);
                                    z12 = true;
                                    break;
                            }
                        }
                    } else {
                        c1464a.d(1);
                        ArrayList<B.a> arrayList7 = c1464a.f14900a;
                        int size2 = arrayList7.size();
                        int i21 = 0;
                        while (i21 < size2) {
                            B.a aVar2 = arrayList7.get(i21);
                            ComponentCallbacksC1470g componentCallbacksC1470g4 = aVar2.f14917b;
                            if (componentCallbacksC1470g4 != null) {
                                componentCallbacksC1470g4.mBeingSaved = false;
                                componentCallbacksC1470g4.setPopDirection(false);
                                componentCallbacksC1470g4.setNextTransition(c1464a.f14905f);
                                componentCallbacksC1470g4.setSharedElementNames(c1464a.f14912m, c1464a.f14913n);
                            }
                            int i22 = aVar2.f14916a;
                            t tVar2 = c1464a.f14984q;
                            switch (i22) {
                                case 1:
                                    arrayList7 = arrayList7;
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.Z(componentCallbacksC1470g4, false);
                                    tVar2.a(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar2.f14916a);
                                case 3:
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.U(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 4:
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.K(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 5:
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.Z(componentCallbacksC1470g4, false);
                                    d0(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 6:
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.h(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 7:
                                    componentCallbacksC1470g4.setAnimations(aVar2.f14919d, aVar2.f14920e, aVar2.f14921f, aVar2.f14922g);
                                    tVar2.Z(componentCallbacksC1470g4, false);
                                    tVar2.c(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 8:
                                    tVar2.b0(componentCallbacksC1470g4);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 9:
                                    tVar2.b0(null);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                                case 10:
                                    aVar2.f14923h = componentCallbacksC1470g4.mMaxState;
                                    tVar2.a0(componentCallbacksC1470g4, aVar2.f14924i);
                                    i21++;
                                    arrayList7 = arrayList7;
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
                ArrayList<m> arrayList8 = this.f15164o;
                if (z11 && !arrayList8.isEmpty()) {
                    LinkedHashSet<ComponentCallbacksC1470g> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(G((C1464a) it2.next()));
                    }
                    if (this.f15157h == null) {
                        for (m mVar : arrayList8) {
                            for (ComponentCallbacksC1470g componentCallbacksC1470g5 : linkedHashSet) {
                                mVar.getClass();
                            }
                        }
                        for (m mVar2 : arrayList8) {
                            for (ComponentCallbacksC1470g componentCallbacksC1470g6 : linkedHashSet) {
                                mVar2.getClass();
                            }
                        }
                    }
                }
                for (int i23 = i10; i23 < i11; i23++) {
                    C1464a c1464a2 = (C1464a) arrayList.get(i23);
                    if (zBooleanValue) {
                        for (int size3 = c1464a2.f14900a.size() - 1; size3 >= 0; size3--) {
                            ComponentCallbacksC1470g componentCallbacksC1470g7 = c1464a2.f14900a.get(size3).f14917b;
                            if (componentCallbacksC1470g7 != null) {
                                g(componentCallbacksC1470g7).k();
                            }
                        }
                    } else {
                        Iterator<B.a> it3 = c1464a2.f14900a.iterator();
                        while (it3.hasNext()) {
                            ComponentCallbacksC1470g componentCallbacksC1470g8 = it3.next().f14917b;
                            if (componentCallbacksC1470g8 != null) {
                                g(componentCallbacksC1470g8).k();
                            }
                        }
                    }
                }
                P(this.f15172w, true);
                int i24 = i10;
                for (SpecialEffectsController specialEffectsController : f(arrayList, i24, i11)) {
                    specialEffectsController.f14965e = zBooleanValue;
                    specialEffectsController.o();
                    specialEffectsController.i();
                }
                while (i24 < i11) {
                    C1464a c1464a3 = (C1464a) arrayList.get(i24);
                    if (((Boolean) arrayList2.get(i24)).booleanValue() && c1464a3.f14986s >= 0) {
                        c1464a3.f14986s = -1;
                    }
                    if (c1464a3.f14915p != null) {
                        for (int i25 = 0; i25 < c1464a3.f14915p.size(); i25++) {
                            c1464a3.f14915p.get(i25).run();
                        }
                        c1464a3.f14915p = null;
                    }
                    i24++;
                }
                if (z11) {
                    for (int i26 = 0; i26 < arrayList8.size(); i26++) {
                        arrayList8.get(i26).a();
                    }
                    return;
                }
                return;
            }
            C1464a c1464a4 = (C1464a) arrayList3.get(i13);
            if (((Boolean) arrayList2.get(i13)).booleanValue()) {
                a11 = a12;
                int i27 = 1;
                ArrayList<ComponentCallbacksC1470g> arrayList9 = this.f15147O;
                ArrayList<B.a> arrayList10 = c1464a4.f14900a;
                int size4 = arrayList10.size() - 1;
                while (size4 >= 0) {
                    B.a aVar3 = arrayList10.get(size4);
                    int i28 = aVar3.f14916a;
                    if (i28 != i27) {
                        if (i28 != 3) {
                            switch (i28) {
                                case 6:
                                    arrayList9.add(aVar3.f14917b);
                                    break;
                                case 8:
                                    componentCallbacksC1470g = null;
                                    break;
                                case 9:
                                    componentCallbacksC1470g = aVar3.f14917b;
                                    break;
                                case 10:
                                    aVar3.f14924i = aVar3.f14923h;
                                    break;
                            }
                        } else {
                            arrayList9.add(aVar3.f14917b);
                        }
                        size4--;
                        i27 = 1;
                    }
                    arrayList9.remove(aVar3.f14917b);
                    size4--;
                    i27 = 1;
                }
            } else {
                ArrayList<ComponentCallbacksC1470g> arrayList11 = this.f15147O;
                int i29 = 0;
                while (true) {
                    ArrayList<B.a> arrayList12 = c1464a4.f14900a;
                    if (i29 < arrayList12.size()) {
                        B.a aVar4 = arrayList12.get(i29);
                        int i30 = aVar4.f14916a;
                        if (i30 != i14) {
                            if (i30 != 2) {
                                if (i30 == 3 || i30 == 6) {
                                    arrayList11.remove(aVar4.f14917b);
                                    ComponentCallbacksC1470g componentCallbacksC1470g9 = aVar4.f14917b;
                                    if (componentCallbacksC1470g9 == componentCallbacksC1470g) {
                                        arrayList12.add(i29, new B.a(9, componentCallbacksC1470g9));
                                        i29++;
                                        a12 = a12;
                                        i12 = 1;
                                        componentCallbacksC1470g = null;
                                    }
                                } else if (i30 == 7) {
                                    i12 = 1;
                                } else if (i30 == 8) {
                                    arrayList12.add(i29, new B.a(9, componentCallbacksC1470g, true));
                                    aVar4.f14918c = true;
                                    i29++;
                                    componentCallbacksC1470g = aVar4.f14917b;
                                }
                                a12 = a12;
                                i12 = 1;
                            } else {
                                ComponentCallbacksC1470g componentCallbacksC1470g10 = aVar4.f14917b;
                                int i31 = componentCallbacksC1470g10.mContainerId;
                                int size5 = arrayList11.size() - 1;
                                boolean z13 = false;
                                while (size5 >= 0) {
                                    A a14 = a12;
                                    ComponentCallbacksC1470g componentCallbacksC1470g11 = arrayList11.get(size5);
                                    if (componentCallbacksC1470g11.mContainerId != i31) {
                                        i31 = i31;
                                    } else if (componentCallbacksC1470g11 == componentCallbacksC1470g10) {
                                        i31 = i31;
                                        z13 = true;
                                    } else {
                                        if (componentCallbacksC1470g11 == componentCallbacksC1470g) {
                                            arrayList12.add(i29, new B.a(9, componentCallbacksC1470g11, true));
                                            i29++;
                                            r10 = 1;
                                            componentCallbacksC1470g = null;
                                        } else {
                                            r10 = 1;
                                        }
                                        B.a aVar5 = new B.a(3, componentCallbacksC1470g11, (boolean) r10);
                                        aVar5.f14919d = aVar4.f14919d;
                                        aVar5.f14921f = aVar4.f14921f;
                                        aVar5.f14920e = aVar4.f14920e;
                                        aVar5.f14922g = aVar4.f14922g;
                                        arrayList12.add(i29, aVar5);
                                        arrayList11.remove(componentCallbacksC1470g11);
                                        i29 += r10;
                                        componentCallbacksC1470g = componentCallbacksC1470g;
                                    }
                                    size5--;
                                    i31 = i31;
                                    a12 = a14;
                                }
                                a12 = a12;
                                i12 = 1;
                                if (z13) {
                                    arrayList12.remove(i29);
                                    i29--;
                                } else {
                                    aVar4.f14916a = 1;
                                    aVar4.f14918c = true;
                                    arrayList11.add(componentCallbacksC1470g10);
                                }
                            }
                            i29 += i12;
                            i14 = i12;
                            a12 = a12;
                        } else {
                            i12 = i14;
                        }
                        arrayList11.add(aVar4.f14917b);
                        i29 += i12;
                        i14 = i12;
                        a12 = a12;
                    } else {
                        a11 = a12;
                    }
                }
            }
            z11 = z11 || c1464a4.f14906g;
            i13++;
            arrayList3 = arrayList;
            a12 = a11;
        }
    }

    public final ComponentCallbacksC1470g D(int i10) {
        A a10 = this.f15152c;
        ArrayList<ComponentCallbacksC1470g> arrayList = a10.f14896a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC1470g componentCallbacksC1470g = arrayList.get(size);
            if (componentCallbacksC1470g != null && componentCallbacksC1470g.mFragmentId == i10) {
                return componentCallbacksC1470g;
            }
        }
        for (z zVar : a10.f14897b.values()) {
            if (zVar != null) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
                if (componentCallbacksC1470g2.mFragmentId == i10) {
                    return componentCallbacksC1470g2;
                }
            }
        }
        return null;
    }

    public final ComponentCallbacksC1470g E(String str) {
        A a10 = this.f15152c;
        ArrayList<ComponentCallbacksC1470g> arrayList = a10.f14896a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC1470g componentCallbacksC1470g = arrayList.get(size);
            if (componentCallbacksC1470g != null && str.equals(componentCallbacksC1470g.mTag)) {
                return componentCallbacksC1470g;
            }
        }
        for (z zVar : a10.f14897b.values()) {
            if (zVar != null) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
                if (str.equals(componentCallbacksC1470g2.mTag)) {
                    return componentCallbacksC1470g2;
                }
            }
        }
        return null;
    }

    public final void F() {
        for (SpecialEffectsController specialEffectsController : e()) {
            if (specialEffectsController.f14966f) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                specialEffectsController.f14966f = false;
                specialEffectsController.i();
            }
        }
    }

    public final ViewGroup H(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        ViewGroup viewGroup = componentCallbacksC1470g.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC1470g.mContainerId > 0 && this.f15174y.c()) {
            View viewB = this.f15174y.b(componentCallbacksC1470g.mContainerId);
            if (viewB instanceof ViewGroup) {
                return (ViewGroup) viewB;
            }
        }
        return null;
    }

    @NonNull
    public final C1477n I() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15175z;
        return componentCallbacksC1470g != null ? componentCallbacksC1470g.mFragmentManager.I() : this.f15134B;
    }

    @NonNull
    public final M J() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15175z;
        return componentCallbacksC1470g != null ? componentCallbacksC1470g.mFragmentManager.J() : this.f15135C;
    }

    public final void K(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + componentCallbacksC1470g);
        }
        if (componentCallbacksC1470g.mHidden) {
            return;
        }
        componentCallbacksC1470g.mHidden = true;
        componentCallbacksC1470g.mHiddenChanged = true ^ componentCallbacksC1470g.mHiddenChanged;
        c0(componentCallbacksC1470g);
    }

    public final boolean M() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15175z;
        if (componentCallbacksC1470g == null) {
            return true;
        }
        return componentCallbacksC1470g.isAdded() && this.f15175z.getParentFragmentManager().M();
    }

    public final boolean O() {
        return this.f15141I || this.f15142J;
    }

    public final void P(int i10, boolean z10) {
        HashMap<String, z> map;
        androidx.fragment.app.o<?> oVar;
        if (this.f15173x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f15172w) {
            this.f15172w = i10;
            A a10 = this.f15152c;
            Iterator<ComponentCallbacksC1470g> it = a10.f14896a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = a10.f14897b;
                if (!zHasNext) {
                    break;
                }
                z zVar = map.get(it.next().mWho);
                if (zVar != null) {
                    zVar.k();
                }
            }
            for (z zVar2 : map.values()) {
                if (zVar2 != null) {
                    zVar2.k();
                    ComponentCallbacksC1470g componentCallbacksC1470g = zVar2.f15223c;
                    if (componentCallbacksC1470g.mRemoving && !componentCallbacksC1470g.isInBackStack()) {
                        if (componentCallbacksC1470g.mBeingSaved && !a10.f14898c.containsKey(componentCallbacksC1470g.mWho)) {
                            a10.i(zVar2.n(), componentCallbacksC1470g.mWho);
                        }
                        a10.h(zVar2);
                    }
                }
            }
            e0();
            if (this.f15140H && (oVar = this.f15173x) != null && this.f15172w == 7) {
                oVar.h();
                this.f15140H = false;
            }
        }
    }

    public final void Q() {
        if (this.f15173x == null) {
            return;
        }
        this.f15141I = false;
        this.f15142J = false;
        this.f15148P.f15205g = false;
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.noteStateNotSaved();
            }
        }
    }

    public final boolean R() {
        return S(-1, 0);
    }

    public final boolean S(int i10, int i11) {
        A(false);
        z(true);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15133A;
        if (componentCallbacksC1470g != null && i10 < 0 && componentCallbacksC1470g.getChildFragmentManager().R()) {
            return true;
        }
        boolean zT = T(this.f15145M, this.f15146N, null, i10, i11);
        if (zT) {
            this.f15151b = true;
            try {
                V(this.f15145M, this.f15146N);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        g0();
        v();
        this.f15152c.f14897b.values().removeAll(Collections.singleton(null));
        return zT;
    }

    public final boolean T(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        boolean z10 = (i11 & 1) != 0;
        int size = -1;
        if (!this.f15153d.isEmpty()) {
            if (str != null || i10 >= 0) {
                int size2 = this.f15153d.size() - 1;
                while (size2 >= 0) {
                    C1464a c1464a = this.f15153d.get(size2);
                    if ((str != null && str.equals(c1464a.f14907h)) || (i10 >= 0 && i10 == c1464a.f14986s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 >= 0) {
                    if (z10) {
                        while (size2 > 0) {
                            C1464a c1464a2 = this.f15153d.get(size2 - 1);
                            if ((str == null || !str.equals(c1464a2.f14907h)) && (i10 < 0 || i10 != c1464a2.f14986s)) {
                                break;
                            }
                            size2--;
                        }
                    } else if (size2 != this.f15153d.size() - 1) {
                        size2++;
                    }
                    size = size2;
                } else {
                    size = size2;
                }
            } else {
                size = z10 ? 0 : this.f15153d.size() - 1;
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f15153d.size() - 1; size3 >= size; size3--) {
            arrayList.add(this.f15153d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void U(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + componentCallbacksC1470g + " nesting=" + componentCallbacksC1470g.mBackStackNesting);
        }
        boolean zIsInBackStack = componentCallbacksC1470g.isInBackStack();
        if (componentCallbacksC1470g.mDetached && zIsInBackStack) {
            return;
        }
        A a10 = this.f15152c;
        synchronized (a10.f14896a) {
            a10.f14896a.remove(componentCallbacksC1470g);
        }
        componentCallbacksC1470g.mAdded = false;
        if (L(componentCallbacksC1470g)) {
            this.f15140H = true;
        }
        componentCallbacksC1470g.mRemoving = true;
        c0(componentCallbacksC1470g);
    }

    public final void V(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f14914o) {
                if (i11 != i10) {
                    C(i11, i10, arrayList, arrayList2);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f14914o) {
                        i11++;
                    }
                }
                C(i10, i11, arrayList, arrayList2);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            C(i11, size, arrayList, arrayList2);
        }
    }

    public final void W(Bundle bundle) {
        int i10;
        q qVar;
        int i11;
        z zVar;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f15173x.f15114b.getClassLoader());
                this.f15162m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f15173x.f15114b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        A a10 = this.f15152c;
        HashMap<String, Bundle> map2 = a10.f14898c;
        map2.clear();
        map2.putAll(map);
        v vVar = (v) bundle.getParcelable("state");
        if (vVar == null) {
            return;
        }
        HashMap<String, z> map3 = a10.f14897b;
        map3.clear();
        Iterator<String> it = vVar.f15191a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i10 = 2;
            qVar = this.f15165p;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = a10.i(null, it.next());
            if (bundleI != null) {
                ComponentCallbacksC1470g componentCallbacksC1470g = this.f15148P.f15200b.get(((y) bundleI.getParcelable("state")).f15207b);
                if (componentCallbacksC1470g != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + componentCallbacksC1470g);
                    }
                    zVar = new z(qVar, a10, componentCallbacksC1470g, bundleI);
                } else {
                    zVar = new z(this.f15165p, this.f15152c, this.f15173x.f15114b.getClassLoader(), I(), bundleI);
                }
                ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
                componentCallbacksC1470g2.mSavedFragmentState = bundleI;
                componentCallbacksC1470g2.mFragmentManager = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + componentCallbacksC1470g2.mWho + "): " + componentCallbacksC1470g2);
                }
                zVar.l(this.f15173x.f15114b.getClassLoader());
                a10.g(zVar);
                zVar.f15225e = this.f15172w;
            }
        }
        w wVar = this.f15148P;
        wVar.getClass();
        for (ComponentCallbacksC1470g componentCallbacksC1470g3 : new ArrayList(wVar.f15200b.values())) {
            if (map3.get(componentCallbacksC1470g3.mWho) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + componentCallbacksC1470g3 + " that was not found in the set of active Fragments " + vVar.f15191a);
                }
                this.f15148P.h(componentCallbacksC1470g3);
                componentCallbacksC1470g3.mFragmentManager = this;
                z zVar2 = new z(qVar, a10, componentCallbacksC1470g3);
                zVar2.f15225e = 1;
                zVar2.k();
                componentCallbacksC1470g3.mRemoving = true;
                zVar2.k();
            }
        }
        ArrayList<String> arrayList = vVar.f15192b;
        a10.f14896a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                ComponentCallbacksC1470g componentCallbacksC1470gB = a10.b(str3);
                if (componentCallbacksC1470gB == null) {
                    throw new IllegalStateException(android.support.v4.media.session.c.k("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + componentCallbacksC1470gB);
                }
                a10.a(componentCallbacksC1470gB);
            }
        }
        if (vVar.f15193c != null) {
            this.f15153d = new ArrayList<>(vVar.f15193c.length);
            int i12 = 0;
            while (true) {
                C1465b[] c1465bArr = vVar.f15193c;
                if (i12 >= c1465bArr.length) {
                    break;
                }
                C1465b c1465b = c1465bArr[i12];
                c1465b.getClass();
                C1464a c1464a = new C1464a(this);
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    int[] iArr = c1465b.f14987a;
                    if (i13 >= iArr.length) {
                        break;
                    }
                    B.a aVar = new B.a();
                    int i15 = i13 + 1;
                    aVar.f14916a = iArr[i13];
                    if (Log.isLoggable("FragmentManager", i10)) {
                        Log.v("FragmentManager", "Instantiate " + c1464a + " op #" + i14 + " base fragment #" + iArr[i15]);
                    }
                    aVar.f14923h = Lifecycle.State.values()[c1465b.f14989c[i14]];
                    aVar.f14924i = Lifecycle.State.values()[c1465b.f14990d[i14]];
                    int i16 = i13 + 2;
                    aVar.f14918c = iArr[i15] != 0;
                    int i17 = iArr[i16];
                    aVar.f14919d = i17;
                    int i18 = iArr[i13 + 3];
                    aVar.f14920e = i18;
                    int i19 = i13 + 5;
                    int i20 = iArr[i13 + 4];
                    aVar.f14921f = i20;
                    i13 += 6;
                    int i21 = iArr[i19];
                    aVar.f14922g = i21;
                    c1464a.f14901b = i17;
                    c1464a.f14902c = i18;
                    c1464a.f14903d = i20;
                    c1464a.f14904e = i21;
                    c1464a.b(aVar);
                    i14++;
                    i10 = 2;
                }
                c1464a.f14905f = c1465b.f14991e;
                c1464a.f14907h = c1465b.f14992f;
                c1464a.f14906g = true;
                c1464a.f14908i = c1465b.f14994h;
                c1464a.f14909j = c1465b.f14995i;
                c1464a.f14910k = c1465b.f14996j;
                c1464a.f14911l = c1465b.f14997k;
                c1464a.f14912m = c1465b.f14998l;
                c1464a.f14913n = c1465b.f14999m;
                c1464a.f14914o = c1465b.f15000n;
                c1464a.f14986s = c1465b.f14993g;
                int i22 = 0;
                while (true) {
                    ArrayList<String> arrayList2 = c1465b.f14988b;
                    if (i22 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = arrayList2.get(i22);
                    if (str4 != null) {
                        c1464a.f14900a.get(i22).f14917b = a10.b(str4);
                    }
                    i22++;
                }
                c1464a.d(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sbK = E.z.k(i12, "restoreAllState: back stack #", " (index ");
                    sbK.append(c1464a.f14986s);
                    sbK.append("): ");
                    sbK.append(c1464a);
                    Log.v("FragmentManager", sbK.toString());
                    PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
                    c1464a.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.f15153d.add(c1464a);
                i12++;
                i10 = 2;
            }
            i11 = 0;
        } else {
            i11 = 0;
            this.f15153d = new ArrayList<>();
        }
        this.f15160k.set(vVar.f15194d);
        String str5 = vVar.f15195e;
        if (str5 != null) {
            ComponentCallbacksC1470g componentCallbacksC1470gB2 = a10.b(str5);
            this.f15133A = componentCallbacksC1470gB2;
            r(componentCallbacksC1470gB2);
        }
        ArrayList<String> arrayList3 = vVar.f15196f;
        if (arrayList3 != null) {
            for (int i23 = i11; i23 < arrayList3.size(); i23++) {
                this.f15161l.put(arrayList3.get(i23), vVar.f15197g.get(i23));
            }
        }
        this.f15139G = new ArrayDeque<>(vVar.f15198h);
    }

    @NonNull
    public final Bundle X() {
        C1465b[] c1465bArr;
        ArrayList<String> arrayList;
        Bundle bundle = new Bundle();
        F();
        x();
        A(true);
        this.f15141I = true;
        this.f15148P.f15205g = true;
        A a10 = this.f15152c;
        a10.getClass();
        HashMap<String, z> map = a10.f14897b;
        ArrayList<String> arrayList2 = new ArrayList<>(map.size());
        for (z zVar : map.values()) {
            if (zVar != null) {
                ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
                a10.i(zVar.n(), componentCallbacksC1470g.mWho);
                arrayList2.add(componentCallbacksC1470g.mWho);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + componentCallbacksC1470g + ": " + componentCallbacksC1470g.mSavedFragmentState);
                }
            }
        }
        HashMap<String, Bundle> map2 = this.f15152c.f14898c;
        if (!map2.isEmpty()) {
            A a11 = this.f15152c;
            synchronized (a11.f14896a) {
                try {
                    c1465bArr = null;
                    if (a11.f14896a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList<>(a11.f14896a.size());
                        for (ComponentCallbacksC1470g componentCallbacksC1470g2 : a11.f14896a) {
                            arrayList.add(componentCallbacksC1470g2.mWho);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + componentCallbacksC1470g2.mWho + "): " + componentCallbacksC1470g2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.f15153d.size();
            if (size > 0) {
                c1465bArr = new C1465b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c1465bArr[i10] = new C1465b(this.f15153d.get(i10));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sbK = E.z.k(i10, "saveAllState: adding back stack #", ": ");
                        sbK.append(this.f15153d.get(i10));
                        Log.v("FragmentManager", sbK.toString());
                    }
                }
            }
            v vVar = new v();
            vVar.f15191a = arrayList2;
            vVar.f15192b = arrayList;
            vVar.f15193c = c1465bArr;
            vVar.f15194d = this.f15160k.get();
            ComponentCallbacksC1470g componentCallbacksC1470g3 = this.f15133A;
            if (componentCallbacksC1470g3 != null) {
                vVar.f15195e = componentCallbacksC1470g3.mWho;
            }
            vVar.f15196f.addAll(this.f15161l.keySet());
            vVar.f15197g.addAll(this.f15161l.values());
            vVar.f15198h = new ArrayList<>(this.f15139G);
            bundle.putParcelable("state", vVar);
            for (String str : this.f15162m.keySet()) {
                bundle.putBundle(B.l.k("result_", str), this.f15162m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(B.l.k("fragment_", str2), map2.get(str2));
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public final void Y() {
        synchronized (this.f15150a) {
            try {
                if (this.f15150a.size() == 1) {
                    this.f15173x.f15115c.removeCallbacks(this.f15149Q);
                    this.f15173x.f15115c.post(this.f15149Q);
                    g0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, boolean z10) {
        ViewGroup viewGroupH = H(componentCallbacksC1470g);
        if (viewGroupH == null || !(viewGroupH instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupH).setDrawDisappearingViewsLast(!z10);
    }

    public final z a(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        String str = componentCallbacksC1470g.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.d(componentCallbacksC1470g, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + componentCallbacksC1470g);
        }
        z zVarG = g(componentCallbacksC1470g);
        componentCallbacksC1470g.mFragmentManager = this;
        A a10 = this.f15152c;
        a10.g(zVarG);
        if (!componentCallbacksC1470g.mDetached) {
            a10.a(componentCallbacksC1470g);
            componentCallbacksC1470g.mRemoving = false;
            if (componentCallbacksC1470g.mView == null) {
                componentCallbacksC1470g.mHiddenChanged = false;
            }
            if (L(componentCallbacksC1470g)) {
                this.f15140H = true;
            }
        }
        return zVarG;
    }

    public final void a0(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull Lifecycle.State state) {
        if (componentCallbacksC1470g.equals(this.f15152c.b(componentCallbacksC1470g.mWho)) && (componentCallbacksC1470g.mHost == null || componentCallbacksC1470g.mFragmentManager == this)) {
            componentCallbacksC1470g.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC1470g + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NonNull androidx.fragment.app.o<?> oVar, @NonNull AbstractC1475l abstractC1475l, ComponentCallbacksC1470g componentCallbacksC1470g) {
        String strH;
        InterfaceC1494q interfaceC1494q;
        int i10 = 0;
        if (this.f15173x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f15173x = oVar;
        this.f15174y = abstractC1475l;
        this.f15175z = componentCallbacksC1470g;
        CopyOnWriteArrayList<x> copyOnWriteArrayList = this.f15166q;
        if (componentCallbacksC1470g != null) {
            copyOnWriteArrayList.add(new g(this, componentCallbacksC1470g));
        } else if (oVar instanceof x) {
            copyOnWriteArrayList.add((x) oVar);
        }
        if (this.f15175z != null) {
            g0();
        }
        if (oVar instanceof p079f.t) {
            p079f.t tVar = (p079f.t) oVar;
            p079f.p f27149c = tVar.getF27149c();
            this.f15156g = f27149c;
            if (componentCallbacksC1470g != null) {
                interfaceC1494q = tVar;
                interfaceC1494q = componentCallbacksC1470g;
            }
            interfaceC1494q = tVar;
            f27149c.a(interfaceC1494q, this.f15159j);
        }
        if (componentCallbacksC1470g != null) {
            w wVar = componentCallbacksC1470g.mFragmentManager.f15148P;
            HashMap<String, w> map = wVar.f15201c;
            w wVar2 = map.get(componentCallbacksC1470g.mWho);
            if (wVar2 == null) {
                wVar2 = new w(wVar.f15203e);
                map.put(componentCallbacksC1470g.mWho, wVar2);
            }
            this.f15148P = wVar2;
        } else if (oVar instanceof W) {
            V viewModelStore = ((W) oVar).getViewModelStore();
            w.a aVar = w.f15199h;
            this.f15148P = (w) new U(viewModelStore, w.f15199h).a(w.class);
        } else {
            this.f15148P = new w(false);
        }
        this.f15148P.f15205g = O();
        this.f15152c.f14899d = this.f15148P;
        Object obj = this.f15173x;
        if ((obj instanceof p255q1.e) && componentCallbacksC1470g == null) {
            p255q1.c savedStateRegistry = ((p255q1.e) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new s(this, i10));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                W(bundleA);
            }
        }
        Object obj2 = this.f15173x;
        if (obj2 instanceof p110h.i) {
            p110h.e activityResultRegistry = ((p110h.i) obj2).getActivityResultRegistry();
            if (componentCallbacksC1470g != null) {
                strH = p246p8.a.h(componentCallbacksC1470g.mWho, ":", new StringBuilder());
            } else {
                strH = "";
            }
            String strK = B.l.k("FragmentManager:", strH);
            this.f15136D = activityResultRegistry.d(androidx.camera.camera2.pipe.internal.j.l(strK, "StartActivityForResult"), new p126i.d(), new h());
            this.f15137E = activityResultRegistry.d(androidx.camera.camera2.pipe.internal.j.l(strK, "StartIntentSenderForResult"), new j(), new i());
            this.f15138F = activityResultRegistry.d(androidx.camera.camera2.pipe.internal.j.l(strK, "RequestPermissions"), new p126i.b(), new a());
        }
        Object obj3 = this.f15173x;
        if (obj3 instanceof p270r0.d) {
            ((p270r0.d) obj3).addOnConfigurationChangedListener(this.f15167r);
        }
        Object obj4 = this.f15173x;
        if (obj4 instanceof p270r0.e) {
            ((p270r0.e) obj4).addOnTrimMemoryListener(this.f15168s);
        }
        Object obj5 = this.f15173x;
        if (obj5 instanceof p238p0.F) {
            ((p238p0.F) obj5).addOnMultiWindowModeChangedListener(this.f15169t);
        }
        Object obj6 = this.f15173x;
        if (obj6 instanceof p238p0.G) {
            ((p238p0.G) obj6).addOnPictureInPictureModeChangedListener(this.f15170u);
        }
        Object obj7 = this.f15173x;
        if ((obj7 instanceof InterfaceC0590k) && componentCallbacksC1470g == null) {
            ((InterfaceC0590k) obj7).addMenuProvider(this.f15171v);
        }
    }

    public final void b0(ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (componentCallbacksC1470g != null) {
            if (!componentCallbacksC1470g.equals(this.f15152c.b(componentCallbacksC1470g.mWho)) || (componentCallbacksC1470g.mHost != null && componentCallbacksC1470g.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + componentCallbacksC1470g + " is not an active fragment of FragmentManager " + this);
            }
        }
        ComponentCallbacksC1470g componentCallbacksC1470g2 = this.f15133A;
        this.f15133A = componentCallbacksC1470g;
        r(componentCallbacksC1470g2);
        r(this.f15133A);
    }

    public final void c(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + componentCallbacksC1470g);
        }
        if (componentCallbacksC1470g.mDetached) {
            componentCallbacksC1470g.mDetached = false;
            if (componentCallbacksC1470g.mAdded) {
                return;
            }
            this.f15152c.a(componentCallbacksC1470g);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + componentCallbacksC1470g);
            }
            if (L(componentCallbacksC1470g)) {
                this.f15140H = true;
            }
        }
    }

    public final void c0(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        ViewGroup viewGroupH = H(componentCallbacksC1470g);
        if (viewGroupH != null) {
            if (componentCallbacksC1470g.getPopExitAnim() + componentCallbacksC1470g.getPopEnterAnim() + componentCallbacksC1470g.getExitAnim() + componentCallbacksC1470g.getEnterAnim() > 0) {
                if (viewGroupH.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupH.setTag(R.id.visible_removing_fragment_view_tag, componentCallbacksC1470g);
                }
                ((ComponentCallbacksC1470g) viewGroupH.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(componentCallbacksC1470g.getPopDirection());
            }
        }
    }

    public final void d() {
        this.f15151b = false;
        this.f15146N.clear();
        this.f15145M.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f15152c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((z) it.next()).f15223c.mContainer;
            if (viewGroup != null) {
                M mJ = J();
                SpecialEffectsController.f14960g.getClass();
                hashSet.add(SpecialEffectsController.a.a(viewGroup, mJ));
            }
        }
        return hashSet;
    }

    public final void e0() {
        for (z zVar : this.f15152c.d()) {
            ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
            if (componentCallbacksC1470g.mDeferStart) {
                if (this.f15151b) {
                    this.f15144L = true;
                } else {
                    componentCallbacksC1470g.mDeferStart = false;
                    zVar.k();
                }
            }
        }
    }

    public final HashSet f(@NonNull ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<B.a> it = ((C1464a) arrayList.get(i10)).f14900a.iterator();
            while (it.hasNext()) {
                ComponentCallbacksC1470g componentCallbacksC1470g = it.next().f14917b;
                if (componentCallbacksC1470g != null && (viewGroup = componentCallbacksC1470g.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.m(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    public final void f0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
        androidx.fragment.app.o<?> oVar = this.f15173x;
        if (oVar != null) {
            try {
                oVar.d(printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            w("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    @NonNull
    public final z g(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        String str = componentCallbacksC1470g.mWho;
        A a10 = this.f15152c;
        z zVar = a10.f14897b.get(str);
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this.f15165p, a10, componentCallbacksC1470g);
        zVar2.l(this.f15173x.f15114b.getClassLoader());
        zVar2.f15225e = this.f15172w;
        return zVar2;
    }

    public final void g0() {
        synchronized (this.f15150a) {
            try {
                if (!this.f15150a.isEmpty()) {
                    this.f15159j.setEnabled(true);
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = this.f15153d.size() + (this.f15157h != null ? 1 : 0) > 0 && N(this.f15175z);
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.f15159j.setEnabled(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + componentCallbacksC1470g);
        }
        if (componentCallbacksC1470g.mDetached) {
            return;
        }
        componentCallbacksC1470g.mDetached = true;
        if (componentCallbacksC1470g.mAdded) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + componentCallbacksC1470g);
            }
            A a10 = this.f15152c;
            synchronized (a10.f14896a) {
                a10.f14896a.remove(componentCallbacksC1470g);
            }
            componentCallbacksC1470g.mAdded = false;
            if (L(componentCallbacksC1470g)) {
                this.f15140H = true;
            }
            c0(componentCallbacksC1470g);
        }
    }

    public final void i(boolean z10, @NonNull Configuration configuration) {
        if (z10 && (this.f15173x instanceof p270r0.d)) {
            f0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.performConfigurationChanged(configuration);
                if (z10) {
                    componentCallbacksC1470g.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final boolean j(@NonNull MenuItem menuItem) {
        if (this.f15172w < 1) {
            return false;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null && componentCallbacksC1470g.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f15172w < 1) {
            return false;
        }
        ArrayList<ComponentCallbacksC1470g> arrayList = null;
        boolean z10 = false;
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null && componentCallbacksC1470g.isMenuVisible() && componentCallbacksC1470g.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(componentCallbacksC1470g);
                z10 = true;
            }
        }
        if (this.f15154e != null) {
            for (int i10 = 0; i10 < this.f15154e.size(); i10++) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = this.f15154e.get(i10);
                if (arrayList == null || !arrayList.contains(componentCallbacksC1470g2)) {
                    componentCallbacksC1470g2.onDestroyOptionsMenu();
                }
            }
        }
        this.f15154e = arrayList;
        return z10;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.f15143K = true;
        A(true);
        x();
        androidx.fragment.app.o<?> oVar = this.f15173x;
        boolean z10 = oVar instanceof W;
        A a10 = this.f15152c;
        if (z10) {
            zIsChangingConfigurations = a10.f14899d.f15204f;
        } else {
            Context context = oVar.f15114b;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator<C1466c> it = this.f15161l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f15001a.iterator();
                while (it2.hasNext()) {
                    a10.f14899d.f(it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.f15173x;
        if (obj instanceof p270r0.e) {
            ((p270r0.e) obj).removeOnTrimMemoryListener(this.f15168s);
        }
        Object obj2 = this.f15173x;
        if (obj2 instanceof p270r0.d) {
            ((p270r0.d) obj2).removeOnConfigurationChangedListener(this.f15167r);
        }
        Object obj3 = this.f15173x;
        if (obj3 instanceof p238p0.F) {
            ((p238p0.F) obj3).removeOnMultiWindowModeChangedListener(this.f15169t);
        }
        Object obj4 = this.f15173x;
        if (obj4 instanceof p238p0.G) {
            ((p238p0.G) obj4).removeOnPictureInPictureModeChangedListener(this.f15170u);
        }
        Object obj5 = this.f15173x;
        if ((obj5 instanceof InterfaceC0590k) && this.f15175z == null) {
            ((InterfaceC0590k) obj5).removeMenuProvider(this.f15171v);
        }
        this.f15173x = null;
        this.f15174y = null;
        this.f15175z = null;
        if (this.f15156g != null) {
            this.f15159j.remove();
            this.f15156g = null;
        }
        p110h.h hVar = this.f15136D;
        if (hVar != null) {
            hVar.b();
            this.f15137E.b();
            this.f15138F.b();
        }
    }

    public final void m(boolean z10) {
        if (z10 && (this.f15173x instanceof p270r0.e)) {
            f0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.performLowMemory();
                if (z10) {
                    componentCallbacksC1470g.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void n(boolean z10, boolean z11) {
        if (z11 && (this.f15173x instanceof p238p0.F)) {
            f0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.performMultiWindowModeChanged(z10);
                if (z11) {
                    componentCallbacksC1470g.mChildFragmentManager.n(z10, true);
                }
            }
        }
    }

    public final void o() {
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.e()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.onHiddenChanged(componentCallbacksC1470g.isHidden());
                componentCallbacksC1470g.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(@NonNull MenuItem menuItem) {
        if (this.f15172w < 1) {
            return false;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null && componentCallbacksC1470g.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(@NonNull Menu menu) {
        if (this.f15172w < 1) {
            return;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (componentCallbacksC1470g != null) {
            if (componentCallbacksC1470g.equals(this.f15152c.b(componentCallbacksC1470g.mWho))) {
                componentCallbacksC1470g.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z10, boolean z11) {
        if (z11 && (this.f15173x instanceof p238p0.G)) {
            f0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                componentCallbacksC1470g.performPictureInPictureModeChanged(z10);
                if (z11) {
                    componentCallbacksC1470g.mChildFragmentManager.s(z10, true);
                }
            }
        }
    }

    public final boolean t(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f15172w < 1) {
            return false;
        }
        for (ComponentCallbacksC1470g componentCallbacksC1470g : this.f15152c.f()) {
            if (componentCallbacksC1470g != null && componentCallbacksC1470g.isMenuVisible() && componentCallbacksC1470g.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15175z;
        if (componentCallbacksC1470g != null) {
            sb2.append(componentCallbacksC1470g.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f15175z)));
            sb2.append("}");
        } else {
            androidx.fragment.app.o<?> oVar = this.f15173x;
            if (oVar != null) {
                sb2.append(oVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f15173x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(int i10) {
        try {
            this.f15151b = true;
            for (z zVar : this.f15152c.f14897b.values()) {
                if (zVar != null) {
                    zVar.f15225e = i10;
                }
            }
            P(i10, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).l();
            }
            this.f15151b = false;
            A(true);
        } catch (Throwable th) {
            this.f15151b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.f15144L) {
            this.f15144L = false;
            e0();
        }
    }

    public final void w(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        String strL = androidx.camera.camera2.pipe.internal.j.l(str, "    ");
        A a10 = this.f15152c;
        a10.getClass();
        String str2 = str + "    ";
        HashMap<String, z> map = a10.f14897b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (z zVar : map.values()) {
                printWriter.print(str);
                if (zVar != null) {
                    ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
                    printWriter.println(componentCallbacksC1470g);
                    componentCallbacksC1470g.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<ComponentCallbacksC1470g> arrayList = a10.f14896a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size2; i10++) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = arrayList.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC1470g2.toString());
            }
        }
        ArrayList<ComponentCallbacksC1470g> arrayList2 = this.f15154e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size; i11++) {
                ComponentCallbacksC1470g componentCallbacksC1470g3 = this.f15154e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC1470g3.toString());
            }
        }
        int size3 = this.f15153d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size3; i12++) {
                C1464a c1464a = this.f15153d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(c1464a.toString());
                c1464a.g(strL, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f15160k.get());
        synchronized (this.f15150a) {
            try {
                int size4 = this.f15150a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size4; i13++) {
                        Object obj = (n) this.f15150a.get(i13);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i13);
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
        printWriter.println(this.f15173x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f15174y);
        if (this.f15175z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f15175z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f15172w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f15141I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f15142J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f15143K);
        if (this.f15140H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f15140H);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).l();
        }
    }

    public final void y(@NonNull n nVar, boolean z10) {
        if (!z10) {
            if (this.f15173x == null) {
                if (!this.f15143K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (O()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f15150a) {
            try {
                if (this.f15173x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f15150a.add(nVar);
                    Y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z10) {
        if (this.f15151b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f15173x == null) {
            if (!this.f15143K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f15173x.f15115c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && O()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f15145M == null) {
            this.f15145M = new ArrayList<>();
            this.f15146N = new ArrayList<>();
        }
    }
}

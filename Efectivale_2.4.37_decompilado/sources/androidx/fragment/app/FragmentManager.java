package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.h0;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.e;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FragmentManager implements FragmentResultOwner {
    private static boolean S = false;
    private androidx.activity.result.a D;
    private androidx.activity.result.a E;
    private androidx.activity.result.a F;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList M;
    private ArrayList N;
    private ArrayList O;
    private e0 P;
    private FragmentStrictMode.b Q;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3425b;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f3427d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f3428e;

    /* renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f3430g;

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f3436m;

    /* renamed from: v, reason: collision with root package name */
    private v f3445v;

    /* renamed from: w, reason: collision with root package name */
    private s f3446w;

    /* renamed from: x, reason: collision with root package name */
    private Fragment f3447x;

    /* renamed from: y, reason: collision with root package name */
    Fragment f3448y;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f3424a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final g0 f3426c = new g0();

    /* renamed from: f, reason: collision with root package name */
    private final w f3429f = new w(this);

    /* renamed from: h, reason: collision with root package name */
    private final androidx.activity.j f3431h = new b(false);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f3432i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    private final Map f3433j = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    private final Map f3434k = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    private final Map f3435l = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final x f3437n = new x(this);

    /* renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f3438o = new CopyOnWriteArrayList();

    /* renamed from: p, reason: collision with root package name */
    private final Consumer f3439p = new Consumer() { // from class: androidx.fragment.app.y
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.e(FragmentManager.this, (Configuration) obj);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private final Consumer f3440q = new Consumer() { // from class: androidx.fragment.app.z
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.a(FragmentManager.this, (Integer) obj);
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private final Consumer f3441r = new Consumer() { // from class: androidx.fragment.app.a0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.d(FragmentManager.this, (androidx.core.app.g) obj);
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private final Consumer f3442s = new Consumer() { // from class: androidx.fragment.app.b0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.c(FragmentManager.this, (androidx.core.app.m) obj);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final MenuProvider f3443t = new c();

    /* renamed from: u, reason: collision with root package name */
    int f3444u = -1;

    /* renamed from: z, reason: collision with root package name */
    private u f3449z = null;
    private u A = new d();
    private SpecialEffectsControllerFactory B = null;
    private SpecialEffectsControllerFactory C = new e();
    ArrayDeque G = new ArrayDeque();
    private Runnable R = new f();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements LifecycleEventObserver {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3450b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ FragmentResultListener f3451e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.e f3452f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ FragmentManager f3453g;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
            Bundle bundle;
            if (aVar == e.a.ON_START && (bundle = (Bundle) this.f3453g.f3434k.get(this.f3450b)) != null) {
                this.f3451e.a(this.f3450b, bundle);
                this.f3453g.u(this.f3450b);
            }
            if (aVar == e.a.ON_DESTROY) {
                this.f3452f.c(this);
                this.f3453g.f3435l.remove(this.f3450b);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface BackStackEntry {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnBackStackChangedListener {
        void a(Fragment fragment, boolean z6);

        void b(Fragment fragment, boolean z6);

        void onBackStackChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OpGenerator {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ActivityResultCallback {
        a() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            int i6;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if (((Boolean) arrayList.get(i7)).booleanValue()) {
                    i6 = 0;
                } else {
                    i6 = -1;
                }
                iArr[i7] = i6;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfo.f3454b;
            int i8 = launchedFragmentInfo.f3455e;
            Fragment i9 = FragmentManager.this.f3426c.i(str);
            if (i9 == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            i9.onRequestPermissionsResult(i8, strArr, iArr);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.activity.j {
        b(boolean z6) {
            super(z6);
        }

        @Override // androidx.activity.j
        public void handleOnBackPressed() {
            FragmentManager.this.G0();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements MenuProvider {
        c() {
        }

        @Override // androidx.core.view.MenuProvider
        public boolean a(MenuItem menuItem) {
            return FragmentManager.this.L(menuItem);
        }

        @Override // androidx.core.view.MenuProvider
        public void b(Menu menu) {
            FragmentManager.this.M(menu);
        }

        @Override // androidx.core.view.MenuProvider
        public void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.E(menu, menuInflater);
        }

        @Override // androidx.core.view.MenuProvider
        public void d(Menu menu) {
            FragmentManager.this.Q(menu);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends u {
        d() {
        }

        @Override // androidx.fragment.app.u
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.x0().b(FragmentManager.this.x0().f(), str, null);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements SpecialEffectsControllerFactory {
        e() {
        }

        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        public p0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.i(viewGroup);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.c0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g implements FragmentOnAttachListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f3462b;

        g(Fragment fragment) {
            this.f3462b = fragment;
        }

        @Override // androidx.fragment.app.FragmentOnAttachListener
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f3462b.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h implements ActivityResultCallback {
        h() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollLast();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfo.f3454b;
            int i6 = launchedFragmentInfo.f3455e;
            Fragment i7 = FragmentManager.this.f3426c.i(str);
            if (i7 == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                return;
            }
            i7.onActivityResult(i6, activityResult.d(), activityResult.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class i implements ActivityResultCallback {
        i() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfo.f3454b;
            int i6 = launchedFragmentInfo.f3455e;
            Fragment i7 = FragmentManager.this.f3426c.i(str);
            if (i7 == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            i7.onActivityResult(i6, activityResult.d(), activityResult.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class j extends b.a {
        j() {
        }

        @Override // b.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a7 = intentSenderRequest.a();
            if (a7 != null && (bundleExtra = a7.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a7.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a7.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.Builder(intentSenderRequest.f()).b(null).c(intentSenderRequest.e(), intentSenderRequest.d()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.K0(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // b.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i6, Intent intent) {
            return new ActivityResult(i6, intent);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class l implements OpGenerator {

        /* renamed from: a, reason: collision with root package name */
        final String f3466a;

        /* renamed from: b, reason: collision with root package name */
        final int f3467b;

        /* renamed from: c, reason: collision with root package name */
        final int f3468c;

        l(String str, int i6, int i7) {
            this.f3466a = str;
            this.f3467b = i6;
            this.f3468c = i7;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f3448y;
            if (fragment != null && this.f3467b < 0 && this.f3466a == null && fragment.getChildFragmentManager().b1()) {
                return false;
            }
            return FragmentManager.this.e1(arrayList, arrayList2, this.f3466a, this.f3467b, this.f3468c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Fragment E0(View view) {
        Object tag = view.getTag(u.b.f15227a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean K0(int i6) {
        if (!S && !Log.isLoggable("FragmentManager", i6)) {
            return false;
        }
        return true;
    }

    private boolean L0(Fragment fragment) {
        if ((fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.q()) {
            return true;
        }
        return false;
    }

    private boolean M0() {
        Fragment fragment = this.f3447x;
        if (fragment == null) {
            return true;
        }
        if (fragment.isAdded() && this.f3447x.getParentFragmentManager().M0()) {
            return true;
        }
        return false;
    }

    private void N(Fragment fragment) {
        if (fragment != null && fragment.equals(h0(fragment.mWho))) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    private void U(int i6) {
        try {
            this.f3425b = true;
            this.f3426c.d(i6);
            V0(i6, false);
            Iterator it = v().iterator();
            while (it.hasNext()) {
                ((p0) it.next()).n();
            }
            this.f3425b = false;
            c0(true);
        } catch (Throwable th) {
            this.f3425b = false;
            throw th;
        }
    }

    private void X() {
        if (this.L) {
            this.L = false;
            t1();
        }
    }

    private void Z() {
        Iterator it = v().iterator();
        while (it.hasNext()) {
            ((p0) it.next()).n();
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.M0() && num.intValue() == 80) {
            fragmentManager.H(false);
        }
    }

    private void b0(boolean z6) {
        if (!this.f3425b) {
            if (this.f3445v == null) {
                if (this.K) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.f3445v.g().getLooper()) {
                if (!z6) {
                    r();
                }
                if (this.M == null) {
                    this.M = new ArrayList();
                    this.N = new ArrayList();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, androidx.core.app.m mVar) {
        if (fragmentManager.M0()) {
            fragmentManager.P(mVar.a(), false);
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.g gVar) {
        if (fragmentManager.M0()) {
            fragmentManager.I(gVar.a(), false);
        }
    }

    private boolean d1(String str, int i6, int i7) {
        c0(false);
        b0(true);
        Fragment fragment = this.f3448y;
        if (fragment != null && i6 < 0 && str == null && fragment.getChildFragmentManager().b1()) {
            return true;
        }
        boolean e12 = e1(this.M, this.N, str, i6, i7);
        if (e12) {
            this.f3425b = true;
            try {
                h1(this.M, this.N);
            } finally {
                s();
            }
        }
        w1();
        X();
        this.f3426c.b();
        return e12;
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.M0()) {
            fragmentManager.B(configuration, false);
        }
    }

    private static void e0(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        while (i6 < i7) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                aVar.s(-1);
                aVar.x();
            } else {
                aVar.s(1);
                aVar.w();
            }
            i6++;
        }
    }

    private void f0(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        ArrayList arrayList3;
        boolean z6 = ((androidx.fragment.app.a) arrayList.get(i6)).f3556r;
        ArrayList arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.f3426c.o());
        Fragment B0 = B0();
        boolean z7 = false;
        for (int i8 = i6; i8 < i7; i8++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i8);
            if (!((Boolean) arrayList2.get(i8)).booleanValue()) {
                B0 = aVar.y(this.O, B0);
            } else {
                B0 = aVar.B(this.O, B0);
            }
            if (!z7 && !aVar.f3547i) {
                z7 = false;
            } else {
                z7 = true;
            }
        }
        this.O.clear();
        if (!z6 && this.f3444u >= 1) {
            for (int i9 = i6; i9 < i7; i9++) {
                ArrayList arrayList5 = ((androidx.fragment.app.a) arrayList.get(i9)).f3541c;
                int size = arrayList5.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList5.get(i10);
                    i10++;
                    Fragment fragment = ((h0.a) obj).f3559b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f3426c.r(x(fragment));
                    }
                }
            }
        }
        e0(arrayList, arrayList2, i6, i7);
        boolean booleanValue = ((Boolean) arrayList2.get(i7 - 1)).booleanValue();
        if (z7 && (arrayList3 = this.f3436m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList.get(i11);
                i11++;
                linkedHashSet.addAll(p0((androidx.fragment.app.a) obj2));
            }
            ArrayList arrayList6 = this.f3436m;
            int size3 = arrayList6.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList6.get(i12);
                i12++;
                OnBackStackChangedListener onBackStackChangedListener = (OnBackStackChangedListener) obj3;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    onBackStackChangedListener.b((Fragment) it.next(), booleanValue);
                }
            }
            ArrayList arrayList7 = this.f3436m;
            int size4 = arrayList7.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj4 = arrayList7.get(i13);
                i13++;
                OnBackStackChangedListener onBackStackChangedListener2 = (OnBackStackChangedListener) obj4;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    onBackStackChangedListener2.a((Fragment) it2.next(), booleanValue);
                }
            }
        }
        for (int i14 = i6; i14 < i7; i14++) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i14);
            if (booleanValue) {
                for (int size5 = aVar2.f3541c.size() - 1; size5 >= 0; size5--) {
                    Fragment fragment2 = ((h0.a) aVar2.f3541c.get(size5)).f3559b;
                    if (fragment2 != null) {
                        x(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList8 = aVar2.f3541c;
                int size6 = arrayList8.size();
                int i15 = 0;
                while (i15 < size6) {
                    Object obj5 = arrayList8.get(i15);
                    i15++;
                    Fragment fragment3 = ((h0.a) obj5).f3559b;
                    if (fragment3 != null) {
                        x(fragment3).m();
                    }
                }
            }
        }
        V0(this.f3444u, true);
        for (p0 p0Var : w(arrayList, i6, i7)) {
            p0Var.v(booleanValue);
            p0Var.t();
            p0Var.k();
        }
        while (i6 < i7) {
            androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue() && aVar3.f3495v >= 0) {
                aVar3.f3495v = -1;
            }
            aVar3.A();
            i6++;
        }
        if (z7) {
            j1();
        }
    }

    private void h1(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i6 < size) {
                    if (!((androidx.fragment.app.a) arrayList.get(i6)).f3556r) {
                        if (i7 != i6) {
                            f0(arrayList, arrayList2, i7, i6);
                        }
                        i7 = i6 + 1;
                        if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                            while (i7 < size && ((Boolean) arrayList2.get(i7)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i7)).f3556r) {
                                i7++;
                            }
                        }
                        f0(arrayList, arrayList2, i6, i7);
                        i6 = i7 - 1;
                    }
                    i6++;
                }
                if (i7 != size) {
                    f0(arrayList, arrayList2, i7, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    private int i0(String str, int i6, boolean z6) {
        ArrayList arrayList = this.f3427d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i6 < 0) {
            if (z6) {
                return 0;
            }
            return this.f3427d.size() - 1;
        }
        int size = this.f3427d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3427d.get(size);
            if ((str != null && str.equals(aVar.z())) || (i6 >= 0 && i6 == aVar.f3495v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (z6) {
            while (size > 0) {
                androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.f3427d.get(size - 1);
                if ((str == null || !str.equals(aVar2.z())) && (i6 < 0 || i6 != aVar2.f3495v)) {
                    break;
                }
                size--;
            }
            return size;
        }
        if (size == this.f3427d.size() - 1) {
            return -1;
        }
        return size + 1;
    }

    private void j1() {
        if (this.f3436m != null) {
            for (int i6 = 0; i6 < this.f3436m.size(); i6++) {
                ((OnBackStackChangedListener) this.f3436m.get(i6)).onBackStackChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l1(int i6) {
        if (i6 == 4097) {
            return 8194;
        }
        if (i6 == 8194) {
            return 4097;
        }
        if (i6 == 8197) {
            return 4100;
        }
        if (i6 == 4099) {
            return 4099;
        }
        if (i6 == 4100) {
            return 8197;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static FragmentManager m0(View view) {
        q qVar;
        Fragment n02 = n0(view);
        if (n02 != null) {
            if (n02.isAdded()) {
                return n02.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + n02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof q) {
                    qVar = (q) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                qVar = null;
                break;
            }
        }
        if (qVar != null) {
            return qVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Fragment n0(View view) {
        while (view != null) {
            Fragment E0 = E0(view);
            if (E0 != null) {
                return E0;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    private void o0() {
        Iterator it = v().iterator();
        while (it.hasNext()) {
            ((p0) it.next()).o();
        }
    }

    private Set p0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < aVar.f3541c.size(); i6++) {
            Fragment fragment = ((h0.a) aVar.f3541c.get(i6)).f3559b;
            if (fragment != null && aVar.f3547i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private boolean q0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f3424a) {
            if (this.f3424a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f3424a.size();
                boolean z6 = false;
                for (int i6 = 0; i6 < size; i6++) {
                    z6 |= ((OpGenerator) this.f3424a.get(i6)).a(arrayList, arrayList2);
                }
                return z6;
            } finally {
                this.f3424a.clear();
                this.f3445v.g().removeCallbacks(this.R);
            }
        }
    }

    private void r() {
        if (!R0()) {
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void r1(Fragment fragment) {
        ViewGroup u02 = u0(fragment);
        if (u02 != null && fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() > 0) {
            int i6 = u.b.f15229c;
            if (u02.getTag(i6) == null) {
                u02.setTag(i6, fragment);
            }
            ((Fragment) u02.getTag(i6)).setPopDirection(fragment.getPopDirection());
        }
    }

    private void s() {
        this.f3425b = false;
        this.N.clear();
        this.M.clear();
    }

    private e0 s0(Fragment fragment) {
        return this.P.i(fragment);
    }

    private void t() {
        boolean z6;
        v vVar = this.f3445v;
        if (vVar instanceof ViewModelStoreOwner) {
            z6 = this.f3426c.p().n();
        } else if (vVar.f() instanceof Activity) {
            z6 = !((Activity) this.f3445v.f()).isChangingConfigurations();
        } else {
            z6 = true;
        }
        if (z6) {
            Iterator it = this.f3433j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f3378b.iterator();
                while (it2.hasNext()) {
                    this.f3426c.p().f((String) it2.next());
                }
            }
        }
    }

    private void t1() {
        Iterator it = this.f3426c.k().iterator();
        while (it.hasNext()) {
            Y0((f0) it.next());
        }
    }

    private ViewGroup u0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f3446w.d()) {
            View c7 = this.f3446w.c(fragment.mContainerId);
            if (c7 instanceof ViewGroup) {
                return (ViewGroup) c7;
            }
        }
        return null;
    }

    private void u1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
        v vVar = this.f3445v;
        if (vVar != null) {
            try {
                vVar.h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e6) {
                Log.e("FragmentManager", "Failed dumping state", e6);
                throw runtimeException;
            }
        }
        try {
            Y("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e7) {
            Log.e("FragmentManager", "Failed dumping state", e7);
            throw runtimeException;
        }
    }

    private Set v() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3426c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((f0) it.next()).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(p0.s(viewGroup, C0()));
            }
        }
        return hashSet;
    }

    private Set w(ArrayList arrayList, int i6, int i7) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i6 < i7) {
            ArrayList arrayList2 = ((androidx.fragment.app.a) arrayList.get(i6)).f3541c;
            int size = arrayList2.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList2.get(i8);
                i8++;
                Fragment fragment = ((h0.a) obj).f3559b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(p0.r(viewGroup, this));
                }
            }
            i6++;
        }
        return hashSet;
    }

    private void w1() {
        synchronized (this.f3424a) {
            try {
                boolean z6 = true;
                if (!this.f3424a.isEmpty()) {
                    this.f3431h.setEnabled(true);
                    return;
                }
                androidx.activity.j jVar = this.f3431h;
                if (r0() <= 0 || !P0(this.f3447x)) {
                    z6 = false;
                }
                jVar.setEnabled(z6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        U(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment A0() {
        return this.f3447x;
    }

    void B(Configuration configuration, boolean z6) {
        if (z6 && (this.f3445v instanceof OnConfigurationChangedProvider)) {
            u1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z6) {
                    fragment.mChildFragmentManager.B(configuration, true);
                }
            }
        }
    }

    public Fragment B0() {
        return this.f3448y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C(MenuItem menuItem) {
        if (this.f3444u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SpecialEffectsControllerFactory C0() {
        SpecialEffectsControllerFactory specialEffectsControllerFactory = this.B;
        if (specialEffectsControllerFactory != null) {
            return specialEffectsControllerFactory;
        }
        Fragment fragment = this.f3447x;
        if (fragment != null) {
            return fragment.mFragmentManager.C0();
        }
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        U(1);
    }

    public FragmentStrictMode.b D0() {
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E(Menu menu, MenuInflater menuInflater) {
        if (this.f3444u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z6 = false;
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null && O0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z6 = true;
            }
        }
        if (this.f3428e != null) {
            for (int i6 = 0; i6 < this.f3428e.size(); i6++) {
                Fragment fragment2 = (Fragment) this.f3428e.get(i6);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3428e = arrayList;
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        this.K = true;
        c0(true);
        Z();
        t();
        U(-1);
        Object obj = this.f3445v;
        if (obj instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj).removeOnTrimMemoryListener(this.f3440q);
        }
        Object obj2 = this.f3445v;
        if (obj2 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj2).removeOnConfigurationChangedListener(this.f3439p);
        }
        Object obj3 = this.f3445v;
        if (obj3 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj3).removeOnMultiWindowModeChangedListener(this.f3441r);
        }
        Object obj4 = this.f3445v;
        if (obj4 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj4).removeOnPictureInPictureModeChangedListener(this.f3442s);
        }
        Object obj5 = this.f3445v;
        if ((obj5 instanceof MenuHost) && this.f3447x == null) {
            ((MenuHost) obj5).removeMenuProvider(this.f3443t);
        }
        this.f3445v = null;
        this.f3446w = null;
        this.f3447x = null;
        if (this.f3430g != null) {
            this.f3431h.remove();
            this.f3430g = null;
        }
        androidx.activity.result.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
            this.E.c();
            this.F.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.z F0(Fragment fragment) {
        return this.P.l(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G() {
        U(1);
    }

    void G0() {
        c0(true);
        if (this.f3431h.isEnabled()) {
            b1();
        } else {
            this.f3430g.e();
        }
    }

    void H(boolean z6) {
        if (z6 && (this.f3445v instanceof OnTrimMemoryProvider)) {
            u1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z6) {
                    fragment.mChildFragmentManager.H(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H0(Fragment fragment) {
        if (K0(2)) {
            Objects.toString(fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            r1(fragment);
        }
    }

    void I(boolean z6, boolean z7) {
        if (z7 && (this.f3445v instanceof OnMultiWindowModeChangedProvider)) {
            u1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.I(z6, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I0(Fragment fragment) {
        if (fragment.mAdded && L0(fragment)) {
            this.H = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(Fragment fragment) {
        Iterator it = this.f3438o.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).a(this, fragment);
        }
    }

    public boolean J0() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K() {
        for (Fragment fragment : this.f3426c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.K();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean L(MenuItem menuItem) {
        if (this.f3444u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(Menu menu) {
        if (this.f3444u >= 1) {
            for (Fragment fragment : this.f3426c.o()) {
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean N0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O() {
        U(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void P(boolean z6, boolean z7) {
        if (z7 && (this.f3445v instanceof OnPictureInPictureModeChangedProvider)) {
            u1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.P(z6, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean P0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragment.equals(fragmentManager.B0()) && P0(fragmentManager.f3447x)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Q(Menu menu) {
        boolean z6 = false;
        if (this.f3444u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3426c.o()) {
            if (fragment != null && O0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z6 = true;
            }
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Q0(int i6) {
        if (this.f3444u >= i6) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R() {
        w1();
        N(this.f3448y);
    }

    public boolean R0() {
        if (!this.I && !this.J) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        U(7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S0(Fragment fragment, String[] strArr, int i6) {
        if (this.F != null) {
            this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
            this.F.a(strArr);
            return;
        }
        this.f3445v.k(fragment, strArr, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        U(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T0(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (this.D != null) {
            this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.D.a(intent);
            return;
        }
        this.f3445v.m(fragment, intent, i6, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U0(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        if (this.E != null) {
            if (bundle != null) {
                if (intent == null) {
                    intent = new Intent();
                    intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                }
                if (K0(2)) {
                    bundle.toString();
                    intent.toString();
                    Objects.toString(fragment);
                }
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            IntentSenderRequest a7 = new IntentSenderRequest.Builder(intentSender).b(intent).c(i8, i7).a();
            this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
            if (K0(2)) {
                fragment.toString();
            }
            this.E.a(a7);
            return;
        }
        this.f3445v.n(fragment, intentSender, i6, intent, i7, i8, i9, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V() {
        this.J = true;
        this.P.p(true);
        U(4);
    }

    void V0(int i6, boolean z6) {
        v vVar;
        if (this.f3445v == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z6 || i6 != this.f3444u) {
            this.f3444u = i6;
            this.f3426c.t();
            t1();
            if (this.H && (vVar = this.f3445v) != null && this.f3444u == 7) {
                vVar.o();
                this.H = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W() {
        U(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W0() {
        if (this.f3445v != null) {
            this.I = false;
            this.J = false;
            this.P.p(false);
            for (Fragment fragment : this.f3426c.o()) {
                if (fragment != null) {
                    fragment.noteStateNotSaved();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X0(FragmentContainerView fragmentContainerView) {
        View view;
        for (f0 f0Var : this.f3426c.k()) {
            Fragment k6 = f0Var.k();
            if (k6.mContainerId == fragmentContainerView.getId() && (view = k6.mView) != null && view.getParent() == null) {
                k6.mContainer = fragmentContainerView;
                f0Var.b();
            }
        }
    }

    public void Y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3426c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f3428e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size2; i6++) {
                Fragment fragment = (Fragment) this.f3428e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f3427d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size; i7++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3427d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.u(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3432i.get());
        synchronized (this.f3424a) {
            try {
                int size3 = this.f3424a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i8 = 0; i8 < size3; i8++) {
                        OpGenerator opGenerator = (OpGenerator) this.f3424a.get(i8);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i8);
                        printWriter.print(": ");
                        printWriter.println(opGenerator);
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
        printWriter.println(this.f3445v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3446w);
        if (this.f3447x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3447x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3444u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y0(f0 f0Var) {
        Fragment k6 = f0Var.k();
        if (k6.mDeferStart) {
            if (this.f3425b) {
                this.L = true;
            } else {
                k6.mDeferStart = false;
                f0Var.m();
            }
        }
    }

    public void Z0() {
        a0(new l(null, -1, 0), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(OpGenerator opGenerator, boolean z6) {
        if (!z6) {
            if (this.f3445v == null) {
                if (this.K) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            r();
        }
        synchronized (this.f3424a) {
            try {
                if (this.f3445v == null) {
                    if (z6) {
                    } else {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f3424a.add(opGenerator);
                    n1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a1(int i6, int i7, boolean z6) {
        if (i6 >= 0) {
            a0(new l(null, i6, i7), z6);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    public boolean b1() {
        return d1(null, -1, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c0(boolean z6) {
        b0(z6);
        boolean z7 = false;
        while (q0(this.M, this.N)) {
            z7 = true;
            this.f3425b = true;
            try {
                h1(this.M, this.N);
            } finally {
                s();
            }
        }
        w1();
        X();
        this.f3426c.b();
        return z7;
    }

    public boolean c1(int i6, int i7) {
        if (i6 >= 0) {
            return d1(null, i6, i7);
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(OpGenerator opGenerator, boolean z6) {
        if (z6 && (this.f3445v == null || this.K)) {
            return;
        }
        b0(z6);
        if (opGenerator.a(this.M, this.N)) {
            this.f3425b = true;
            try {
                h1(this.M, this.N);
            } finally {
                s();
            }
        }
        w1();
        X();
        this.f3426c.b();
    }

    boolean e1(ArrayList arrayList, ArrayList arrayList2, String str, int i6, int i7) {
        boolean z6;
        if ((i7 & 1) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i02 = i0(str, i6, z6);
        if (i02 < 0) {
            return false;
        }
        for (int size = this.f3427d.size() - 1; size >= i02; size--) {
            arrayList.add((androidx.fragment.app.a) this.f3427d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void f1(k kVar, boolean z6) {
        this.f3437n.o(kVar, z6);
    }

    public boolean g0() {
        boolean c02 = c0(true);
        o0();
        return c02;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g1(Fragment fragment) {
        if (K0(2)) {
            Objects.toString(fragment);
            int i6 = fragment.mBackStackNesting;
        }
        boolean isInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && isInBackStack) {
            return;
        }
        this.f3426c.u(fragment);
        if (L0(fragment)) {
            this.H = true;
        }
        fragment.mRemoving = true;
        r1(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h0(String str) {
        return this.f3426c.f(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(androidx.fragment.app.a aVar) {
        if (this.f3427d == null) {
            this.f3427d = new ArrayList();
        }
        this.f3427d.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i1(Fragment fragment) {
        this.P.o(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0 j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.h(fragment, str);
        }
        if (K0(2)) {
            fragment.toString();
        }
        f0 x6 = x(fragment);
        fragment.mFragmentManager = this;
        this.f3426c.r(x6);
        if (!fragment.mDetached) {
            this.f3426c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (L0(fragment)) {
                this.H = true;
            }
        }
        return x6;
    }

    public Fragment j0(int i6) {
        return this.f3426c.g(i6);
    }

    public void k(FragmentOnAttachListener fragmentOnAttachListener) {
        this.f3438o.add(fragmentOnAttachListener);
    }

    public Fragment k0(String str) {
        return this.f3426c.h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k1(Parcelable parcelable) {
        f0 f0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            for (String str : bundle3.keySet()) {
                if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                    bundle2.setClassLoader(this.f3445v.f().getClassLoader());
                    this.f3434k.put(str.substring(7), bundle2);
                }
            }
            HashMap hashMap = new HashMap();
            for (String str2 : bundle3.keySet()) {
                if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                    bundle.setClassLoader(this.f3445v.f().getClassLoader());
                    hashMap.put(str2.substring(9), bundle);
                }
            }
            this.f3426c.x(hashMap);
            FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
            if (fragmentManagerState == null) {
                return;
            }
            this.f3426c.v();
            ArrayList arrayList = fragmentManagerState.f3470b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                Bundle B = this.f3426c.B((String) obj, null);
                if (B != null) {
                    Fragment h6 = this.P.h(((FragmentState) B.getParcelable("state")).f3479e);
                    if (h6 != null) {
                        if (K0(2)) {
                            h6.toString();
                        }
                        f0Var = new f0(this.f3437n, this.f3426c, h6, B);
                    } else {
                        f0Var = new f0(this.f3437n, this.f3426c, this.f3445v.f().getClassLoader(), v0(), B);
                    }
                    Fragment k6 = f0Var.k();
                    k6.mSavedFragmentState = B;
                    k6.mFragmentManager = this;
                    if (K0(2)) {
                        k6.toString();
                    }
                    f0Var.o(this.f3445v.f().getClassLoader());
                    this.f3426c.r(f0Var);
                    f0Var.s(this.f3444u);
                }
            }
            for (Fragment fragment : this.P.k()) {
                if (!this.f3426c.c(fragment.mWho)) {
                    if (K0(2)) {
                        fragment.toString();
                        Objects.toString(fragmentManagerState.f3470b);
                    }
                    this.P.o(fragment);
                    fragment.mFragmentManager = this;
                    f0 f0Var2 = new f0(this.f3437n, this.f3426c, fragment);
                    f0Var2.s(1);
                    f0Var2.m();
                    fragment.mRemoving = true;
                    f0Var2.m();
                }
            }
            this.f3426c.w(fragmentManagerState.f3471e);
            if (fragmentManagerState.f3472f != null) {
                this.f3427d = new ArrayList(fragmentManagerState.f3472f.length);
                int i7 = 0;
                while (true) {
                    BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f3472f;
                    if (i7 >= backStackRecordStateArr.length) {
                        break;
                    }
                    androidx.fragment.app.a d6 = backStackRecordStateArr[i7].d(this);
                    if (K0(2)) {
                        int i8 = d6.f3495v;
                        d6.toString();
                        PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
                        d6.v("  ", printWriter, false);
                        printWriter.close();
                    }
                    this.f3427d.add(d6);
                    i7++;
                }
            } else {
                this.f3427d = null;
            }
            this.f3432i.set(fragmentManagerState.f3473g);
            String str3 = fragmentManagerState.f3474h;
            if (str3 != null) {
                Fragment h02 = h0(str3);
                this.f3448y = h02;
                N(h02);
            }
            ArrayList arrayList2 = fragmentManagerState.f3475i;
            if (arrayList2 != null) {
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    this.f3433j.put((String) arrayList2.get(i9), (BackStackState) fragmentManagerState.f3476j.get(i9));
                }
            }
            this.G = new ArrayDeque(fragmentManagerState.f3477k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment) {
        this.P.d(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment l0(String str) {
        return this.f3426c.i(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m() {
        return this.f3432i.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle m1() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        o0();
        Z();
        c0(true);
        this.I = true;
        this.P.p(true);
        ArrayList y6 = this.f3426c.y();
        HashMap m6 = this.f3426c.m();
        if (m6.isEmpty()) {
            K0(2);
            return bundle;
        }
        ArrayList z6 = this.f3426c.z();
        ArrayList arrayList = this.f3427d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i6 = 0; i6 < size; i6++) {
                backStackRecordStateArr[i6] = new BackStackRecordState((androidx.fragment.app.a) this.f3427d.get(i6));
                if (K0(2)) {
                    Objects.toString(this.f3427d.get(i6));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f3470b = y6;
        fragmentManagerState.f3471e = z6;
        fragmentManagerState.f3472f = backStackRecordStateArr;
        fragmentManagerState.f3473g = this.f3432i.get();
        Fragment fragment = this.f3448y;
        if (fragment != null) {
            fragmentManagerState.f3474h = fragment.mWho;
        }
        fragmentManagerState.f3475i.addAll(this.f3433j.keySet());
        fragmentManagerState.f3476j.addAll(this.f3433j.values());
        fragmentManagerState.f3477k = new ArrayList(this.G);
        bundle.putParcelable("state", fragmentManagerState);
        for (String str : this.f3434k.keySet()) {
            bundle.putBundle("result_" + str, (Bundle) this.f3434k.get(str));
        }
        for (String str2 : m6.keySet()) {
            bundle.putBundle("fragment_" + str2, (Bundle) m6.get(str2));
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public void n(v vVar, s sVar, Fragment fragment) {
        String str;
        if (this.f3445v == null) {
            this.f3445v = vVar;
            this.f3446w = sVar;
            this.f3447x = fragment;
            if (fragment != null) {
                k(new g(fragment));
            } else if (vVar instanceof FragmentOnAttachListener) {
                k((FragmentOnAttachListener) vVar);
            }
            if (this.f3447x != null) {
                w1();
            }
            if (vVar instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) vVar;
                OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
                this.f3430g = onBackPressedDispatcher;
                LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
                if (fragment != null) {
                    lifecycleOwner = fragment;
                }
                onBackPressedDispatcher.b(lifecycleOwner, this.f3431h);
            }
            if (fragment != null) {
                this.P = fragment.mFragmentManager.s0(fragment);
            } else if (vVar instanceof ViewModelStoreOwner) {
                this.P = e0.j(((ViewModelStoreOwner) vVar).getViewModelStore());
            } else {
                this.P = new e0(false);
            }
            this.P.p(R0());
            this.f3426c.A(this.P);
            Object obj = this.f3445v;
            if ((obj instanceof SavedStateRegistryOwner) && fragment == null) {
                SavedStateRegistry savedStateRegistry = ((SavedStateRegistryOwner) obj).getSavedStateRegistry();
                savedStateRegistry.h("android:support:fragments", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.fragment.app.c0
                    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
                    public final Bundle a() {
                        Bundle m12;
                        m12 = FragmentManager.this.m1();
                        return m12;
                    }
                });
                Bundle b7 = savedStateRegistry.b("android:support:fragments");
                if (b7 != null) {
                    k1(b7);
                }
            }
            Object obj2 = this.f3445v;
            if (obj2 instanceof ActivityResultRegistryOwner) {
                ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
                if (fragment != null) {
                    str = fragment.mWho + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                this.D = activityResultRegistry.j(str2 + "StartActivityForResult", new b.d(), new h());
                this.E = activityResultRegistry.j(str2 + "StartIntentSenderForResult", new j(), new i());
                this.F = activityResultRegistry.j(str2 + "RequestPermissions", new b.b(), new a());
            }
            Object obj3 = this.f3445v;
            if (obj3 instanceof OnConfigurationChangedProvider) {
                ((OnConfigurationChangedProvider) obj3).addOnConfigurationChangedListener(this.f3439p);
            }
            Object obj4 = this.f3445v;
            if (obj4 instanceof OnTrimMemoryProvider) {
                ((OnTrimMemoryProvider) obj4).addOnTrimMemoryListener(this.f3440q);
            }
            Object obj5 = this.f3445v;
            if (obj5 instanceof OnMultiWindowModeChangedProvider) {
                ((OnMultiWindowModeChangedProvider) obj5).addOnMultiWindowModeChangedListener(this.f3441r);
            }
            Object obj6 = this.f3445v;
            if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
                ((OnPictureInPictureModeChangedProvider) obj6).addOnPictureInPictureModeChangedListener(this.f3442s);
            }
            Object obj7 = this.f3445v;
            if ((obj7 instanceof MenuHost) && fragment == null) {
                ((MenuHost) obj7).addMenuProvider(this.f3443t);
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    void n1() {
        synchronized (this.f3424a) {
            try {
                if (this.f3424a.size() == 1) {
                    this.f3445v.g().removeCallbacks(this.R);
                    this.f3445v.g().post(this.R);
                    w1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Fragment fragment) {
        if (K0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.f3426c.a(fragment);
                if (K0(2)) {
                    fragment.toString();
                }
                if (L0(fragment)) {
                    this.H = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o1(Fragment fragment, boolean z6) {
        ViewGroup u02 = u0(fragment);
        if (u02 != null && (u02 instanceof FragmentContainerView)) {
            ((FragmentContainerView) u02).setDrawDisappearingViewsLast(!z6);
        }
    }

    public h0 p() {
        return new androidx.fragment.app.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p1(Fragment fragment, e.b bVar) {
        if (fragment.equals(h0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    boolean q() {
        boolean z6 = false;
        for (Fragment fragment : this.f3426c.l()) {
            if (fragment != null) {
                z6 = L0(fragment);
            }
            if (z6) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q1(Fragment fragment) {
        if (fragment != null && (!fragment.equals(h0(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this))) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        Fragment fragment2 = this.f3448y;
        this.f3448y = fragment;
        N(fragment2);
        N(this.f3448y);
    }

    public int r0() {
        ArrayList arrayList = this.f3427d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s1(Fragment fragment) {
        if (K0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s t0() {
        return this.f3446w;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3447x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f3447x)));
            sb.append("}");
        } else {
            v vVar = this.f3445v;
            if (vVar != null) {
                sb.append(vVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f3445v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str) {
        this.f3434k.remove(str);
        K0(2);
    }

    public u v0() {
        u uVar = this.f3449z;
        if (uVar != null) {
            return uVar;
        }
        Fragment fragment = this.f3447x;
        if (fragment != null) {
            return fragment.mFragmentManager.v0();
        }
        return this.A;
    }

    public void v1(k kVar) {
        this.f3437n.p(kVar);
    }

    public List w0() {
        return this.f3426c.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0 x(Fragment fragment) {
        f0 n6 = this.f3426c.n(fragment.mWho);
        if (n6 != null) {
            return n6;
        }
        f0 f0Var = new f0(this.f3437n, this.f3426c, fragment);
        f0Var.o(this.f3445v.f().getClassLoader());
        f0Var.s(this.f3444u);
        return f0Var;
    }

    public v x0() {
        return this.f3445v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(Fragment fragment) {
        if (K0(2)) {
            Objects.toString(fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (K0(2)) {
                    fragment.toString();
                }
                this.f3426c.u(fragment);
                if (L0(fragment)) {
                    this.H = true;
                }
                r1(fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater.Factory2 y0() {
        return this.f3429f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        U(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x z0() {
        return this.f3437n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        String f3454b;

        /* renamed from: e, reason: collision with root package name */
        int f3455e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i6) {
                return new LaunchedFragmentInfo[i6];
            }
        }

        LaunchedFragmentInfo(String str, int i6) {
            this.f3454b = str;
            this.f3455e = i6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f3454b);
            parcel.writeInt(this.f3455e);
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f3454b = parcel.readString();
            this.f3455e = parcel.readInt();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class k {
        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        @Deprecated
        public void onFragmentActivityCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }
    }
}

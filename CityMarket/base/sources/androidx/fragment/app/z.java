package androidx.fragment.app;

import E0.V;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.W;
import com.citymarket.nuevaapp.R;
import com.huawei.hms.android.SystemUtils;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f15222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ComponentCallbacksC1470g f15223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15224d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15225e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f15226a;

        public a(z zVar, View view) {
            this.f15226a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f15226a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
            E0.L.c.c(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15227a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f15227a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15227a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15227a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15227a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public z(@NonNull q qVar, @NonNull A a10, @NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        this.f15221a = qVar;
        this.f15222b = a10;
        this.f15223c = componentCallbacksC1470g;
    }

    public z(@NonNull q qVar, @NonNull A a10, @NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull Bundle bundle) {
        this.f15221a = qVar;
        this.f15222b = a10;
        this.f15223c = componentCallbacksC1470g;
        componentCallbacksC1470g.mSavedViewState = null;
        componentCallbacksC1470g.mSavedViewRegistryState = null;
        componentCallbacksC1470g.mBackStackNesting = 0;
        componentCallbacksC1470g.mInLayout = false;
        componentCallbacksC1470g.mAdded = false;
        ComponentCallbacksC1470g componentCallbacksC1470g2 = componentCallbacksC1470g.mTarget;
        componentCallbacksC1470g.mTargetWho = componentCallbacksC1470g2 != null ? componentCallbacksC1470g2.mWho : null;
        componentCallbacksC1470g.mTarget = null;
        componentCallbacksC1470g.mSavedFragmentState = bundle;
        componentCallbacksC1470g.mArguments = bundle.getBundle("arguments");
    }

    public z(@NonNull q qVar, @NonNull A a10, @NonNull ClassLoader classLoader, @NonNull C1477n c1477n, @NonNull Bundle bundle) {
        this.f15221a = qVar;
        this.f15222b = a10;
        y yVar = (y) bundle.getParcelable("state");
        ComponentCallbacksC1470g componentCallbacksC1470gA = c1477n.a(classLoader, yVar.f15206a);
        componentCallbacksC1470gA.mWho = yVar.f15207b;
        componentCallbacksC1470gA.mFromLayout = yVar.f15208c;
        componentCallbacksC1470gA.mInDynamicContainer = yVar.f15209d;
        componentCallbacksC1470gA.mRestored = true;
        componentCallbacksC1470gA.mFragmentId = yVar.f15210e;
        componentCallbacksC1470gA.mContainerId = yVar.f15211f;
        componentCallbacksC1470gA.mTag = yVar.f15212g;
        componentCallbacksC1470gA.mRetainInstance = yVar.f15213h;
        componentCallbacksC1470gA.mRemoving = yVar.f15214i;
        componentCallbacksC1470gA.mDetached = yVar.f15215j;
        componentCallbacksC1470gA.mHidden = yVar.f15216k;
        componentCallbacksC1470gA.mMaxState = Lifecycle.State.values()[yVar.f15217l];
        componentCallbacksC1470gA.mTargetWho = yVar.f15218m;
        componentCallbacksC1470gA.mTargetRequestCode = yVar.f15219n;
        componentCallbacksC1470gA.mUserVisibleHint = yVar.f15220o;
        this.f15223c = componentCallbacksC1470gA;
        componentCallbacksC1470gA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        componentCallbacksC1470gA.setArguments(bundle2);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + componentCallbacksC1470gA);
        }
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + componentCallbacksC1470g);
        }
        Bundle bundle = componentCallbacksC1470g.mSavedFragmentState;
        componentCallbacksC1470g.performActivityCreated(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f15221a.a(componentCallbacksC1470g, false);
    }

    public final void b() {
        ComponentCallbacksC1470g expectedParentFragment;
        View view;
        View view2;
        int iIndexOfChild = -1;
        ComponentCallbacksC1470g fragment = this.f15223c;
        View view3 = fragment.mContainer;
        while (true) {
            expectedParentFragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            ComponentCallbacksC1470g componentCallbacksC1470g = tag instanceof ComponentCallbacksC1470g ? (ComponentCallbacksC1470g) tag : null;
            if (componentCallbacksC1470g != null) {
                expectedParentFragment = componentCallbacksC1470g;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        ComponentCallbacksC1470g parentFragment = fragment.getParentFragment();
        if (expectedParentFragment != null && !expectedParentFragment.equals(parentFragment)) {
            int i10 = fragment.mContainerId;
            FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
            Z0.m mVar = new Z0.m(fragment, expectedParentFragment, i10);
            FragmentStrictMode.f15128a.getClass();
            FragmentStrictMode.c(mVar);
            FragmentStrictMode.b bVarA = FragmentStrictMode.a(fragment);
            if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY) && FragmentStrictMode.e(bVarA, fragment.getClass(), Z0.m.class)) {
                FragmentStrictMode.b(bVarA, mVar);
            }
        }
        A a10 = this.f15222b;
        a10.getClass();
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            ArrayList<ComponentCallbacksC1470g> arrayList = a10.f14896a;
            int iIndexOf = arrayList.indexOf(fragment);
            for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
                ComponentCallbacksC1470g componentCallbacksC1470g2 = arrayList.get(i11);
                if (componentCallbacksC1470g2.mContainer == viewGroup && (view2 = componentCallbacksC1470g2.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                ComponentCallbacksC1470g componentCallbacksC1470g3 = arrayList.get(iIndexOf);
                if (componentCallbacksC1470g3.mContainer == viewGroup && (view = componentCallbacksC1470g3.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + componentCallbacksC1470g);
        }
        ComponentCallbacksC1470g componentCallbacksC1470g2 = componentCallbacksC1470g.mTarget;
        z zVar = null;
        A a10 = this.f15222b;
        if (componentCallbacksC1470g2 != null) {
            z zVar2 = a10.f14897b.get(componentCallbacksC1470g2.mWho);
            if (zVar2 == null) {
                throw new IllegalStateException("Fragment " + componentCallbacksC1470g + " declared target fragment " + componentCallbacksC1470g.mTarget + " that does not belong to this FragmentManager!");
            }
            componentCallbacksC1470g.mTargetWho = componentCallbacksC1470g.mTarget.mWho;
            componentCallbacksC1470g.mTarget = null;
            zVar = zVar2;
        } else {
            String str = componentCallbacksC1470g.mTargetWho;
            if (str != null && (zVar = a10.f14897b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(componentCallbacksC1470g);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(p246p8.a.h(componentCallbacksC1470g.mTargetWho, " that does not belong to this FragmentManager!", sb2));
            }
        }
        if (zVar != null) {
            zVar.k();
        }
        t tVar = componentCallbacksC1470g.mFragmentManager;
        componentCallbacksC1470g.mHost = tVar.f15173x;
        componentCallbacksC1470g.mParentFragment = tVar.f15175z;
        q qVar = this.f15221a;
        qVar.g(componentCallbacksC1470g, false);
        componentCallbacksC1470g.performAttach();
        qVar.b(componentCallbacksC1470g, false);
    }

    public final int d() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (componentCallbacksC1470g.mFragmentManager == null) {
            return componentCallbacksC1470g.mState;
        }
        int iMin = this.f15225e;
        int i10 = b.f15227a[componentCallbacksC1470g.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (componentCallbacksC1470g.mFromLayout) {
            if (componentCallbacksC1470g.mInLayout) {
                iMin = Math.max(this.f15225e, 2);
                View view = componentCallbacksC1470g.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f15225e < 4 ? Math.min(iMin, componentCallbacksC1470g.mState) : Math.min(iMin, 1);
            }
        }
        if (componentCallbacksC1470g.mInDynamicContainer && componentCallbacksC1470g.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!componentCallbacksC1470g.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = componentCallbacksC1470g.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = null;
        if (viewGroup != null) {
            SpecialEffectsController specialEffectsControllerM = SpecialEffectsController.m(viewGroup, componentCallbacksC1470g.getParentFragmentManager());
            specialEffectsControllerM.getClass();
            Intrinsics.checkNotNullParameter(this, "fragmentStateManager");
            Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g, "fragmentStateManager.fragment");
            SpecialEffectsController.Operation operationJ = specialEffectsControllerM.j(componentCallbacksC1470g);
            SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact2 = operationJ != null ? operationJ.f14968b : null;
            SpecialEffectsController.Operation operationK = specialEffectsControllerM.k(componentCallbacksC1470g);
            lifecycleImpact = operationK != null ? operationK.f14968b : null;
            int i11 = lifecycleImpact2 == null ? -1 : SpecialEffectsController.d.f14983a[lifecycleImpact2.ordinal()];
            if (i11 != -1 && i11 != 1) {
                lifecycleImpact = lifecycleImpact2;
            }
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (componentCallbacksC1470g.mRemoving) {
            iMin = componentCallbacksC1470g.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (componentCallbacksC1470g.mDeferStart && componentCallbacksC1470g.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (componentCallbacksC1470g.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + componentCallbacksC1470g);
        }
        return iMin;
    }

    public final void e() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + componentCallbacksC1470g);
        }
        Bundle bundle = componentCallbacksC1470g.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (componentCallbacksC1470g.mIsCreated) {
            componentCallbacksC1470g.mState = 1;
            componentCallbacksC1470g.restoreChildFragmentState();
        } else {
            q qVar = this.f15221a;
            qVar.h(componentCallbacksC1470g, false);
            componentCallbacksC1470g.performCreate(bundle2);
            qVar.c(componentCallbacksC1470g, false);
        }
    }

    public final void f() {
        String resourceName;
        ComponentCallbacksC1470g fragment = this.f15223c;
        if (fragment.mFromLayout) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup container = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            container = viewGroup;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException(android.support.v4.media.session.c.j("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                container = (ViewGroup) fragment.mFragmentManager.f15174y.b(i10);
                if (container == null) {
                    if (!fragment.mRestored && !fragment.mInDynamicContainer) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = SystemUtils.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(container instanceof FragmentContainerView)) {
                    FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Z0.l lVar = new Z0.l(fragment, container);
                    FragmentStrictMode.f15128a.getClass();
                    FragmentStrictMode.c(lVar);
                    FragmentStrictMode.b bVarA = FragmentStrictMode.a(fragment);
                    if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && FragmentStrictMode.e(bVarA, fragment.getClass(), Z0.l.class)) {
                        FragmentStrictMode.b(bVarA, lVar);
                    }
                }
            }
        }
        fragment.mContainer = container;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, container, bundle2);
        if (fragment.mView != null) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (container != null) {
                b();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            if (fragment.mView.isAttachedToWindow()) {
                View view = fragment.mView;
                WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
                E0.L.c.c(view);
            } else {
                View view2 = fragment.mView;
                view2.addOnAttachStateChangeListener(new a(this, view2));
            }
            fragment.performViewCreated();
            this.f15221a.m(fragment, fragment.mView, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void g() {
        ComponentCallbacksC1470g componentCallbacksC1470gB;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + componentCallbacksC1470g);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = componentCallbacksC1470g.mRemoving && !componentCallbacksC1470g.isInBackStack();
        A a10 = this.f15222b;
        if (z10 && !componentCallbacksC1470g.mBeingSaved) {
            a10.i(null, componentCallbacksC1470g.mWho);
        }
        if (!z10) {
            w wVar = a10.f14899d;
            if (!((wVar.f15200b.containsKey(componentCallbacksC1470g.mWho) && wVar.f15203e) ? wVar.f15204f : true)) {
                String str = componentCallbacksC1470g.mTargetWho;
                if (str != null && (componentCallbacksC1470gB = a10.b(str)) != null && componentCallbacksC1470gB.mRetainInstance) {
                    componentCallbacksC1470g.mTarget = componentCallbacksC1470gB;
                }
                componentCallbacksC1470g.mState = 0;
                return;
            }
        }
        o<?> oVar = componentCallbacksC1470g.mHost;
        if (oVar instanceof W) {
            zIsChangingConfigurations = a10.f14899d.f15204f;
        } else {
            Context context = oVar.f15114b;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if ((z10 && !componentCallbacksC1470g.mBeingSaved) || zIsChangingConfigurations) {
            a10.f14899d.e(componentCallbacksC1470g, false);
        }
        componentCallbacksC1470g.performDestroy();
        this.f15221a.d(componentCallbacksC1470g, false);
        for (z zVar : a10.d()) {
            if (zVar != null) {
                String str2 = componentCallbacksC1470g.mWho;
                ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
                if (str2.equals(componentCallbacksC1470g2.mTargetWho)) {
                    componentCallbacksC1470g2.mTarget = componentCallbacksC1470g;
                    componentCallbacksC1470g2.mTargetWho = null;
                }
            }
        }
        String str3 = componentCallbacksC1470g.mTargetWho;
        if (str3 != null) {
            componentCallbacksC1470g.mTarget = a10.b(str3);
        }
        a10.h(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + componentCallbacksC1470g);
        }
        ViewGroup viewGroup = componentCallbacksC1470g.mContainer;
        if (viewGroup != null && (view = componentCallbacksC1470g.mView) != null) {
            viewGroup.removeView(view);
        }
        componentCallbacksC1470g.performDestroyView();
        this.f15221a.n(componentCallbacksC1470g, false);
        componentCallbacksC1470g.mContainer = null;
        componentCallbacksC1470g.mView = null;
        componentCallbacksC1470g.mViewLifecycleOwner = null;
        componentCallbacksC1470g.mViewLifecycleOwnerLiveData.k(null);
        componentCallbacksC1470g.mInLayout = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + componentCallbacksC1470g);
        }
        componentCallbacksC1470g.performDetach();
        this.f15221a.e(componentCallbacksC1470g, false);
        componentCallbacksC1470g.mState = -1;
        componentCallbacksC1470g.mHost = null;
        componentCallbacksC1470g.mParentFragment = null;
        componentCallbacksC1470g.mFragmentManager = null;
        if (!componentCallbacksC1470g.mRemoving || componentCallbacksC1470g.isInBackStack()) {
            w wVar = this.f15222b.f14899d;
            boolean z10 = true;
            if (wVar.f15200b.containsKey(componentCallbacksC1470g.mWho) && wVar.f15203e) {
                z10 = wVar.f15204f;
            }
            if (!z10) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + componentCallbacksC1470g);
        }
        componentCallbacksC1470g.initState();
    }

    public final void j() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (componentCallbacksC1470g.mFromLayout && componentCallbacksC1470g.mInLayout && !componentCallbacksC1470g.mPerformedCreateView) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + componentCallbacksC1470g);
            }
            Bundle bundle = componentCallbacksC1470g.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            componentCallbacksC1470g.performCreateView(componentCallbacksC1470g.performGetLayoutInflater(bundle2), null, bundle2);
            View view = componentCallbacksC1470g.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                componentCallbacksC1470g.mView.setTag(R.id.fragment_container_view_tag, componentCallbacksC1470g);
                if (componentCallbacksC1470g.mHidden) {
                    componentCallbacksC1470g.mView.setVisibility(8);
                }
                componentCallbacksC1470g.performViewCreated();
                this.f15221a.m(componentCallbacksC1470g, componentCallbacksC1470g.mView, false);
                componentCallbacksC1470g.mState = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z10 = this.f15224d;
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (z10) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + componentCallbacksC1470g);
                return;
            }
            return;
        }
        try {
            this.f15224d = true;
            boolean z11 = false;
            while (true) {
                int iD = d();
                int i10 = componentCallbacksC1470g.mState;
                A a10 = this.f15222b;
                if (iD == i10) {
                    if (!z11 && i10 == -1 && componentCallbacksC1470g.mRemoving && !componentCallbacksC1470g.isInBackStack() && !componentCallbacksC1470g.mBeingSaved) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + componentCallbacksC1470g);
                        }
                        a10.f14899d.e(componentCallbacksC1470g, true);
                        a10.h(this);
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + componentCallbacksC1470g);
                        }
                        componentCallbacksC1470g.initState();
                    }
                    if (componentCallbacksC1470g.mHiddenChanged) {
                        if (componentCallbacksC1470g.mView != null && (viewGroup = componentCallbacksC1470g.mContainer) != null) {
                            SpecialEffectsController specialEffectsControllerM = SpecialEffectsController.m(viewGroup, componentCallbacksC1470g.getParentFragmentManager());
                            if (componentCallbacksC1470g.mHidden) {
                                specialEffectsControllerM.f(this);
                            } else {
                                specialEffectsControllerM.h(this);
                            }
                        }
                        t tVar = componentCallbacksC1470g.mFragmentManager;
                        if (tVar != null && componentCallbacksC1470g.mAdded && t.L(componentCallbacksC1470g)) {
                            tVar.f15140H = true;
                        }
                        componentCallbacksC1470g.mHiddenChanged = false;
                        componentCallbacksC1470g.onHiddenChanged(componentCallbacksC1470g.mHidden);
                        componentCallbacksC1470g.mChildFragmentManager.o();
                    }
                    return;
                }
                q qVar = this.f15221a;
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (componentCallbacksC1470g.mBeingSaved) {
                                if (a10.f14898c.get(componentCallbacksC1470g.mWho) == null) {
                                    a10.i(n(), componentCallbacksC1470g.mWho);
                                }
                            }
                            g();
                            break;
                        case 1:
                            h();
                            componentCallbacksC1470g.mState = 1;
                            break;
                        case 2:
                            componentCallbacksC1470g.mInLayout = false;
                            componentCallbacksC1470g.mState = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + componentCallbacksC1470g);
                            }
                            if (componentCallbacksC1470g.mBeingSaved) {
                                a10.i(n(), componentCallbacksC1470g.mWho);
                            } else if (componentCallbacksC1470g.mView != null && componentCallbacksC1470g.mSavedViewState == null) {
                                o();
                            }
                            if (componentCallbacksC1470g.mView != null && (viewGroup2 = componentCallbacksC1470g.mContainer) != null) {
                                SpecialEffectsController.m(viewGroup2, componentCallbacksC1470g.getParentFragmentManager()).g(this);
                            }
                            componentCallbacksC1470g.mState = 3;
                            break;
                        case 4:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + componentCallbacksC1470g);
                            }
                            componentCallbacksC1470g.performStop();
                            qVar.l(componentCallbacksC1470g, false);
                            break;
                        case 5:
                            componentCallbacksC1470g.mState = 5;
                            break;
                        case 6:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + componentCallbacksC1470g);
                            }
                            componentCallbacksC1470g.performPause();
                            qVar.f(componentCallbacksC1470g, false);
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (componentCallbacksC1470g.mView != null && (viewGroup3 = componentCallbacksC1470g.mContainer) != null) {
                                SpecialEffectsController.m(viewGroup3, componentCallbacksC1470g.getParentFragmentManager()).e(SpecialEffectsController.Operation.State.from(componentCallbacksC1470g.mView.getVisibility()), this);
                            }
                            componentCallbacksC1470g.mState = 4;
                            break;
                        case 5:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + componentCallbacksC1470g);
                            }
                            componentCallbacksC1470g.performStart();
                            qVar.k(componentCallbacksC1470g, false);
                            break;
                        case 6:
                            componentCallbacksC1470g.mState = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f15224d = false;
        }
    }

    public final void l(@NonNull ClassLoader classLoader) {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        Bundle bundle = componentCallbacksC1470g.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (componentCallbacksC1470g.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            componentCallbacksC1470g.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            componentCallbacksC1470g.mSavedViewState = componentCallbacksC1470g.mSavedFragmentState.getSparseParcelableArray("viewState");
            componentCallbacksC1470g.mSavedViewRegistryState = componentCallbacksC1470g.mSavedFragmentState.getBundle("viewRegistryState");
            y yVar = (y) componentCallbacksC1470g.mSavedFragmentState.getParcelable("state");
            if (yVar != null) {
                componentCallbacksC1470g.mTargetWho = yVar.f15218m;
                componentCallbacksC1470g.mTargetRequestCode = yVar.f15219n;
                Boolean bool = componentCallbacksC1470g.mSavedUserVisibleHint;
                if (bool != null) {
                    componentCallbacksC1470g.mUserVisibleHint = bool.booleanValue();
                    componentCallbacksC1470g.mSavedUserVisibleHint = null;
                } else {
                    componentCallbacksC1470g.mUserVisibleHint = yVar.f15220o;
                }
            }
            if (componentCallbacksC1470g.mUserVisibleHint) {
                return;
            }
            componentCallbacksC1470g.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + componentCallbacksC1470g, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final void m() {
        boolean zRequestFocus;
        String str;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + componentCallbacksC1470g);
        }
        View focusedView = componentCallbacksC1470g.getFocusedView();
        if (focusedView != null) {
            if (focusedView == componentCallbacksC1470g.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(componentCallbacksC1470g);
                    sb2.append(" resulting in focused view ");
                    sb2.append(componentCallbacksC1470g.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == componentCallbacksC1470g.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sb3 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb3.append(focusedView);
                    sb3.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb3.append(str);
                    sb3.append(" on Fragment ");
                    sb3.append(componentCallbacksC1470g);
                    sb3.append(" resulting in focused view ");
                    sb3.append(componentCallbacksC1470g.mView.findFocus());
                    Log.v("FragmentManager", sb3.toString());
                }
            }
        }
        componentCallbacksC1470g.setFocusedView(null);
        componentCallbacksC1470g.performResume();
        this.f15221a.i(componentCallbacksC1470g, false);
        this.f15222b.i(null, componentCallbacksC1470g.mWho);
        componentCallbacksC1470g.mSavedFragmentState = null;
        componentCallbacksC1470g.mSavedViewState = null;
        componentCallbacksC1470g.mSavedViewRegistryState = null;
    }

    @NonNull
    public final Bundle n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (componentCallbacksC1470g.mState == -1 && (bundle = componentCallbacksC1470g.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new y(componentCallbacksC1470g));
        if (componentCallbacksC1470g.mState > 0) {
            Bundle bundle3 = new Bundle();
            componentCallbacksC1470g.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f15221a.j(componentCallbacksC1470g, bundle3, false);
            Bundle bundle4 = new Bundle();
            componentCallbacksC1470g.mSavedStateRegistryController.b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleX = componentCallbacksC1470g.mChildFragmentManager.X();
            if (!bundleX.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleX);
            }
            if (componentCallbacksC1470g.mView != null) {
                o();
            }
            SparseArray<Parcelable> sparseArray = componentCallbacksC1470g.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = componentCallbacksC1470g.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = componentCallbacksC1470g.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void o() {
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15223c;
        if (componentCallbacksC1470g.mView == null) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + componentCallbacksC1470g + " with view " + componentCallbacksC1470g.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        componentCallbacksC1470g.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            componentCallbacksC1470g.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        componentCallbacksC1470g.mViewLifecycleOwner.f14954f.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        componentCallbacksC1470g.mSavedViewRegistryState = bundle;
    }
}

package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.p0;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.e;
import j$.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final x f3524a;

    /* renamed from: b, reason: collision with root package name */
    private final g0 f3525b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f3526c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3527d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f3528e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3531a;

        static {
            int[] iArr = new int[e.b.values().length];
            f3531a = iArr;
            try {
                iArr[e.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3531a[e.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3531a[e.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3531a[e.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(x xVar, g0 g0Var, Fragment fragment) {
        this.f3524a = xVar;
        this.f3525b = g0Var;
        this.f3526c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f3526c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f3526c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        Bundle bundle;
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Bundle bundle2 = this.f3526c.mSavedFragmentState;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        this.f3526c.performActivityCreated(bundle);
        this.f3524a.a(this.f3526c, bundle, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Fragment n02 = FragmentManager.n0(this.f3526c.mContainer);
        Fragment parentFragment = this.f3526c.getParentFragment();
        if (n02 != null && !n02.equals(parentFragment)) {
            Fragment fragment = this.f3526c;
            FragmentStrictMode.q(fragment, n02, fragment.mContainerId);
        }
        int j6 = this.f3525b.j(this.f3526c);
        Fragment fragment2 = this.f3526c;
        fragment2.mContainer.addView(fragment2.mView, j6);
    }

    void c() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Fragment fragment = this.f3526c;
        Fragment fragment2 = fragment.mTarget;
        f0 f0Var = null;
        if (fragment2 != null) {
            f0 n6 = this.f3525b.n(fragment2.mWho);
            if (n6 != null) {
                Fragment fragment3 = this.f3526c;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
                f0Var = n6;
            } else {
                throw new IllegalStateException("Fragment " + this.f3526c + " declared target fragment " + this.f3526c.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (f0Var = this.f3525b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f3526c + " declared target fragment " + this.f3526c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (f0Var != null) {
            f0Var.m();
        }
        Fragment fragment4 = this.f3526c;
        fragment4.mHost = fragment4.mFragmentManager.x0();
        Fragment fragment5 = this.f3526c;
        fragment5.mParentFragment = fragment5.mFragmentManager.A0();
        this.f3524a.g(this.f3526c, false);
        this.f3526c.performAttach();
        this.f3524a.b(this.f3526c, false);
    }

    int d() {
        p0.c.a aVar;
        Fragment fragment = this.f3526c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i6 = this.f3528e;
        int i7 = b.f3531a[fragment.mMaxState.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        i6 = Math.min(i6, -1);
                    } else {
                        i6 = Math.min(i6, 0);
                    }
                } else {
                    i6 = Math.min(i6, 1);
                }
            } else {
                i6 = Math.min(i6, 5);
            }
        }
        Fragment fragment2 = this.f3526c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i6 = Math.max(this.f3528e, 2);
                View view = this.f3526c.mView;
                if (view != null && view.getParent() == null) {
                    i6 = Math.min(i6, 2);
                }
            } else {
                i6 = this.f3528e < 4 ? Math.min(i6, fragment2.mState) : Math.min(i6, 1);
            }
        }
        if (!this.f3526c.mAdded) {
            i6 = Math.min(i6, 1);
        }
        Fragment fragment3 = this.f3526c;
        ViewGroup viewGroup = fragment3.mContainer;
        if (viewGroup != null) {
            aVar = p0.r(viewGroup, fragment3.getParentFragmentManager()).p(this);
        } else {
            aVar = null;
        }
        if (aVar == p0.c.a.ADDING) {
            i6 = Math.min(i6, 6);
        } else if (aVar == p0.c.a.REMOVING) {
            i6 = Math.max(i6, 3);
        } else {
            Fragment fragment4 = this.f3526c;
            if (fragment4.mRemoving) {
                if (fragment4.isInBackStack()) {
                    i6 = Math.min(i6, 1);
                } else {
                    i6 = Math.min(i6, -1);
                }
            }
        }
        Fragment fragment5 = this.f3526c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i6 = Math.min(i6, 4);
        }
        if (FragmentManager.K0(2)) {
            Objects.toString(this.f3526c);
        }
        return i6;
    }

    void e() {
        Bundle bundle;
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Bundle bundle2 = this.f3526c.mSavedFragmentState;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        Fragment fragment = this.f3526c;
        if (!fragment.mIsCreated) {
            this.f3524a.h(fragment, bundle, false);
            this.f3526c.performCreate(bundle);
            this.f3524a.c(this.f3526c, bundle, false);
        } else {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        }
    }

    void f() {
        Bundle bundle;
        String str;
        if (this.f3526c.mFromLayout) {
            return;
        }
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Bundle bundle2 = this.f3526c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater performGetLayoutInflater = this.f3526c.performGetLayoutInflater(bundle);
        Fragment fragment = this.f3526c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i6 = fragment.mContainerId;
            if (i6 != 0) {
                if (i6 != -1) {
                    viewGroup = (ViewGroup) fragment.mFragmentManager.t0().c(this.f3526c.mContainerId);
                    if (viewGroup == null) {
                        Fragment fragment2 = this.f3526c;
                        if (!fragment2.mRestored) {
                            try {
                                str = fragment2.getResources().getResourceName(this.f3526c.mContainerId);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f3526c.mContainerId) + " (" + str + ") for fragment " + this.f3526c);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        FragmentStrictMode.p(this.f3526c, viewGroup);
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f3526c + " for a container view with no id");
                }
            }
        }
        Fragment fragment3 = this.f3526c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(performGetLayoutInflater, viewGroup, bundle);
        if (this.f3526c.mView != null) {
            if (FragmentManager.K0(3)) {
                Objects.toString(this.f3526c);
            }
            this.f3526c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f3526c;
            fragment4.mView.setTag(u.b.f15227a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f3526c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (ViewCompat.T(this.f3526c.mView)) {
                ViewCompat.m0(this.f3526c.mView);
            } else {
                View view = this.f3526c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f3526c.performViewCreated();
            x xVar = this.f3524a;
            Fragment fragment6 = this.f3526c;
            xVar.m(fragment6, fragment6.mView, bundle, false);
            int visibility = this.f3526c.mView.getVisibility();
            this.f3526c.setPostOnViewCreatedAlpha(this.f3526c.mView.getAlpha());
            Fragment fragment7 = this.f3526c;
            if (fragment7.mContainer != null && visibility == 0) {
                View findFocus = fragment7.mView.findFocus();
                if (findFocus != null) {
                    this.f3526c.setFocusedView(findFocus);
                    if (FragmentManager.K0(2)) {
                        findFocus.toString();
                        Objects.toString(this.f3526c);
                    }
                }
                this.f3526c.mView.setAlpha(0.0f);
            }
        }
        this.f3526c.mState = 2;
    }

    void g() {
        boolean z6;
        Fragment f6;
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Fragment fragment = this.f3526c;
        boolean z7 = true;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            Fragment fragment2 = this.f3526c;
            if (!fragment2.mBeingSaved) {
                this.f3525b.B(fragment2.mWho, null);
            }
        }
        if (!z6 && !this.f3525b.p().q(this.f3526c)) {
            String str = this.f3526c.mTargetWho;
            if (str != null && (f6 = this.f3525b.f(str)) != null && f6.mRetainInstance) {
                this.f3526c.mTarget = f6;
            }
            this.f3526c.mState = 0;
            return;
        }
        v vVar = this.f3526c.mHost;
        if (vVar instanceof ViewModelStoreOwner) {
            z7 = this.f3525b.p().n();
        } else if (vVar.f() instanceof Activity) {
            z7 = true ^ ((Activity) vVar.f()).isChangingConfigurations();
        }
        if ((z6 && !this.f3526c.mBeingSaved) || z7) {
            this.f3525b.p().e(this.f3526c);
        }
        this.f3526c.performDestroy();
        this.f3524a.d(this.f3526c, false);
        for (f0 f0Var : this.f3525b.k()) {
            if (f0Var != null) {
                Fragment k6 = f0Var.k();
                if (this.f3526c.mWho.equals(k6.mTargetWho)) {
                    k6.mTarget = this.f3526c;
                    k6.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f3526c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f3525b.f(str2);
        }
        this.f3525b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        Fragment fragment = this.f3526c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f3526c.performDestroyView();
        this.f3524a.n(this.f3526c, false);
        Fragment fragment2 = this.f3526c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.k(null);
        this.f3526c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        this.f3526c.performDetach();
        this.f3524a.e(this.f3526c, false);
        Fragment fragment = this.f3526c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((fragment.mRemoving && !fragment.isInBackStack()) || this.f3525b.p().q(this.f3526c)) {
            if (FragmentManager.K0(3)) {
                Objects.toString(this.f3526c);
            }
            this.f3526c.initState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        Bundle bundle;
        Fragment fragment = this.f3526c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.K0(3)) {
                Objects.toString(this.f3526c);
            }
            Bundle bundle2 = this.f3526c.mSavedFragmentState;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            Fragment fragment2 = this.f3526c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle), null, bundle);
            View view = this.f3526c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f3526c;
                fragment3.mView.setTag(u.b.f15227a, fragment3);
                Fragment fragment4 = this.f3526c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f3526c.performViewCreated();
                x xVar = this.f3524a;
                Fragment fragment5 = this.f3526c;
                xVar.m(fragment5, fragment5.mView, bundle, false);
                this.f3526c.mState = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k() {
        return this.f3526c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f3527d) {
            if (FragmentManager.K0(2)) {
                Objects.toString(k());
                return;
            }
            return;
        }
        try {
            this.f3527d = true;
            boolean z6 = false;
            while (true) {
                int d6 = d();
                Fragment fragment = this.f3526c;
                int i6 = fragment.mState;
                if (d6 != i6) {
                    if (d6 > i6) {
                        switch (i6 + 1) {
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
                                if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                    p0.r(viewGroup3, fragment.getParentFragmentManager()).f(p0.c.b.c(this.f3526c.mView.getVisibility()), this);
                                }
                                this.f3526c.mState = 4;
                                break;
                            case 5:
                                t();
                                break;
                            case 6:
                                fragment.mState = 6;
                                break;
                            case 7:
                                p();
                                break;
                        }
                    } else {
                        switch (i6 - 1) {
                            case androidx.viewpager.widget.a.POSITION_UNCHANGED /* -1 */:
                                i();
                                break;
                            case 0:
                                if (fragment.mBeingSaved && this.f3525b.q(fragment.mWho) == null) {
                                    this.f3525b.B(this.f3526c.mWho, q());
                                }
                                g();
                                break;
                            case 1:
                                h();
                                this.f3526c.mState = 1;
                                break;
                            case 2:
                                fragment.mInLayout = false;
                                fragment.mState = 2;
                                break;
                            case 3:
                                if (FragmentManager.K0(3)) {
                                    Objects.toString(this.f3526c);
                                }
                                Fragment fragment2 = this.f3526c;
                                if (fragment2.mBeingSaved) {
                                    this.f3525b.B(fragment2.mWho, q());
                                } else if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                    r();
                                }
                                Fragment fragment3 = this.f3526c;
                                if (fragment3.mView != null && (viewGroup2 = fragment3.mContainer) != null) {
                                    p0.r(viewGroup2, fragment3.getParentFragmentManager()).h(this);
                                }
                                this.f3526c.mState = 3;
                                break;
                            case 4:
                                u();
                                break;
                            case 5:
                                fragment.mState = 5;
                                break;
                            case 6:
                                n();
                                break;
                        }
                    }
                    z6 = true;
                } else {
                    if (!z6 && i6 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f3526c.mBeingSaved) {
                        if (FragmentManager.K0(3)) {
                            Objects.toString(this.f3526c);
                        }
                        this.f3525b.p().e(this.f3526c);
                        this.f3525b.s(this);
                        if (FragmentManager.K0(3)) {
                            Objects.toString(this.f3526c);
                        }
                        this.f3526c.initState();
                    }
                    Fragment fragment4 = this.f3526c;
                    if (fragment4.mHiddenChanged) {
                        if (fragment4.mView != null && (viewGroup = fragment4.mContainer) != null) {
                            p0 r6 = p0.r(viewGroup, fragment4.getParentFragmentManager());
                            if (this.f3526c.mHidden) {
                                r6.g(this);
                            } else {
                                r6.i(this);
                            }
                        }
                        Fragment fragment5 = this.f3526c;
                        FragmentManager fragmentManager = fragment5.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.I0(fragment5);
                        }
                        Fragment fragment6 = this.f3526c;
                        fragment6.mHiddenChanged = false;
                        fragment6.onHiddenChanged(fragment6.mHidden);
                        this.f3526c.mChildFragmentManager.K();
                    }
                    this.f3527d = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.f3527d = false;
            throw th;
        }
    }

    void n() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        this.f3526c.performPause();
        this.f3524a.f(this.f3526c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ClassLoader classLoader) {
        Bundle bundle = this.f3526c.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (this.f3526c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                this.f3526c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            Fragment fragment = this.f3526c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f3526c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f3526c.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.f3526c;
                fragment3.mTargetWho = fragmentState.f3489o;
                fragment3.mTargetRequestCode = fragmentState.f3490p;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f3526c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.f3491q;
                }
            }
            Fragment fragment4 = this.f3526c;
            if (!fragment4.mUserVisibleHint) {
                fragment4.mDeferStart = true;
            }
        }
    }

    void p() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        View focusedView = this.f3526c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.K0(2)) {
                focusedView.toString();
                Objects.toString(this.f3526c);
                Objects.toString(this.f3526c.mView.findFocus());
            }
        }
        this.f3526c.setFocusedView(null);
        this.f3526c.performResume();
        this.f3524a.i(this.f3526c, false);
        this.f3525b.B(this.f3526c.mWho, null);
        Fragment fragment = this.f3526c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f3526c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.f3526c));
        if (this.f3526c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f3526c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f3524a.j(this.f3526c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f3526c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle m12 = this.f3526c.mChildFragmentManager.m1();
            if (!m12.isEmpty()) {
                bundle2.putBundle("childFragmentManager", m12);
            }
            if (this.f3526c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f3526c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f3526c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f3526c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f3526c.mView != null) {
            if (FragmentManager.K0(2)) {
                Objects.toString(this.f3526c);
                Objects.toString(this.f3526c.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f3526c.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f3526c.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f3526c.mViewLifecycleOwner.e(bundle);
            if (!bundle.isEmpty()) {
                this.f3526c.mSavedViewRegistryState = bundle;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i6) {
        this.f3528e = i6;
    }

    void t() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        this.f3526c.performStart();
        this.f3524a.k(this.f3526c, false);
    }

    void u() {
        if (FragmentManager.K0(3)) {
            Objects.toString(this.f3526c);
        }
        this.f3526c.performStop();
        this.f3524a.l(this.f3526c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(x xVar, g0 g0Var, ClassLoader classLoader, u uVar, Bundle bundle) {
        this.f3524a = xVar;
        this.f3525b = g0Var;
        Fragment a7 = ((FragmentState) bundle.getParcelable("state")).a(uVar, classLoader);
        this.f3526c = a7;
        a7.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a7.setArguments(bundle2);
        if (FragmentManager.K0(2)) {
            Objects.toString(a7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3529b;

        a(View view) {
            this.f3529b = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f3529b.removeOnAttachStateChangeListener(this);
            ViewCompat.m0(this.f3529b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(x xVar, g0 g0Var, Fragment fragment, Bundle bundle) {
        this.f3524a = xVar;
        this.f3525b = g0Var;
        this.f3526c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}

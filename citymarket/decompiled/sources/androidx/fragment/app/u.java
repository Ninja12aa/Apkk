package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.k0;
import androidx.fragment.app.c0;
import androidx.lifecycle.i;
import androidx.lifecycle.n0;

/* loaded from: classes.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    private final m f3707a;

    /* renamed from: b, reason: collision with root package name */
    private final v f3708b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f3709c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3710d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f3711e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3712a;

        a(View view) {
            this.f3712a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f3712a.removeOnAttachStateChangeListener(this);
            k0.p0(this.f3712a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3714a;

        static {
            int[] iArr = new int[i.b.values().length];
            f3714a = iArr;
            try {
                iArr[i.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3714a[i.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3714a[i.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3714a[i.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    u(m mVar, v vVar, Fragment fragment) {
        this.f3707a = mVar;
        this.f3708b = vVar;
        this.f3709c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f3709c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f3709c.mView) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f3709c.performSaveInstanceState(bundle);
        this.f3707a.j(this.f3709c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f3709c.mView != null) {
            s();
        }
        if (this.f3709c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f3709c.mSavedViewState);
        }
        if (this.f3709c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f3709c.mSavedViewRegistryState);
        }
        if (!this.f3709c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f3709c.mUserVisibleHint);
        }
        return bundle;
    }

    void a() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        m mVar = this.f3707a;
        Fragment fragment2 = this.f3709c;
        mVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    void b() {
        int j10 = this.f3708b.j(this.f3709c);
        Fragment fragment = this.f3709c;
        fragment.mContainer.addView(fragment.mView, j10);
    }

    void c() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        Fragment fragment2 = fragment.mTarget;
        u uVar = null;
        if (fragment2 != null) {
            u m10 = this.f3708b.m(fragment2.mWho);
            if (m10 == null) {
                throw new IllegalStateException("Fragment " + this.f3709c + " declared target fragment " + this.f3709c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f3709c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            uVar = m10;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (uVar = this.f3708b.m(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f3709c + " declared target fragment " + this.f3709c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (uVar != null && (n.P || uVar.k().mState < 1)) {
            uVar.m();
        }
        Fragment fragment4 = this.f3709c;
        fragment4.mHost = fragment4.mFragmentManager.t0();
        Fragment fragment5 = this.f3709c;
        fragment5.mParentFragment = fragment5.mFragmentManager.w0();
        this.f3707a.g(this.f3709c, false);
        this.f3709c.performAttach();
        this.f3707a.b(this.f3709c, false);
    }

    int d() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f3709c;
        if (fragment2.mFragmentManager == null) {
            return fragment2.mState;
        }
        int i10 = this.f3711e;
        int i11 = b.f3714a[fragment2.mMaxState.ordinal()];
        if (i11 != 1) {
            i10 = i11 != 2 ? i11 != 3 ? i11 != 4 ? Math.min(i10, -1) : Math.min(i10, 0) : Math.min(i10, 1) : Math.min(i10, 5);
        }
        Fragment fragment3 = this.f3709c;
        if (fragment3.mFromLayout) {
            if (fragment3.mInLayout) {
                i10 = Math.max(this.f3711e, 2);
                View view = this.f3709c.mView;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f3711e < 4 ? Math.min(i10, fragment3.mState) : Math.min(i10, 1);
            }
        }
        if (!this.f3709c.mAdded) {
            i10 = Math.min(i10, 1);
        }
        c0.e.b l10 = (!n.P || (viewGroup = (fragment = this.f3709c).mContainer) == null) ? null : c0.n(viewGroup, fragment.getParentFragmentManager()).l(this);
        if (l10 == c0.e.b.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (l10 == c0.e.b.REMOVING) {
            i10 = Math.max(i10, 3);
        } else {
            Fragment fragment4 = this.f3709c;
            if (fragment4.mRemoving) {
                i10 = fragment4.isInBackStack() ? Math.min(i10, 1) : Math.min(i10, -1);
            }
        }
        Fragment fragment5 = this.f3709c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i10 = Math.min(i10, 4);
        }
        if (n.F0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + this.f3709c);
        }
        return i10;
    }

    void e() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f3709c.mState = 1;
            return;
        }
        this.f3707a.h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f3709c;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        m mVar = this.f3707a;
        Fragment fragment3 = this.f3709c;
        mVar.c(fragment3, fragment3.mSavedFragmentState, false);
    }

    void f() {
        String str;
        if (this.f3709c.mFromLayout) {
            return;
        }
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        LayoutInflater performGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.f3709c;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i10 = fragment2.mContainerId;
            if (i10 == 0) {
                viewGroup = null;
            } else {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f3709c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.mFragmentManager.o0().c(this.f3709c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f3709c;
                    if (!fragment3.mRestored) {
                        try {
                            str = fragment3.getResources().getResourceName(this.f3709c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f3709c.mContainerId) + " (" + str + ") for fragment " + this.f3709c);
                    }
                }
            }
        }
        Fragment fragment4 = this.f3709c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(performGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.f3709c.mView;
        if (view != null) {
            boolean z10 = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f3709c;
            fragment5.mView.setTag(f0.b.f27738a, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f3709c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (k0.V(this.f3709c.mView)) {
                k0.p0(this.f3709c.mView);
            } else {
                View view2 = this.f3709c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f3709c.performViewCreated();
            m mVar = this.f3707a;
            Fragment fragment7 = this.f3709c;
            mVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.f3709c.mView.getVisibility();
            float alpha = this.f3709c.mView.getAlpha();
            if (n.P) {
                this.f3709c.setPostOnViewCreatedAlpha(alpha);
                Fragment fragment8 = this.f3709c;
                if (fragment8.mContainer != null && visibility == 0) {
                    View findFocus = fragment8.mView.findFocus();
                    if (findFocus != null) {
                        this.f3709c.setFocusedView(findFocus);
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f3709c);
                        }
                    }
                    this.f3709c.mView.setAlpha(0.0f);
                }
            } else {
                Fragment fragment9 = this.f3709c;
                if (visibility == 0 && fragment9.mContainer != null) {
                    z10 = true;
                }
                fragment9.mIsNewlyAdded = z10;
            }
        }
        this.f3709c.mState = 2;
    }

    void g() {
        Fragment f10;
        if (n.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        boolean z10 = true;
        boolean z11 = fragment.mRemoving && !fragment.isInBackStack();
        if (!z11 && !this.f3708b.o().l(this.f3709c)) {
            String str = this.f3709c.mTargetWho;
            if (str != null && (f10 = this.f3708b.f(str)) != null && f10.mRetainInstance) {
                this.f3709c.mTarget = f10;
            }
            this.f3709c.mState = 0;
            return;
        }
        k kVar = this.f3709c.mHost;
        if (kVar instanceof n0) {
            z10 = this.f3708b.o().i();
        } else if (kVar.f() instanceof Activity) {
            z10 = true ^ ((Activity) kVar.f()).isChangingConfigurations();
        }
        if (z11 || z10) {
            this.f3708b.o().c(this.f3709c);
        }
        this.f3709c.performDestroy();
        this.f3707a.d(this.f3709c, false);
        for (u uVar : this.f3708b.k()) {
            if (uVar != null) {
                Fragment k10 = uVar.k();
                if (this.f3709c.mWho.equals(k10.mTargetWho)) {
                    k10.mTarget = this.f3709c;
                    k10.mTargetWho = null;
                }
            }
        }
        Fragment fragment2 = this.f3709c;
        String str2 = fragment2.mTargetWho;
        if (str2 != null) {
            fragment2.mTarget = this.f3708b.f(str2);
        }
        this.f3708b.q(this);
    }

    void h() {
        View view;
        if (n.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f3709c);
        }
        Fragment fragment = this.f3709c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f3709c.performDestroyView();
        this.f3707a.n(this.f3709c, false);
        Fragment fragment2 = this.f3709c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f3709c.mInLayout = false;
    }

    void i() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f3709c);
        }
        this.f3709c.performDetach();
        this.f3707a.e(this.f3709c, false);
        Fragment fragment = this.f3709c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f3708b.o().l(this.f3709c)) {
            return;
        }
        if (n.F0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f3709c);
        }
        this.f3709c.initState();
    }

    void j() {
        Fragment fragment = this.f3709c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (n.F0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3709c);
            }
            Fragment fragment2 = this.f3709c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f3709c.mSavedFragmentState);
            View view = this.f3709c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f3709c;
                fragment3.mView.setTag(f0.b.f27738a, fragment3);
                Fragment fragment4 = this.f3709c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f3709c.performViewCreated();
                m mVar = this.f3707a;
                Fragment fragment5 = this.f3709c;
                mVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f3709c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f3709c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f3710d) {
            if (n.F0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f3710d = true;
            while (true) {
                int d10 = d();
                Fragment fragment = this.f3709c;
                int i10 = fragment.mState;
                if (d10 == i10) {
                    if (n.P && fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            c0 n10 = c0.n(viewGroup, fragment.getParentFragmentManager());
                            if (this.f3709c.mHidden) {
                                n10.c(this);
                            } else {
                                n10.e(this);
                            }
                        }
                        Fragment fragment2 = this.f3709c;
                        n nVar = fragment2.mFragmentManager;
                        if (nVar != null) {
                            nVar.D0(fragment2);
                        }
                        Fragment fragment3 = this.f3709c;
                        fragment3.mHiddenChanged = false;
                        fragment3.onHiddenChanged(fragment3.mHidden);
                    }
                    this.f3710d = false;
                    return;
                }
                if (d10 <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.f3709c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (n.F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f3709c);
                            }
                            Fragment fragment4 = this.f3709c;
                            if (fragment4.mView != null && fragment4.mSavedViewState == null) {
                                s();
                            }
                            Fragment fragment5 = this.f3709c;
                            if (fragment5.mView != null && (viewGroup3 = fragment5.mContainer) != null) {
                                c0.n(viewGroup3, fragment5.getParentFragmentManager()).d(this);
                            }
                            this.f3709c.mState = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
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
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                c0.n(viewGroup2, fragment.getParentFragmentManager()).b(c0.e.c.b(this.f3709c.mView.getVisibility()), this);
                            }
                            this.f3709c.mState = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            this.f3710d = false;
            throw th;
        }
    }

    void n() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f3709c);
        }
        this.f3709c.performPause();
        this.f3707a.f(this.f3709c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f3709c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f3709c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f3709c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f3709c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.f3709c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f3709c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.f3709c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f3709c;
        if (fragment6.mUserVisibleHint) {
            return;
        }
        fragment6.mDeferStart = true;
    }

    void p() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f3709c);
        }
        View focusedView = this.f3709c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean requestFocus = focusedView.requestFocus();
            if (n.F0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(requestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f3709c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f3709c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f3709c.setFocusedView(null);
        this.f3709c.performResume();
        this.f3707a.i(this.f3709c, false);
        Fragment fragment = this.f3709c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    t r() {
        t tVar = new t(this.f3709c);
        Fragment fragment = this.f3709c;
        if (fragment.mState <= -1 || tVar.f3706m != null) {
            tVar.f3706m = fragment.mSavedFragmentState;
        } else {
            Bundle q10 = q();
            tVar.f3706m = q10;
            if (this.f3709c.mTargetWho != null) {
                if (q10 == null) {
                    tVar.f3706m = new Bundle();
                }
                tVar.f3706m.putString("android:target_state", this.f3709c.mTargetWho);
                int i10 = this.f3709c.mTargetRequestCode;
                if (i10 != 0) {
                    tVar.f3706m.putInt("android:target_req_state", i10);
                }
            }
        }
        return tVar;
    }

    void s() {
        if (this.f3709c.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f3709c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f3709c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f3709c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f3709c.mSavedViewRegistryState = bundle;
    }

    void t(int i10) {
        this.f3711e = i10;
    }

    void u() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f3709c);
        }
        this.f3709c.performStart();
        this.f3707a.k(this.f3709c, false);
    }

    void v() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f3709c);
        }
        this.f3709c.performStop();
        this.f3707a.l(this.f3709c, false);
    }

    u(m mVar, v vVar, Fragment fragment, t tVar) {
        this.f3707a = mVar;
        this.f3708b = vVar;
        this.f3709c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = tVar.f3706m;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    u(m mVar, v vVar, ClassLoader classLoader, j jVar, t tVar) {
        this.f3707a = mVar;
        this.f3708b = vVar;
        Fragment instantiate = jVar.instantiate(classLoader, tVar.f3694a);
        this.f3709c = instantiate;
        Bundle bundle = tVar.f3703j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        instantiate.setArguments(tVar.f3703j);
        instantiate.mWho = tVar.f3695b;
        instantiate.mFromLayout = tVar.f3696c;
        instantiate.mRestored = true;
        instantiate.mFragmentId = tVar.f3697d;
        instantiate.mContainerId = tVar.f3698e;
        instantiate.mTag = tVar.f3699f;
        instantiate.mRetainInstance = tVar.f3700g;
        instantiate.mRemoving = tVar.f3701h;
        instantiate.mDetached = tVar.f3702i;
        instantiate.mHidden = tVar.f3704k;
        instantiate.mMaxState = i.b.values()[tVar.f3705l];
        Bundle bundle2 = tVar.f3706m;
        instantiate.mSavedFragmentState = bundle2 == null ? new Bundle() : bundle2;
        if (n.F0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }
}

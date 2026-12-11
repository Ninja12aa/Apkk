package androidx.fragment.app;

import B.AbstractC0020i;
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
import androidx.lifecycle.EnumC0690o;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import mx.kelder.R;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final N f6054a;

    /* renamed from: b, reason: collision with root package name */
    public final r0 f6055b;

    /* renamed from: c, reason: collision with root package name */
    public final H f6056c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6057d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f6058e = -1;

    public q0(N n4, r0 r0Var, H h6) {
        this.f6054a = n4;
        this.f6055b = r0Var;
        this.f6056c = h6;
    }

    public final void a() {
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + h6);
        }
        Bundle bundle = h6.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        h6.performActivityCreated(bundle2);
        this.f6054a.a(h6, bundle2, false);
    }

    public final void b() {
        H h6;
        View view;
        View view2;
        int i5 = -1;
        H h7 = this.f6056c;
        View view3 = h7.mContainer;
        while (true) {
            h6 = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            H h8 = tag instanceof H ? (H) tag : null;
            if (h8 != null) {
                h6 = h8;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        H parentFragment = h7.getParentFragment();
        if (h6 != null && !h6.equals(parentFragment)) {
            int i6 = h7.mContainerId;
            M0.c cVar = M0.d.f2465a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(h7);
            sb.append(" within the view of parent fragment ");
            sb.append(h6);
            sb.append(" via container with ID ");
            M0.d.b(new M0.a(h7, AbstractC0020i.k(sb, i6, " without using parent's childFragmentManager")));
            M0.d.a(h7).getClass();
        }
        r0 r0Var = this.f6055b;
        r0Var.getClass();
        ViewGroup viewGroup = h7.mContainer;
        if (viewGroup != null) {
            ArrayList arrayList = r0Var.f6060a;
            int indexOf = arrayList.indexOf(h7);
            int i7 = indexOf - 1;
            while (true) {
                if (i7 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        H h9 = (H) arrayList.get(indexOf);
                        if (h9.mContainer == viewGroup && (view = h9.mView) != null) {
                            i5 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    H h10 = (H) arrayList.get(i7);
                    if (h10.mContainer == viewGroup && (view2 = h10.mView) != null) {
                        i5 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i7--;
                }
            }
        }
        h7.mContainer.addView(h7.mView, i5);
    }

    public final void c() {
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "moveto ATTACHED: " + h6);
        }
        H h7 = h6.mTarget;
        q0 q0Var = null;
        r0 r0Var = this.f6055b;
        if (h7 != null) {
            q0 q0Var2 = (q0) r0Var.f6061b.get(h7.mWho);
            if (q0Var2 == null) {
                throw new IllegalStateException("Fragment " + h6 + " declared target fragment " + h6.mTarget + " that does not belong to this FragmentManager!");
            }
            h6.mTargetWho = h6.mTarget.mWho;
            h6.mTarget = null;
            q0Var = q0Var2;
        } else {
            String str = h6.mTargetWho;
            if (str != null && (q0Var = (q0) r0Var.f6061b.get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(h6);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0020i.m(sb, h6.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (q0Var != null) {
            q0Var.k();
        }
        j0 j0Var = h6.mFragmentManager;
        h6.mHost = j0Var.f5990v;
        h6.mParentFragment = j0Var.f5992x;
        N n4 = this.f6054a;
        n4.g(h6, false);
        h6.performAttach();
        n4.b(h6, false);
    }

    public final int d() {
        H h6 = this.f6056c;
        if (h6.mFragmentManager == null) {
            return h6.mState;
        }
        int i5 = this.f6058e;
        int ordinal = h6.mMaxState.ordinal();
        if (ordinal == 1) {
            i5 = Math.min(i5, 0);
        } else if (ordinal == 2) {
            i5 = Math.min(i5, 1);
        } else if (ordinal == 3) {
            i5 = Math.min(i5, 5);
        } else if (ordinal != 4) {
            i5 = Math.min(i5, -1);
        }
        if (h6.mFromLayout) {
            if (h6.mInLayout) {
                i5 = Math.max(this.f6058e, 2);
                View view = h6.mView;
                if (view != null && view.getParent() == null) {
                    i5 = Math.min(i5, 2);
                }
            } else {
                i5 = this.f6058e < 4 ? Math.min(i5, h6.mState) : Math.min(i5, 1);
            }
        }
        if (!h6.mAdded) {
            i5 = Math.min(i5, 1);
        }
        ViewGroup viewGroup = h6.mContainer;
        if (viewGroup != null) {
            C0666p j = C0666p.j(viewGroup, h6.getParentFragmentManager());
            j.getClass();
            F0 g2 = j.g(h6);
            int i6 = g2 != null ? g2.f5852b : 0;
            F0 h7 = j.h(h6);
            r5 = h7 != null ? h7.f5852b : 0;
            int i7 = i6 == 0 ? -1 : G0.f5863a[AbstractC1781v.j(i6)];
            if (i7 != -1 && i7 != 1) {
                r5 = i6;
            }
        }
        if (r5 == 2) {
            i5 = Math.min(i5, 6);
        } else if (r5 == 3) {
            i5 = Math.max(i5, 3);
        } else if (h6.mRemoving) {
            i5 = h6.isInBackStack() ? Math.min(i5, 1) : Math.min(i5, -1);
        }
        if (h6.mDeferStart && h6.mState < 5) {
            i5 = Math.min(i5, 4);
        }
        if (h6.mTransitioning && h6.mContainer != null) {
            i5 = Math.max(i5, 3);
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i5 + " for " + h6);
        }
        return i5;
    }

    public final void e() {
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "moveto CREATED: " + h6);
        }
        Bundle bundle = h6.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (h6.mIsCreated) {
            h6.mState = 1;
            h6.restoreChildFragmentState();
        } else {
            N n4 = this.f6054a;
            n4.h(h6, bundle2, false);
            h6.performCreate(bundle2);
            n4.c(h6, bundle2, false);
        }
    }

    public final void f() {
        String str;
        H h6 = this.f6056c;
        if (h6.mFromLayout) {
            return;
        }
        if (j0.J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + h6);
        }
        Bundle bundle = h6.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater performGetLayoutInflater = h6.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = h6.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i5 = h6.mContainerId;
            if (i5 != 0) {
                if (i5 == -1) {
                    throw new IllegalArgumentException(android.support.v4.media.session.a.m("Cannot create fragment ", h6, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) h6.mFragmentManager.f5991w.b(i5);
                if (viewGroup == null) {
                    if (!h6.mRestored) {
                        try {
                            str = h6.getResources().getResourceName(h6.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(h6.mContainerId) + " (" + str + ") for fragment " + h6);
                    }
                } else if (!(viewGroup instanceof Q)) {
                    M0.c cVar = M0.d.f2465a;
                    M0.d.b(new M0.a(h6, "Attempting to add fragment " + h6 + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    M0.d.a(h6).getClass();
                }
            }
        }
        h6.mContainer = viewGroup;
        h6.performCreateView(performGetLayoutInflater, viewGroup, bundle2);
        if (h6.mView != null) {
            if (j0.J(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + h6);
            }
            h6.mView.setSaveFromParentEnabled(false);
            h6.mView.setTag(R.id.fragment_container_view_tag, h6);
            if (viewGroup != null) {
                b();
            }
            if (h6.mHidden) {
                h6.mView.setVisibility(8);
            }
            if (h6.mView.isAttachedToWindow()) {
                View view = h6.mView;
                Field field = w0.I.f12291a;
                view.requestApplyInsets();
            } else {
                View view2 = h6.mView;
                view2.addOnAttachStateChangeListener(new p0(view2));
            }
            h6.performViewCreated();
            this.f6054a.m(h6, h6.mView, bundle2, false);
            int visibility = h6.mView.getVisibility();
            h6.setPostOnViewCreatedAlpha(h6.mView.getAlpha());
            if (h6.mContainer != null && visibility == 0) {
                View findFocus = h6.mView.findFocus();
                if (findFocus != null) {
                    h6.setFocusedView(findFocus);
                    if (j0.J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + h6);
                    }
                }
                h6.mView.setAlpha(0.0f);
            }
        }
        h6.mState = 2;
    }

    public final void g() {
        H b2;
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "movefrom CREATED: " + h6);
        }
        boolean z2 = true;
        boolean z6 = h6.mRemoving && !h6.isInBackStack();
        r0 r0Var = this.f6055b;
        if (z6 && !h6.mBeingSaved) {
            r0Var.i(null, h6.mWho);
        }
        if (!z6) {
            m0 m0Var = r0Var.f6063d;
            if (!((m0Var.f6010d.containsKey(h6.mWho) && m0Var.f6013g) ? m0Var.f6014h : true)) {
                String str = h6.mTargetWho;
                if (str != null && (b2 = r0Var.b(str)) != null && b2.mRetainInstance) {
                    h6.mTarget = b2;
                }
                h6.mState = 0;
                return;
            }
        }
        T t3 = h6.mHost;
        if (t3 instanceof androidx.lifecycle.e0) {
            z2 = r0Var.f6063d.f6014h;
        } else {
            M m6 = t3.f5883T;
            if (m6 != null) {
                z2 = true ^ m6.isChangingConfigurations();
            }
        }
        if ((z6 && !h6.mBeingSaved) || z2) {
            r0Var.f6063d.d(h6, false);
        }
        h6.performDestroy();
        this.f6054a.d(h6, false);
        Iterator it = r0Var.d().iterator();
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            if (q0Var != null) {
                String str2 = h6.mWho;
                H h7 = q0Var.f6056c;
                if (str2.equals(h7.mTargetWho)) {
                    h7.mTarget = h6;
                    h7.mTargetWho = null;
                }
            }
        }
        String str3 = h6.mTargetWho;
        if (str3 != null) {
            h6.mTarget = r0Var.b(str3);
        }
        r0Var.h(this);
    }

    public final void h() {
        View view;
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + h6);
        }
        ViewGroup viewGroup = h6.mContainer;
        if (viewGroup != null && (view = h6.mView) != null) {
            viewGroup.removeView(view);
        }
        h6.performDestroyView();
        this.f6054a.n(h6, false);
        h6.mContainer = null;
        h6.mView = null;
        h6.mViewLifecycleOwner = null;
        h6.mViewLifecycleOwnerLiveData.setValue(null);
        h6.mInLayout = false;
    }

    public final void i() {
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + h6);
        }
        h6.performDetach();
        this.f6054a.e(h6, false);
        h6.mState = -1;
        h6.mHost = null;
        h6.mParentFragment = null;
        h6.mFragmentManager = null;
        if (!h6.mRemoving || h6.isInBackStack()) {
            m0 m0Var = this.f6055b.f6063d;
            if (!((m0Var.f6010d.containsKey(h6.mWho) && m0Var.f6013g) ? m0Var.f6014h : true)) {
                return;
            }
        }
        if (j0.J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + h6);
        }
        h6.initState();
    }

    public final void j() {
        H h6 = this.f6056c;
        if (h6.mFromLayout && h6.mInLayout && !h6.mPerformedCreateView) {
            if (j0.J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + h6);
            }
            Bundle bundle = h6.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            h6.performCreateView(h6.performGetLayoutInflater(bundle2), null, bundle2);
            View view = h6.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                h6.mView.setTag(R.id.fragment_container_view_tag, h6);
                if (h6.mHidden) {
                    h6.mView.setVisibility(8);
                }
                h6.performViewCreated();
                this.f6054a.m(h6, h6.mView, bundle2, false);
                h6.mState = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b4, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.q0.k():void");
    }

    public final void l(ClassLoader classLoader) {
        H h6 = this.f6056c;
        Bundle bundle = h6.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (h6.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            h6.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            h6.mSavedViewState = h6.mSavedFragmentState.getSparseParcelableArray("viewState");
            h6.mSavedViewRegistryState = h6.mSavedFragmentState.getBundle("viewRegistryState");
            o0 o0Var = (o0) h6.mSavedFragmentState.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
            if (o0Var != null) {
                h6.mTargetWho = o0Var.f6043d0;
                h6.mTargetRequestCode = o0Var.f6044e0;
                Boolean bool = h6.mSavedUserVisibleHint;
                if (bool != null) {
                    h6.mUserVisibleHint = bool.booleanValue();
                    h6.mSavedUserVisibleHint = null;
                } else {
                    h6.mUserVisibleHint = o0Var.f6045f0;
                }
            }
            if (h6.mUserVisibleHint) {
                return;
            }
            h6.mDeferStart = true;
        } catch (BadParcelableException e6) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + h6, e6);
        }
    }

    public final void m() {
        boolean J5 = j0.J(3);
        H h6 = this.f6056c;
        if (J5) {
            Log.d("FragmentManager", "moveto RESUMED: " + h6);
        }
        View focusedView = h6.getFocusedView();
        if (focusedView != null) {
            if (focusedView != h6.mView) {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != h6.mView) {
                    }
                }
            }
            boolean requestFocus = focusedView.requestFocus();
            if (j0.J(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(h6);
                sb.append(" resulting in focused view ");
                sb.append(h6.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        h6.setFocusedView(null);
        h6.performResume();
        this.f6054a.i(h6, false);
        this.f6055b.i(null, h6.mWho);
        h6.mSavedFragmentState = null;
        h6.mSavedViewState = null;
        h6.mSavedViewRegistryState = null;
    }

    public final Bundle n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        H h6 = this.f6056c;
        if (h6.mState == -1 && (bundle = h6.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, new o0(h6));
        if (h6.mState > -1) {
            Bundle bundle3 = new Bundle();
            h6.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f6054a.j(h6, bundle3, false);
            Bundle bundle4 = new Bundle();
            h6.mSavedStateRegistryController.c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle U3 = h6.mChildFragmentManager.U();
            if (!U3.isEmpty()) {
                bundle2.putBundle("childFragmentManager", U3);
            }
            if (h6.mView != null) {
                o();
            }
            SparseArray<Parcelable> sparseArray = h6.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = h6.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = h6.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void o() {
        H h6 = this.f6056c;
        if (h6.mView == null) {
            return;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + h6 + " with view " + h6.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        h6.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            h6.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        h6.mViewLifecycleOwner.f5818W.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        h6.mSavedViewRegistryState = bundle;
    }

    public q0(N n4, r0 r0Var, ClassLoader classLoader, C0646b0 c0646b0, Bundle bundle) {
        this.f6054a = n4;
        this.f6055b = r0Var;
        o0 o0Var = (o0) bundle.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
        H instantiate = H.instantiate(c0646b0.f5928a.f5990v.f5883T, o0Var.f6032S, null);
        instantiate.mWho = o0Var.f6033T;
        instantiate.mFromLayout = o0Var.f6034U;
        instantiate.mRestored = true;
        instantiate.mFragmentId = o0Var.f6035V;
        instantiate.mContainerId = o0Var.f6036W;
        instantiate.mTag = o0Var.f6037X;
        instantiate.mRetainInstance = o0Var.f6038Y;
        instantiate.mRemoving = o0Var.f6039Z;
        instantiate.mDetached = o0Var.f6040a0;
        instantiate.mHidden = o0Var.f6041b0;
        instantiate.mMaxState = EnumC0690o.values()[o0Var.f6042c0];
        instantiate.mTargetWho = o0Var.f6043d0;
        instantiate.mTargetRequestCode = o0Var.f6044e0;
        instantiate.mUserVisibleHint = o0Var.f6045f0;
        this.f6056c = instantiate;
        instantiate.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        instantiate.setArguments(bundle2);
        if (j0.J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }

    public q0(N n4, r0 r0Var, H h6, Bundle bundle) {
        this.f6054a = n4;
        this.f6055b = r0Var;
        this.f6056c = h6;
        h6.mSavedViewState = null;
        h6.mSavedViewRegistryState = null;
        h6.mBackStackNesting = 0;
        h6.mInLayout = false;
        h6.mAdded = false;
        H h7 = h6.mTarget;
        h6.mTargetWho = h7 != null ? h7.mWho : null;
        h6.mTarget = null;
        h6.mSavedFragmentState = bundle;
        h6.mArguments = bundle.getBundle("arguments");
    }
}

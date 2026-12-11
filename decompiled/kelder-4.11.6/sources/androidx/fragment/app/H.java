package androidx.fragment.app;

import B.AbstractC0020i;
import X2.AbstractC0328t4;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0685j;
import androidx.lifecycle.InterfaceC0695u;
import g.AbstractC1332c;
import g.AbstractC1337h;
import g.C1339j;
import g.InterfaceC1331b;
import h.AbstractC1423b;
import h0.C1440k;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import mx.kelder.R;
import q.InterfaceC1685a;

/* loaded from: classes.dex */
public abstract class H implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0695u, androidx.lifecycle.e0, InterfaceC0685j, b1.g {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    E mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    androidx.lifecycle.b0 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    j0 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    T mHost;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    C0697w mLifecycleRegistry;
    H mParentFragment;
    boolean mPerformedCreateView;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    b1.f mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    H mTarget;
    int mTargetRequestCode;
    boolean mTransitioning;
    View mView;
    B0 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    j0 mChildFragmentManager = new k0();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new RunnableC0674y(this, 0);
    EnumC0690o mMaxState = EnumC0690o.f6188W;
    androidx.lifecycle.E mViewLifecycleOwnerLiveData = new androidx.lifecycle.E();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<F> mOnPreAttachedListeners = new ArrayList<>();
    private final F mSavedStateAttachListener = new C0675z(this);

    public H() {
        g();
    }

    @Deprecated
    public static H instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public Activity c() {
        return getActivity();
    }

    public void callStartTransitionListener(boolean z2) {
        ViewGroup viewGroup;
        j0 j0Var;
        E e6 = this.mAnimationInfo;
        if (e6 != null) {
            e6.f5848s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (j0Var = this.mFragmentManager) == null) {
            return;
        }
        C0666p j = C0666p.j(viewGroup, j0Var);
        j.k();
        if (z2) {
            this.mHost.f5884U.post(new RunnableC0667q(1, j));
        } else {
            j.e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public P createFragmentContainer() {
        return new A(this);
    }

    public final E d() {
        if (this.mAnimationInfo == null) {
            E e6 = new E();
            e6.f5839i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            e6.j = obj;
            e6.f5840k = null;
            e6.f5841l = obj;
            e6.f5842m = null;
            e6.f5843n = obj;
            e6.f5846q = 1.0f;
            e6.f5847r = null;
            this.mAnimationInfo = e6;
        }
        return this.mAnimationInfo;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        H f6 = f(false);
        if (f6 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(f6);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            Q0.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.v(AbstractC0020i.i(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final int e() {
        EnumC0690o enumC0690o = this.mMaxState;
        return (enumC0690o == EnumC0690o.f6185T || this.mParentFragment == null) ? enumC0690o.ordinal() : Math.min(enumC0690o.ordinal(), this.mParentFragment.e());
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final H f(boolean z2) {
        String str;
        if (z2) {
            M0.c cVar = M0.d.f2465a;
            M0.d.b(new M0.f(this, "Attempting to get target fragment from fragment " + this));
            M0.d.a(this).getClass();
        }
        H h6 = this.mTarget;
        if (h6 != null) {
            return h6;
        }
        j0 j0Var = this.mFragmentManager;
        if (j0Var == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return j0Var.f5972c.b(str);
    }

    public H findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f5972c.c(str);
    }

    public final void g() {
        this.mLifecycleRegistry = new C0697w(this);
        this.mSavedStateRegistryController = new b1.f(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        F f6 = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            f6.a();
        } else {
            this.mOnPreAttachedListeners.add(f6);
        }
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final M getActivity() {
        T t3 = this.mHost;
        if (t3 == null) {
            return null;
        }
        return t3.f5882S;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        E e6 = this.mAnimationInfo;
        if (e6 == null || (bool = e6.f5845p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        E e6 = this.mAnimationInfo;
        if (e6 == null || (bool = e6.f5844o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        e6.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final j0 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        T t3 = this.mHost;
        if (t3 == null) {
            return null;
        }
        return t3.f5883T;
    }

    @Override // androidx.lifecycle.InterfaceC0685j
    public P0.b getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && j0.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        P0.c cVar = new P0.c(0);
        LinkedHashMap linkedHashMap = cVar.f2839a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f6164a, application);
        }
        linkedHashMap.put(androidx.lifecycle.T.f6146a, this);
        linkedHashMap.put(androidx.lifecycle.T.f6147b, this);
        if (getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.T.f6148c, getArguments());
        }
        return cVar;
    }

    public androidx.lifecycle.b0 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && j0.J(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new androidx.lifecycle.W(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 0;
        }
        return e6.f5832b;
    }

    public Object getEnterTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        return e6.f5839i;
    }

    public k0.v getEnterTransitionCallback() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        e6.getClass();
        return null;
    }

    public int getExitAnim() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 0;
        }
        return e6.f5833c;
    }

    public Object getExitTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        return e6.f5840k;
    }

    public k0.v getExitTransitionCallback() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        e6.getClass();
        return null;
    }

    public View getFocusedView() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        return e6.f5847r;
    }

    @Deprecated
    public final j0 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        T t3 = this.mHost;
        if (t3 == null) {
            return null;
        }
        return ((L) t3).f5869W;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.InterfaceC0695u
    public AbstractC0691p getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public Q0.a getLoaderManager() {
        return Q0.a.a(this);
    }

    public int getNextTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 0;
        }
        return e6.f5836f;
    }

    public final H getParentFragment() {
        return this.mParentFragment;
    }

    public final j0 getParentFragmentManager() {
        j0 j0Var = this.mFragmentManager;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return false;
        }
        return e6.f5831a;
    }

    public int getPopEnterAnim() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 0;
        }
        return e6.f5834d;
    }

    public int getPopExitAnim() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 0;
        }
        return e6.f5835e;
    }

    public float getPostOnViewCreatedAlpha() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return 1.0f;
        }
        return e6.f5846q;
    }

    public Object getReenterTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        Object obj = e6.f5841l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        M0.c cVar = M0.d.f2465a;
        M0.d.b(new M0.e(this, "Attempting to get retain instance for fragment " + this));
        M0.d.a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        Object obj = e6.j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // b1.g
    public final b1.e getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f6338b;
    }

    public Object getSharedElementEnterTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        return e6.f5842m;
    }

    public Object getSharedElementReturnTransition() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return null;
        }
        Object obj = e6.f5843n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        E e6 = this.mAnimationInfo;
        return (e6 == null || (arrayList = e6.f5837g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        E e6 = this.mAnimationInfo;
        return (e6 == null || (arrayList = e6.f5838h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i5) {
        return getResources().getString(i5);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final H getTargetFragment() {
        return f(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        M0.c cVar = M0.d.f2465a;
        M0.d.b(new M0.f(this, "Attempting to get target request code from fragment " + this));
        M0.d.a(this).getClass();
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i5) {
        return getResources().getText(i5);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public InterfaceC0695u getViewLifecycleOwner() {
        B0 b02 = this.mViewLifecycleOwner;
        if (b02 != null) {
            return b02;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public androidx.lifecycle.C getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.e0
    public androidx.lifecycle.d0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (e() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.mFragmentManager.f5968N.f6012f;
        androidx.lifecycle.d0 d0Var = (androidx.lifecycle.d0) hashMap.get(this.mWho);
        if (d0Var != null) {
            return d0Var;
        }
        androidx.lifecycle.d0 d0Var2 = new androidx.lifecycle.d0();
        hashMap.put(this.mWho, d0Var2);
        return d0Var2;
    }

    public final C0673x h(AbstractC1423b abstractC1423b, InterfaceC1685a interfaceC1685a, InterfaceC1331b interfaceC1331b) {
        if (this.mState > 1) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        D d4 = new D(this, interfaceC1685a, atomicReference, abstractC1423b, interfaceC1331b);
        if (this.mState >= 0) {
            d4.a();
        } else {
            this.mOnPreAttachedListeners.add(d4);
        }
        return new C0673x(atomicReference);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        g();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new k0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        j0 j0Var = this.mFragmentManager;
        if (j0Var != null) {
            H h6 = this.mParentFragment;
            j0Var.getClass();
            if (h6 == null ? false : h6.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            H h6 = this.mParentFragment;
            if (!(h6 == null ? true : h6.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        E e6 = this.mAnimationInfo;
        if (e6 == null) {
            return false;
        }
        return e6.f5848s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        j0 j0Var = this.mFragmentManager;
        if (j0Var == null) {
            return false;
        }
        return j0Var.f5961G || j0Var.f5962H;
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.O();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    public void onActivityResult(int i5, int i6, Intent intent) {
        if (j0.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i5 + " resultCode: " + i6 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        T t3 = this.mHost;
        M m6 = t3 == null ? null : t3.f5882S;
        if (m6 != null) {
            this.mCalled = false;
            onAttach((Activity) m6);
        }
    }

    @Deprecated
    public void onAttachFragment(H h6) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        j0 j0Var = this.mChildFragmentManager;
        if (j0Var.f5989u >= 1) {
            return;
        }
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(1);
    }

    public Animation onCreateAnimation(int i5, boolean z2, int i6) {
        return null;
    }

    public Animator onCreateAnimator(int i5, boolean z2, int i6) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5 = this.mContentLayoutId;
        if (i5 != 0) {
            return layoutInflater.inflate(i5, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z2) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        T t3 = this.mHost;
        M m6 = t3 == null ? null : t3.f5882S;
        if (m6 != null) {
            this.mCalled = false;
            onInflate((Activity) m6, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z2) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z2) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z2) {
    }

    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public abstract void onSaveInstanceState(Bundle bundle);

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.O();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (j0.J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(4);
    }

    public void performAttach() {
        Iterator<F> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f5883T);
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f5983o.iterator();
        while (it2.hasNext()) {
            ((n0) it2.next()).a(this);
        }
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.O();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new B(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.e(EnumC0689n.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z2 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z2 = true;
        }
        return this.mChildFragmentManager.k(menu, menuInflater) | z2;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.O();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new B0(this, getViewModelStore(), new RunnableC0672w(0, this));
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView == null) {
            if (this.mViewLifecycleOwner.f5817V != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (j0.J(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        View view = this.mView;
        B0 b02 = this.mViewLifecycleOwner;
        kotlin.jvm.internal.l.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, b02);
        View view2 = this.mView;
        B0 b03 = this.mViewLifecycleOwner;
        kotlin.jvm.internal.l.f(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, b03);
        View view3 = this.mView;
        B0 b04 = this.mViewLifecycleOwner;
        kotlin.jvm.internal.l.f(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, b04);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.e(EnumC0689n.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            B0 b02 = this.mViewLifecycleOwner;
            b02.b();
            if (b02.f5817V.f6195c.compareTo(EnumC0690o.f6186U) >= 0) {
                this.mViewLifecycleOwner.a(EnumC0689n.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        C1440k c1440k = Q0.a.a(this).f2935b.f2933d;
        if (c1440k.f9902U <= 0) {
            this.mPerformedCreateView = false;
        } else {
            c1440k.f9901T[0].getClass();
            throw new ClassCastException();
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onDetach()"));
        }
        j0 j0Var = this.mChildFragmentManager;
        if (j0Var.f5963I) {
            return;
        }
        j0Var.l();
        this.mChildFragmentManager = new k0();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z2) {
        onMultiWindowModeChanged(z2);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC0689n.ON_PAUSE);
        }
        this.mLifecycleRegistry.e(EnumC0689n.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z2) {
        onPictureInPictureModeChanged(z2);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z2 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z2 = true;
        }
        return this.mChildFragmentManager.t(menu) | z2;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean M5 = j0.M(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != M5) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(M5);
            onPrimaryNavigationFragmentChanged(M5);
            j0 j0Var = this.mChildFragmentManager;
            j0Var.c0();
            j0Var.r(j0Var.f5993y);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.O();
        this.mChildFragmentManager.z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onResume()"));
        }
        C0697w c0697w = this.mLifecycleRegistry;
        EnumC0689n enumC0689n = EnumC0689n.ON_RESUME;
        c0697w.e(enumC0689n);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f5817V.e(enumC0689n);
        }
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.O();
        this.mChildFragmentManager.z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onStart()"));
        }
        C0697w c0697w = this.mLifecycleRegistry;
        EnumC0689n enumC0689n = EnumC0689n.ON_START;
        c0697w.e(enumC0689n);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f5817V.e(enumC0689n);
        }
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(5);
    }

    public void performStop() {
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5962H = true;
        j0Var.f5968N.f6015i = true;
        j0Var.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC0689n.ON_STOP);
        }
        this.mLifecycleRegistry.e(EnumC0689n.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public void postponeEnterTransition() {
        d().f5848s = true;
    }

    public final <I, O> AbstractC1332c registerForActivityResult(AbstractC1423b abstractC1423b, InterfaceC1331b interfaceC1331b) {
        return h(abstractC1423b, new C(0, this), interfaceC1331b);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] permissions, int i5) {
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to Activity"));
        }
        j0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f5958D == null) {
            parentFragmentManager.f5990v.getClass();
            kotlin.jvm.internal.l.f(permissions, "permissions");
        } else {
            parentFragmentManager.f5959E.addLast(new C0654f0(this.mWho, i5));
            parentFragmentManager.f5958D.a(permissions);
        }
    }

    public final M requireActivity() {
        M activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final j0 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to a host."));
    }

    public final H requireParentFragment() {
        H parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.T(bundle);
        j0 j0Var = this.mChildFragmentManager;
        j0Var.f5961G = false;
        j0Var.f5962H = false;
        j0Var.f5968N.f6015i = false;
        j0Var.u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new H0(android.support.v4.media.session.a.m("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC0689n.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z2) {
        d().f5845p = Boolean.valueOf(z2);
    }

    public void setAllowReturnTransitionOverlap(boolean z2) {
        d().f5844o = Boolean.valueOf(z2);
    }

    public void setAnimations(int i5, int i6, int i7, int i8) {
        if (this.mAnimationInfo == null && i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            return;
        }
        d().f5832b = i5;
        d().f5833c = i6;
        d().f5834d = i7;
        d().f5835e = i8;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(k0.v vVar) {
        d().getClass();
    }

    public void setEnterTransition(Object obj) {
        d().f5839i = obj;
    }

    public void setExitSharedElementCallback(k0.v vVar) {
        d().getClass();
    }

    public void setExitTransition(Object obj) {
        d().f5840k = obj;
    }

    public void setFocusedView(View view) {
        d().f5847r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z2) {
        if (this.mHasMenu != z2) {
            this.mHasMenu = z2;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((L) this.mHost).f5869W.invalidateMenu();
        }
    }

    public void setInitialSavedState(G g2) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (g2 == null || (bundle = g2.f5862S) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z2) {
        if (this.mMenuVisible != z2) {
            this.mMenuVisible = z2;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((L) this.mHost).f5869W.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i5) {
        if (this.mAnimationInfo == null && i5 == 0) {
            return;
        }
        d();
        this.mAnimationInfo.f5836f = i5;
    }

    public void setPopDirection(boolean z2) {
        if (this.mAnimationInfo == null) {
            return;
        }
        d().f5831a = z2;
    }

    public void setPostOnViewCreatedAlpha(float f6) {
        d().f5846q = f6;
    }

    public void setReenterTransition(Object obj) {
        d().f5841l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z2) {
        M0.c cVar = M0.d.f2465a;
        M0.d.b(new M0.e(this, "Attempting to set retain instance for fragment " + this));
        M0.d.a(this).getClass();
        this.mRetainInstance = z2;
        j0 j0Var = this.mFragmentManager;
        if (j0Var == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z2) {
            j0Var.f5968N.c(this);
        } else {
            j0Var.f5968N.g(this);
        }
    }

    public void setReturnTransition(Object obj) {
        d().j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        d().f5842m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        d();
        E e6 = this.mAnimationInfo;
        e6.f5837g = arrayList;
        e6.f5838h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        d().f5843n = obj;
    }

    @Deprecated
    public void setTargetFragment(H h6, int i5) {
        if (h6 != null) {
            M0.c cVar = M0.d.f2465a;
            M0.d.b(new M0.f(this, "Attempting to set target fragment " + h6 + " with request code " + i5 + " for fragment " + this));
            M0.d.a(this).getClass();
        }
        j0 j0Var = this.mFragmentManager;
        j0 j0Var2 = h6 != null ? h6.mFragmentManager : null;
        if (j0Var != null && j0Var2 != null && j0Var != j0Var2) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.m("Fragment ", h6, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (H h7 = h6; h7 != null; h7 = h7.f(false)) {
            if (h7.equals(this)) {
                throw new IllegalArgumentException("Setting " + h6 + " as the target of " + this + " would create a target cycle");
            }
        }
        if (h6 == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || h6.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = h6;
        } else {
            this.mTargetWho = h6.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i5;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z2) {
        M0.c cVar = M0.d.f2465a;
        M0.d.b(new M0.a(this, "Attempting to set user visible hint to " + z2 + " for fragment " + this));
        M0.d.a(this).getClass();
        boolean z6 = false;
        if (!this.mUserVisibleHint && z2 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            j0 j0Var = this.mFragmentManager;
            q0 g2 = j0Var.g(this);
            H h6 = g2.f6056c;
            if (h6.mDeferStart) {
                if (j0Var.f5971b) {
                    j0Var.f5964J = true;
                } else {
                    h6.mDeferStart = false;
                    g2.k();
                }
            }
        }
        this.mUserVisibleHint = z2;
        if (this.mState < 5 && !z2) {
            z6 = true;
        }
        this.mDeferStart = z6;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z2);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        T t3 = this.mHost;
        if (t3 != null) {
            return AbstractC0328t4.e(((L) t3).f5869W, str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i5) {
        startActivityForResult(intent, i5, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intent, int i5, Intent intent2, int i6, int i7, int i8, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to Activity"));
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i5 + " IntentSender: " + intent + " fillInIntent: " + intent2 + " options: " + bundle);
        }
        j0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f5957C == null) {
            T t3 = parentFragmentManager.f5990v;
            t3.getClass();
            kotlin.jvm.internal.l.f(intent, "intent");
            if (i5 != -1) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            M m6 = t3.f5882S;
            if (m6 == null) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            m6.startIntentSenderForResult(intent, i5, intent2, i6, i7, i8, bundle);
            return;
        }
        if (bundle != null) {
            if (intent2 == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (j0.J(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + this);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        kotlin.jvm.internal.l.f(intent, "intentSender");
        C1339j c1339j = new C1339j(intent, intent2, i6, i7);
        parentFragmentManager.f5959E.addLast(new C0654f0(this.mWho, i5));
        if (j0.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f5957C.a(c1339j);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !d().f5848s) {
            return;
        }
        if (this.mHost == null) {
            d().f5848s = false;
        } else if (Looper.myLooper() != this.mHost.f5884U.getLooper()) {
            this.mHost.f5884U.postAtFrontOfQueue(new RunnableC0674y(this, 1));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public static H instantiate(Context context, String str, Bundle bundle) {
        try {
            H h6 = (H) C0646b0.b(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle == null) {
                return h6;
            }
            bundle.setClassLoader(h6.getClass().getClassLoader());
            h6.setArguments(bundle);
            return h6;
        } catch (IllegalAccessException e6) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e6);
        } catch (InstantiationException e7) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e7);
        } catch (NoSuchMethodException e8) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e8);
        } catch (InvocationTargetException e9) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e9);
        }
    }

    public final String getString(int i5, Object... objArr) {
        return getResources().getString(i5, objArr);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        d().f5848s = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        j0 j0Var = this.mFragmentManager;
        if (j0Var != null) {
            this.mPostponedHandler = j0Var.f5990v.f5884U;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> AbstractC1332c registerForActivityResult(AbstractC1423b abstractC1423b, AbstractC1337h abstractC1337h, InterfaceC1331b interfaceC1331b) {
        return h(abstractC1423b, new C(1, abstractC1337h), interfaceC1331b);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        T t3 = this.mHost;
        if (t3 == null) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to Activity"));
        }
        kotlin.jvm.internal.l.f(intent, "intent");
        t3.f5883T.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i5, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.a.m("Fragment ", this, " not attached to Activity"));
        }
        j0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f5956B != null) {
            parentFragmentManager.f5959E.addLast(new C0654f0(this.mWho, i5));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f5956B.a(intent);
            return;
        }
        T t3 = parentFragmentManager.f5990v;
        t3.getClass();
        kotlin.jvm.internal.l.f(intent, "intent");
        if (i5 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        t3.f5883T.startActivity(intent, bundle);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        T t3 = this.mHost;
        if (t3 != null) {
            M m6 = ((L) t3).f5869W;
            LayoutInflater cloneInContext = m6.getLayoutInflater().cloneInContext(m6);
            cloneInContext.setFactory2(this.mChildFragmentManager.f5975f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }
}

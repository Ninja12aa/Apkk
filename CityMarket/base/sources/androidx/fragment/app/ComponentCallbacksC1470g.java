package androidx.fragment.app;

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
import android.os.Parcel;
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
import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.AbstractC1499w;
import androidx.lifecycle.C1495s;
import androidx.lifecycle.InterfaceC1485h;
import androidx.lifecycle.InterfaceC1492o;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import com.citymarket.nuevaapp.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fragment.java */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC1470g implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC1494q, W, InterfaceC1485h, p255q1.e {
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
    k mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;

    @NonNull
    t mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    U.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    t mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    o<?> mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C1495s mLifecycleRegistry;
    Lifecycle.State mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<m> mOnPreAttachedListeners;
    ComponentCallbacksC1470g mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final m mSavedStateAttachListener;
    p255q1.d mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    ComponentCallbacksC1470g mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    J mViewLifecycleOwner;
    androidx.lifecycle.z<InterfaceC1494q> mViewLifecycleOwnerLiveData;

    @NonNull
    String mWho;

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.fragment.app.g$a */
    /* JADX INFO: compiled from: Fragment.java */
    public class a<I> extends p110h.c<I> {
        public a(ComponentCallbacksC1470g componentCallbacksC1470g, AtomicReference atomicReference, p126i.a aVar) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$b */
    /* JADX INFO: compiled from: Fragment.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC1470g.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$c */
    /* JADX INFO: compiled from: Fragment.java */
    public class c extends m {
        public c() {
            super(null);
        }

        @Override // androidx.fragment.app.ComponentCallbacksC1470g.m
        public final void a() {
            ComponentCallbacksC1470g componentCallbacksC1470g = ComponentCallbacksC1470g.this;
            componentCallbacksC1470g.mSavedStateRegistryController.f34878a.a();
            androidx.lifecycle.J.b(componentCallbacksC1470g);
            Bundle bundle = componentCallbacksC1470g.mSavedFragmentState;
            componentCallbacksC1470g.mSavedStateRegistryController.a(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$d */
    /* JADX INFO: compiled from: Fragment.java */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC1470g.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$e */
    /* JADX INFO: compiled from: Fragment.java */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SpecialEffectsController f15069a;

        public e(ComponentCallbacksC1470g componentCallbacksC1470g, SpecialEffectsController specialEffectsController) {
            this.f15069a = specialEffectsController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SpecialEffectsController specialEffectsController = this.f15069a;
            if (specialEffectsController.f14962b.isEmpty()) {
                return;
            }
            specialEffectsController.i();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$f */
    /* JADX INFO: compiled from: Fragment.java */
    public class f extends AbstractC1475l {
        public f() {
        }

        @Override // androidx.fragment.app.AbstractC1475l
        public final View b(int i10) {
            ComponentCallbacksC1470g componentCallbacksC1470g = ComponentCallbacksC1470g.this;
            View view = componentCallbacksC1470g.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + componentCallbacksC1470g + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC1475l
        public final boolean c() {
            return ComponentCallbacksC1470g.this.mView != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Fragment.java */
    public class C0193g implements InterfaceC1492o {
        public C0193g() {
        }

        @Override // androidx.lifecycle.InterfaceC1492o
        public final void b(@NonNull InterfaceC1494q interfaceC1494q, @NonNull Lifecycle.Event event) {
            View view;
            if (event != Lifecycle.Event.ON_STOP || (view = ComponentCallbacksC1470g.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$h */
    /* JADX INFO: compiled from: Fragment.java */
    public class h implements p301t.a<Void, p110h.e> {
        public h() {
        }

        @Override // p301t.a
        public final Object apply(Object obj) {
            ComponentCallbacksC1470g componentCallbacksC1470g = ComponentCallbacksC1470g.this;
            Object obj2 = componentCallbacksC1470g.mHost;
            return obj2 instanceof p110h.i ? ((p110h.i) obj2).getActivityResultRegistry() : componentCallbacksC1470g.requireActivity().getActivityResultRegistry();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$i */
    /* JADX INFO: compiled from: Fragment.java */
    public class i implements p301t.a<Void, p110h.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p110h.e f15073a;

        public i(ComponentCallbacksC1470g componentCallbacksC1470g, p110h.e eVar) {
            this.f15073a = eVar;
        }

        @Override // p301t.a
        public final Object apply(Object obj) {
            return this.f15073a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$j */
    /* JADX INFO: compiled from: Fragment.java */
    public class j extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p301t.a f15074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f15075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p126i.a f15076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p110h.b f15077d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p301t.a aVar, AtomicReference atomicReference, p126i.a aVar2, p110h.b bVar) {
            super(null);
            this.f15074a = aVar;
            this.f15075b = atomicReference;
            this.f15076c = aVar2;
            this.f15077d = bVar;
        }

        @Override // androidx.fragment.app.ComponentCallbacksC1470g.m
        public final void a() {
            ComponentCallbacksC1470g componentCallbacksC1470g = ComponentCallbacksC1470g.this;
            this.f15075b.set(((p110h.e) this.f15074a.apply(null)).c(componentCallbacksC1470g.generateActivityResultKey(), componentCallbacksC1470g, this.f15076c, this.f15077d));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$k */
    /* JADX INFO: compiled from: Fragment.java */
    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList<String> f15085g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ArrayList<String> f15086h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Object f15087i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object f15088j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Object f15089k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Object f15090l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Object f15091m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Object f15092n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f15093o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f15094p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p238p0.K f15095q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p238p0.K f15096r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f15097s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public View f15098t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f15099u;

        public k() {
            Object obj = ComponentCallbacksC1470g.USE_DEFAULT_TRANSITION;
            this.f15088j = obj;
            this.f15089k = null;
            this.f15090l = obj;
            this.f15091m = null;
            this.f15092n = obj;
            this.f15095q = null;
            this.f15096r = null;
            this.f15097s = 1.0f;
            this.f15098t = null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$l */
    /* JADX INFO: compiled from: Fragment.java */
    public static class l extends RuntimeException {
        public l(@NonNull String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$m */
    /* JADX INFO: compiled from: Fragment.java */
    public static abstract class m {
        private m() {
        }

        public /* synthetic */ m(b bVar) {
            this();
        }

        public abstract void a();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.g$n */
    /* JADX INFO: compiled from: Fragment.java */
    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class n implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f15100a;

        /* JADX INFO: renamed from: androidx.fragment.app.g$n$a */
        /* JADX INFO: compiled from: Fragment.java */
        public class a implements Parcelable.ClassLoaderCreator<n> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new n(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new n[i10];
            }
        }

        public n(Bundle bundle) {
            this.f15100a = bundle;
        }

        public n(@NonNull Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f15100a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeBundle(this.f15100a);
        }
    }

    public ComponentCallbacksC1470g() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new u();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new b();
        this.mMaxState = Lifecycle.State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new androidx.lifecycle.z<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new c();
        initLifecycle();
    }

    public ComponentCallbacksC1470g(int i10) {
        this();
        this.mContentLayoutId = i10;
    }

    private k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new k();
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        Lifecycle.State state = this.mMaxState;
        return (state == Lifecycle.State.INITIALIZED || this.mParentFragment == null) ? state.ordinal() : Math.min(state.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private ComponentCallbacksC1470g getTargetFragment(boolean z10) {
        String str;
        if (z10) {
            FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
            Intrinsics.checkNotNullParameter(this, "fragment");
            Z0.e eVar = new Z0.e(this);
            FragmentStrictMode.f15128a.getClass();
            FragmentStrictMode.c(eVar);
            FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
            if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && FragmentStrictMode.e(bVarA, getClass(), Z0.e.class)) {
                FragmentStrictMode.b(bVarA, eVar);
            }
        }
        ComponentCallbacksC1470g componentCallbacksC1470g = this.mTarget;
        if (componentCallbacksC1470g != null) {
            return componentCallbacksC1470g;
        }
        t tVar = this.mFragmentManager;
        if (tVar == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return tVar.f15152c.b(str);
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C1495s(this);
        p255q1.d.f34877c.getClass();
        this.mSavedStateRegistryController = q1.d.a.a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @NonNull
    @Deprecated
    public static ComponentCallbacksC1470g instantiate(@NonNull Context context, @NonNull String str) {
        return instantiate(context, str, null);
    }

    @NonNull
    @Deprecated
    public static ComponentCallbacksC1470g instantiate(@NonNull Context context, @NonNull String str, Bundle bundle) {
        try {
            ComponentCallbacksC1470g componentCallbacksC1470gNewInstance = C1477n.c(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(componentCallbacksC1470gNewInstance.getClass().getClassLoader());
                componentCallbacksC1470gNewInstance.setArguments(bundle);
            }
            return componentCallbacksC1470gNewInstance;
        } catch (IllegalAccessException e10) {
            throw new l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performCreateView$0() {
        J j10 = this.mViewLifecycleOwner;
        j10.f14954f.a(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    }

    @NonNull
    private <I, O> p110h.c<I> prepareCallInternal(@NonNull p126i.a<I, O> aVar, @NonNull p301t.a<Void, p110h.e> aVar2, @NonNull p110h.b<O> bVar) {
        if (this.mState > 1) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        registerOnPreAttachListener(new j(aVar2, atomicReference, aVar, bVar));
        return new a(this, atomicReference, aVar);
    }

    private void registerOnPreAttachListener(@NonNull m mVar) {
        if (this.mState >= 0) {
            mVar.a();
        } else {
            this.mOnPreAttachedListeners.add(mVar);
        }
    }

    private void restoreViewState() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    public Activity b() {
        return getActivity();
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        t tVar;
        k kVar = this.mAnimationInfo;
        if (kVar != null) {
            kVar.f15099u = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (tVar = this.mFragmentManager) == null) {
            return;
        }
        SpecialEffectsController specialEffectsControllerM = SpecialEffectsController.m(viewGroup, tVar);
        specialEffectsControllerM.o();
        if (z10) {
            this.mHost.f15115c.post(new e(this, specialEffectsControllerM));
        } else {
            specialEffectsControllerM.i();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    @NonNull
    public AbstractC1475l createFragmentContainer() {
        return new f();
    }

    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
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
        ComponentCallbacksC1470g targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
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
            p081f1.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.w(androidx.camera.camera2.pipe.internal.j.l(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ComponentCallbacksC1470g findFragmentByWho(@NonNull String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f15152c.c(str);
    }

    @NonNull
    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final ActivityC1473j getActivity() {
        o<?> oVar = this.mHost;
        if (oVar == null) {
            return null;
        }
        return (ActivityC1473j) oVar.f15113a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f15094p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f15093o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        kVar.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    @NonNull
    public final t getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        o<?> oVar = this.mHost;
        if (oVar == null) {
            return null;
        }
        return oVar.f15114b;
    }

    @Override // androidx.lifecycle.InterfaceC1485h
    @NonNull
    public p049d1.a getDefaultViewModelCreationExtras() {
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
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        p049d1.b bVar = new p049d1.b();
        if (application != null) {
            bVar.b(U.a.f15286f, application);
        }
        bVar.b(androidx.lifecycle.J.f15249a, this);
        bVar.b(androidx.lifecycle.J.f15250b, this);
        if (getArguments() != null) {
            bVar.b(androidx.lifecycle.J.f15251c, getArguments());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.InterfaceC1485h
    @NonNull
    public U.c getDefaultViewModelProviderFactory() {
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
            if (application == null && Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new androidx.lifecycle.M(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f15080b;
    }

    public Object getEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15087i;
    }

    public p238p0.K getEnterTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15095q;
    }

    public int getExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f15081c;
    }

    public Object getExitTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15089k;
    }

    public p238p0.K getExitTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15096r;
    }

    public View getFocusedView() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15098t;
    }

    @Deprecated
    public final t getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        o<?> oVar = this.mHost;
        if (oVar == null) {
            return null;
        }
        return oVar.e();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @NonNull
    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @NonNull
    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        o<?> oVar = this.mHost;
        if (oVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterF = oVar.f();
        layoutInflaterF.setFactory2(this.mChildFragmentManager.f15155f);
        return layoutInflaterF;
    }

    @Override // androidx.lifecycle.InterfaceC1494q
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @NonNull
    @Deprecated
    public p081f1.a getLoaderManager() {
        return p081f1.a.a(this);
    }

    public int getNextTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f15084f;
    }

    public final ComponentCallbacksC1470g getParentFragment() {
        return this.mParentFragment;
    }

    @NonNull
    public final t getParentFragmentManager() {
        t tVar = this.mFragmentManager;
        if (tVar != null) {
            return tVar;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f15079a;
    }

    public int getPopEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f15082d;
    }

    public int getPopExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f15083e;
    }

    public float getPostOnViewCreatedAlpha() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 1.0f;
        }
        return kVar.f15097s;
    }

    public Object getReenterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f15090l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    @NonNull
    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
        Intrinsics.checkNotNullParameter(this, "fragment");
        Z0.c cVar = new Z0.c(this);
        FragmentStrictMode.f15128a.getClass();
        FragmentStrictMode.c(cVar);
        FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
        if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE) && FragmentStrictMode.e(bVarA, getClass(), Z0.c.class)) {
            FragmentStrictMode.b(bVarA, cVar);
        }
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f15088j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p255q1.e
    @NonNull
    public final p255q1.c getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f34879b;
    }

    public Object getSharedElementEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f15091m;
    }

    public Object getSharedElementReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f15092n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    @NonNull
    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f15085g) == null) ? new ArrayList<>() : arrayList;
    }

    @NonNull
    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f15086h) == null) ? new ArrayList<>() : arrayList;
    }

    @NonNull
    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    @NonNull
    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final ComponentCallbacksC1470g getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
        Intrinsics.checkNotNullParameter(this, "fragment");
        Z0.d dVar = new Z0.d(this);
        FragmentStrictMode.f15128a.getClass();
        FragmentStrictMode.c(dVar);
        FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
        if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && FragmentStrictMode.e(bVarA, getClass(), Z0.d.class)) {
            FragmentStrictMode.b(bVarA, dVar);
        }
        return this.mTargetRequestCode;
    }

    @NonNull
    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    @NonNull
    public InterfaceC1494q getViewLifecycleOwner() {
        J j10 = this.mViewLifecycleOwner;
        if (j10 != null) {
            return j10;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    @NonNull
    public AbstractC1499w<InterfaceC1494q> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.W
    @NonNull
    public V getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() == Lifecycle.State.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap<String, V> map = this.mFragmentManager.f15148P.f15202d;
        V v10 = map.get(this.mWho);
        if (v10 != null) {
            return v10;
        }
        V v11 = new V();
        map.put(this.mWho, v11);
        return v11;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new u();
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
        if (!this.mHidden) {
            t tVar = this.mFragmentManager;
            if (tVar == null) {
                return false;
            }
            ComponentCallbacksC1470g componentCallbacksC1470g = this.mParentFragment;
            tVar.getClass();
            if (!(componentCallbacksC1470g == null ? false : componentCallbacksC1470g.isHidden())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (this.mMenuVisible) {
            if (this.mFragmentManager == null) {
                return true;
            }
            ComponentCallbacksC1470g componentCallbacksC1470g = this.mParentFragment;
            if (componentCallbacksC1470g == null ? true : componentCallbacksC1470g.isMenuVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isPostponed() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f15099u;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        t tVar = this.mFragmentManager;
        if (tVar == null) {
            return false;
        }
        return tVar.O();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.Q();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    @Deprecated
    public void onAttach(@NonNull Activity activity) {
        this.mCalled = true;
    }

    public void onAttach(@NonNull Context context) {
        this.mCalled = true;
        o<?> oVar = this.mHost;
        Activity activity = oVar == null ? null : oVar.f15113a;
        if (activity != null) {
            this.mCalled = false;
            onAttach(activity);
        }
    }

    @Deprecated
    public void onAttachFragment(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(@NonNull MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        t tVar = this.mChildFragmentManager;
        if (tVar.f15172w >= 1) {
            return;
        }
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(1);
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(@NonNull ContextMenu contextMenu, @NonNull View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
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

    @NonNull
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z10) {
    }

    @Deprecated
    public void onInflate(@NonNull Activity activity, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void onInflate(@NonNull Context context, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        o<?> oVar = this.mHost;
        Activity activity = oVar == null ? null : oVar.f15113a;
        if (activity != null) {
            this.mCalled = false;
            onInflate(activity, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(@NonNull Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(@NonNull Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        restoreViewState();
        t tVar = this.mChildFragmentManager;
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(4);
    }

    public void performAttach() {
        Iterator<m> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.f15114b);
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator<x> it2 = this.mFragmentManager.f15166q.iterator();
        while (it2.hasNext()) {
            it2.next().a(this);
        }
        t tVar = this.mChildFragmentManager;
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(0);
    }

    public void performConfigurationChanged(@NonNull Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(@NonNull MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new C0193g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.f(Lifecycle.Event.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return z10 | this.mChildFragmentManager.k(menu, menuInflater);
    }

    public void performCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new J(this, getViewModelStore(), new C6.h(this, 15));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f14953e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        View view = this.mView;
        J j10 = this.mViewLifecycleOwner;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, j10);
        View view2 = this.mView;
        J j11 = this.mViewLifecycleOwner;
        Intrinsics.checkNotNullParameter(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, j11);
        View view3 = this.mView;
        J j12 = this.mViewLifecycleOwner;
        Intrinsics.checkNotNullParameter(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, j12);
        this.mViewLifecycleOwnerLiveData.k(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.f(Lifecycle.Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            J j10 = this.mViewLifecycleOwner;
            j10.b();
            if (j10.f14953e.f15315d.isAtLeast(Lifecycle.State.CREATED)) {
                this.mViewLifecycleOwner.a(Lifecycle.Event.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        p080f0.i<f1.b.a> iVar = p081f1.a.a(this).f27220b.f27226b;
        int i10 = iVar.f27217c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((f1.b.a) iVar.f27216b[i11]).getClass();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onDetach()"));
        }
        t tVar = this.mChildFragmentManager;
        if (tVar.f15143K) {
            return;
        }
        tVar.l();
        this.mChildFragmentManager = new u();
    }

    @NonNull
    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    public boolean performOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(@NonNull Menu menu) {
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
            this.mViewLifecycleOwner.a(Lifecycle.Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.f(Lifecycle.Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    public boolean performPrepareOptionsMenu(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return z10 | this.mChildFragmentManager.t(menu);
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zN = t.N(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zN) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zN);
            onPrimaryNavigationFragmentChanged(zN);
            t tVar = this.mChildFragmentManager;
            tVar.g0();
            tVar.r(tVar.f15133A);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.Q();
        this.mChildFragmentManager.A(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onResume()"));
        }
        C1495s c1495s = this.mLifecycleRegistry;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        c1495s.f(event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f14953e.f(event);
        }
        t tVar = this.mChildFragmentManager;
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.Q();
        this.mChildFragmentManager.A(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onStart()"));
        }
        C1495s c1495s = this.mLifecycleRegistry;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        c1495s.f(event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f14953e.f(event);
        }
        t tVar = this.mChildFragmentManager;
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(5);
    }

    public void performStop() {
        t tVar = this.mChildFragmentManager;
        tVar.f15142J = true;
        tVar.f15148P.f15205g = true;
        tVar.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle.Event.ON_STOP);
        }
        this.mLifecycleRegistry.f(Lifecycle.Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f15099u = true;
    }

    public final void postponeEnterTransition(long j10, @NonNull TimeUnit timeUnit) {
        ensureAnimationInfo().f15099u = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        t tVar = this.mFragmentManager;
        if (tVar != null) {
            this.mPostponedHandler = tVar.f15173x.f15115c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    @NonNull
    public final <I, O> p110h.c<I> registerForActivityResult(@NonNull p126i.a<I, O> aVar, @NonNull p110h.b<O> bVar) {
        return prepareCallInternal(aVar, new h(), bVar);
    }

    @NonNull
    public final <I, O> p110h.c<I> registerForActivityResult(@NonNull p126i.a<I, O> aVar, @NonNull p110h.e eVar, @NonNull p110h.b<O> bVar) {
        return prepareCallInternal(aVar, new i(this, eVar), bVar);
    }

    public void registerForContextMenu(@NonNull View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(@NonNull String[] permissions, int i10) {
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to Activity"));
        }
        t parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f15138F != null) {
            parentFragmentManager.f15139G.addLast(new t.l(this.mWho, i10));
            parentFragmentManager.f15138F.a(permissions);
        } else {
            parentFragmentManager.f15173x.getClass();
            Intrinsics.checkNotNullParameter(this, "fragment");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
        }
    }

    @NonNull
    public final ActivityC1473j requireActivity() {
        ActivityC1473j activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to an activity."));
    }

    @NonNull
    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " does not have any arguments."));
    }

    @NonNull
    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to a context."));
    }

    @NonNull
    @Deprecated
    public final t requireFragmentManager() {
        return getParentFragmentManager();
    }

    @NonNull
    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to a host."));
    }

    @NonNull
    public final ComponentCallbacksC1470g requireParentFragment() {
        ComponentCallbacksC1470g parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    @NonNull
    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.W(bundle);
        t tVar = this.mChildFragmentManager;
        tVar.f15141I = false;
        tVar.f15142J = false;
        tVar.f15148P.f15205g = false;
        tVar.u(1);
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
            throw new N(android.support.v4.media.session.c.j("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle.Event.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f15094p = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f15093o = Boolean.valueOf(z10);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        ensureAnimationInfo().f15080b = i10;
        ensureAnimationInfo().f15081c = i11;
        ensureAnimationInfo().f15082d = i12;
        ensureAnimationInfo().f15083e = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(p238p0.K k10) {
        ensureAnimationInfo().f15095q = k10;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f15087i = obj;
    }

    public void setExitSharedElementCallback(p238p0.K k10) {
        ensureAnimationInfo().f15096r = k10;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f15089k = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().f15098t = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.h();
        }
    }

    public void setInitialSavedState(n nVar) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (nVar == null || (bundle = nVar.f15100a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.h();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f15084f = i10;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f15079a = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        ensureAnimationInfo().f15097s = f10;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f15090l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
        Intrinsics.checkNotNullParameter(this, "fragment");
        Z0.g gVar = new Z0.g(this);
        FragmentStrictMode.f15128a.getClass();
        FragmentStrictMode.c(gVar);
        FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
        if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE) && FragmentStrictMode.e(bVarA, getClass(), Z0.g.class)) {
            FragmentStrictMode.b(bVarA, gVar);
        }
        this.mRetainInstance = z10;
        t tVar = this.mFragmentManager;
        if (tVar == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            tVar.f15148P.d(this);
        } else {
            tVar.f15148P.h(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f15088j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f15091m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        k kVar = this.mAnimationInfo;
        kVar.f15085g = arrayList;
        kVar.f15086h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f15092n = obj;
    }

    @Deprecated
    public void setTargetFragment(ComponentCallbacksC1470g targetFragment, int i10) {
        if (targetFragment != null) {
            FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
            Intrinsics.checkNotNullParameter(this, "violatingFragment");
            Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
            Z0.h hVar = new Z0.h(this, targetFragment, i10);
            FragmentStrictMode.f15128a.getClass();
            FragmentStrictMode.c(hVar);
            FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
            if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && FragmentStrictMode.e(bVarA, getClass(), Z0.h.class)) {
                FragmentStrictMode.b(bVarA, hVar);
            }
        }
        t tVar = this.mFragmentManager;
        t tVar2 = targetFragment != null ? targetFragment.mFragmentManager : null;
        if (tVar != null && tVar2 != null && tVar != tVar2) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.j("Fragment ", targetFragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (ComponentCallbacksC1470g targetFragment2 = targetFragment; targetFragment2 != null; targetFragment2 = targetFragment2.getTargetFragment(false)) {
            if (targetFragment2.equals(this)) {
                throw new IllegalArgumentException("Setting " + targetFragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (targetFragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || targetFragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = targetFragment;
        } else {
            this.mTargetWho = targetFragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
        Intrinsics.checkNotNullParameter(this, "fragment");
        Z0.i iVar = new Z0.i(this, z10);
        FragmentStrictMode.f15128a.getClass();
        FragmentStrictMode.c(iVar);
        FragmentStrictMode.b bVarA = FragmentStrictMode.a(this);
        if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT) && FragmentStrictMode.e(bVarA, getClass(), Z0.i.class)) {
            FragmentStrictMode.b(bVarA, iVar);
        }
        boolean z11 = false;
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            t tVar = this.mFragmentManager;
            z zVarG = tVar.g(this);
            ComponentCallbacksC1470g componentCallbacksC1470g = zVarG.f15223c;
            if (componentCallbacksC1470g.mDeferStart) {
                if (tVar.f15151b) {
                    tVar.f15144L = true;
                } else {
                    componentCallbacksC1470g.mDeferStart = false;
                    zVarG.k();
                }
            }
        }
        this.mUserVisibleHint = z10;
        if (this.mState < 5 && !z10) {
            z11 = true;
        }
        this.mDeferStart = z11;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(@NonNull String str) {
        o<?> oVar = this.mHost;
        if (oVar != null) {
            return oVar.g(str);
        }
        return false;
    }

    public void startActivity(@NonNull Intent intent) {
        startActivity(intent, null);
    }

    public void startActivity(@NonNull Intent intent, Bundle bundle) {
        o<?> oVar = this.mHost;
        if (oVar == null) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to Activity"));
        }
        Intrinsics.checkNotNullParameter(this, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        oVar.f15114b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i10, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to Activity"));
        }
        t parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f15136D != null) {
            parentFragmentManager.f15139G.addLast(new t.l(this.mWho, i10));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f15136D.a(intent);
            return;
        }
        o<?> oVar = parentFragmentManager.f15173x;
        oVar.getClass();
        Intrinsics.checkNotNullParameter(this, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        oVar.f15114b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent3 = intent2;
        if (this.mHost == null) {
            throw new IllegalStateException(android.support.v4.media.session.c.j("Fragment ", this, " not attached to Activity"));
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i10 + " IntentSender: " + intent + " fillInIntent: " + intent2 + " options: " + bundle);
        }
        t parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f15137E == null) {
            o<?> oVar = parentFragmentManager.f15173x;
            oVar.getClass();
            Intrinsics.checkNotNullParameter(this, "fragment");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (i10 != -1) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            Activity activity = oVar.f15113a;
            if (activity == null) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            activity.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent3 == null) {
                intent3 = new Intent();
                intent3.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent3 + " for fragment " + this);
            }
            intent3.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        h.j.a aVar = new h.j.a(intent);
        aVar.f28595b = intent3;
        aVar.f28597d = i12;
        aVar.f28596c = i11;
        p110h.j jVar = new p110h.j(aVar.f28594a, aVar.f28595b, aVar.f28596c, aVar.f28597d);
        parentFragmentManager.f15139G.addLast(new t.l(this.mWho, i10));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f15137E.a(jVar);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f15099u) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f15099u = false;
        } else if (Looper.myLooper() != this.mHost.f15115c.getLooper()) {
            this.mHost.f15115c.postAtFrontOfQueue(new d());
        } else {
            callStartTransitionListener(true);
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(@NonNull View view) {
        view.setOnCreateContextMenuListener(null);
    }
}

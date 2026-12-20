package androidx.fragment.app;

import E0.InterfaceC0590k;
import E0.InterfaceC0595p;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.lifecycle.C1495s;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p238p0.C3144a;

/* JADX INFO: renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentActivity.java */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC1473j extends p079f.j implements C3144a.e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C1495s mFragmentLifecycleRegistry;
    final C1476m mFragments;
    boolean mResumed;
    boolean mStopped;

    /* JADX INFO: renamed from: androidx.fragment.app.j$a */
    /* JADX INFO: compiled from: FragmentActivity.java */
    public class a extends o<ActivityC1473j> implements p270r0.d, p270r0.e, p238p0.F, p238p0.G, W, p079f.t, p110h.i, p255q1.e, x, InterfaceC0590k {
        public a() {
            super(ActivityC1473j.this);
        }

        @Override // androidx.fragment.app.x
        public final void a(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
            ActivityC1473j.this.onAttachFragment(componentCallbacksC1470g);
        }

        @Override // E0.InterfaceC0590k
        public final void addMenuProvider(@NonNull InterfaceC0595p interfaceC0595p) {
            ActivityC1473j.this.addMenuProvider(interfaceC0595p);
        }

        @Override // p270r0.d
        public final void addOnConfigurationChangedListener(@NonNull D0.a<Configuration> aVar) {
            ActivityC1473j.this.addOnConfigurationChangedListener(aVar);
        }

        @Override // p238p0.F
        public final void addOnMultiWindowModeChangedListener(@NonNull D0.a<p238p0.m> aVar) {
            ActivityC1473j.this.addOnMultiWindowModeChangedListener(aVar);
        }

        @Override // p238p0.G
        public final void addOnPictureInPictureModeChangedListener(@NonNull D0.a<p238p0.I> aVar) {
            ActivityC1473j.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // p270r0.e
        public final void addOnTrimMemoryListener(@NonNull D0.a<Integer> aVar) {
            ActivityC1473j.this.addOnTrimMemoryListener(aVar);
        }

        @Override // androidx.fragment.app.o, androidx.fragment.app.AbstractC1475l
        public final View b(int i10) {
            return ActivityC1473j.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.o, androidx.fragment.app.AbstractC1475l
        public final boolean c() {
            Window window = ActivityC1473j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.o
        public final void d(@NonNull PrintWriter printWriter, String[] strArr) {
            ActivityC1473j.this.dump("  ", null, printWriter, strArr);
        }

        @Override // androidx.fragment.app.o
        public final ActivityC1473j e() {
            return ActivityC1473j.this;
        }

        @Override // androidx.fragment.app.o
        @NonNull
        public final LayoutInflater f() {
            ActivityC1473j activityC1473j = ActivityC1473j.this;
            return activityC1473j.getLayoutInflater().cloneInContext(activityC1473j);
        }

        @Override // androidx.fragment.app.o
        public final boolean g(@NonNull String str) {
            return C3144a.f(ActivityC1473j.this, str);
        }

        @Override // p110h.i
        @NonNull
        public final p110h.e getActivityResultRegistry() {
            return ActivityC1473j.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC1494q
        @NonNull
        public final Lifecycle getLifecycle() {
            return ActivityC1473j.this.mFragmentLifecycleRegistry;
        }

        @Override // p079f.t
        @NonNull
        /* JADX INFO: renamed from: getOnBackPressedDispatcher */
        public final p079f.p getF27149c() {
            return ActivityC1473j.this.getF27149c();
        }

        @Override // p255q1.e
        @NonNull
        public final p255q1.c getSavedStateRegistry() {
            return ActivityC1473j.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.W
        @NonNull
        public final V getViewModelStore() {
            return ActivityC1473j.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.o
        public final void h() {
            ActivityC1473j.this.invalidateMenu();
        }

        @Override // E0.InterfaceC0590k
        public final void removeMenuProvider(@NonNull InterfaceC0595p interfaceC0595p) {
            ActivityC1473j.this.removeMenuProvider(interfaceC0595p);
        }

        @Override // p270r0.d
        public final void removeOnConfigurationChangedListener(@NonNull D0.a<Configuration> aVar) {
            ActivityC1473j.this.removeOnConfigurationChangedListener(aVar);
        }

        @Override // p238p0.F
        public final void removeOnMultiWindowModeChangedListener(@NonNull D0.a<p238p0.m> aVar) {
            ActivityC1473j.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        @Override // p238p0.G
        public final void removeOnPictureInPictureModeChangedListener(@NonNull D0.a<p238p0.I> aVar) {
            ActivityC1473j.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // p270r0.e
        public final void removeOnTrimMemoryListener(@NonNull D0.a<Integer> aVar) {
            ActivityC1473j.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public ActivityC1473j() {
        this.mFragments = C1476m.a(new a());
        this.mFragmentLifecycleRegistry = new C1495s(this);
        this.mStopped = true;
        init();
    }

    public ActivityC1473j(int i10) {
        super(i10);
        this.mFragments = C1476m.a(new a());
        this.mFragmentLifecycleRegistry = new C1495s(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new q1.c.b() { // from class: androidx.fragment.app.h
            @Override // q1.c.b
            public final Bundle a() {
                return this.f15101a.lambda$init$0();
            }
        });
        addOnConfigurationChangedListener(new N.G(this, 1));
        addOnNewIntentListener(new H1.k(this, 3));
        addOnContextAvailableListener(new p094g.b() { // from class: androidx.fragment.app.i
            @Override // p094g.b
            public final void a(p079f.j jVar) {
                this.f15102a.lambda$init$3(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$init$0() {
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(Configuration configuration) {
        this.mFragments.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(Intent intent) {
        this.mFragments.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$init$3(Context context) {
        o<?> oVar = this.mFragments.f15111a;
        oVar.f15116d.b(oVar, oVar, null);
    }

    private static boolean markState(t tVar, Lifecycle.State state) {
        boolean zMarkState = false;
        for (ComponentCallbacksC1470g componentCallbacksC1470g : tVar.f15152c.f()) {
            if (componentCallbacksC1470g != null) {
                if (componentCallbacksC1470g.getHost() != null) {
                    zMarkState |= markState(componentCallbacksC1470g.getChildFragmentManager(), state);
                }
                J j10 = componentCallbacksC1470g.mViewLifecycleOwner;
                if (j10 != null) {
                    j10.b();
                    if (j10.f14953e.f15315d.isAtLeast(Lifecycle.State.STARTED)) {
                        componentCallbacksC1470g.mViewLifecycleOwner.f14953e.h(state);
                        zMarkState = true;
                    }
                }
                if (componentCallbacksC1470g.mLifecycleRegistry.f15315d.isAtLeast(Lifecycle.State.STARTED)) {
                    componentCallbacksC1470g.mLifecycleRegistry.h(state);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public final View dispatchFragmentsOnCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.mFragments.f15111a.f15116d.f15155f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                p081f1.a.a(this).b(str2, printWriter);
            }
            this.mFragments.f15111a.f15116d.w(str, fileDescriptor, printWriter, strArr);
        }
    }

    @NonNull
    public t getSupportFragmentManager() {
        return this.mFragments.f15111a.f15116d;
    }

    @NonNull
    @Deprecated
    public p081f1.a getSupportLoaderManager() {
        return p081f1.a.a(this);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), Lifecycle.State.CREATED)) {
        }
    }

    @Override // p079f.j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.b();
        super.onActivityResult(i10, i11, intent);
    }

    @Deprecated
    public void onAttachFragment(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
    }

    @Override // p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_CREATE);
        u uVar = this.mFragments.f15111a.f15116d;
        uVar.f15141I = false;
        uVar.f15142J = false;
        uVar.f15148P.f15205g = false;
        uVar.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f15111a.f15116d.l();
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_DESTROY);
    }

    @Override // p079f.j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.f15111a.f15116d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f15111a.f15116d.u(5);
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // p079f.j, android.app.Activity
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.mFragments.b();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.b();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f15111a.f15116d.A(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_RESUME);
        u uVar = this.mFragments.f15111a.f15116d;
        uVar.f15141I = false;
        uVar.f15142J = false;
        uVar.f15148P.f15205g = false;
        uVar.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.b();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            u uVar = this.mFragments.f15111a.f15116d;
            uVar.f15141I = false;
            uVar.f15142J = false;
            uVar.f15148P.f15205g = false;
            uVar.u(4);
        }
        this.mFragments.f15111a.f15116d.A(true);
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_START);
        u uVar2 = this.mFragments.f15111a.f15116d;
        uVar2.f15141I = false;
        uVar2.f15142J = false;
        uVar2.f15148P.f15205g = false;
        uVar2.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.b();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        u uVar = this.mFragments.f15111a.f15116d;
        uVar.f15142J = true;
        uVar.f15148P.f15205g = true;
        uVar.u(4);
        this.mFragmentLifecycleRegistry.f(Lifecycle.Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(p238p0.K k10) {
        C3144a.C0431a.c(this, k10 != null ? new C3144a.f(k10) : null);
    }

    public void setExitSharedElementCallback(p238p0.K k10) {
        C3144a.C0431a.d(this, k10 != null ? new C3144a.f(k10) : null);
    }

    public void startActivityFromFragment(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull Intent intent, int i10) {
        startActivityFromFragment(componentCallbacksC1470g, intent, i10, (Bundle) null);
    }

    public void startActivityFromFragment(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            componentCallbacksC1470g.startActivityForResult(intent, i10, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            componentCallbacksC1470g.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C3144a.C0431a.a(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        C3144a.C0431a.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        C3144a.C0431a.e(this);
    }

    @Override // p238p0.C3144a.e
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }
}

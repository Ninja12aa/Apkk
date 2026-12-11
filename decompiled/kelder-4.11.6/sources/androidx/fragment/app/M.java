package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.EnumC0690o;
import f.InterfaceC1316b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import k0.InterfaceC1480a;

/* loaded from: classes.dex */
public abstract class M extends e.m implements InterfaceC1480a {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final S mFragments = new S(new L(this));
    final C0697w mFragmentLifecycleRegistry = new C0697w(this);
    boolean mStopped = true;

    public M() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new I(0, this));
        final int i5 = 0;
        addOnConfigurationChangedListener(new v0.a(this) { // from class: androidx.fragment.app.J

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5867b;

            {
                this.f5867b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        this.f5867b.mFragments.a();
                        break;
                    default:
                        this.f5867b.mFragments.a();
                        break;
                }
            }
        });
        final int i6 = 1;
        addOnNewIntentListener(new v0.a(this) { // from class: androidx.fragment.app.J

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5867b;

            {
                this.f5867b = this;
            }

            @Override // v0.a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        this.f5867b.mFragments.a();
                        break;
                    default:
                        this.f5867b.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new InterfaceC1316b() { // from class: androidx.fragment.app.K
            @Override // f.InterfaceC1316b
            public final void a(e.m mVar) {
                L l6 = M.this.mFragments.f5881a;
                l6.f5885V.b(l6, l6, null);
            }
        });
    }

    public static boolean f(j0 j0Var) {
        boolean z2 = false;
        for (H h6 : j0Var.f5972c.f()) {
            if (h6 != null) {
                if (h6.getHost() != null) {
                    z2 |= f(h6.getChildFragmentManager());
                }
                B0 b02 = h6.mViewLifecycleOwner;
                EnumC0690o enumC0690o = EnumC0690o.f6187V;
                if (b02 != null) {
                    b02.b();
                    if (b02.f5817V.f6195c.compareTo(enumC0690o) >= 0) {
                        h6.mViewLifecycleOwner.f5817V.g();
                        z2 = true;
                    }
                }
                if (h6.mLifecycleRegistry.f6195c.compareTo(enumC0690o) >= 0) {
                    h6.mLifecycleRegistry.g();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f5881a.f5885V.f5975f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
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
                Q0.a.a(this).b(str2, printWriter);
            }
            this.mFragments.f5881a.f5885V.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public j0 getSupportFragmentManager() {
        return this.mFragments.f5881a.f5885V;
    }

    @Deprecated
    public Q0.a getSupportLoaderManager() {
        return Q0.a.a(this);
    }

    public void markFragmentsCreated() {
        while (f(getSupportFragmentManager())) {
        }
    }

    @Override // e.m, android.app.Activity
    public void onActivityResult(int i5, int i6, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i5, i6, intent);
    }

    @Deprecated
    public void onAttachFragment(H h6) {
    }

    @Override // e.m, k0.AbstractActivityC1482c, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_CREATE);
        k0 k0Var = this.mFragments.f5881a.f5885V;
        k0Var.f5961G = false;
        k0Var.f5962H = false;
        k0Var.f5968N.f6015i = false;
        k0Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f5881a.f5885V.l();
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_DESTROY);
    }

    @Override // e.m, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 == 6) {
            return this.mFragments.f5881a.f5885V.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f5881a.f5885V.u(5);
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // e.m, android.app.Activity
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f5881a.f5885V.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_RESUME);
        k0 k0Var = this.mFragments.f5881a.f5885V;
        k0Var.f5961G = false;
        k0Var.f5962H = false;
        k0Var.f5968N.f6015i = false;
        k0Var.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            k0 k0Var = this.mFragments.f5881a.f5885V;
            k0Var.f5961G = false;
            k0Var.f5962H = false;
            k0Var.f5968N.f6015i = false;
            k0Var.u(4);
        }
        this.mFragments.f5881a.f5885V.z(true);
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_START);
        k0 k0Var2 = this.mFragments.f5881a.f5885V;
        k0Var2.f5961G = false;
        k0Var2.f5962H = false;
        k0Var2.f5968N.f6015i = false;
        k0Var2.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        k0 k0Var = this.mFragments.f5881a.f5885V;
        k0Var.f5962H = true;
        k0Var.f5968N.f6015i = true;
        k0Var.u(4);
        this.mFragmentLifecycleRegistry.e(EnumC0689n.ON_STOP);
    }

    public void setEnterSharedElementCallback(k0.v vVar) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(k0.v vVar) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(H h6, Intent intent, int i5, Bundle bundle) {
        if (i5 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            h6.startActivityForResult(intent, i5, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(H h6, IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8, Bundle bundle) {
        if (i5 == -1) {
            startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
        } else {
            h6.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    @Override // k0.InterfaceC1480a
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i5) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(H h6, Intent intent, int i5) {
        startActivityFromFragment(h6, intent, i5, (Bundle) null);
    }
}

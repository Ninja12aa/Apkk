package com.google.android.gms.auth.api.signin.internal;

import B0.H;
import E0.b;
import E0.c;
import Y.l;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import io.flutter.plugin.editing.a;
import java.lang.reflect.Modifier;
import java.util.Set;
import q2.C1558b;
import q2.C1560d;
import q2.C1567k;
import t2.AbstractC1714j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SignInHubActivity extends H {

    /* renamed from: v0, reason: collision with root package name */
    public static boolean f6522v0 = false;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f6523q0 = false;

    /* renamed from: r0, reason: collision with root package name */
    public SignInConfiguration f6524r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f6525s0;
    public int t0;

    /* renamed from: u0, reason: collision with root package name */
    public Intent f6526u0;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    public final void l() {
        C1567k c1567k = new C1567k(g(), c.f784f);
        String canonicalName = c.class.getCanonicalName();
        if (canonicalName != null) {
            c cVar = (c) c1567k.n(c.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
            a aVar = new a(11, this);
            boolean z3 = cVar.f786e;
            l lVar = cVar.f785d;
            if (!z3) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    E0.a aVar2 = (E0.a) lVar.b(0);
                    if (aVar2 == null) {
                        try {
                            cVar.f786e = true;
                            Set set = AbstractC1714j.f13033a;
                            synchronized (set) {
                            }
                            C1560d c1560d = new C1560d(this, set);
                            if (C1560d.class.isMemberClass() && !Modifier.isStatic(C1560d.class.getModifiers())) {
                                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c1560d);
                            }
                            E0.a aVar3 = new E0.a(c1560d);
                            lVar.c(0, aVar3);
                            cVar.f786e = false;
                            b bVar = new b(aVar3.f779l, aVar);
                            aVar3.e(this, bVar);
                            b bVar2 = aVar3.f781n;
                            if (bVar2 != null) {
                                aVar3.j(bVar2);
                            }
                            aVar3.f780m = this;
                            aVar3.f781n = bVar;
                        } catch (Throwable th) {
                            cVar.f786e = false;
                            throw th;
                        }
                    } else {
                        b bVar3 = new b(aVar2.f779l, aVar);
                        aVar2.e(this, bVar3);
                        b bVar4 = aVar2.f781n;
                        if (bVar4 != null) {
                            aVar2.j(bVar4);
                        }
                        aVar2.f780m = this;
                        aVar2.f781n = bVar3;
                    }
                    f6522v0 = false;
                    return;
                }
                throw new IllegalStateException("initLoader must be called on the main thread");
            }
            throw new IllegalStateException("Called while creating a loader");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final void m(int i6) {
        Status status = new Status(i6, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f6522v0 = false;
    }

    @Override // B0.H, e.l, android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (!this.f6523q0) {
            setResult(0);
            if (i6 != 40962) {
                return;
            }
            if (intent != null) {
                SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
                if (signInAccount != null && (googleSignInAccount = signInAccount.f6518L) != null) {
                    C1567k J6 = C1567k.J(this);
                    GoogleSignInOptions googleSignInOptions = this.f6524r0.f6521L;
                    synchronized (J6) {
                        ((C1558b) J6.f12438L).c(googleSignInAccount, googleSignInOptions);
                        J6.f12439M = googleSignInAccount;
                        J6.f12440Q = googleSignInOptions;
                    }
                    intent.removeExtra("signInAccount");
                    intent.putExtra("googleSignInAccount", googleSignInAccount);
                    this.f6525s0 = true;
                    this.t0 = i7;
                    this.f6526u0 = intent;
                    l();
                    return;
                }
                if (intent.hasExtra("errorCode")) {
                    int intExtra = intent.getIntExtra("errorCode", 8);
                    if (intExtra == 13) {
                        intExtra = 12501;
                    }
                    m(intExtra);
                    return;
                }
            }
            m(8);
        }
    }

    @Override // B0.H, e.l, c0.AbstractActivityC0754c, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            m(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f6524r0 = signInConfiguration;
        if (bundle == null) {
            if (f6522v0) {
                setResult(0);
                m(12502);
                return;
            }
            f6522v0 = true;
            Intent intent2 = new Intent(action);
            if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
                intent2.setPackage("com.google.android.gms");
            } else {
                intent2.setPackage(getPackageName());
            }
            intent2.putExtra("config", this.f6524r0);
            try {
                startActivityForResult(intent2, 40962);
                return;
            } catch (ActivityNotFoundException unused) {
                this.f6523q0 = true;
                Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                m(17);
                return;
            }
        }
        boolean z3 = bundle.getBoolean("signingInGoogleApiClients");
        this.f6525s0 = z3;
        if (z3) {
            this.t0 = bundle.getInt("signInResultCode");
            Intent intent3 = (Intent) bundle.getParcelable("signInResultData");
            intent3.getClass();
            this.f6526u0 = intent3;
            l();
        }
    }

    @Override // B0.H, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f6522v0 = false;
    }

    @Override // e.l, c0.AbstractActivityC0754c, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f6525s0);
        if (this.f6525s0) {
            bundle.putInt("signInResultCode", this.t0);
            bundle.putParcelable("signInResultData", this.f6526u0);
        }
    }
}

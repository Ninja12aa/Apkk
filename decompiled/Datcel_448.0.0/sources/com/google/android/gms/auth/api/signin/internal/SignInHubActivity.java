package com.google.android.gms.auth.api.signin.internal;

import D2.p;
import Y6.f;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import com.google.crypto.tink.internal.g;
import java.lang.reflect.Modifier;
import java.util.Set;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.s;
import l0.AbstractActivityC0918A;
import l0.C0932O;
import o0.C1020a;
import o0.C1022c;
import q0.C1151a;
import q0.C1152b;
import s3.b;
import s3.d;
import s3.k;
import x.C1433k;

@KeepName
/* loaded from: classes.dex */
public class SignInHubActivity extends AbstractActivityC0918A {
    public static boolean P = false;

    /* renamed from: K, reason: collision with root package name */
    public boolean f9965K = false;

    /* renamed from: L, reason: collision with root package name */
    public SignInConfiguration f9966L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f9967M;

    /* renamed from: N, reason: collision with root package name */
    public int f9968N;

    /* renamed from: O, reason: collision with root package name */
    public Intent f9969O;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // l0.AbstractActivityC0918A, f.l, android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f9965K) {
            return;
        }
        setResult(0);
        if (i9 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f9961b) != null) {
                k Y3 = k.Y(this);
                GoogleSignInOptions googleSignInOptions = this.f9966L.f9964b;
                synchronized (Y3) {
                    ((b) Y3.f16021b).c(googleSignInAccount, googleSignInOptions);
                    Y3.f16022c = googleSignInAccount;
                    Y3.f16023d = googleSignInOptions;
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f9967M = true;
                this.f9968N = i10;
                this.f9969O = intent;
                r();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                s(intExtra);
                return;
            }
        }
        s(8);
    }

    @Override // l0.AbstractActivityC0918A, f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            s(12500);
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
        this.f9966L = signInConfiguration;
        if (bundle != null) {
            boolean z8 = bundle.getBoolean("signingInGoogleApiClients");
            this.f9967M = z8;
            if (z8) {
                this.f9968N = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                intent2.getClass();
                this.f9969O = intent2;
                r();
                return;
            }
            return;
        }
        if (P) {
            setResult(0);
            s(12502);
            return;
        }
        P = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f9966L);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f9965K = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            s(17);
        }
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        P = false;
    }

    @Override // f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f9967M);
        if (this.f9967M) {
            bundle.putInt("signInResultCode", this.f9968N);
            bundle.putParcelable("signInResultData", this.f9969O);
        }
    }

    public final void r() {
        Z store = j();
        C0932O c0932o = C1152b.f15422d;
        kotlin.jvm.internal.k.f(store, "store");
        C1020a defaultCreationExtras = C1020a.f14493b;
        kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
        C1022c c1022c = new C1022c(store, (X) c0932o, (g) defaultCreationExtras);
        e a2 = s.a(C1152b.class);
        String b9 = a2.b();
        if (b9 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C1152b c1152b = (C1152b) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
        f fVar = new f(this, 26);
        if (c1152b.f15424c) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        C1433k c1433k = c1152b.f15423b;
        C1151a c1151a = (C1151a) c1433k.b(0);
        if (c1151a == null) {
            try {
                c1152b.f15424c = true;
                Set set = o.f10091a;
                synchronized (set) {
                }
                d dVar = new d(this, set);
                if (d.class.isMemberClass() && !Modifier.isStatic(d.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + dVar);
                }
                C1151a c1151a2 = new C1151a(dVar);
                c1433k.c(0, c1151a2);
                c1152b.f15424c = false;
                p pVar = new p(c1151a2.l, fVar);
                c1151a2.d(this, pVar);
                p pVar2 = c1151a2.f15421n;
                if (pVar2 != null) {
                    c1151a2.i(pVar2);
                }
                c1151a2.m = this;
                c1151a2.f15421n = pVar;
            } catch (Throwable th) {
                c1152b.f15424c = false;
                throw th;
            }
        } else {
            p pVar3 = new p(c1151a.l, fVar);
            c1151a.d(this, pVar3);
            p pVar4 = c1151a.f15421n;
            if (pVar4 != null) {
                c1151a.i(pVar4);
            }
            c1151a.m = this;
            c1151a.f15421n = pVar3;
        }
        P = false;
    }

    public final void s(int i9) {
        Status status = new Status(i9, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        P = false;
    }
}

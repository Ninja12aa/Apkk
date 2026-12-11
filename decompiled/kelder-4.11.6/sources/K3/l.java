package K3;

import Y2.C0449j2;
import Y2.E5;
import Y2.I1;
import Y2.InterfaceC0468l3;
import Y2.K2;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.LocaleList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import g3.C;
import g3.C1366g0;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import r3.I;

/* loaded from: classes.dex */
public final class l implements Q3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2294a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2295b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2296c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2297d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2298e;

    public l(int i5, byte b2) {
        this.f2294a = i5;
        switch (i5) {
            case 3:
                this.f2296c = new Intent("android.intent.action.VIEW");
                this.f2297d = new C(12);
                this.f2295b = true;
                break;
            default:
                this.f2296c = new Object();
                this.f2297d = new ArrayDeque();
                this.f2298e = new AtomicReference();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0327, code lost:
    
        if (X2.D3.b(r0) == false) goto L80;
     */
    @Override // Q3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public O3.f a(M3.a r31) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K3.l.a(M3.a):O3.f");
    }

    @Override // Q3.f
    public void b() {
        InterfaceC0468l3 c0449j2;
        Context context = (Context) this.f2296c;
        if (((I1) this.f2298e) != null) {
            return;
        }
        try {
            IBinder b2 = P2.f.c(context, P2.f.f2858b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
            int i5 = K2.f4513d;
            if (b2 == null) {
                c0449j2 = null;
            } else {
                IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
                c0449j2 = queryLocalInterface instanceof InterfaceC0468l3 ? (InterfaceC0468l3) queryLocalInterface : new C0449j2(b2, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator", 4);
            }
            I1 O5 = ((C0449j2) c0449j2).O(new O2.b(context), (E5) this.f2297d);
            this.f2298e = O5;
            if (O5 != null || this.f2295b) {
                return;
            }
            Log.d("LegacyTextDelegate", "Request OCR optional module download.");
            j.a(context);
            this.f2295b = true;
        } catch (P2.b e6) {
            throw new G3.a("Failed to load deprecated vision dynamite module.", e6);
        } catch (RemoteException e7) {
            throw new G3.a("Failed to create legacy text recognizer.", e7);
        }
    }

    public n2.g c() {
        Intent intent = (Intent) this.f2296c;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f2295b);
        ((C) this.f2297d).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i5 = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i5 >= 34) {
            if (((ActivityOptions) this.f2298e) == null) {
                this.f2298e = ActivityOptions.makeBasic();
            }
            C.g.m((ActivityOptions) this.f2298e);
        }
        if (i5 >= 36) {
            if (((ActivityOptions) this.f2298e) == null) {
                this.f2298e = ActivityOptions.makeBasic();
            }
            k0.m.e((ActivityOptions) this.f2298e, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f2298e;
        return new n2.g(1, intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public void d(Runnable runnable, Executor executor) {
        synchronized (this.f2296c) {
            try {
                if (this.f2295b) {
                    ((ArrayDeque) this.f2297d).add(new t(runnable, executor));
                } else {
                    this.f2295b = true;
                    g(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String e() {
        if (!this.f2295b) {
            this.f2295b = true;
            this.f2297d = ((C1366g0) this.f2298e).G().getString((String) this.f2296c, null);
        }
        return (String) this.f2297d;
    }

    public void f(String str) {
        SharedPreferences.Editor edit = ((C1366g0) this.f2298e).G().edit();
        edit.putString((String) this.f2296c, str);
        edit.apply();
        this.f2297d = str;
    }

    public void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(new I(6, this, runnable));
        } catch (RejectedExecutionException unused) {
            zzc();
        }
    }

    @Override // Q3.f
    public void zzc() {
        switch (this.f2294a) {
            case 0:
                synchronized (this.f2296c) {
                    try {
                        if (((ArrayDeque) this.f2297d).isEmpty()) {
                            this.f2295b = false;
                            return;
                        }
                        t tVar = (t) ((ArrayDeque) this.f2297d).remove();
                        g(tVar.f2318b, tVar.f2317a);
                        return;
                    } finally {
                    }
                }
            default:
                I1 i12 = (I1) this.f2298e;
                if (i12 != null) {
                    try {
                        i12.M(i12.K(), 2);
                    } catch (RemoteException e6) {
                        Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e6);
                    }
                    this.f2298e = null;
                    return;
                }
                return;
        }
    }

    public l(Context context) {
        this.f2294a = 1;
        this.f2297d = new E5(null);
        this.f2296c = context;
    }

    public l(C1366g0 c1366g0, String str) {
        this.f2294a = 2;
        Objects.requireNonNull(c1366g0);
        this.f2298e = c1366g0;
        F2.C.e(str);
        this.f2296c = str;
    }

    public l(int i5) {
        this.f2294a = 3;
        this.f2296c = new Intent("android.intent.action.VIEW");
        this.f2297d = new C(12);
        this.f2295b = true;
    }
}

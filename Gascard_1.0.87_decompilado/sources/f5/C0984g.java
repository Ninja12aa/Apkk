package f5;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import c0.AbstractC0749H;
import io.sentry.E0;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p4.C1546a;
import r.BinderC1629b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0984g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7541a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7542b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7543c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7544d;

    public C0984g(int i6) {
        switch (i6) {
            case 2:
                this.f7542b = new Object();
                this.f7543c = new ArrayDeque();
                this.f7544d = new AtomicReference();
                return;
            case 3:
                this.f7542b = new Intent("android.intent.action.VIEW");
                this.f7543c = new C1546a(14);
                this.f7541a = true;
                return;
            default:
                this.f7542b = null;
                this.f7543c = E0.AUTO;
                this.f7541a = false;
                this.f7544d = "manual";
                return;
        }
    }

    public io.sentry.util.q a() {
        String str;
        Bundle bundle;
        Intent intent = (Intent) this.f7542b;
        Bundle bundle2 = null;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle3 = new Bundle();
            bundle3.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle3);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f7541a);
        ((C1546a) this.f7543c).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i6 = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        if (adjustedDefault.size() > 0) {
            str = adjustedDefault.get(0).toLanguageTag();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (intent.hasExtra("com.android.browser.headers")) {
                bundle = intent.getBundleExtra("com.android.browser.headers");
            } else {
                bundle = new Bundle();
            }
            if (!bundle.containsKey("Accept-Language")) {
                bundle.putString("Accept-Language", str);
                intent.putExtra("com.android.browser.headers", bundle);
            }
        }
        if (i6 >= 34) {
            if (((ActivityOptions) this.f7544d) == null) {
                this.f7544d = ActivityOptions.makeBasic();
            }
            H.O.m((ActivityOptions) this.f7544d);
        }
        if (i6 >= 36) {
            if (((ActivityOptions) this.f7544d) == null) {
                this.f7544d = ActivityOptions.makeBasic();
            }
            AbstractC0749H.e((ActivityOptions) this.f7544d, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f7544d;
        if (activityOptions != null) {
            bundle2 = activityOptions.toBundle();
        }
        return new io.sentry.util.q(intent, 5, bundle2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(EnumC0983f enumC0983f, boolean z3) {
        EnumC0983f enumC0983f2;
        EnumC0983f enumC0983f3 = (EnumC0983f) this.f7542b;
        if (enumC0983f3 != enumC0983f || z3 != this.f7541a) {
            if (enumC0983f == null && enumC0983f3 == null) {
                this.f7541a = z3;
                return;
            }
            int ordinal = enumC0983f.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2 && ordinal != 3 && ordinal != 4) {
                        enumC0983f2 = null;
                    }
                } else if (z3) {
                    enumC0983f2 = EnumC0983f.RESUMED;
                } else {
                    enumC0983f2 = EnumC0983f.INACTIVE;
                }
                this.f7542b = enumC0983f;
                this.f7541a = z3;
                if (enumC0983f2 != ((EnumC0983f) this.f7543c)) {
                    return;
                }
                ((O3.y) this.f7544d).H("AppLifecycleState." + enumC0983f2.name().toLowerCase(Locale.ROOT), null);
                this.f7543c = enumC0983f2;
                return;
            }
            enumC0983f2 = enumC0983f;
            this.f7542b = enumC0983f;
            this.f7541a = z3;
            if (enumC0983f2 != ((EnumC0983f) this.f7543c)) {
            }
        }
    }

    public void c(Runnable runnable, Executor executor) {
        synchronized (this.f7542b) {
            try {
                if (this.f7541a) {
                    ((ArrayDeque) this.f7543c).add(new o4.q(runnable, executor));
                } else {
                    this.f7541a = true;
                    e(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        synchronized (this.f7542b) {
            try {
                if (((ArrayDeque) this.f7543c).isEmpty()) {
                    this.f7541a = false;
                    return;
                }
                o4.q qVar = (o4.q) ((ArrayDeque) this.f7543c).remove();
                e(qVar.f12225b, qVar.f12224a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(new K.h(this, 9, runnable));
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public C0984g(e3.m mVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f7542b = intent;
        this.f7543c = new C1546a(14);
        this.f7541a = true;
        if (mVar != null) {
            intent.setPackage(((ComponentName) mVar.f7336L).getPackageName());
            BinderC1629b binderC1629b = (BinderC1629b) mVar.f7338Q;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", binderC1629b);
            intent.putExtras(bundle);
        }
    }
}

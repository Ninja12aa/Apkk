package p333v;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CustomTabsIntent.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Intent f36603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f36604b;

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static class a {
        private a() {
        }

        public static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static class b {
        private b() {
        }

        public static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static class c {
        private c() {
        }

        public static void a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f36605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p333v.a.C0477a f36606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ActivityOptions f36607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SparseArray<Bundle> f36608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f36609e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36610f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f36611g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f36612h;

        public d() {
            this.f36605a = new Intent("android.intent.action.VIEW");
            this.f36606b = new p333v.a.C0477a();
            this.f36610f = 0;
            this.f36611g = true;
        }

        public d(q qVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f36605a = intent;
            this.f36606b = new p333v.a.C0477a();
            this.f36610f = 0;
            this.f36611g = true;
            if (qVar != null) {
                intent.setPackage(qVar.f36616c.getPackageName());
                IBinder iBinderAsBinder = qVar.f36615b.asBinder();
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", iBinderAsBinder);
                PendingIntent pendingIntent = qVar.f36617d;
                if (pendingIntent != null) {
                    bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                }
                intent.putExtras(bundle);
            }
        }

        @NonNull
        public final o a() {
            Intent intent = this.f36605a;
            if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                intent.putExtras(bundle);
            }
            intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f36611g);
            p333v.a.C0477a c0477a = this.f36606b;
            intent.putExtras(new p333v.a(c0477a.f36586a, null, c0477a.f36587b, c0477a.f36588c).a());
            Bundle bundle2 = this.f36609e;
            if (bundle2 != null) {
                intent.putExtras(bundle2);
            }
            if (this.f36608d != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f36608d);
                intent.putExtras(bundle3);
            }
            intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f36610f);
            int i10 = Build.VERSION.SDK_INT;
            String strA = b.a();
            if (!TextUtils.isEmpty(strA)) {
                Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                if (!bundleExtra.containsKey("Accept-Language")) {
                    bundleExtra.putString("Accept-Language", strA);
                    intent.putExtra("com.android.browser.headers", bundleExtra);
                }
            }
            if (i10 >= 34) {
                if (this.f36607c == null) {
                    this.f36607c = a.a();
                }
                c.a(this.f36607c, this.f36612h);
            }
            ActivityOptions activityOptions = this.f36607c;
            return new o(intent, activityOptions != null ? activityOptions.toBundle() : null);
        }

        @NonNull
        public final void b(int i10, @NonNull p333v.a aVar) {
            if (i10 < 0 || i10 > 2 || i10 == 0) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Invalid colorScheme: "));
            }
            if (this.f36608d == null) {
                this.f36608d = new SparseArray<>();
            }
            this.f36608d.put(i10, aVar.a());
        }

        @NonNull
        public final void c(int i10, int i11) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            if (i11 < 0 || i11 > 2) {
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            }
            Intent intent = this.f36605a;
            intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i10);
            intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i11);
        }
    }

    public o(@NonNull Intent intent, Bundle bundle) {
        this.f36603a = intent;
        this.f36604b = bundle;
    }
}

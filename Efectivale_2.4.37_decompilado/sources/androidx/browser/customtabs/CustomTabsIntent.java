package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class CustomTabsIntent {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f1813a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f1814b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ColorScheme {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ShareState {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        private ArrayList f1817c;

        /* renamed from: d, reason: collision with root package name */
        private Bundle f1818d;

        /* renamed from: e, reason: collision with root package name */
        private ArrayList f1819e;

        /* renamed from: f, reason: collision with root package name */
        private SparseArray f1820f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f1821g;

        /* renamed from: a, reason: collision with root package name */
        private final Intent f1815a = new Intent("android.intent.action.VIEW");

        /* renamed from: b, reason: collision with root package name */
        private final a.C0015a f1816b = new a.C0015a();

        /* renamed from: h, reason: collision with root package name */
        private int f1822h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f1823i = true;

        public a(e eVar) {
            if (eVar != null) {
                b(eVar);
            }
        }

        private void c(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            androidx.core.app.e.a(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f1815a.putExtras(bundle);
        }

        public CustomTabsIntent a() {
            if (!this.f1815a.hasExtra("android.support.customtabs.extra.SESSION")) {
                c(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f1817c;
            if (arrayList != null) {
                this.f1815a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f1819e;
            if (arrayList2 != null) {
                this.f1815a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f1815a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f1823i);
            this.f1815a.putExtras(this.f1816b.a().a());
            Bundle bundle = this.f1821g;
            if (bundle != null) {
                this.f1815a.putExtras(bundle);
            }
            if (this.f1820f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f1820f);
                this.f1815a.putExtras(bundle2);
            }
            this.f1815a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f1822h);
            return new CustomTabsIntent(this.f1815a, this.f1818d);
        }

        public a b(e eVar) {
            this.f1815a.setPackage(eVar.d().getPackageName());
            c(eVar.c(), eVar.e());
            return this;
        }
    }

    CustomTabsIntent(Intent intent, Bundle bundle) {
        this.f1813a = intent;
        this.f1814b = bundle;
    }
}

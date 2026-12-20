package o;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f32061a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f32062b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Intent f32063a;

        /* renamed from: b, reason: collision with root package name */
        private ArrayList f32064b;

        /* renamed from: c, reason: collision with root package name */
        private Bundle f32065c;

        /* renamed from: d, reason: collision with root package name */
        private ArrayList f32066d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f32067e;

        public a() {
            this(null);
        }

        public c a() {
            ArrayList<? extends Parcelable> arrayList = this.f32064b;
            if (arrayList != null) {
                this.f32063a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f32066d;
            if (arrayList2 != null) {
                this.f32063a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f32063a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f32067e);
            return new c(this.f32063a, this.f32065c);
        }

        public a b(boolean z10) {
            this.f32063a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z10 ? 1 : 0);
            return this;
        }

        public a c(int i10) {
            this.f32063a.putExtra("android.support.customtabs.extra.TOOLBAR_COLOR", i10);
            return this;
        }

        public a(e eVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f32063a = intent;
            this.f32064b = null;
            this.f32065c = null;
            this.f32066d = null;
            this.f32067e = true;
            if (eVar != null) {
                intent.setPackage(eVar.b().getPackageName());
            }
            Bundle bundle = new Bundle();
            f.a(bundle, "android.support.customtabs.extra.SESSION", eVar != null ? eVar.a() : null);
            intent.putExtras(bundle);
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f32061a = intent;
        this.f32062b = bundle;
    }
}

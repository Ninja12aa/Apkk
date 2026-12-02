package t1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: f, reason: collision with root package name */
    private static final Uri f14667f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a, reason: collision with root package name */
    private final String f14668a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14669b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f14670c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14671d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14672e;

    public c0(String str, String str2, int i6, boolean z6) {
        e.g(str);
        this.f14668a = str;
        e.g(str2);
        this.f14669b = str2;
        this.f14670c = null;
        this.f14671d = 4225;
        this.f14672e = z6;
    }

    public final ComponentName a() {
        return this.f14670c;
    }

    public final Intent b(Context context) {
        Bundle bundle;
        if (this.f14668a != null) {
            Intent intent = null;
            if (this.f14672e) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("serviceActionBundleKey", this.f14668a);
                try {
                    bundle = context.getContentResolver().call(f14667f, "serviceIntentCall", (String) null, bundle2);
                } catch (IllegalArgumentException e6) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e6.toString()));
                    bundle = null;
                }
                if (bundle != null) {
                    intent = (Intent) bundle.getParcelable("serviceResponseIntentKey");
                }
                if (intent == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f14668a)));
                }
            }
            if (intent == null) {
                return new Intent(this.f14668a).setPackage(this.f14669b);
            }
            return intent;
        }
        return new Intent().setComponent(this.f14670c);
    }

    public final String c() {
        return this.f14669b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (d.a(this.f14668a, c0Var.f14668a) && d.a(this.f14669b, c0Var.f14669b) && d.a(this.f14670c, c0Var.f14670c) && this.f14672e == c0Var.f14672e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return d.b(this.f14668a, this.f14669b, this.f14670c, 4225, Boolean.valueOf(this.f14672e));
    }

    public final String toString() {
        String str = this.f14668a;
        if (str == null) {
            e.m(this.f14670c);
            return this.f14670c.flattenToString();
        }
        return str;
    }
}

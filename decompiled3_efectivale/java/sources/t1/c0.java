package t1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: f, reason: collision with root package name */
    private static final Uri f14665f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a, reason: collision with root package name */
    private final String f14666a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14667b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f14668c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14669d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14670e;

    public c0(String str, String str2, int i6, boolean z6) {
        e.g(str);
        this.f14666a = str;
        e.g(str2);
        this.f14667b = str2;
        this.f14668c = null;
        this.f14669d = 4225;
        this.f14670e = z6;
    }

    public final ComponentName a() {
        return this.f14668c;
    }

    public final Intent b(Context context) {
        Bundle bundle;
        if (this.f14666a != null) {
            Intent intent = null;
            if (this.f14670e) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("serviceActionBundleKey", this.f14666a);
                try {
                    bundle = context.getContentResolver().call(f14665f, "serviceIntentCall", (String) null, bundle2);
                } catch (IllegalArgumentException e6) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e6.toString()));
                    bundle = null;
                }
                if (bundle != null) {
                    intent = (Intent) bundle.getParcelable("serviceResponseIntentKey");
                }
                if (intent == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f14666a)));
                }
            }
            if (intent == null) {
                return new Intent(this.f14666a).setPackage(this.f14667b);
            }
            return intent;
        }
        return new Intent().setComponent(this.f14668c);
    }

    public final String c() {
        return this.f14667b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (d.a(this.f14666a, c0Var.f14666a) && d.a(this.f14667b, c0Var.f14667b) && d.a(this.f14668c, c0Var.f14668c) && this.f14670e == c0Var.f14670e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return d.b(this.f14666a, this.f14667b, this.f14668c, 4225, Boolean.valueOf(this.f14670e));
    }

    public final String toString() {
        String str = this.f14666a;
        if (str == null) {
            e.m(this.f14668c);
            return this.f14668c.flattenToString();
        }
        return str;
    }
}

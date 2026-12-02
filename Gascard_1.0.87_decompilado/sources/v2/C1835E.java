package v2;

import android.content.ComponentName;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1835E {

    /* renamed from: a, reason: collision with root package name */
    public final String f13713a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13714b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f13715c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13716d;

    public C1835E(ComponentName componentName) {
        this.f13713a = null;
        this.f13714b = null;
        v.g(componentName);
        this.f13715c = componentName;
        this.f13716d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1835E)) {
            return false;
        }
        C1835E c1835e = (C1835E) obj;
        if (v.k(this.f13713a, c1835e.f13713a) && v.k(this.f13714b, c1835e.f13714b) && v.k(this.f13715c, c1835e.f13715c) && this.f13716d == c1835e.f13716d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13713a, this.f13714b, this.f13715c, 4225, Boolean.valueOf(this.f13716d)});
    }

    public final String toString() {
        String str = this.f13713a;
        if (str == null) {
            ComponentName componentName = this.f13715c;
            v.g(componentName);
            return componentName.flattenToString();
        }
        return str;
    }

    public C1835E(String str, boolean z3) {
        v.d(str);
        this.f13713a = str;
        v.d("com.google.android.gms");
        this.f13714b = "com.google.android.gms";
        this.f13715c = null;
        this.f13716d = z3;
    }
}

package com.google.android.gms.common.internal;

import android.content.ComponentName;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final String f10123a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10124b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f10125c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10126d;

    public M(ComponentName componentName) {
        this.f10123a = null;
        this.f10124b = null;
        D.g(componentName);
        this.f10125c = componentName;
        this.f10126d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return D.j(this.f10123a, m.f10123a) && D.j(this.f10124b, m.f10124b) && D.j(this.f10125c, m.f10125c) && this.f10126d == m.f10126d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10123a, this.f10124b, this.f10125c, 4225, Boolean.valueOf(this.f10126d)});
    }

    public final String toString() {
        String str = this.f10123a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f10125c;
        D.g(componentName);
        return componentName.flattenToString();
    }

    public M(String str, String str2, boolean z8) {
        D.d(str);
        this.f10123a = str;
        D.d(str2);
        this.f10124b = str2;
        this.f10125c = null;
        this.f10126d = z8;
    }
}

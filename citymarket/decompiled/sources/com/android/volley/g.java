package com.android.volley;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final String f6172a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6173b;

    public g(String str, String str2) {
        this.f6172a = str;
        this.f6173b = str2;
    }

    public final String a() {
        return this.f6172a;
    }

    public final String b() {
        return this.f6173b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f6172a, gVar.f6172a) && TextUtils.equals(this.f6173b, gVar.f6173b);
    }

    public int hashCode() {
        return (this.f6172a.hashCode() * 31) + this.f6173b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f6172a + ",value=" + this.f6173b + "]";
    }
}

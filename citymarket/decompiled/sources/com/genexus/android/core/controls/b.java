package com.genexus.android.core.controls;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final k3.w f6711a;

    public b(k3.w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("Null item definition.");
        }
        this.f6711a = wVar;
    }

    private String b() {
        k3.w wVar = this.f6711a;
        if (wVar instanceof k3.n) {
            return ((k3.n) wVar).P1();
        }
        return null;
    }

    protected String a(String str, String str2) {
        if (!u3.g0.f34473r.i(str) || str.equalsIgnoreCase("(none)")) {
            return null;
        }
        if (str.equalsIgnoreCase(b())) {
            if (x3.v.d(str2)) {
                return x3.v.h(str2, "Item(0).") ? str2.substring(8) : str2;
            }
            return null;
        }
        if (!u3.g0.f34473r.i(str2)) {
            return str;
        }
        return str + "." + str2;
    }

    public k3.w c() {
        return this.f6711a;
    }

    public String d(String str, String str2) {
        String k10 = this.f6711a.k(str);
        String k11 = this.f6711a.k(str2);
        if (this.f6711a.W0() != null) {
            if (!u3.g0.f34473r.i(k10)) {
                k10 = this.f6711a.W0().k(str);
            }
            if (!u3.g0.f34473r.i(k11)) {
                k11 = this.f6711a.W0().k(str2);
            }
        }
        return a(k10, k11);
    }

    public String toString() {
        return this.f6711a.getName();
    }
}

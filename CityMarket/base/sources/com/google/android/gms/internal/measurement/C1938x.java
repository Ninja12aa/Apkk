package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1938x implements InterfaceC1651g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1651g f18462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18463b;

    private C1938x(InterfaceC1651g interfaceC1651g, Object obj) {
        R0.a(interfaceC1651g, "log site key");
        this.f18462a = interfaceC1651g;
        R0.a(obj, "log site qualifier");
        this.f18463b = obj;
    }

    public static C1938x a(InterfaceC1651g interfaceC1651g, Object obj) {
        return new C1938x(interfaceC1651g, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1938x)) {
            return false;
        }
        C1938x c1938x = (C1938x) obj;
        return this.f18462a.equals(c1938x.f18462a) && this.f18463b.equals(c1938x.f18463b);
    }

    public final int hashCode() {
        return this.f18462a.hashCode() ^ this.f18463b.hashCode();
    }

    public final String toString() {
        String string = this.f18462a.toString();
        int length = string.length();
        String string2 = this.f18463b.toString();
        StringBuilder sb2 = new StringBuilder(length + 47 + string2.length() + 3);
        Dc.a.q(sb2, "SpecializedLogSiteKey{ delegate='", string, "', qualifier='", string2);
        sb2.append("' }");
        return sb2.toString();
    }
}

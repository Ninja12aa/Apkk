package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class x8 implements n8 {

    /* renamed from: a, reason: collision with root package name */
    public final n8 f7665a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7666b;

    public x8(n8 n8Var, Object obj) {
        this.f7665a = n8Var;
        AbstractC0868j5.b(obj, "log site qualifier");
        this.f7666b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return this.f7665a.equals(x8Var.f7665a) && this.f7666b.equals(x8Var.f7666b);
    }

    public final int hashCode() {
        return this.f7665a.hashCode() ^ this.f7666b.hashCode();
    }

    public final String toString() {
        String obj = this.f7665a.toString();
        int length = obj.length();
        String obj2 = this.f7666b.toString();
        StringBuilder sb = new StringBuilder(length + 47 + obj2.length() + 3);
        sb.append("SpecializedLogSiteKey{ delegate='");
        sb.append(obj);
        sb.append("', qualifier='");
        sb.append(obj2);
        sb.append("' }");
        return sb.toString();
    }
}

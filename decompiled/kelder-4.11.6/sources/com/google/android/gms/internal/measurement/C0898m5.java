package com.google.android.gms.internal.measurement;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0898m5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7451a;

    /* renamed from: b, reason: collision with root package name */
    public final m3.j f7452b;

    public C0898m5(Context context, m3.j jVar) {
        this.f7451a = context;
        this.f7452b = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0898m5) {
            C0898m5 c0898m5 = (C0898m5) obj;
            if (this.f7451a.equals(c0898m5.f7451a)) {
                m3.j jVar = c0898m5.f7452b;
                m3.j jVar2 = this.f7452b;
                if (jVar2 != null ? jVar2.equals(jVar) : jVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f7451a.hashCode() ^ 1000003;
        m3.j jVar = this.f7452b;
        return (hashCode * 1000003) ^ (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        String obj = this.f7451a.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.f7452b);
        StringBuilder sb = new StringBuilder(length + 45 + valueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(obj);
        sb.append(", hermeticFileOverrides=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }
}

package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.la, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1746la extends Da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.A f18141b;

    public C1746la(Context context, com.google.common.base.A a10) {
        this.f18140a = context;
        this.f18141b = a10;
    }

    @Override // com.google.android.gms.internal.measurement.Da
    public final Context a() {
        return this.f18140a;
    }

    @Override // com.google.android.gms.internal.measurement.Da
    public final com.google.common.base.A b() {
        return this.f18141b;
    }

    public final boolean equals(Object obj) {
        com.google.common.base.A a10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Da) {
            Da da2 = (Da) obj;
            if (this.f18140a.equals(da2.a()) && ((a10 = this.f18141b) != null ? a10.equals(da2.b()) : da2.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f18140a.hashCode() ^ 1000003;
        com.google.common.base.A a10 = this.f18141b;
        return (iHashCode * 1000003) ^ (a10 == null ? 0 : a10.hashCode());
    }

    public final String toString() {
        String string = this.f18140a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f18141b);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        Dc.a.q(sb2, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb2.append('}');
        return sb2.toString();
    }
}

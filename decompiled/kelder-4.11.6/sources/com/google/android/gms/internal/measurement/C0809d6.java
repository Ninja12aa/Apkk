package com.google.android.gms.internal.measurement;

import a1.C0611j;

/* renamed from: com.google.android.gms.internal.measurement.d6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0809d6 {

    /* renamed from: a, reason: collision with root package name */
    public final Q5 f7298a;

    /* renamed from: b, reason: collision with root package name */
    public final C0611j f7299b;

    public C0809d6(Q5 q52, C0611j c0611j) {
        this.f7298a = q52;
        this.f7299b = c0611j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0809d6) {
            C0809d6 c0809d6 = (C0809d6) obj;
            Q5 q52 = this.f7298a;
            if (q52 != null ? q52.equals(c0809d6.f7298a) : c0809d6.f7298a == null) {
                if (this.f7299b.equals(c0809d6.f7299b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Q5 q52 = this.f7298a;
        return (((q52 == null ? 0 : q52.hashCode()) ^ 1000003) * 1000003) ^ this.f7299b.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f7298a);
        String obj = this.f7299b.toString();
        StringBuilder sb = new StringBuilder(valueOf.length() + 52 + obj.length() + 1);
        sb.append("SnapshotBlobAndResult{snapshotBlob=");
        sb.append(valueOf);
        sb.append(", snapshotResult=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}

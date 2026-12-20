package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_InstallIdProvider_InstallIds.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2435c extends N.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21571c;

    public C2435c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f21569a = str;
        this.f21570b = str2;
        this.f21571c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.common.N.a
    @NonNull
    public final String a() {
        return this.f21569a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.N.a
    public final String b() {
        return this.f21571c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.N.a
    public final String c() {
        return this.f21570b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N.a)) {
            return false;
        }
        N.a aVar = (N.a) obj;
        if (this.f21569a.equals(aVar.a()) && ((str = this.f21570b) != null ? str.equals(aVar.c()) : aVar.c() == null)) {
            String str2 = this.f21571c;
            if (str2 == null) {
                if (aVar.b() == null) {
                    return true;
                }
            } else if (str2.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f21569a.hashCode() ^ 1000003) * 1000003;
        String str = this.f21570b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f21571c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f21569a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f21570b);
        sb2.append(", firebaseAuthenticationToken=");
        return p246p8.a.h(this.f21571c, "}", sb2);
    }
}

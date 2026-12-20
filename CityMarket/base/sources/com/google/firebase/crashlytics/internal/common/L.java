package com.google.firebase.crashlytics.internal.common;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseInstallationId.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/crashlytics/internal/common/L;", "", "", "fid", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f21527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f21528b;

    public L(@Nullable String str, @Nullable String str2) {
        this.f21527a = str;
        this.f21528b = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l9 = (L) obj;
        return Intrinsics.a(this.f21527a, l9.f21527a) && Intrinsics.a(this.f21528b, l9.f21528b);
    }

    public final int hashCode() {
        String str = this.f21527a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f21528b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f21527a);
        sb2.append(", authToken=");
        return p183l7.h.h(sb2, this.f21528b, ')');
    }
}

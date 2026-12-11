package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* loaded from: classes.dex */
public final class J6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6979a;

    /* renamed from: b, reason: collision with root package name */
    public final n3.h f6980b;

    /* renamed from: c, reason: collision with root package name */
    public final U f6981c;

    /* renamed from: d, reason: collision with root package name */
    public final String f6982d;

    /* renamed from: e, reason: collision with root package name */
    public final String f6983e;

    /* renamed from: f, reason: collision with root package name */
    public final n3.h f6984f;

    /* renamed from: g, reason: collision with root package name */
    public final n3.h f6985g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f6986h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f6987i;
    public final boolean j;

    /* renamed from: k, reason: collision with root package name */
    public final R5 f6988k;

    public J6(boolean z2, n3.h enabledBackings, U secret, String dirPath, String gmsCoreDirPath, n3.h includeStaticConfigPackages, n3.h excludeStaticConfigPackages, boolean z6, boolean z7, boolean z8, R5 clientFlags) {
        kotlin.jvm.internal.l.f(enabledBackings, "enabledBackings");
        kotlin.jvm.internal.l.f(secret, "secret");
        kotlin.jvm.internal.l.f(dirPath, "dirPath");
        kotlin.jvm.internal.l.f(gmsCoreDirPath, "gmsCoreDirPath");
        kotlin.jvm.internal.l.f(includeStaticConfigPackages, "includeStaticConfigPackages");
        kotlin.jvm.internal.l.f(excludeStaticConfigPackages, "excludeStaticConfigPackages");
        kotlin.jvm.internal.l.f(clientFlags, "clientFlags");
        this.f6979a = z2;
        this.f6980b = enabledBackings;
        this.f6981c = secret;
        this.f6982d = dirPath;
        this.f6983e = gmsCoreDirPath;
        this.f6984f = includeStaticConfigPackages;
        this.f6985g = excludeStaticConfigPackages;
        this.f6986h = z6;
        this.f6987i = z7;
        this.j = z8;
        this.f6988k = clientFlags;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J6)) {
            return false;
        }
        J6 j6 = (J6) obj;
        return this.f6979a == j6.f6979a && kotlin.jvm.internal.l.a(this.f6980b, j6.f6980b) && kotlin.jvm.internal.l.a(this.f6981c, j6.f6981c) && kotlin.jvm.internal.l.a(this.f6982d, j6.f6982d) && kotlin.jvm.internal.l.a(this.f6983e, j6.f6983e) && kotlin.jvm.internal.l.a(this.f6984f, j6.f6984f) && kotlin.jvm.internal.l.a(this.f6985g, j6.f6985g) && this.f6986h == j6.f6986h && this.f6987i == j6.f6987i && this.j == j6.j && kotlin.jvm.internal.l.a(this.f6988k, j6.f6988k);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f6979a);
        Boolean valueOf2 = Boolean.valueOf(this.f6986h);
        Boolean valueOf3 = Boolean.valueOf(this.f6987i);
        Boolean valueOf4 = Boolean.valueOf(this.j);
        return Objects.hash(valueOf, this.f6980b, this.f6981c, this.f6982d, this.f6983e, this.f6984f, this.f6985g, valueOf2, valueOf3, valueOf4);
    }

    public final String toString() {
        boolean z2 = this.f6979a;
        int length = String.valueOf(z2).length();
        n3.h hVar = this.f6980b;
        int length2 = String.valueOf(hVar).length();
        U u3 = this.f6981c;
        int length3 = String.valueOf(u3).length();
        String str = this.f6982d;
        int length4 = String.valueOf(str).length();
        String str2 = this.f6983e;
        int length5 = String.valueOf(str2).length();
        n3.h hVar2 = this.f6984f;
        int length6 = String.valueOf(hVar2).length();
        n3.h hVar3 = this.f6985g;
        int length7 = String.valueOf(hVar3).length();
        boolean z6 = this.f6986h;
        int length8 = String.valueOf(z6).length();
        boolean z7 = this.f6987i;
        int length9 = String.valueOf(z7).length();
        boolean z8 = this.j;
        int length10 = String.valueOf(z8).length();
        R5 r52 = this.f6988k;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(r52).length() + 1);
        sb.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb.append(z2);
        sb.append(", enabledBackings=");
        sb.append(hVar);
        sb.append(", secret=");
        sb.append(u3);
        sb.append(", dirPath=");
        sb.append(str);
        sb.append(", gmsCoreDirPath=");
        sb.append(str2);
        sb.append(", includeStaticConfigPackages=");
        sb.append(hVar2);
        sb.append(", excludeStaticConfigPackages=");
        sb.append(hVar3);
        sb.append(", hasStorageInfoFromGms=");
        sb.append(z6);
        sb.append(", allowEmptySnapshotToken=");
        sb.append(z7);
        sb.append(", enableCommitV2Api=");
        sb.append(z8);
        sb.append(", clientFlags=");
        sb.append(r52);
        sb.append(")");
        return sb.toString();
    }
}

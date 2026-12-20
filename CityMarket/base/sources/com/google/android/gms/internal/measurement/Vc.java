package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List f17773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AbstractC1754m1 f17774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f17775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f17776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List f17777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final List f17778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f17781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C1798ob f17782k;

    public Vc(boolean z10, @NotNull List enabledBackings, @NotNull AbstractC1754m1 secret, @NotNull String dirPath, @NotNull String gmsCoreDirPath, @NotNull List includeStaticConfigPackages, @NotNull List excludeStaticConfigPackages, boolean z11, boolean z12, boolean z13, @NotNull C1798ob clientFlags) {
        Intrinsics.checkNotNullParameter(enabledBackings, "enabledBackings");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        Intrinsics.checkNotNullParameter(gmsCoreDirPath, "gmsCoreDirPath");
        Intrinsics.checkNotNullParameter(includeStaticConfigPackages, "includeStaticConfigPackages");
        Intrinsics.checkNotNullParameter(excludeStaticConfigPackages, "excludeStaticConfigPackages");
        Intrinsics.checkNotNullParameter(clientFlags, "clientFlags");
        this.f17772a = z10;
        this.f17773b = enabledBackings;
        this.f17774c = secret;
        this.f17775d = dirPath;
        this.f17776e = gmsCoreDirPath;
        this.f17777f = includeStaticConfigPackages;
        this.f17778g = excludeStaticConfigPackages;
        this.f17779h = z11;
        this.f17780i = z12;
        this.f17781j = z13;
        this.f17782k = clientFlags;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vc)) {
            return false;
        }
        Vc vc2 = (Vc) obj;
        return this.f17772a == vc2.f17772a && Intrinsics.a(this.f17773b, vc2.f17773b) && Intrinsics.a(this.f17774c, vc2.f17774c) && Intrinsics.a(this.f17775d, vc2.f17775d) && Intrinsics.a(this.f17776e, vc2.f17776e) && Intrinsics.a(this.f17777f, vc2.f17777f) && Intrinsics.a(this.f17778g, vc2.f17778g) && this.f17779h == vc2.f17779h && this.f17780i == vc2.f17780i && this.f17781j == vc2.f17781j && Intrinsics.a(this.f17782k, vc2.f17782k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f17772a), this.f17773b, this.f17774c, this.f17775d, this.f17776e, this.f17777f, this.f17778g, Boolean.valueOf(this.f17779h), Boolean.valueOf(this.f17780i), Boolean.valueOf(this.f17781j));
    }

    @NotNull
    public final String toString() {
        boolean z10 = this.f17772a;
        int length = String.valueOf(z10).length();
        List list = this.f17773b;
        int length2 = String.valueOf(list).length();
        AbstractC1754m1 abstractC1754m1 = this.f17774c;
        int length3 = String.valueOf(abstractC1754m1).length();
        String str = this.f17775d;
        int length4 = String.valueOf(str).length();
        String str2 = this.f17776e;
        int length5 = String.valueOf(str2).length();
        List list2 = this.f17777f;
        int length6 = String.valueOf(list2).length();
        List list3 = this.f17778g;
        int length7 = String.valueOf(list3).length();
        boolean z11 = this.f17779h;
        int length8 = String.valueOf(z11).length();
        boolean z12 = this.f17780i;
        int length9 = String.valueOf(z12).length();
        boolean z13 = this.f17781j;
        int length10 = String.valueOf(z13).length();
        C1798ob c1798ob = this.f17782k;
        StringBuilder sb2 = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(c1798ob).length() + 1);
        sb2.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb2.append(z10);
        sb2.append(", enabledBackings=");
        sb2.append(list);
        sb2.append(", secret=");
        sb2.append(abstractC1754m1);
        sb2.append(", dirPath=");
        sb2.append(str);
        sb2.append(", gmsCoreDirPath=");
        sb2.append(str2);
        sb2.append(", includeStaticConfigPackages=");
        sb2.append(list2);
        sb2.append(", excludeStaticConfigPackages=");
        sb2.append(list3);
        sb2.append(", hasStorageInfoFromGms=");
        sb2.append(z11);
        sb2.append(", allowEmptySnapshotToken=");
        sb2.append(z12);
        sb2.append(", enableCommitV2Api=");
        sb2.append(z13);
        sb2.append(", clientFlags=");
        sb2.append(c1798ob);
        sb2.append(')');
        return sb2.toString();
    }
}

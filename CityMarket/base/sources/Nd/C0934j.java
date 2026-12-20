package Nd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: Nd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0934j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final NullabilityQualifier f5210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5211b;

    public C0934j(@NotNull NullabilityQualifier qualifier, boolean z10) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.f5210a = qualifier;
        this.f5211b = z10;
    }

    public /* synthetic */ C0934j(NullabilityQualifier nullabilityQualifier, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, (i10 & 2) != 0 ? false : z10);
    }

    public static C0934j a(C0934j c0934j, NullabilityQualifier qualifier, boolean z10, int i10) {
        if ((i10 & 1) != 0) {
            qualifier = c0934j.f5210a;
        }
        if ((i10 & 2) != 0) {
            z10 = c0934j.f5211b;
        }
        c0934j.getClass();
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new C0934j(qualifier, z10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0934j)) {
            return false;
        }
        C0934j c0934j = (C0934j) obj;
        return this.f5210a == c0934j.f5210a && this.f5211b == c0934j.f5211b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5211b) + (this.f5210a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f5210a);
        sb2.append(", isForWarningOnly=");
        return p183l7.i.j(sb2, this.f5211b, ')');
    }
}

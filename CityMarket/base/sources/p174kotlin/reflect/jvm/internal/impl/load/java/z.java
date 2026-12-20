package p174kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f31706d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final z f31707e = new z(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ReportLevel f31708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final KotlinVersion f31709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ReportLevel f31710c;

    /* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public z(@NotNull ReportLevel reportLevelBefore, @Nullable KotlinVersion kotlinVersion, @NotNull ReportLevel reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.f31708a = reportLevelBefore;
        this.f31709b = kotlinVersion;
        this.f31710c = reportLevelAfter;
    }

    public /* synthetic */ z(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i10 & 4) != 0 ? reportLevel : reportLevel2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f31708a == zVar.f31708a && Intrinsics.a(this.f31709b, zVar.f31709b) && this.f31710c == zVar.f31710c;
    }

    public final int hashCode() {
        int iHashCode = this.f31708a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f31709b;
        return this.f31710c.hashCode() + ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.f10347d)) * 31);
    }

    @NotNull
    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f31708a + ", sinceVersion=" + this.f31709b + ", reportLevelAfter=" + this.f31710c + ')';
    }
}

package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: Jsr305Settings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ReportLevel f31585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ReportLevel f31586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<c, ReportLevel> f31587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31588d;

    /* JADX WARN: Multi-variable type inference failed */
    public D(@NotNull ReportLevel globalLevel, @Nullable ReportLevel reportLevel, @NotNull Map<c, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f31585a = globalLevel;
        this.f31586b = reportLevel;
        this.f31587c = userDefinedLevelForSpecificAnnotation;
        m.b(new C(this));
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f31588d = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    public /* synthetic */ D(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? null : reportLevel2, (i10 & 4) != 0 ? I.f() : map);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f31585a == d10.f31585a && this.f31586b == d10.f31586b && Intrinsics.a(this.f31587c, d10.f31587c);
    }

    public final int hashCode() {
        int iHashCode = this.f31585a.hashCode() * 31;
        ReportLevel reportLevel = this.f31586b;
        return this.f31587c.hashCode() + ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f31585a + ", migrationLevel=" + this.f31586b + ", userDefinedLevelForSpecificAnnotation=" + this.f31587c + ')';
    }
}

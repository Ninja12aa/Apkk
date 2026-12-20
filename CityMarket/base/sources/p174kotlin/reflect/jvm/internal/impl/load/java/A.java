package p174kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f31577d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final A f31578e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final D f31579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<c, ReportLevel> f31580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31581c;

    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public /* synthetic */ class a extends C2986p implements Function1<c, ReportLevel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31582a = new a();

        public a() {
            super(1, y.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0069  */
        @Override // p174kotlin.jvm.functions.Function1
        public final ReportLevel invoke(c cVar) {
            ReportLevel reportLevel;
            c fqName = cVar;
            Intrinsics.checkNotNullParameter(fqName, "p0");
            c cVar2 = y.f31702a;
            Intrinsics.checkNotNullParameter(fqName, "annotationFqName");
            H.f31626a.getClass();
            J configuredReportLevels = H.a.f31628b;
            KotlinVersion other = new KotlinVersion(1, 7, 20);
            Intrinsics.checkNotNullParameter(fqName, "annotation");
            Intrinsics.checkNotNullParameter(configuredReportLevels, "configuredReportLevels");
            Intrinsics.checkNotNullParameter(other, "configuredKotlinVersion");
            configuredReportLevels.getClass();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            ReportLevel reportLevel2 = (ReportLevel) configuredReportLevels.f31631c.invoke(fqName);
            if (reportLevel2 != null) {
                return reportLevel2;
            }
            J j10 = y.f31704c;
            j10.getClass();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            z zVar = (z) j10.f31631c.invoke(fqName);
            if (zVar == null) {
                return ReportLevel.IGNORE;
            }
            KotlinVersion kotlinVersion = zVar.f31709b;
            if (kotlinVersion != null) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (kotlinVersion.f10347d - other.f10347d <= 0) {
                    reportLevel = zVar.f31710c;
                } else {
                    reportLevel = zVar.f31708a;
                }
            } else {
                reportLevel = zVar.f31708a;
            }
            return reportLevel;
        }
    }

    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    static {
        ReportLevel reportLevel;
        c cVar = y.f31702a;
        KotlinVersion other = KotlinVersion.f10343f;
        Intrinsics.checkNotNullParameter(other, "configuredKotlinVersion");
        z zVar = y.f31705d;
        KotlinVersion kotlinVersion = zVar.f31709b;
        if (kotlinVersion != null) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (kotlinVersion.f10347d - other.f10347d <= 0) {
                reportLevel = zVar.f31710c;
            } else {
                reportLevel = zVar.f31708a;
            }
        } else {
            reportLevel = zVar.f31708a;
        }
        ReportLevel globalReportLevel = reportLevel;
        Intrinsics.checkNotNullParameter(globalReportLevel, "globalReportLevel");
        f31578e = new A(new D(globalReportLevel, globalReportLevel == ReportLevel.WARN ? null : globalReportLevel, null, 4, null), a.f31582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public A(@NotNull D jsr305, @NotNull Function1<? super c, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f31579a = jsr305;
        this.f31580b = getReportLevelForAnnotation;
        this.f31581c = jsr305.f31588d || getReportLevelForAnnotation.invoke(y.f31702a) == ReportLevel.IGNORE;
    }

    @NotNull
    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f31579a + ", getReportLevelForAnnotation=" + this.f31580b + ')';
    }
}

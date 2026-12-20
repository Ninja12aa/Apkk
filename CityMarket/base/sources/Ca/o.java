package Ca;

import E.z;
import com.onesignal.logger.LogSeverity;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogRecord.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LCa/o;", "", "Lcom/onesignal/logger/LogSeverity;", "severity", "", "body", "", "attributes", "", "boolAttributes", "", "timestampNanos", "<init>", "(Lcom/onesignal/logger/LogSeverity;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LogSeverity f1017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f1019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, Boolean> f1020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Long f1021e;

    public o(@NotNull LogSeverity severity, @NotNull String body, @NotNull Map<String, String> attributes, @NotNull Map<String, Boolean> boolAttributes, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        this.f1017a = severity;
        this.f1018b = body;
        this.f1019c = attributes;
        this.f1020d = boolAttributes;
        this.f1021e = l9;
    }

    public /* synthetic */ o(LogSeverity logSeverity, String str, Map map, Map map2, Long l9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(logSeverity, str, (i10 & 4) != 0 ? I.f() : map, (i10 & 8) != 0 ? I.f() : map2, (i10 & 16) != 0 ? null : l9);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f1017a == oVar.f1017a && Intrinsics.a(this.f1018b, oVar.f1018b) && Intrinsics.a(this.f1019c, oVar.f1019c) && Intrinsics.a(this.f1020d, oVar.f1020d) && Intrinsics.a(this.f1021e, oVar.f1021e);
    }

    public final int hashCode() {
        int iC = z.c(this.f1020d, z.c(this.f1019c, p183l7.i.a(this.f1017a.hashCode() * 31, 31, this.f1018b), 31), 31);
        Long l9 = this.f1021e;
        return iC + (l9 == null ? 0 : l9.hashCode());
    }

    @NotNull
    public final String toString() {
        return "LogRecord(severity=" + this.f1017a + ", body=" + this.f1018b + ", attributes=" + this.f1019c + ", boolAttributes=" + this.f1020d + ", timestampNanos=" + this.f1021e + ')';
    }
}

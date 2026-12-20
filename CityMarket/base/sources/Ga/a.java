package Ga;

import B.l;
import E.z;
import com.onesignal.logger.LogSeverity;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: OtlpLogEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LGa/a;", "", "Lcom/onesignal/logger/LogSeverity;", "severity", "", "body", "", "attributes", "", "timeUnixNanos", "", "boolAttributes", "<init>", "(Lcom/onesignal/logger/LogSeverity;Ljava/lang/String;Ljava/util/Map;JLjava/util/Map;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LogSeverity f2430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f2431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f2432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, Boolean> f2434e;

    public a(@NotNull LogSeverity severity, @NotNull String body, @NotNull Map<String, String> attributes, long j10, @NotNull Map<String, Boolean> boolAttributes) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        this.f2430a = severity;
        this.f2431b = body;
        this.f2432c = attributes;
        this.f2433d = j10;
        this.f2434e = boolAttributes;
    }

    public /* synthetic */ a(LogSeverity logSeverity, String str, Map map, long j10, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(logSeverity, str, map, j10, (i10 & 16) != 0 ? I.f() : map2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2430a == aVar.f2430a && Intrinsics.a(this.f2431b, aVar.f2431b) && Intrinsics.a(this.f2432c, aVar.f2432c) && this.f2433d == aVar.f2433d && Intrinsics.a(this.f2434e, aVar.f2434e);
    }

    public final int hashCode() {
        return this.f2434e.hashCode() + l.h(this.f2433d, z.c(this.f2432c, i.a(this.f2430a.hashCode() * 31, 31, this.f2431b), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "EncodableRecord(severity=" + this.f2430a + ", body=" + this.f2431b + ", attributes=" + this.f2432c + ", timeUnixNanos=" + this.f2433d + ", boolAttributes=" + this.f2434e + ')';
    }
}

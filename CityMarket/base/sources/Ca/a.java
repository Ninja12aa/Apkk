package Ca;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LCa/a;", "", "", "threadName", "exceptionType", "exceptionMessage", "stacktrace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f1009d;

    public a(@NotNull String threadName, @NotNull String exceptionType, @NotNull String exceptionMessage, @NotNull String stacktrace) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        this.f1006a = threadName;
        this.f1007b = exceptionType;
        this.f1008c = exceptionMessage;
        this.f1009d = stacktrace;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f1006a, aVar.f1006a) && Intrinsics.a(this.f1007b, aVar.f1007b) && Intrinsics.a(this.f1008c, aVar.f1008c) && Intrinsics.a(this.f1009d, aVar.f1009d);
    }

    public final int hashCode() {
        return this.f1009d.hashCode() + p183l7.i.a(p183l7.i.a(this.f1006a.hashCode() * 31, 31, this.f1007b), 31, this.f1008c);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CrashData(threadName=");
        sb2.append(this.f1006a);
        sb2.append(", exceptionType=");
        sb2.append(this.f1007b);
        sb2.append(", exceptionMessage=");
        sb2.append(this.f1008c);
        sb2.append(", stacktrace=");
        return p183l7.h.h(sb2, this.f1009d, ')');
    }
}

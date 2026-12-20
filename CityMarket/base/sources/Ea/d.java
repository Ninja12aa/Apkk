package Ea;

import B.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashRetention.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LEa/d;", "", "", "maxReadAgeMillis", "", "maxRecordCount", "maxTotalBytes", "maxRecordBytes", "", "ownedSuffix", "<init>", "(JIJJLjava/lang/String;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f1706e;

    public d() {
        this(0L, 0, 0L, 0L, null, 31, null);
    }

    public d(long j10, int i10, long j11, long j12, @NotNull String ownedSuffix) {
        Intrinsics.checkNotNullParameter(ownedSuffix, "ownedSuffix");
        this.f1702a = j10;
        this.f1703b = i10;
        this.f1704c = j11;
        this.f1705d = j12;
        this.f1706e = ownedSuffix;
    }

    public /* synthetic */ d(long j10, int i10, long j11, long j12, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 259200000L : j10, (i11 & 2) != 0 ? 50 : i10, (i11 & 4) != 0 ? 2097152L : j11, (i11 & 8) != 0 ? 524288L : j12, (i11 & 16) != 0 ? ".otlp" : str);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1702a == dVar.f1702a && this.f1703b == dVar.f1703b && this.f1704c == dVar.f1704c && this.f1705d == dVar.f1705d && Intrinsics.a(this.f1706e, dVar.f1706e);
    }

    public final int hashCode() {
        return this.f1706e.hashCode() + l.h(this.f1705d, l.h(this.f1704c, p183l7.h.e(this.f1703b, Long.hashCode(this.f1702a) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CrashRetentionPolicy(maxReadAgeMillis=");
        sb2.append(this.f1702a);
        sb2.append(", maxRecordCount=");
        sb2.append(this.f1703b);
        sb2.append(", maxTotalBytes=");
        sb2.append(this.f1704c);
        sb2.append(", maxRecordBytes=");
        sb2.append(this.f1705d);
        sb2.append(", ownedSuffix=");
        return p183l7.h.h(sb2, this.f1706e, ')');
    }
}

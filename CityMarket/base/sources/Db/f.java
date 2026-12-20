package Db;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeEventParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LDb/f;", "", "", "outcomeId", "LDb/z;", "outcomeSource", "", "weight", "", "sessionTime", Constants.TIMESTAMP, "<init>", "(Ljava/lang/String;LDb/z;FJJ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final z f1212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1215e;

    public f(@NotNull String outcomeId, @Nullable z zVar, float f10, long j10, long j11) {
        Intrinsics.checkNotNullParameter(outcomeId, "outcomeId");
        this.f1211a = outcomeId;
        this.f1212b = zVar;
        this.f1213c = f10;
        this.f1214d = j10;
        this.f1215e = j11;
    }

    @NotNull
    public final String toString() {
        return "OutcomeEventParams{outcomeId='" + this.f1211a + "', outcomeSource=" + this.f1212b + ", weight=" + this.f1213c + ", timestamp=" + this.f1215e + ", sessionTime=" + this.f1214d + '}';
    }
}

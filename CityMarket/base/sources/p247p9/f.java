package p247p9;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lp9/f;", "", "Lcom/onesignal/debug/LogLevel;", "logLevel", "", "isEnabled", "<init>", "(Lcom/onesignal/debug/LogLevel;Z)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final LogLevel f34482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34483b;

    /* JADX WARN: Multi-variable type inference failed */
    public f() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public f(@Nullable LogLevel logLevel, boolean z10) {
        this.f34482a = logLevel;
        this.f34483b = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(LogLevel logLevel, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        logLevel = (i10 & 1) != 0 ? null : logLevel;
        this(logLevel, (i10 & 2) != 0 ? (logLevel == null || logLevel == LogLevel.NONE) ? false : true : z10);
    }
}

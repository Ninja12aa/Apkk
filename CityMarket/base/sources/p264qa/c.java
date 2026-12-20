package p264qa;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lqa/c;", "", "", "isEnabled", "Lcom/onesignal/debug/LogLevel;", "logLevel", "<init>", "(ZLcom/onesignal/debug/LogLevel;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final LogLevel f35330b;

    /* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqa/c$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        new c(false, null);
    }

    public c(boolean z10, @Nullable LogLevel logLevel) {
        this.f35329a = z10;
        this.f35330b = logLevel;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f35329a == cVar.f35329a && this.f35330b == cVar.f35330b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f35329a) * 31;
        LogLevel logLevel = this.f35330b;
        return iHashCode + (logLevel == null ? 0 : logLevel.hashCode());
    }

    @NotNull
    public final String toString() {
        return "ObservabilityConfig(isEnabled=" + this.f35329a + ", logLevel=" + this.f35330b + ')';
    }
}

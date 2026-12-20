package p264qa;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lqa/d;", "", "<init>", "()V", "a", "b", "c", "d", "Lqa/d$a;", "Lqa/d$b;", "Lqa/d$c;", "Lqa/d$d;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class d {

    /* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqa/d$a;", "Lqa/d;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f35331a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lqa/d$b;", "Lqa/d;", "Lcom/onesignal/debug/LogLevel;", "logLevel", "<init>", "(Lcom/onesignal/debug/LogLevel;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LogLevel f35332a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull LogLevel logLevel) {
            super(null);
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            this.f35332a = logLevel;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f35332a == ((b) obj).f35332a;
        }

        public final int hashCode() {
            return this.f35332a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Enable(logLevel=" + this.f35332a + ')';
        }
    }

    /* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqa/d$c;", "Lqa/d;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f35333a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: qa.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqa/d$d;", "Lqa/d;", "Lcom/onesignal/debug/LogLevel;", "oldLevel", "newLevel", "<init>", "(Lcom/onesignal/debug/LogLevel;Lcom/onesignal/debug/LogLevel;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class C0446d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LogLevel f35334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final LogLevel f35335b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0446d(@NotNull LogLevel oldLevel, @NotNull LogLevel newLevel) {
            super(null);
            Intrinsics.checkNotNullParameter(oldLevel, "oldLevel");
            Intrinsics.checkNotNullParameter(newLevel, "newLevel");
            this.f35334a = oldLevel;
            this.f35335b = newLevel;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0446d)) {
                return false;
            }
            C0446d c0446d = (C0446d) obj;
            return this.f35334a == c0446d.f35334a && this.f35335b == c0446d.f35335b;
        }

        public final int hashCode() {
            return this.f35335b.hashCode() + (this.f35334a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "UpdateLogLevel(oldLevel=" + this.f35334a + ", newLevel=" + this.f35335b + ')';
        }
    }

    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

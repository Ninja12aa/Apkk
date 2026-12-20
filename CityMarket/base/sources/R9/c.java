package R9;

import B.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: AnrCheckEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LR9/c$a;", "LR9/c;", "", "durationMs", "<init>", "(J)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6506a;

        public a(long j10) {
            this.f6506a = j10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f6506a == ((a) obj).f6506a;
        }

        public final int hashCode() {
            return Long.hashCode(this.f6506a);
        }

        @NotNull
        public final String toString() {
            return "BackgroundWarning(durationMs=" + this.f6506a + ')';
        }
    }

    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LR9/c$b;", "LR9/c;", "", "durationMs", "sinceLastReportMs", "", "inForeground", "<init>", "(JJZ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6509c;

        public b(long j10, long j11, boolean z10) {
            this.f6507a = j10;
            this.f6508b = j11;
            this.f6509c = z10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6507a == bVar.f6507a && this.f6508b == bVar.f6508b && this.f6509c == bVar.f6509c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f6509c) + l.h(this.f6508b, Long.hashCode(this.f6507a) * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Deduped(durationMs=");
            sb2.append(this.f6507a);
            sb2.append(", sinceLastReportMs=");
            sb2.append(this.f6508b);
            sb2.append(", inForeground=");
            return p183l7.i.j(sb2, this.f6509c, ')');
        }
    }

    /* JADX INFO: renamed from: R9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LR9/c$c;", "LR9/c;", "", "durationMs", "<init>", "(J)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class C0105c implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6510a;

        public C0105c(long j10) {
            this.f6510a = j10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0105c) && this.f6510a == ((C0105c) obj).f6510a;
        }

        public final int hashCode() {
            return Long.hashCode(this.f6510a);
        }

        @NotNull
        public final String toString() {
            return "ForegroundAnr(durationMs=" + this.f6510a + ')';
        }
    }

    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LR9/c$d;", "LR9/c;", "", "actualSleepMs", "expectedSleepMs", "<init>", "(JJ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6512b;

        public d(long j10, long j11) {
            this.f6511a = j10;
            this.f6512b = j11;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f6511a == dVar.f6511a && this.f6512b == dVar.f6512b;
        }

        public final int hashCode() {
            return Long.hashCode(this.f6512b) + (Long.hashCode(this.f6511a) * 31);
        }

        @NotNull
        public final String toString() {
            return "FrozenProcess(actualSleepMs=" + this.f6511a + ", expectedSleepMs=" + this.f6512b + ')';
        }
    }

    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LR9/c$e;", "LR9/c;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e f6513a = new e();

        private e() {
        }
    }
}

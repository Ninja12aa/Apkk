package V1;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0002&'BÍ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\"B\u0019\b\u0016\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010%¨\u0006("}, d2 = {"LV1/r;", "", "", "id", "Landroidx/work/WorkInfo$State;", "state", "workerClassName", "inputMergerClassName", "Landroidx/work/d;", "input", "output", "", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/c;", "constraints", "", "runAttemptCount", "Landroidx/work/BackoffPolicy;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "minimumRetentionDuration", "scheduleRequestedAt", "", "expedited", "Landroidx/work/OutOfQuotaPolicy;", "outOfQuotaPolicy", "periodCount", "generation", "<init>", "(Ljava/lang/String;Landroidx/work/WorkInfo$State;Ljava/lang/String;Ljava/lang/String;Landroidx/work/d;Landroidx/work/d;JJJLandroidx/work/c;ILandroidx/work/BackoffPolicy;JJJJZLandroidx/work/OutOfQuotaPolicy;II)V", "workerClassName_", "(Ljava/lang/String;Ljava/lang/String;)V", "newId", "other", "(Ljava/lang/String;LV1/r;)V", "a", "b", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class r {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final String f8448u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public WorkInfo$State f8450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f8452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public androidx.work.d f8453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.work.d f8454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f8457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public androidx.work.c f8458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public BackoffPolicy f8460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f8461m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8462n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f8463o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f8464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8465q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final OutOfQuotaPolicy f8466r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f8467s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8468t;

    /* JADX INFO: compiled from: WorkSpec.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR,\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LV1/r$a;", "", "<init>", "()V", "", "SCHEDULE_NOT_REQUESTED_YET", "J", "", "TAG", "Ljava/lang/String;", "Lt/a;", "", "WORK_INFO_MAPPER", "Lt/a;", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: WorkSpec.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LV1/r$b;", "", "", "id", "Landroidx/work/WorkInfo$State;", "state", "<init>", "(Ljava/lang/String;Landroidx/work/WorkInfo$State;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f8469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final WorkInfo$State f8470b;

        public b(@NotNull String id2, @NotNull WorkInfo$State state) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f8469a = id2;
            this.f8470b = state;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f8469a, bVar.f8469a) && this.f8470b == bVar.f8470b;
        }

        public final int hashCode() {
            return this.f8470b.hashCode() + (this.f8469a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "IdAndState(id=" + this.f8469a + ", state=" + this.f8470b + ')';
        }
    }

    static {
        new a(null);
        String strG = androidx.work.l.g("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"WorkSpec\")");
        f8448u = strG;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(@NotNull String newId, @NotNull r other) {
        this(newId, other.f8450b, other.f8451c, other.f8452d, new androidx.work.d(other.f8453e), new androidx.work.d(other.f8454f), other.f8455g, other.f8456h, other.f8457i, new androidx.work.c(other.f8458j), other.f8459k, other.f8460l, other.f8461m, other.f8462n, other.f8463o, other.f8464p, other.f8465q, other.f8466r, other.f8467s, 0, 524288, null);
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(other, "other");
    }

    public r(@NotNull String id2, @NotNull WorkInfo$State state, @NotNull String workerClassName, @Nullable String str, @NotNull androidx.work.d input, @NotNull androidx.work.d output, long j10, long j11, long j12, @NotNull androidx.work.c constraints, int i10, @NotNull BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, @NotNull OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f8449a = id2;
        this.f8450b = state;
        this.f8451c = workerClassName;
        this.f8452d = str;
        this.f8453e = input;
        this.f8454f = output;
        this.f8455g = j10;
        this.f8456h = j11;
        this.f8457i = j12;
        this.f8458j = constraints;
        this.f8459k = i10;
        this.f8460l = backoffPolicy;
        this.f8461m = j13;
        this.f8462n = j14;
        this.f8463o = j15;
        this.f8464p = j16;
        this.f8465q = z10;
        this.f8466r = outOfQuotaPolicy;
        this.f8467s = i11;
        this.f8468t = i12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ r(String str, WorkInfo$State workInfo$State, String str2, String str3, androidx.work.d dVar, androidx.work.d dVar2, long j10, long j11, long j12, androidx.work.c cVar, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        androidx.work.d dVar3;
        androidx.work.d dVar4;
        WorkInfo$State workInfo$State2 = (i13 & 2) != 0 ? WorkInfo$State.ENQUEUED : workInfo$State;
        String str4 = (i13 & 8) != 0 ? null : str3;
        if ((i13 & 16) != 0) {
            androidx.work.d EMPTY = androidx.work.d.f16080c;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            dVar3 = EMPTY;
        } else {
            dVar3 = dVar;
        }
        if ((i13 & 32) != 0) {
            androidx.work.d EMPTY2 = androidx.work.d.f16080c;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            dVar4 = EMPTY2;
        } else {
            dVar4 = dVar2;
        }
        this(str, workInfo$State2, str2, str4, dVar3, dVar4, (i13 & 64) != 0 ? 0L : j10, (i13 & 128) != 0 ? 0L : j11, (i13 & 256) != 0 ? 0L : j12, (i13 & 512) != 0 ? androidx.work.c.f16060i : cVar, (i13 & 1024) != 0 ? 0 : i10, (i13 & 2048) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i13 & 4096) != 0 ? 30000L : j13, (i13 & Segment.SIZE) != 0 ? 0L : j14, (i13 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? 0L : j15, (32768 & i13) != 0 ? -1L : j16, (65536 & i13) != 0 ? false : z10, (131072 & i13) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i13) != 0 ? 0 : i11, (i13 & 524288) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(@NotNull String id2, @NotNull String workerClassName_) {
        this(id2, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048570, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
    }

    public final long a() {
        int i10;
        if (this.f8450b == WorkInfo$State.ENQUEUED && (i10 = this.f8459k) > 0) {
            return p174kotlin.ranges.b.b(this.f8460l == BackoffPolicy.LINEAR ? this.f8461m * ((long) i10) : (long) Math.scalb(this.f8461m, i10 - 1), 18000000L) + this.f8462n;
        }
        long j10 = 0;
        if (!c()) {
            long jCurrentTimeMillis = this.f8462n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return this.f8455g + jCurrentTimeMillis;
        }
        int i11 = this.f8467s;
        long j11 = this.f8462n;
        if (i11 == 0) {
            j11 += this.f8455g;
        }
        long j12 = this.f8457i;
        long j13 = this.f8456h;
        if (j12 != j13) {
            j10 = i11 == 0 ? ((long) (-1)) * j12 : 0L;
            j11 += j13;
        } else if (i11 != 0) {
            j10 = j13;
        }
        return j11 + j10;
    }

    public final boolean b() {
        return !Intrinsics.a(androidx.work.c.f16060i, this.f8458j);
    }

    public final boolean c() {
        return this.f8456h != 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.a(this.f8449a, rVar.f8449a) && this.f8450b == rVar.f8450b && Intrinsics.a(this.f8451c, rVar.f8451c) && Intrinsics.a(this.f8452d, rVar.f8452d) && Intrinsics.a(this.f8453e, rVar.f8453e) && Intrinsics.a(this.f8454f, rVar.f8454f) && this.f8455g == rVar.f8455g && this.f8456h == rVar.f8456h && this.f8457i == rVar.f8457i && Intrinsics.a(this.f8458j, rVar.f8458j) && this.f8459k == rVar.f8459k && this.f8460l == rVar.f8460l && this.f8461m == rVar.f8461m && this.f8462n == rVar.f8462n && this.f8463o == rVar.f8463o && this.f8464p == rVar.f8464p && this.f8465q == rVar.f8465q && this.f8466r == rVar.f8466r && this.f8467s == rVar.f8467s && this.f8468t == rVar.f8468t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    public final int hashCode() {
        int iA = p183l7.i.a((this.f8450b.hashCode() + (this.f8449a.hashCode() * 31)) * 31, 31, this.f8451c);
        String str = this.f8452d;
        int iH = B.l.h(this.f8464p, B.l.h(this.f8463o, B.l.h(this.f8462n, B.l.h(this.f8461m, (this.f8460l.hashCode() + p183l7.h.e(this.f8459k, (this.f8458j.hashCode() + B.l.h(this.f8457i, B.l.h(this.f8456h, B.l.h(this.f8455g, (this.f8454f.hashCode() + ((this.f8453e.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31), 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31);
        boolean z10 = this.f8465q;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return Integer.hashCode(this.f8468t) + p183l7.h.e(this.f8467s, (this.f8466r.hashCode() + ((iH + r10) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return p183l7.h.h(new StringBuilder("{WorkSpec: "), this.f8449a, '}');
    }
}

package androidx.work;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.N;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0002\u000b\fB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/work/r;", "", "Ljava/util/UUID;", "id", "LV1/r;", "workSpec", "", "", "tags", "<init>", "(Ljava/util/UUID;LV1/r;Ljava/util/Set;)V", "a", "b", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final UUID f16171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final V1.r f16172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<String> f16173c;

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/work/r$a;", "B", "Landroidx/work/r;", "W", "", "Ljava/lang/Class;", "Landroidx/work/k;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class a<B extends a<B, ?>, W extends r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public UUID f16175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public V1.r f16176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Set<String> f16177d;

        public a(@NotNull Class<? extends k> workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            this.f16175b = uuidRandomUUID;
            String string = this.f16175b.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            this.f16176c = new V1.r(string, name);
            String name2 = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "workerClass.name");
            this.f16177d = N.c(name2);
        }

        @NotNull
        public final W a() {
            m mVarB = b();
            c cVar = this.f16176c.f8458j;
            boolean z10 = !cVar.f16068h.isEmpty() || cVar.f16064d || cVar.f16062b || cVar.f16063c;
            V1.r rVar = this.f16176c;
            if (rVar.f8465q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (rVar.f8455g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID id2 = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(id2, "randomUUID()");
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f16175b = id2;
            String string = id2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            this.f16176c = new V1.r(string, this.f16176c);
            return mVarB;
        }

        @NotNull
        public abstract m b();

        @NotNull
        public abstract m.a c();

        @NotNull
        public final B d(long j10, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.f16176c.f8455g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f16176c.f8455g) {
                return c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
    }

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/work/r$b;", "", "<init>", "()V", "", "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "MIN_BACKOFF_MILLIS", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public r(@NotNull UUID id2, @NotNull V1.r workSpec, @NotNull Set<String> tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f16171a = id2;
        this.f16172b = workSpec;
        this.f16173c = tags;
    }
}

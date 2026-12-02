package okhttp3.internal.connection;

import a6.u;
import kotlin.Metadata;
import kotlin.collections.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface RoutePlanner {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Plan {
        /* renamed from: cancel */
        void mo11cancel();

        @NotNull
        /* renamed from: connectTcp */
        ConnectResult mo15connectTcp();

        @NotNull
        /* renamed from: connectTlsEtc */
        ConnectResult mo16connectTlsEtc();

        @NotNull
        /* renamed from: handleSuccess */
        RealConnection mo12handleSuccess();

        boolean isReady();

        @Nullable
        /* renamed from: retry */
        Plan mo13retry();
    }

    @NotNull
    a6.a getAddress();

    @NotNull
    f getDeferredPlans();

    boolean hasNext(@Nullable RealConnection realConnection);

    boolean isCanceled();

    @NotNull
    Plan plan();

    boolean sameHostAndPort(@NotNull u uVar);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ConnectResult {

        @Nullable
        private final Plan nextPlan;

        @NotNull
        private final Plan plan;

        @Nullable
        private final Throwable throwable;

        public ConnectResult(@NotNull Plan plan, @Nullable Plan plan2, @Nullable Throwable th) {
            h.f(plan, "plan");
            this.plan = plan;
            this.nextPlan = plan2;
            this.throwable = th;
        }

        public static /* synthetic */ ConnectResult copy$default(ConnectResult connectResult, Plan plan, Plan plan2, Throwable th, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                plan = connectResult.plan;
            }
            if ((i6 & 2) != 0) {
                plan2 = connectResult.nextPlan;
            }
            if ((i6 & 4) != 0) {
                th = connectResult.throwable;
            }
            return connectResult.copy(plan, plan2, th);
        }

        @NotNull
        public final Plan component1() {
            return this.plan;
        }

        @Nullable
        public final Plan component2() {
            return this.nextPlan;
        }

        @Nullable
        public final Throwable component3() {
            return this.throwable;
        }

        @NotNull
        public final ConnectResult copy(@NotNull Plan plan, @Nullable Plan plan2, @Nullable Throwable th) {
            h.f(plan, "plan");
            return new ConnectResult(plan, plan2, th);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConnectResult)) {
                return false;
            }
            ConnectResult connectResult = (ConnectResult) obj;
            if (h.a(this.plan, connectResult.plan) && h.a(this.nextPlan, connectResult.nextPlan) && h.a(this.throwable, connectResult.throwable)) {
                return true;
            }
            return false;
        }

        @Nullable
        public final Plan getNextPlan() {
            return this.nextPlan;
        }

        @NotNull
        public final Plan getPlan() {
            return this.plan;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.plan.hashCode() * 31;
            Plan plan = this.nextPlan;
            int i6 = 0;
            if (plan == null) {
                hashCode = 0;
            } else {
                hashCode = plan.hashCode();
            }
            int i7 = (hashCode2 + hashCode) * 31;
            Throwable th = this.throwable;
            if (th != null) {
                i6 = th.hashCode();
            }
            return i7 + i6;
        }

        public final boolean isSuccess() {
            if (this.nextPlan == null && this.throwable == null) {
                return true;
            }
            return false;
        }

        @NotNull
        public String toString() {
            return "ConnectResult(plan=" + this.plan + ", nextPlan=" + this.nextPlan + ", throwable=" + this.throwable + ')';
        }

        public /* synthetic */ ConnectResult(Plan plan, Plan plan2, Throwable th, int i6, s5.f fVar) {
            this(plan, (i6 & 2) != 0 ? null : plan2, (i6 & 4) != 0 ? null : th);
        }
    }
}

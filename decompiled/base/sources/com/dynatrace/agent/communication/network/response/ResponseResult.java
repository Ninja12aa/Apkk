package com.dynatrace.agent.communication.network.response;

import com.dynatrace.agent.communication.api.ServerDataUpdate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* compiled from: ResponseResult.kt */
/* loaded from: classes.dex */
public abstract class ResponseResult {
    public /* synthetic */ ResponseResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ResponseResult() {
    }

    /* compiled from: ResponseResult.kt */
    /* loaded from: classes.dex */
    public static final class Success extends ResponseResult {
        private final ServerDataUpdate serverDataUpdate;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.serverDataUpdate, ((Success) obj).serverDataUpdate);
        }

        public int hashCode() {
            return this.serverDataUpdate.hashCode();
        }

        public String toString() {
            return "Success(serverDataUpdate=" + this.serverDataUpdate + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ServerDataUpdate serverDataUpdate) {
            super(null);
            Intrinsics.checkNotNullParameter(serverDataUpdate, "serverDataUpdate");
            this.serverDataUpdate = serverDataUpdate;
        }

        public final ServerDataUpdate getServerDataUpdate() {
            return this.serverDataUpdate;
        }
    }

    /* compiled from: ResponseResult.kt */
    /* loaded from: classes.dex */
    public static final class TooManyRequests extends ResponseResult {
        private final long delay;

        public /* synthetic */ TooManyRequests(long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TooManyRequests) && Duration.m462equalsimpl0(this.delay, ((TooManyRequests) obj).delay);
        }

        public int hashCode() {
            return Duration.m476hashCodeimpl(this.delay);
        }

        public String toString() {
            return "TooManyRequests(delay=" + ((Object) Duration.m487toStringimpl(this.delay)) + ')';
        }

        private TooManyRequests(long j) {
            super(null);
            this.delay = j;
        }

        /* renamed from: getDelay-UwyO8pc, reason: not valid java name */
        public final long m171getDelayUwyO8pc() {
            return this.delay;
        }
    }

    /* compiled from: ResponseResult.kt */
    /* loaded from: classes.dex */
    public static final class Retry extends ResponseResult {
        private final String retryReason;
        private final ServerDataUpdate serverDataUpdate;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Retry)) {
                return false;
            }
            Retry retry = (Retry) obj;
            return Intrinsics.areEqual(this.retryReason, retry.retryReason) && Intrinsics.areEqual(this.serverDataUpdate, retry.serverDataUpdate);
        }

        public int hashCode() {
            int hashCode = this.retryReason.hashCode() * 31;
            ServerDataUpdate serverDataUpdate = this.serverDataUpdate;
            return hashCode + (serverDataUpdate == null ? 0 : serverDataUpdate.hashCode());
        }

        public String toString() {
            return "Retry(retryReason=" + this.retryReason + ", serverDataUpdate=" + this.serverDataUpdate + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Retry(String retryReason, ServerDataUpdate serverDataUpdate) {
            super(null);
            Intrinsics.checkNotNullParameter(retryReason, "retryReason");
            this.retryReason = retryReason;
            this.serverDataUpdate = serverDataUpdate;
        }

        public final String getRetryReason() {
            return this.retryReason;
        }

        public final ServerDataUpdate getServerDataUpdate() {
            return this.serverDataUpdate;
        }
    }

    /* compiled from: ResponseResult.kt */
    /* loaded from: classes.dex */
    public static final class RetryExecution extends ResponseResult {
        private final String retryReason;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RetryExecution) && Intrinsics.areEqual(this.retryReason, ((RetryExecution) obj).retryReason);
        }

        public int hashCode() {
            return this.retryReason.hashCode();
        }

        public String toString() {
            return "RetryExecution(retryReason=" + this.retryReason + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RetryExecution(String retryReason) {
            super(null);
            Intrinsics.checkNotNullParameter(retryReason, "retryReason");
            this.retryReason = retryReason;
        }

        public final String getRetryReason() {
            return this.retryReason;
        }
    }

    /* compiled from: ResponseResult.kt */
    /* loaded from: classes.dex */
    public static final class UnexpectedError extends ResponseResult {
        public static final UnexpectedError INSTANCE = new UnexpectedError();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UnexpectedError);
        }

        public int hashCode() {
            return 1881588853;
        }

        public String toString() {
            return "UnexpectedError";
        }

        private UnexpectedError() {
            super(null);
        }
    }
}

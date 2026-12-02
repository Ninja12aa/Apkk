package androidx.privacysandbox.ads.adservices.adid;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresPermission;
import androidx.core.os.OutcomeReceiverKt;
import androidx.privacysandbox.ads.adservices.internal.AdServicesInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes.dex */
public abstract class AdIdManager {
    public static final Companion Companion = new Companion(null);

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @Nullable
    public static final AdIdManager obtain(@NotNull Context context) {
        return Companion.obtain(context);
    }

    @RequiresPermission
    @Nullable
    public abstract Object getAdId(@NotNull Continuation<? super AdId> continuation);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Api33Ext4Impl extends AdIdManager {
        private final android.adservices.adid.AdIdManager mAdIdManager;

        public Api33Ext4Impl(android.adservices.adid.AdIdManager mAdIdManager) {
            Intrinsics.checkNotNullParameter(mAdIdManager, "mAdIdManager");
            this.mAdIdManager = mAdIdManager;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Api33Ext4Impl(Context context) {
            this(AdIdManager$Api33Ext4Impl$$ExternalSyntheticApiModelOutline3.m(r2));
            Object systemService;
            Intrinsics.checkNotNullParameter(context, "context");
            systemService = context.getSystemService((Class<Object>) AdIdManager$Api33Ext4Impl$$ExternalSyntheticApiModelOutline1.m());
            Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…:class.java\n            )");
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // androidx.privacysandbox.ads.adservices.adid.AdIdManager
        @RequiresPermission
        @DoNotInline
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object getAdId(@NotNull Continuation<? super AdId> continuation) {
            AdIdManager$Api33Ext4Impl$getAdId$1 adIdManager$Api33Ext4Impl$getAdId$1;
            int i;
            Api33Ext4Impl api33Ext4Impl;
            if (continuation instanceof AdIdManager$Api33Ext4Impl$getAdId$1) {
                adIdManager$Api33Ext4Impl$getAdId$1 = (AdIdManager$Api33Ext4Impl$getAdId$1) continuation;
                int i2 = adIdManager$Api33Ext4Impl$getAdId$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    adIdManager$Api33Ext4Impl$getAdId$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = adIdManager$Api33Ext4Impl$getAdId$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = adIdManager$Api33Ext4Impl$getAdId$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        adIdManager$Api33Ext4Impl$getAdId$1.L$0 = this;
                        adIdManager$Api33Ext4Impl$getAdId$1.label = 1;
                        obj = getAdIdAsyncInternal(adIdManager$Api33Ext4Impl$getAdId$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        api33Ext4Impl = this;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        api33Ext4Impl = (Api33Ext4Impl) adIdManager$Api33Ext4Impl$getAdId$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return api33Ext4Impl.convertResponse(AdIdManager$Api33Ext4Impl$$ExternalSyntheticApiModelOutline0.m(obj));
                }
            }
            adIdManager$Api33Ext4Impl$getAdId$1 = new AdIdManager$Api33Ext4Impl$getAdId$1(this, continuation);
            Object obj2 = adIdManager$Api33Ext4Impl$getAdId$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = adIdManager$Api33Ext4Impl$getAdId$1.label;
            if (i != 0) {
            }
            return api33Ext4Impl.convertResponse(AdIdManager$Api33Ext4Impl$$ExternalSyntheticApiModelOutline0.m(obj2));
        }

        private final AdId convertResponse(android.adservices.adid.AdId adId) {
            String adId2;
            boolean isLimitAdTrackingEnabled;
            adId2 = adId.getAdId();
            Intrinsics.checkNotNullExpressionValue(adId2, "response.adId");
            isLimitAdTrackingEnabled = adId.isLimitAdTrackingEnabled();
            return new AdId(adId2, isLimitAdTrackingEnabled);
        }

        private final Object getAdIdAsyncInternal(Continuation continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            this.mAdIdManager.getAdId(new AdIdManager$Api33Ext4Impl$$ExternalSyntheticLambda7(), OutcomeReceiverKt.asOutcomeReceiver(cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        @Nullable
        public final AdIdManager obtain(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (AdServicesInfo.INSTANCE.version() >= 4) {
                return new Api33Ext4Impl(context);
            }
            return null;
        }
    }
}

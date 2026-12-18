package io.branch.coroutines;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.branch.data.InstallReferrerResult;
import io.branch.referral.BranchLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstallReferrers.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2", f = "InstallReferrers.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {355, 355, 355, 355, 355}, m = "invokeSuspend", n = {"huaweiReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "xiaomiReferrer", "metaReferrer", "metaReferrer"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
/* loaded from: classes3.dex */
public final class InstallReferrersKt$fetchLatestInstallReferrer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallReferrersKt$fetchLatestInstallReferrer$2(Context context, Continuation<? super InstallReferrersKt$fetchLatestInstallReferrer$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstallReferrersKt$fetchLatestInstallReferrer$2 installReferrersKt$fetchLatestInstallReferrer$2 = new InstallReferrersKt$fetchLatestInstallReferrer$2(this.$context, continuation);
        installReferrersKt$fetchLatestInstallReferrer$2.L$0 = obj;
        return installReferrersKt$fetchLatestInstallReferrer$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
        return ((InstallReferrersKt$fetchLatestInstallReferrer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x01aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0172 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0173  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Deferred async$default4;
        Deferred async$default5;
        InstallReferrerResult[] installReferrerResultArr;
        Object await;
        Deferred deferred;
        Deferred deferred2;
        InstallReferrerResult[] installReferrerResultArr2;
        Deferred deferred3;
        int i;
        Deferred deferred4;
        Object await2;
        InstallReferrerResult[] installReferrerResultArr3;
        Object await3;
        Deferred deferred5;
        InstallReferrerResult[] installReferrerResultArr4;
        int i2;
        int i3;
        Object await4;
        Deferred deferred6;
        InstallReferrerResult[] installReferrerResultArr5;
        Object await5;
        int i4;
        InstallReferrerResult[] installReferrerResultArr6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        int i6 = 2;
        int i7 = 1;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstallReferrersKt$fetchLatestInstallReferrer$2$googleReferrer$1(this.$context, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstallReferrersKt$fetchLatestInstallReferrer$2$huaweiReferrer$1(this.$context, null), 3, null);
            async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstallReferrersKt$fetchLatestInstallReferrer$2$samsungReferrer$1(this.$context, null), 3, null);
            async$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstallReferrersKt$fetchLatestInstallReferrer$2$xiaomiReferrer$1(this.$context, null), 3, null);
            async$default5 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstallReferrersKt$fetchLatestInstallReferrer$2$metaReferrer$1(this.$context, null), 3, null);
            installReferrerResultArr = new InstallReferrerResult[5];
            this.L$0 = async$default2;
            this.L$1 = async$default3;
            this.L$2 = async$default4;
            this.L$3 = async$default5;
            this.L$4 = installReferrerResultArr;
            this.L$5 = installReferrerResultArr;
            this.I$0 = 0;
            this.label = 1;
            await = async$default.await(this);
            if (await == coroutine_suspended) {
                return coroutine_suspended;
            }
            deferred = async$default2;
            deferred2 = async$default5;
            installReferrerResultArr2 = installReferrerResultArr;
            deferred3 = async$default4;
            i = 0;
            deferred4 = async$default3;
        } else if (i5 == 1) {
            i = this.I$0;
            installReferrerResultArr2 = (InstallReferrerResult[]) this.L$5;
            installReferrerResultArr = (InstallReferrerResult[]) this.L$4;
            Deferred deferred7 = (Deferred) this.L$3;
            Deferred deferred8 = (Deferred) this.L$2;
            Deferred deferred9 = (Deferred) this.L$1;
            deferred = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
            deferred2 = deferred7;
            deferred3 = deferred8;
            deferred4 = deferred9;
            await = obj;
        } else if (i5 == 2) {
            i7 = this.I$0;
            InstallReferrerResult[] installReferrerResultArr7 = (InstallReferrerResult[]) this.L$4;
            installReferrerResultArr3 = (InstallReferrerResult[]) this.L$3;
            Deferred deferred10 = (Deferred) this.L$2;
            Deferred deferred11 = (Deferred) this.L$1;
            deferred4 = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
            deferred2 = deferred10;
            deferred3 = deferred11;
            installReferrerResultArr = installReferrerResultArr7;
            await2 = obj;
            installReferrerResultArr[i7] = (InstallReferrerResult) await2;
            this.L$0 = deferred3;
            this.L$1 = deferred2;
            this.L$2 = installReferrerResultArr3;
            this.L$3 = installReferrerResultArr3;
            this.L$4 = null;
            this.I$0 = 2;
            this.label = 3;
            await3 = deferred4.await(this);
            if (await3 != coroutine_suspended) {
                return coroutine_suspended;
            }
            deferred5 = deferred3;
            installReferrerResultArr4 = installReferrerResultArr3;
            installReferrerResultArr3[i6] = (InstallReferrerResult) await3;
            this.L$0 = deferred2;
            this.L$1 = installReferrerResultArr4;
            this.L$2 = installReferrerResultArr4;
            this.L$3 = null;
            i2 = 3;
            this.I$0 = 3;
            i3 = 4;
            this.label = 4;
            await4 = deferred5.await(this);
            if (await4 != coroutine_suspended) {
            }
        } else {
            if (i5 != 3) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        i4 = this.I$0;
                        installReferrerResultArr6 = (InstallReferrerResult[]) this.L$1;
                        InstallReferrerResult[] installReferrerResultArr8 = (InstallReferrerResult[]) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        installReferrerResultArr4 = installReferrerResultArr8;
                        await5 = obj;
                        installReferrerResultArr6[i4] = (InstallReferrerResult) await5;
                        List listOf = CollectionsKt.listOf((Object[]) installReferrerResultArr4);
                        InstallReferrerResult latestValidReferrerStore = InstallReferrersKt.getLatestValidReferrerStore(listOf);
                        BranchLogger.v("All Install Referrers: " + listOf);
                        BranchLogger.v("Latest Install Referrer: " + latestValidReferrerStore);
                        return latestValidReferrerStore;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$0;
                InstallReferrerResult[] installReferrerResultArr9 = (InstallReferrerResult[]) this.L$2;
                InstallReferrerResult[] installReferrerResultArr10 = (InstallReferrerResult[]) this.L$1;
                Deferred deferred12 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                deferred6 = deferred12;
                installReferrerResultArr4 = installReferrerResultArr10;
                i3 = 4;
                installReferrerResultArr5 = installReferrerResultArr9;
                await4 = obj;
                installReferrerResultArr5[i2] = (InstallReferrerResult) await4;
                this.L$0 = installReferrerResultArr4;
                this.L$1 = installReferrerResultArr4;
                this.L$2 = null;
                this.I$0 = i3;
                this.label = 5;
                await5 = deferred6.await(this);
                if (await5 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                installReferrerResultArr6 = installReferrerResultArr4;
                installReferrerResultArr6[i4] = (InstallReferrerResult) await5;
                List listOf2 = CollectionsKt.listOf((Object[]) installReferrerResultArr4);
                InstallReferrerResult latestValidReferrerStore2 = InstallReferrersKt.getLatestValidReferrerStore(listOf2);
                BranchLogger.v("All Install Referrers: " + listOf2);
                BranchLogger.v("Latest Install Referrer: " + latestValidReferrerStore2);
                return latestValidReferrerStore2;
            }
            i6 = this.I$0;
            InstallReferrerResult[] installReferrerResultArr11 = (InstallReferrerResult[]) this.L$3;
            installReferrerResultArr4 = (InstallReferrerResult[]) this.L$2;
            Deferred deferred13 = (Deferred) this.L$1;
            deferred5 = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
            deferred2 = deferred13;
            installReferrerResultArr3 = installReferrerResultArr11;
            await3 = obj;
            installReferrerResultArr3[i6] = (InstallReferrerResult) await3;
            this.L$0 = deferred2;
            this.L$1 = installReferrerResultArr4;
            this.L$2 = installReferrerResultArr4;
            this.L$3 = null;
            i2 = 3;
            this.I$0 = 3;
            i3 = 4;
            this.label = 4;
            await4 = deferred5.await(this);
            if (await4 != coroutine_suspended) {
                return coroutine_suspended;
            }
            deferred6 = deferred2;
            installReferrerResultArr5 = installReferrerResultArr4;
            installReferrerResultArr5[i2] = (InstallReferrerResult) await4;
            this.L$0 = installReferrerResultArr4;
            this.L$1 = installReferrerResultArr4;
            this.L$2 = null;
            this.I$0 = i3;
            this.label = 5;
            await5 = deferred6.await(this);
            if (await5 != coroutine_suspended) {
            }
        }
        installReferrerResultArr2[i] = (InstallReferrerResult) await;
        this.L$0 = deferred4;
        this.L$1 = deferred3;
        this.L$2 = deferred2;
        this.L$3 = installReferrerResultArr;
        this.L$4 = installReferrerResultArr;
        this.L$5 = null;
        this.I$0 = 1;
        this.label = 2;
        await2 = deferred.await(this);
        if (await2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        installReferrerResultArr3 = installReferrerResultArr;
        installReferrerResultArr[i7] = (InstallReferrerResult) await2;
        this.L$0 = deferred3;
        this.L$1 = deferred2;
        this.L$2 = installReferrerResultArr3;
        this.L$3 = installReferrerResultArr3;
        this.L$4 = null;
        this.I$0 = 2;
        this.label = 3;
        await3 = deferred4.await(this);
        if (await3 != coroutine_suspended) {
        }
    }
}

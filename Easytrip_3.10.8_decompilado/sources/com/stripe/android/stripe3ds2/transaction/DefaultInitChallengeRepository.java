package com.stripe.android.stripe3ds2.transaction;

import androidx.core.view.PointerIconCompat;
import com.stripe.android.stripe3ds2.init.ui.StripeUiCustomization;
import com.stripe.android.stripe3ds2.observability.ErrorReporter;
import com.stripe.android.stripe3ds2.security.MessageTransformer;
import com.stripe.android.stripe3ds2.transaction.ChallengeRequestExecutor;
import com.stripe.android.stripe3ds2.transaction.ChallengeRequestResult;
import com.stripe.android.stripe3ds2.transaction.ChallengeResult;
import com.stripe.android.stripe3ds2.transaction.ErrorRequestExecutor;
import com.stripe.android.stripe3ds2.transaction.InitChallengeResult;
import com.stripe.android.stripe3ds2.transaction.StripeChallengeRequestExecutor;
import com.stripe.android.stripe3ds2.transactions.ChallengeRequestData;
import com.stripe.android.stripe3ds2.views.ChallengeViewArgs;
import java.security.interfaces.ECPublicKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InitChallengeRepository.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BW\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"Lcom/stripe/android/stripe3ds2/transaction/DefaultInitChallengeRepository;", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeRepository;", "sdkTransactionId", "Lcom/stripe/android/stripe3ds2/transaction/SdkTransactionId;", "messageVersionRegistry", "Lcom/stripe/android/stripe3ds2/transaction/MessageVersionRegistry;", "jwsValidator", "Lcom/stripe/android/stripe3ds2/transaction/JwsValidator;", "messageTransformer", "Lcom/stripe/android/stripe3ds2/security/MessageTransformer;", "acsDataParser", "Lcom/stripe/android/stripe3ds2/transaction/AcsDataParser;", "challengeRequestResultRepository", "Lcom/stripe/android/stripe3ds2/transaction/ChallengeRequestResultRepository;", "errorRequestExecutorFactory", "Lcom/stripe/android/stripe3ds2/transaction/ErrorRequestExecutor$Factory;", "uiCustomization", "Lcom/stripe/android/stripe3ds2/init/ui/StripeUiCustomization;", "errorReporter", "Lcom/stripe/android/stripe3ds2/observability/ErrorReporter;", "logger", "Lcom/stripe/android/stripe3ds2/transaction/Logger;", "(Lcom/stripe/android/stripe3ds2/transaction/SdkTransactionId;Lcom/stripe/android/stripe3ds2/transaction/MessageVersionRegistry;Lcom/stripe/android/stripe3ds2/transaction/JwsValidator;Lcom/stripe/android/stripe3ds2/security/MessageTransformer;Lcom/stripe/android/stripe3ds2/transaction/AcsDataParser;Lcom/stripe/android/stripe3ds2/transaction/ChallengeRequestResultRepository;Lcom/stripe/android/stripe3ds2/transaction/ErrorRequestExecutor$Factory;Lcom/stripe/android/stripe3ds2/init/ui/StripeUiCustomization;Lcom/stripe/android/stripe3ds2/observability/ErrorReporter;Lcom/stripe/android/stripe3ds2/transaction/Logger;)V", "createCreqData", "Lcom/stripe/android/stripe3ds2/transactions/ChallengeRequestData;", "challengeParameters", "Lcom/stripe/android/stripe3ds2/transaction/ChallengeParameters;", "startChallenge", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeResult;", "args", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeArgs;", "(Lcom/stripe/android/stripe3ds2/transaction/InitChallengeArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "3ds2sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes4.dex */
public final class DefaultInitChallengeRepository implements InitChallengeRepository {
    private final AcsDataParser acsDataParser;
    private final ChallengeRequestResultRepository challengeRequestResultRepository;
    private final ErrorReporter errorReporter;
    private final ErrorRequestExecutor.Factory errorRequestExecutorFactory;
    private final JwsValidator jwsValidator;
    private final Logger logger;
    private final MessageTransformer messageTransformer;
    private final MessageVersionRegistry messageVersionRegistry;
    private final SdkTransactionId sdkTransactionId;
    private final StripeUiCustomization uiCustomization;

    public DefaultInitChallengeRepository(SdkTransactionId sdkTransactionId, MessageVersionRegistry messageVersionRegistry, JwsValidator jwsValidator, MessageTransformer messageTransformer, AcsDataParser acsDataParser, ChallengeRequestResultRepository challengeRequestResultRepository, ErrorRequestExecutor.Factory errorRequestExecutorFactory, StripeUiCustomization uiCustomization, ErrorReporter errorReporter, Logger logger) {
        Intrinsics.checkNotNullParameter(sdkTransactionId, "sdkTransactionId");
        Intrinsics.checkNotNullParameter(messageVersionRegistry, "messageVersionRegistry");
        Intrinsics.checkNotNullParameter(jwsValidator, "jwsValidator");
        Intrinsics.checkNotNullParameter(messageTransformer, "messageTransformer");
        Intrinsics.checkNotNullParameter(acsDataParser, "acsDataParser");
        Intrinsics.checkNotNullParameter(challengeRequestResultRepository, "challengeRequestResultRepository");
        Intrinsics.checkNotNullParameter(errorRequestExecutorFactory, "errorRequestExecutorFactory");
        Intrinsics.checkNotNullParameter(uiCustomization, "uiCustomization");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.sdkTransactionId = sdkTransactionId;
        this.messageVersionRegistry = messageVersionRegistry;
        this.jwsValidator = jwsValidator;
        this.messageTransformer = messageTransformer;
        this.acsDataParser = acsDataParser;
        this.challengeRequestResultRepository = challengeRequestResultRepository;
        this.errorRequestExecutorFactory = errorRequestExecutorFactory;
        this.uiCustomization = uiCustomization;
        this.errorReporter = errorReporter;
        this.logger = logger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00dc A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:11:0x003f, B:13:0x00d6, B:15:0x00dc, B:16:0x016d, B:23:0x0109, B:25:0x010d, B:26:0x0130, B:28:0x0134, B:29:0x0151, B:31:0x0155, B:32:0x0172, B:33:0x0177), top: B:10:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0109 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:11:0x003f, B:13:0x00d6, B:15:0x00dc, B:16:0x016d, B:23:0x0109, B:25:0x010d, B:26:0x0130, B:28:0x0134, B:29:0x0151, B:31:0x0155, B:32:0x0172, B:33:0x0177), top: B:10:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.stripe.android.stripe3ds2.transaction.JwsValidator] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16, types: [com.stripe.android.stripe3ds2.transaction.InitChallengeArgs] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
    @Override // com.stripe.android.stripe3ds2.transaction.InitChallengeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object startChallenge(InitChallengeArgs initChallengeArgs, Continuation<? super InitChallengeResult> continuation) {
        DefaultInitChallengeRepository$startChallenge$1 defaultInitChallengeRepository$startChallenge$1;
        int i;
        ?? r7;
        DefaultInitChallengeRepository defaultInitChallengeRepository;
        DefaultInitChallengeRepository defaultInitChallengeRepository2;
        ErrorRequestExecutor errorRequestExecutor;
        ChallengeRequestExecutor.Config config;
        Object m4812constructorimpl;
        InitChallengeArgs initChallengeArgs2;
        Throwable m4815exceptionOrNullimpl;
        InitChallengeArgs initChallengeArgs3;
        ChallengeRequestResult challengeRequestResult;
        InitChallengeResult.End end;
        if (continuation instanceof DefaultInitChallengeRepository$startChallenge$1) {
            defaultInitChallengeRepository$startChallenge$1 = (DefaultInitChallengeRepository$startChallenge$1) continuation;
            if ((defaultInitChallengeRepository$startChallenge$1.label & Integer.MIN_VALUE) != 0) {
                defaultInitChallengeRepository$startChallenge$1.label -= Integer.MIN_VALUE;
                Object obj = defaultInitChallengeRepository$startChallenge$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultInitChallengeRepository$startChallenge$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this.logger.info("Make initial challenge request.");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DefaultInitChallengeRepository defaultInitChallengeRepository3 = this;
                        AcsDataParser acsDataParser = this.acsDataParser;
                        ?? r4 = this.jwsValidator;
                        r7 = initChallengeArgs.getChallengeParameters$3ds2sdk_release().getAcsSignedContent();
                        try {
                            if (r7 == 0) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            AcsData parse = acsDataParser.parse(r4.getPayload(r7));
                            String acsUrl = parse.getAcsUrl();
                            ECPublicKey acsEphemPubKey = parse.getAcsEphemPubKey();
                            ChallengeRequestData createCreqData = createCreqData(this.sdkTransactionId, initChallengeArgs.getChallengeParameters$3ds2sdk_release());
                            ErrorRequestExecutor create = this.errorRequestExecutorFactory.create(acsUrl, this.errorReporter);
                            MessageTransformer messageTransformer = this.messageTransformer;
                            String sdkReferenceNumber$3ds2sdk_release = initChallengeArgs.getSdkReferenceNumber$3ds2sdk_release();
                            byte[] encoded = initChallengeArgs.getSdkKeyPair$3ds2sdk_release().getPrivate().getEncoded();
                            Intrinsics.checkNotNullExpressionValue(encoded, "args.sdkKeyPair.private.encoded");
                            byte[] encoded2 = acsEphemPubKey.getEncoded();
                            Intrinsics.checkNotNullExpressionValue(encoded2, "acsEphemPubKey.encoded");
                            ChallengeRequestExecutor.Config config2 = new ChallengeRequestExecutor.Config(messageTransformer, sdkReferenceNumber$3ds2sdk_release, createCreqData, acsUrl, new ChallengeRequestExecutor.Config.Keys(encoded, encoded2));
                            ChallengeRequestResultRepository challengeRequestResultRepository = this.challengeRequestResultRepository;
                            defaultInitChallengeRepository$startChallenge$1.L$0 = this;
                            InitChallengeArgs initChallengeArgs4 = initChallengeArgs;
                            defaultInitChallengeRepository$startChallenge$1.L$1 = initChallengeArgs4;
                            defaultInitChallengeRepository$startChallenge$1.L$2 = this;
                            defaultInitChallengeRepository$startChallenge$1.L$3 = create;
                            defaultInitChallengeRepository$startChallenge$1.L$4 = config2;
                            defaultInitChallengeRepository$startChallenge$1.label = 1;
                            obj = challengeRequestResultRepository.get(config2, createCreqData, defaultInitChallengeRepository$startChallenge$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultInitChallengeRepository = this;
                            defaultInitChallengeRepository2 = defaultInitChallengeRepository;
                            errorRequestExecutor = create;
                            config = config2;
                            initChallengeArgs3 = initChallengeArgs4;
                        } catch (Throwable th) {
                            th = th;
                            defaultInitChallengeRepository = this;
                            Result.Companion companion2 = Result.INSTANCE;
                            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            initChallengeArgs2 = r7;
                            m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                            if (m4815exceptionOrNullimpl != null) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r7 = initChallengeArgs;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ChallengeRequestExecutor.Config config3 = (ChallengeRequestExecutor.Config) defaultInitChallengeRepository$startChallenge$1.L$4;
                    errorRequestExecutor = (ErrorRequestExecutor) defaultInitChallengeRepository$startChallenge$1.L$3;
                    defaultInitChallengeRepository2 = (DefaultInitChallengeRepository) defaultInitChallengeRepository$startChallenge$1.L$2;
                    r7 = (InitChallengeArgs) defaultInitChallengeRepository$startChallenge$1.L$1;
                    defaultInitChallengeRepository = (DefaultInitChallengeRepository) defaultInitChallengeRepository$startChallenge$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        config = config3;
                        initChallengeArgs3 = r7;
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        initChallengeArgs2 = r7;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                }
                challengeRequestResult = (ChallengeRequestResult) obj;
                if (!(challengeRequestResult instanceof ChallengeRequestResult.Success)) {
                    end = new InitChallengeResult.Start(new ChallengeViewArgs(((ChallengeRequestResult.Success) challengeRequestResult).getCresData(), ((ChallengeRequestResult.Success) challengeRequestResult).getCreqData(), defaultInitChallengeRepository2.uiCustomization, config, new StripeChallengeRequestExecutor.Factory(config), initChallengeArgs3.getTimeoutMins$3ds2sdk_release(), initChallengeArgs3.getIntentData$3ds2sdk_release()));
                } else if (challengeRequestResult instanceof ChallengeRequestResult.ProtocolError) {
                    errorRequestExecutor.executeAsync(((ChallengeRequestResult.ProtocolError) challengeRequestResult).getData());
                    end = new InitChallengeResult.End(new ChallengeResult.ProtocolError(((ChallengeRequestResult.ProtocolError) challengeRequestResult).getData(), null, initChallengeArgs3.getIntentData$3ds2sdk_release()));
                } else if (challengeRequestResult instanceof ChallengeRequestResult.Timeout) {
                    errorRequestExecutor.executeAsync(((ChallengeRequestResult.Timeout) challengeRequestResult).getData());
                    end = new InitChallengeResult.End(new ChallengeResult.Timeout(null, null, initChallengeArgs3.getIntentData$3ds2sdk_release()));
                } else {
                    if (!(challengeRequestResult instanceof ChallengeRequestResult.RuntimeError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    end = new InitChallengeResult.End(new ChallengeResult.RuntimeError(((ChallengeRequestResult.RuntimeError) challengeRequestResult).getThrowable(), null, initChallengeArgs3.getIntentData$3ds2sdk_release()));
                }
                m4812constructorimpl = Result.m4812constructorimpl(end);
                initChallengeArgs2 = initChallengeArgs3;
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    return m4812constructorimpl;
                }
                defaultInitChallengeRepository.errorReporter.reportError(m4815exceptionOrNullimpl);
                defaultInitChallengeRepository.logger.error("Exception during initial challenge request.", m4815exceptionOrNullimpl);
                return new InitChallengeResult.End(new ChallengeResult.RuntimeError(m4815exceptionOrNullimpl, null, initChallengeArgs2.getIntentData$3ds2sdk_release()));
            }
        }
        defaultInitChallengeRepository$startChallenge$1 = new DefaultInitChallengeRepository$startChallenge$1(this, continuation);
        Object obj2 = defaultInitChallengeRepository$startChallenge$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultInitChallengeRepository$startChallenge$1.label;
        if (i != 0) {
        }
        challengeRequestResult = (ChallengeRequestResult) obj2;
        if (!(challengeRequestResult instanceof ChallengeRequestResult.Success)) {
        }
        m4812constructorimpl = Result.m4812constructorimpl(end);
        initChallengeArgs2 = initChallengeArgs3;
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    private final ChallengeRequestData createCreqData(SdkTransactionId sdkTransactionId, ChallengeParameters challengeParameters) {
        String acsTransactionId = challengeParameters.getAcsTransactionId();
        if (acsTransactionId == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        String threeDsServerTransactionId = challengeParameters.getThreeDsServerTransactionId();
        if (threeDsServerTransactionId != null) {
            return new ChallengeRequestData(this.messageVersionRegistry.getCurrent(), threeDsServerTransactionId, acsTransactionId, sdkTransactionId, null, null, null, null, null, null, PointerIconCompat.TYPE_TEXT, null);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}

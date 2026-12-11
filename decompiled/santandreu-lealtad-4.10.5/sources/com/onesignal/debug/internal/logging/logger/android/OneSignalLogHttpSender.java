package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.core.BuildConfig;
import com.onesignal.logger.ILogHttpSender;
import com.onesignal.logger.ILogger;
import com.onesignal.logger.LogHttpRequest;
import com.onesignal.logger.LogHttpResponse;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: OneSignalLogHttpSender.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/OneSignalLogHttpSender;", "Lcom/onesignal/logger/ILogHttpSender;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "isDiagnosticsEnabled", "Lkotlin/Function0;", "", "(Lcom/onesignal/logger/ILogger;Lkotlin/jvm/functions/Function0;)V", "send", "Lcom/onesignal/logger/LogHttpResponse;", "request", "Lcom/onesignal/logger/LogHttpRequest;", "(Lcom/onesignal/logger/LogHttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OneSignalLogHttpSender implements ILogHttpSender {
    private static final int CONNECT_TIMEOUT_MS = 10000;
    private static final int HTTP_OK_MAX = 299;
    private static final int HTTP_OK_MIN = 200;
    private static final int MAX_LOGGED_BODY_CHARS = 500;
    private static final int READ_TIMEOUT_MS = 10000;
    private final Function0<Boolean> isDiagnosticsEnabled;
    private final ILogger logger;

    public OneSignalLogHttpSender(ILogger logger, Function0<Boolean> isDiagnosticsEnabled) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(isDiagnosticsEnabled, "isDiagnosticsEnabled");
        this.logger = logger;
        this.isDiagnosticsEnabled = isDiagnosticsEnabled;
    }

    public /* synthetic */ OneSignalLogHttpSender(ILogger iLogger, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iLogger, (i & 2) != 0 ? new Function0<Boolean>() { // from class: com.onesignal.debug.internal.logging.logger.android.OneSignalLogHttpSender.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return false;
            }
        } : anonymousClass1);
    }

    @Override // com.onesignal.logger.ILogHttpSender
    public Object send(LogHttpRequest logHttpRequest, Continuation<? super LogHttpResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new OneSignalLogHttpSender$send$2(logHttpRequest, this, null), continuation);
    }
}

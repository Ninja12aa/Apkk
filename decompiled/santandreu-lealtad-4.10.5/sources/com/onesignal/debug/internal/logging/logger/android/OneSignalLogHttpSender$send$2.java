package com.onesignal.debug.internal.logging.logger.android;

import com.google.common.net.HttpHeaders;
import com.onesignal.logger.ILogger;
import com.onesignal.logger.LogHttpRequest;
import com.onesignal.logger.LogHttpResponse;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneSignalLogHttpSender.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/onesignal/logger/LogHttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.debug.internal.logging.logger.android.OneSignalLogHttpSender$send$2", f = "OneSignalLogHttpSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class OneSignalLogHttpSender$send$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LogHttpResponse>, Object> {
    final /* synthetic */ LogHttpRequest $request;
    int label;
    final /* synthetic */ OneSignalLogHttpSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneSignalLogHttpSender$send$2(LogHttpRequest logHttpRequest, OneSignalLogHttpSender oneSignalLogHttpSender, Continuation<? super OneSignalLogHttpSender$send$2> continuation) {
        super(2, continuation);
        this.$request = logHttpRequest;
        this.this$0 = oneSignalLogHttpSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneSignalLogHttpSender$send$2(this.$request, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LogHttpResponse> continuation) {
        return ((OneSignalLogHttpSender$send$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        ILogger iLogger;
        Function0 function02;
        ILogger iLogger2;
        String str;
        Function0 function03;
        ILogger iLogger3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpURLConnection httpURLConnection = null;
        try {
            URLConnection openConnection = new URL(this.$request.getUrl()).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
            LogHttpRequest logHttpRequest = this.$request;
            httpURLConnection2.setRequestMethod("POST");
            httpURLConnection2.setConnectTimeout(10000);
            httpURLConnection2.setReadTimeout(10000);
            httpURLConnection2.setDoOutput(true);
            httpURLConnection2.setRequestProperty(HttpHeaders.CONTENT_TYPE, logHttpRequest.getContentType());
            for (Map.Entry<String, String> entry : logHttpRequest.getHeaders().entrySet()) {
                httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
            }
            try {
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(this.$request.getBody());
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    int responseCode = httpURLConnection2.getResponseCode();
                    boolean z = 200 <= responseCode && responseCode < 300;
                    if (z) {
                        function02 = this.this$0.isDiagnosticsEnabled;
                        if (((Boolean) function02.invoke()).booleanValue()) {
                            iLogger2 = this.this$0.logger;
                            iLogger2.debug("OneSignalLogHttpSender: POST " + this.$request.getUrl() + " -> " + responseCode + " OK (" + this.$request.getBody().length + "B)");
                        }
                    } else {
                        InputStream errorStream = httpURLConnection2.getErrorStream();
                        if (errorStream != null) {
                            InputStream inputStream = errorStream;
                            try {
                                str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
                                CloseableKt.closeFinally(inputStream, null);
                            } finally {
                            }
                        } else {
                            str = null;
                        }
                        function03 = this.this$0.isDiagnosticsEnabled;
                        if (((Boolean) function03.invoke()).booleanValue()) {
                            iLogger3 = this.this$0.logger;
                            iLogger3.warn("OneSignalLogHttpSender: POST " + this.$request.getUrl() + " -> " + responseCode + " (ct=" + this.$request.getContentType() + ", " + this.$request.getBody().length + "B) body=" + (str != null ? StringsKt.take(str, 500) : null));
                        }
                    }
                    LogHttpResponse logHttpResponse = new LogHttpResponse(z, responseCode, null, 4, null);
                    httpURLConnection2.disconnect();
                    return logHttpResponse;
                } finally {
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    function0 = this.this$0.isDiagnosticsEnabled;
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        iLogger = this.this$0.logger;
                        iLogger.warn("OneSignalLogHttpSender: POST " + this.$request.getUrl() + " failed: " + Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage());
                    }
                    LogHttpResponse logHttpResponse2 = new LogHttpResponse(false, -1, th.getMessage());
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return logHttpResponse2;
                } finally {
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

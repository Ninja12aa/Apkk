package io.opentelemetry.exporter.sender.okhttp.internal;

import io.opentelemetry.sdk.common.export.RetryPolicy;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import kotlin.UByte$$ExternalSyntheticBackport0;
import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: classes4.dex */
public final class RetryInterceptor implements Interceptor {
    private static final Logger logger = Logger.getLogger(RetryInterceptor.class.getName());
    private final Function<Response, Boolean> isRetryable;
    private final Supplier<Double> randomJitter;
    private final Predicate<IOException> retryExceptionPredicate;
    private final RetryPolicy retryPolicy;
    private final Sleeper sleeper;

    interface Sleeper {
        void sleep(long j) throws InterruptedException;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RetryInterceptor(io.opentelemetry.sdk.common.export.RetryPolicy r8, java.util.function.Function<okhttp3.Response, java.lang.Boolean> r9) {
        /*
            r7 = this;
            java.util.function.Predicate r0 = r8.getRetryExceptionPredicate()
            if (r0 != 0) goto Lc
            io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda1 r0 = new io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda1
            r0.<init>()
            goto L10
        Lc:
            java.util.function.Predicate r0 = r8.getRetryExceptionPredicate()
        L10:
            r4 = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.util.Objects.requireNonNull(r0)
            io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda2 r5 = new io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda2
            r5.<init>()
            io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda3 r6 = new io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda3
            r6.<init>()
            r1 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor.<init>(io.opentelemetry.sdk.common.export.RetryPolicy, java.util.function.Function):void");
    }

    RetryInterceptor(RetryPolicy retryPolicy, Function<Response, Boolean> function, Predicate<IOException> predicate, Sleeper sleeper, Supplier<Double> supplier) {
        this.retryPolicy = retryPolicy;
        this.isRetryable = function;
        this.retryExceptionPredicate = predicate;
        this.sleeper = sleeper;
        this.randomJitter = supplier;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        long nanos = this.retryPolicy.getInitialBackoff().toNanos();
        int i = 0;
        Response response = null;
        IOException iOException = null;
        do {
            if (i > 0) {
                double min = Math.min(nanos, this.retryPolicy.getMaxBackoff().toNanos());
                long doubleValue = (long) (this.randomJitter.get().doubleValue() * min);
                nanos = (long) (min * this.retryPolicy.getBackoffMultiplier());
                try {
                    this.sleeper.sleep(doubleValue);
                    if (response != null) {
                        response.close();
                    }
                    iOException = null;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            try {
                response = chain.proceed(chain.request());
            } catch (IOException e) {
                boolean test = this.retryExceptionPredicate.test(e);
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINER)) {
                    logger2.log(Level.FINER, "Attempt " + i + " failed with " + (test ? "retryable" : "non-retryable") + " exception", (Throwable) e);
                }
                if (!test) {
                    throw e;
                }
                iOException = e;
                response = null;
            }
            if (response != null) {
                boolean equals = Boolean.TRUE.equals(this.isRetryable.apply(response));
                Logger logger3 = logger;
                if (logger3.isLoggable(Level.FINER)) {
                    logger3.log(Level.FINER, "Attempt " + i + " returned " + (equals ? "retryable" : "non-retryable") + " response: " + responseStringRepresentation(response));
                }
                if (!equals) {
                    return response;
                }
                i++;
            } else {
                throw new NullPointerException("response cannot be null.");
            }
        } while (i < this.retryPolicy.getMaxAttempts());
        if (response != null) {
            return response;
        }
        throw iOException;
    }

    private static String responseStringRepresentation(Response response) {
        StringJoiner stringJoiner = new StringJoiner(",", "Response{", "}");
        stringJoiner.add("code=" + response.code());
        stringJoiner.add("headers=" + ((String) response.headers().toMultimap().entrySet().stream().map(new Function() { // from class: io.opentelemetry.exporter.sender.okhttp.internal.RetryInterceptor$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RetryInterceptor.lambda$responseStringRepresentation$1((Map.Entry) obj);
            }
        }).collect(Collectors.joining(",", "[", "]"))));
        return stringJoiner.toString();
    }

    static /* synthetic */ String lambda$responseStringRepresentation$1(Map.Entry entry) {
        return ((String) entry.getKey()) + "=" + UByte$$ExternalSyntheticBackport0.m(",", (Iterable) entry.getValue());
    }

    boolean shouldRetryOnException(IOException iOException) {
        return this.retryExceptionPredicate.test(iOException);
    }

    static boolean isRetryableException(IOException iOException) {
        return (iOException instanceof SocketTimeoutException) || (iOException instanceof ConnectException) || (iOException instanceof UnknownHostException) || (iOException instanceof SocketException);
    }
}

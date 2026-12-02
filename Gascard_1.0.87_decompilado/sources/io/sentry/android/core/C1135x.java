package io.sentry.android.core;

import android.net.TrafficStats;
import android.util.Log;
import io.sentry.ILogger;
import io.sentry.ISocketTagger;
import io.sentry.N0;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.logger.ILoggerBatchProcessorFactory;
import io.sentry.metrics.IMetricsBatchProcessorFactory;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1135x implements ISocketTagger, IDebugImagesLoader, ILogger, ILoggerBatchProcessorFactory, IMetricsBatchProcessorFactory {

    /* renamed from: L, reason: collision with root package name */
    public static final C1135x f9443L = new C1135x(0);

    /* renamed from: M, reason: collision with root package name */
    public static final C1135x f9444M = new C1135x(1);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9445H;

    public /* synthetic */ C1135x(int i6) {
        this.f9445H = i6;
    }

    @Override // io.sentry.ILogger
    public void C(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        switch (this.f9445H) {
            case 2:
                if (objArr.length == 0) {
                    E(sentryLevel, str, th);
                    return;
                } else {
                    E(sentryLevel, String.format(str, objArr), th);
                    return;
                }
            default:
                if (objArr.length == 0) {
                    E(sentryLevel, str, th);
                    return;
                } else {
                    E(sentryLevel, String.format(str, objArr), th);
                    return;
                }
        }
    }

    @Override // io.sentry.ILogger
    public void E(SentryLevel sentryLevel, String str, Throwable th) {
        switch (this.f9445H) {
            case 2:
                Log.wtf("Sentry", str, th);
                return;
            default:
                int i6 = AbstractC1124l.f9313a[sentryLevel.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                                Log.d("Sentry", str, th);
                                return;
                            } else {
                                Log.wtf("Sentry", str, th);
                                return;
                            }
                        }
                        Log.e("Sentry", str, th);
                        return;
                    }
                    Log.w("Sentry", str, th);
                    return;
                }
                Log.i("Sentry", str, th);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.logger.a, l3.q, io.sentry.android.core.G] */
    @Override // io.sentry.logger.ILoggerBatchProcessorFactory
    public io.sentry.logger.a a(SentryOptions sentryOptions, N0 n02) {
        ?? qVar = new l3.q(sentryOptions, n02);
        J.f8932X.a(qVar);
        return qVar;
    }

    @Override // io.sentry.ISocketTagger
    public void b() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public Set c(Set set) {
        return null;
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public List d() {
        return null;
    }

    @Override // io.sentry.ISocketTagger
    public void e() {
        TrafficStats.setThreadStatsTag(61441);
    }

    @Override // io.sentry.ILogger
    public void r(SentryLevel sentryLevel, String str, Object... objArr) {
        switch (this.f9445H) {
            case 2:
                if (objArr.length == 0) {
                    Log.println(7, "Sentry", str);
                    return;
                } else {
                    Log.println(7, "Sentry", String.format(str, objArr));
                    return;
                }
            default:
                int i6 = 5;
                if (objArr.length == 0) {
                    int i7 = AbstractC1124l.f9313a[sentryLevel.ordinal()];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 4) {
                                i6 = 3;
                            } else {
                                i6 = 7;
                            }
                        }
                    } else {
                        i6 = 4;
                    }
                    Log.println(i6, "Sentry", str);
                    return;
                }
                int i8 = AbstractC1124l.f9313a[sentryLevel.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 4) {
                            i6 = 3;
                        } else {
                            i6 = 7;
                        }
                    }
                } else {
                    i6 = 4;
                }
                Log.println(i6, "Sentry", String.format(str, objArr));
                return;
        }
    }

    @Override // io.sentry.ILogger
    public boolean x(SentryLevel sentryLevel) {
        switch (this.f9445H) {
            case 2:
                return true;
            default:
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.metrics.a, u.f0, io.sentry.android.core.G] */
    @Override // io.sentry.metrics.IMetricsBatchProcessorFactory
    /* renamed from: a, reason: collision with other method in class */
    public io.sentry.metrics.a mo13a(SentryOptions sentryOptions, N0 n02) {
        ?? f0Var = new u.f0(sentryOptions, n02);
        J.f8932X.a(f0Var);
        return f0Var;
    }
}

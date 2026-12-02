package io.sentry.android.core;

import io.sentry.CompositePerformanceCollector;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import java.util.concurrent.ConcurrentLinkedDeque;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryFrameMetricsCollector f9326a;

    /* renamed from: b, reason: collision with root package name */
    public String f9327b = null;

    /* renamed from: c, reason: collision with root package name */
    public CompositePerformanceCollector f9328c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f9329d = null;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedDeque f9330e = new ConcurrentLinkedDeque();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentLinkedDeque f9331f = new ConcurrentLinkedDeque();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedDeque f9332g = new ConcurrentLinkedDeque();

    /* renamed from: h, reason: collision with root package name */
    public long f9333h = 0;

    public n0(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.f9326a = sentryFrameMetricsCollector;
    }
}

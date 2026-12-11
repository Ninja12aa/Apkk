package io.flutter.plugins.firebase.messaging;

import R4.l;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.plugins.firebase.performance.FlutterFirebasePerformancePlugin;
import io.flutter.plugins.firebase.performance.HttpMetricAttributes;
import io.flutter.plugins.firebase.performance.TraceAttributes;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10101S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f10102T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10103U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f10104V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f10105W;

    public /* synthetic */ a(long j, l lVar, Object obj, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin, int i5) {
        this.f10101S = i5;
        this.f10102T = j;
        this.f10103U = lVar;
        this.f10104V = obj;
        this.f10105W = flutterFirebasePerformancePlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10101S) {
            case 0:
                ((FlutterFirebaseMessagingBackgroundExecutor) this.f10103U).lambda$startBackgroundIsolate$0((FlutterLoader) this.f10104V, (FlutterShellArgs) this.f10105W, this.f10102T);
                break;
            case 1:
                HttpMetricAttributes httpMetricAttributes = (HttpMetricAttributes) this.f10104V;
                FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin = (FlutterFirebasePerformancePlugin) this.f10105W;
                FlutterFirebasePerformancePlugin.stopHttpMetric$lambda$12(this.f10102T, (l) this.f10103U, httpMetricAttributes, flutterFirebasePerformancePlugin);
                break;
            default:
                TraceAttributes traceAttributes = (TraceAttributes) this.f10104V;
                FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin2 = (FlutterFirebasePerformancePlugin) this.f10105W;
                FlutterFirebasePerformancePlugin.stopTrace$lambda$5(this.f10102T, (l) this.f10103U, traceAttributes, flutterFirebasePerformancePlugin2);
                break;
        }
    }

    public /* synthetic */ a(FlutterFirebaseMessagingBackgroundExecutor flutterFirebaseMessagingBackgroundExecutor, FlutterLoader flutterLoader, FlutterShellArgs flutterShellArgs, long j) {
        this.f10101S = 0;
        this.f10103U = flutterFirebaseMessagingBackgroundExecutor;
        this.f10104V = flutterLoader;
        this.f10105W = flutterShellArgs;
        this.f10102T = j;
    }
}

package com.google.firebase.perf;

import com.google.firebase.Firebase;
import com.google.firebase.perf.metrics.HttpMetric;
import com.google.firebase.perf.metrics.Trace;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PerformanceKt {
    public static final FirebasePerformance getPerformance(Firebase firebase) {
        l.f(firebase, "<this>");
        FirebasePerformance firebasePerformance = FirebasePerformance.getInstance();
        l.e(firebasePerformance, "getInstance(...)");
        return firebasePerformance;
    }

    public static final void trace(HttpMetric httpMetric, R4.l block) {
        l.f(httpMetric, "<this>");
        l.f(block, "block");
        httpMetric.start();
        try {
            block.invoke(httpMetric);
        } finally {
            httpMetric.stop();
        }
    }

    public static final <T> T trace(Trace trace, R4.l block) {
        l.f(trace, "<this>");
        l.f(block, "block");
        trace.start();
        try {
            return (T) block.invoke(trace);
        } finally {
            trace.stop();
        }
    }

    public static final <T> T trace(String name, R4.l block) {
        l.f(name, "name");
        l.f(block, "block");
        Trace create = Trace.create(name);
        l.e(create, "create(...)");
        create.start();
        try {
            return (T) block.invoke(create);
        } finally {
            create.stop();
        }
    }
}

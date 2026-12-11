package com.facebook.appevents.gps.topics;

import F4.d;
import G4.s;
import H1.w;
import S1.a;
import X2.AbstractC0317s;
import android.annotation.TargetApi;
import android.os.Build;
import android.os.OutcomeReceiver;
import android.util.Log;
import b.AbstractC0701a;
import io.flutter.Build;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GpsTopicsManager {
    public static final GpsTopicsManager INSTANCE = new GpsTopicsManager();
    private static final boolean RECORD_OBSERVATION = true;
    private static final String TAG;
    private static final d executor$delegate;
    private static final AtomicBoolean isTopicsObservationEnabled;

    static {
        String cls = GpsTopicsManager.class.toString();
        l.e(cls, "GpsTopicsManager::class.java.toString()");
        TAG = cls;
        executor$delegate = AbstractC0317s.b(GpsTopicsManager$executor$2.INSTANCE);
        isTopicsObservationEnabled = new AtomicBoolean(false);
    }

    private GpsTopicsManager() {
    }

    public static final /* synthetic */ String access$getTAG$p() {
        if (a.b(GpsTopicsManager.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            a.a(GpsTopicsManager.class, th);
            return null;
        }
    }

    public static final /* synthetic */ List access$processObservedTopics(GpsTopicsManager gpsTopicsManager, AbstractC0701a abstractC0701a) {
        if (a.b(GpsTopicsManager.class)) {
            return null;
        }
        try {
            return gpsTopicsManager.processObservedTopics(abstractC0701a);
        } catch (Throwable th) {
            a.a(GpsTopicsManager.class, th);
            return null;
        }
    }

    public static final void enableTopicsObservation() {
        if (a.b(GpsTopicsManager.class)) {
            return;
        }
        try {
            isTopicsObservationEnabled.set(true);
        } catch (Throwable th) {
            a.a(GpsTopicsManager.class, th);
        }
    }

    private final Executor getExecutor() {
        if (a.b(this)) {
            return null;
        }
        try {
            Object value = executor$delegate.getValue();
            l.e(value, "<get-executor>(...)");
            return (Executor) value;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    @TargetApi(Build.API_LEVELS.API_34)
    public static final CompletableFuture<List<TopicData>> getTopics() {
        if (a.b(GpsTopicsManager.class)) {
            return null;
        }
        try {
            if (!shouldObserveTopics()) {
                CompletableFuture<List<TopicData>> completedFuture = CompletableFuture.completedFuture(s.f1729S);
                l.e(completedFuture, "completedFuture(emptyList())");
                return completedFuture;
            }
            final CompletableFuture<List<TopicData>> completableFuture = new CompletableFuture<>();
            try {
                w.a();
                new OutcomeReceiver() { // from class: com.facebook.appevents.gps.topics.GpsTopicsManager$getTopics$callback$1
                    public void onResult(AbstractC0701a response) {
                        l.f(response, "response");
                        throw null;
                    }

                    public void onError(Exception error) {
                        l.f(error, "error");
                        Log.w(GpsTopicsManager.access$getTAG$p(), "GPS_TOPICS_OBSERVATION_FAILURE", error);
                        completableFuture.completeExceptionally(error);
                    }

                    public /* synthetic */ void onResult(Object obj) {
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        onResult((AbstractC0701a) null);
                    }
                };
                throw new RuntimeException("Stub!");
            } catch (Throwable th) {
                Log.w(TAG, "GPS_TOPICS_OBSERVATION_FAILURE", th);
                completableFuture.completeExceptionally(th);
                return completableFuture;
            }
        } catch (Throwable th2) {
            a.a(GpsTopicsManager.class, th2);
            return null;
        }
    }

    @TargetApi(Build.API_LEVELS.API_34)
    private final List<TopicData> processObservedTopics(AbstractC0701a abstractC0701a) {
        if (a.b(this)) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final boolean shouldObserveTopics() {
        if (a.b(GpsTopicsManager.class)) {
            return false;
        }
        try {
            if (isTopicsObservationEnabled.get()) {
                return Build.VERSION.SDK_INT >= 33;
            }
            return false;
        } catch (Throwable th) {
            a.a(GpsTopicsManager.class, th);
            return false;
        }
    }
}

package com.google.firebase.perf.application;

import B2.q;
import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import androidx.fragment.app.H;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.util.Optional;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import k0.C1484e;
import k0.WindowOnFrameMetricsAvailableListenerC1483d;

/* loaded from: classes.dex */
public class FrameMetricsRecorder {
    private static final String FRAME_METRICS_AGGREGATOR_CLASSNAME = "androidx.core.app.FrameMetricsAggregator";
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private final Activity activity;
    private final Map<H, FrameMetricsCalculator.PerfFrameMetrics> fragmentSnapshotMap;
    private final C1484e frameMetricsAggregator;
    private boolean isRecording;

    public FrameMetricsRecorder(Activity activity) {
        this(activity, new C1484e(), new HashMap());
    }

    public static boolean isFrameMetricsRecordingSupported() {
        return true;
    }

    private Optional<FrameMetricsCalculator.PerfFrameMetrics> snapshot() {
        if (!this.isRecording) {
            logger.debug("No recording has been started.");
            return Optional.absent();
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) this.frameMetricsAggregator.f10403a.f374T;
        if (sparseIntArrayArr[0] != null) {
            return Optional.of(FrameMetricsCalculator.calculateFrameMetrics(sparseIntArrayArr));
        }
        logger.debug("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return Optional.absent();
    }

    public void start() {
        if (this.isRecording) {
            logger.debug("FrameMetricsAggregator is already recording %s", this.activity.getClass().getSimpleName());
            return;
        }
        C1484e c1484e = this.frameMetricsAggregator;
        Activity activity = this.activity;
        q qVar = c1484e.f10403a;
        qVar.getClass();
        if (q.f371X == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            q.f371X = handlerThread;
            handlerThread.start();
            q.f372Y = new Handler(q.f371X.getLooper());
        }
        for (int i5 = 0; i5 <= 8; i5++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) qVar.f374T;
            if (sparseIntArrayArr[i5] == null) {
                if (((1 << i5) & qVar.f373S) != 0) {
                    sparseIntArrayArr[i5] = new SparseIntArray();
                }
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC1483d) qVar.f376V, q.f372Y);
        ((ArrayList) qVar.f375U).add(new WeakReference(activity));
        this.isRecording = true;
    }

    public void startFragment(H h6) {
        if (!this.isRecording) {
            logger.debug("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.fragmentSnapshotMap.containsKey(h6)) {
            logger.debug("Cannot start sub-recording because one is already ongoing with the key %s", h6.getClass().getSimpleName());
            return;
        }
        Optional<FrameMetricsCalculator.PerfFrameMetrics> snapshot = snapshot();
        if (snapshot.isAvailable()) {
            this.fragmentSnapshotMap.put(h6, snapshot.get());
        } else {
            logger.debug("startFragment(%s): snapshot() failed", h6.getClass().getSimpleName());
        }
    }

    public Optional<FrameMetricsCalculator.PerfFrameMetrics> stop() {
        if (!this.isRecording) {
            logger.debug("Cannot stop because no recording was started");
            return Optional.absent();
        }
        if (!this.fragmentSnapshotMap.isEmpty()) {
            logger.debug("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.fragmentSnapshotMap.clear();
        }
        Optional<FrameMetricsCalculator.PerfFrameMetrics> snapshot = snapshot();
        try {
            this.frameMetricsAggregator.a(this.activity);
        } catch (IllegalArgumentException | NullPointerException e6) {
            if ((e6 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e6;
            }
            logger.warn("View not hardware accelerated. Unable to collect FrameMetrics. %s", e6.toString());
            snapshot = Optional.absent();
        }
        q qVar = this.frameMetricsAggregator.f10403a;
        Object obj = qVar.f374T;
        qVar.f374T = new SparseIntArray[9];
        this.isRecording = false;
        return snapshot;
    }

    public Optional<FrameMetricsCalculator.PerfFrameMetrics> stopFragment(H h6) {
        if (!this.isRecording) {
            logger.debug("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return Optional.absent();
        }
        if (!this.fragmentSnapshotMap.containsKey(h6)) {
            logger.debug("Sub-recording associated with key %s was not started or does not exist", h6.getClass().getSimpleName());
            return Optional.absent();
        }
        FrameMetricsCalculator.PerfFrameMetrics remove = this.fragmentSnapshotMap.remove(h6);
        Optional<FrameMetricsCalculator.PerfFrameMetrics> snapshot = snapshot();
        if (snapshot.isAvailable()) {
            return Optional.of(snapshot.get().deltaFrameMetricsFromSnapshot(remove));
        }
        logger.debug("stopFragment(%s): snapshot() failed", h6.getClass().getSimpleName());
        return Optional.absent();
    }

    public FrameMetricsRecorder(Activity activity, C1484e c1484e, Map<H, FrameMetricsCalculator.PerfFrameMetrics> map) {
        this.isRecording = false;
        this.activity = activity;
        this.frameMetricsAggregator = c1484e;
        this.fragmentSnapshotMap = map;
    }
}

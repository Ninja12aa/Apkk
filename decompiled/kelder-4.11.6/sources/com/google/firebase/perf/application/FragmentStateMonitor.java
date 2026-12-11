package com.google.firebase.perf.application;

import androidx.fragment.app.AbstractC0652e0;
import androidx.fragment.app.H;
import androidx.fragment.app.j0;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Optional;
import com.google.firebase.perf.util.ScreenTraceUtil;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class FragmentStateMonitor extends AbstractC0652e0 {
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private final FrameMetricsRecorder activityFramesRecorder;
    private final AppStateMonitor appStateMonitor;
    private final Clock clock;
    private final WeakHashMap<H, Trace> fragmentToTraceMap = new WeakHashMap<>();
    private final TransportManager transportManager;

    public FragmentStateMonitor(Clock clock, TransportManager transportManager, AppStateMonitor appStateMonitor, FrameMetricsRecorder frameMetricsRecorder) {
        this.clock = clock;
        this.transportManager = transportManager;
        this.appStateMonitor = appStateMonitor;
        this.activityFramesRecorder = frameMetricsRecorder;
    }

    public String getFragmentScreenTraceName(H h6) {
        return Constants.SCREEN_TRACE_PREFIX.concat(h6.getClass().getSimpleName());
    }

    public WeakHashMap<H, Trace> getFragmentToTraceMap() {
        return this.fragmentToTraceMap;
    }

    public void onFragmentPaused(j0 j0Var, H h6) {
        AndroidLogger androidLogger = logger;
        androidLogger.debug("FragmentMonitor %s.onFragmentPaused ", h6.getClass().getSimpleName());
        if (!this.fragmentToTraceMap.containsKey(h6)) {
            androidLogger.warn("FragmentMonitor: missed a fragment trace from %s", h6.getClass().getSimpleName());
            return;
        }
        Trace trace = this.fragmentToTraceMap.get(h6);
        this.fragmentToTraceMap.remove(h6);
        Optional<FrameMetricsCalculator.PerfFrameMetrics> stopFragment = this.activityFramesRecorder.stopFragment(h6);
        if (!stopFragment.isAvailable()) {
            androidLogger.warn("onFragmentPaused: recorder failed to trace %s", h6.getClass().getSimpleName());
        } else {
            ScreenTraceUtil.addFrameCounters(trace, stopFragment.get());
            trace.stop();
        }
    }

    public void onFragmentResumed(j0 j0Var, H h6) {
        logger.debug("FragmentMonitor %s.onFragmentResumed", h6.getClass().getSimpleName());
        Trace trace = new Trace(getFragmentScreenTraceName(h6), this.transportManager, this.clock, this.appStateMonitor);
        trace.start();
        trace.putAttribute(Constants.PARENT_FRAGMENT_ATTRIBUTE_KEY, h6.getParentFragment() == null ? Constants.PARENT_FRAGMENT_ATTRIBUTE_VALUE_NONE : h6.getParentFragment().getClass().getSimpleName());
        if (h6.getActivity() != null) {
            trace.putAttribute(Constants.ACTIVITY_ATTRIBUTE_KEY, h6.getActivity().getClass().getSimpleName());
        }
        this.fragmentToTraceMap.put(h6, trace);
        this.activityFramesRecorder.startFragment(h6);
    }
}

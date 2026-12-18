package com.dynatrace.android.agent;

import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.agent.events.error.ErrorEvent;
import com.dynatrace.android.agent.GuardedEventDispatcher;
import com.dynatrace.android.agent.crash.CrashListener;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.util.Utility;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CrashReporter implements CrashListener {
    private static final String LOGTAG = Global.LOG_PREFIX + "CrashReporter";
    public static boolean hasCrashed = false;
    protected CommunicationManager communicationManager;
    private final StacktraceProcessorFactory processorFactory = new StacktraceProcessorFactory();

    public CrashReporter(CommunicationManager communicationManager) {
        this.communicationManager = communicationManager;
    }

    protected static boolean hasCrashed() {
        return hasCrashed;
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    public synchronized void notifyCustomCrash(String str, String str2, String str3, String str4) {
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    public synchronized void notifyJavaCrash(Thread thread, Throwable th) {
        try {
            Session determineActiveSession = Session.determineActiveSession(true);
            int i = AdkSettings.getInstance().serverId;
            this.communicationManager.stopTimerLoop();
            if (determineActiveSession.isActive()) {
                reportCrash(thread, th, determineActiveSession, i);
            }
            Core.shutdown(5000L);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    protected void reportCrash(Thread thread, final Throwable th, final Session session, int i) {
        final long systemTime = TimeLineProvider.getSystemTime();
        if (Global.DEBUG) {
            Utility.zlogE(LOGTAG, String.format("Processing exception (in thread %s) ...", thread != null ? thread.getName() : "unknown"), th);
        }
        if (!session.getPrivacyRules().shouldCollectEvent(EventType.CRASH)) {
            Core.forceCloseActiveActions("a crash");
            return;
        }
        InstrumentationFlavor instrumentationFlavor = AdkSettings.getInstance().getConfiguration().instrumentationFlavor;
        StacktraceData process = this.processorFactory.determineCrashProcessor(th, instrumentationFlavor).process();
        String name = process.getName();
        if (instrumentationFlavor == InstrumentationFlavor.REACT_NATIVE && name != null && name.contains("JavascriptException")) {
            Core.forceCloseActiveActions("a crash");
            return;
        }
        Utility.devLog("dtxEventGeneration", "reportCrash, thread: " + thread + ", throwable: " + th + ", serverId: " + i);
        Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(session, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.CrashReporter$$ExternalSyntheticLambda0
            @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
            public final void execute(RumEventDispatcher rumEventDispatcher) {
                CrashReporter.$r8$lambda$QougCC8K9DmKoK6brwtEezi44vs(th, session, systemTime, rumEventDispatcher);
            }
        });
        CrashSegment crashSegment = new CrashSegment(name, process.getReason(), process.getStacktrace(), session, i, process.getType().getProtocolValue(), session.isGrailEventsShouldBeCaptured() ^ true);
        Core.forceCloseActiveActions("a crash");
        int i2 = session.multiplicity;
        int i3 = i2 != -1 ? i2 : 1;
        if (!session.isActive()) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Session state changed to inactive while processing crash: abort.");
            }
        } else {
            if (this.communicationManager.sendCrashData(crashSegment, i, session, i3)) {
                return;
            }
            crashSegment.setSendImmediately(false);
            Core.saveSegment(crashSegment);
        }
    }

    public static /* synthetic */ void $r8$lambda$QougCC8K9DmKoK6brwtEezi44vs(Throwable th, Session session, long j, RumEventDispatcher rumEventDispatcher) {
        JSONObject crashEvent = ErrorEvent.crashEvent(th);
        if (crashEvent != null) {
            rumEventDispatcher.dispatchEvent(crashEvent, j, 0L, SessionInformationGenerator.generate(session), false);
        }
    }
}

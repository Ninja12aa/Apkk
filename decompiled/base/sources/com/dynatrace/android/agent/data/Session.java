package com.dynatrace.android.agent.data;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.RageTapConfiguration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.Random;

/* loaded from: classes.dex */
public class Session {
    private volatile long lastInteractionTime;
    private PrivacyRules privacyRules;
    private final RageTapConfiguration rageTapConfiguration;
    private Random random;
    public int sessionId;
    public final long sessionStartTime;
    public String userTag;
    public long visitorId;
    private static final String TAG = Global.LOG_PREFIX + "Session";
    static RandomFactory randomFactory = new RandomFactory();
    private static volatile Session currentSession = null;
    public int sequenceNumber = 0;
    public int multiplicity = -1;
    public String srBasicParam = null;
    private SessionState state = SessionState.CREATED;
    private boolean isGrailEventsShouldBeCaptured = false;
    private volatile int selfMonitoringCount = 0;

    public Session(long j, Random random, PrivacyRules privacyRules, RageTapConfiguration rageTapConfiguration) {
        this.sessionStartTime = j;
        this.lastInteractionTime = j;
        this.random = random;
        this.privacyRules = privacyRules;
        this.rageTapConfiguration = rageTapConfiguration;
    }

    public static Session startNewSessionIfNeeded(PrivacyRules privacyRules) {
        if (currentSession == null) {
            synchronized (Session.class) {
                try {
                    if (currentSession == null) {
                        return startNewSession(privacyRules);
                    }
                } finally {
                }
            }
        }
        return currentSession;
    }

    public static void startNewSessionIfNeeded(PrivacyRules privacyRules, boolean z) {
        if (currentSession == null) {
            synchronized (Session.class) {
                try {
                    if (currentSession == null) {
                        startNewSession(privacyRules).setGrailEventsShouldBeCaptured(z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Session startNewSession(PrivacyRules privacyRules) {
        return startNewSession(privacyRules, TimeLineProvider.getSystemTime());
    }

    public static void startNewSession(PrivacyRules privacyRules, boolean z) {
        startNewSession(privacyRules, TimeLineProvider.getSystemTime()).setGrailEventsShouldBeCaptured(z);
    }

    public static Session startNewSession(PrivacyRules privacyRules, long j) {
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        boolean isGrailEventsShouldBeCaptured = currentSession != null ? currentSession.isGrailEventsShouldBeCaptured() : false;
        currentSession = new Session(j, randomFactory.generateRandom(), privacyRules, serverConfiguration.getRageTapConfiguration());
        currentSession.setGrailEventsShouldBeCaptured(isGrailEventsShouldBeCaptured);
        return currentSession;
    }

    public static Session currentSession() {
        if (currentSession != null) {
            return currentSession;
        }
        return startNewSessionIfNeeded(PrivacyRules.PRIVACY_MODE_DEACTIVATED);
    }

    public static Session determineActiveSession(boolean z, long j) {
        Session currentSession2 = currentSession();
        if (!z) {
            SessionSplitConfiguration sessionSplitConfiguration = AdkSettings.getInstance().getSessionSplitConfiguration();
            if (currentSession2.lastInteractionTime + sessionSplitConfiguration.getInactivityTimeoutMs() < j || currentSession2.sessionStartTime + sessionSplitConfiguration.getMaxSessionDurationMs() < j) {
                Core.startNewSession(true, currentSession2.getPrivacyRules(), j);
                if (currentSession2.getUserTag() != null && currentSession2.getPrivacyRules().shouldCollectEvent(EventType.IDENTIFY_USER)) {
                    currentSession.setUserTag(currentSession2.userTag);
                    Core.reportUserTag(currentSession);
                }
                currentSession2 = currentSession;
            }
        }
        currentSession2.lastInteractionTime = j;
        return currentSession2;
    }

    public static Session determineActiveSession(boolean z) {
        return determineActiveSession(z, TimeLineProvider.getSystemTime());
    }

    public static Session determineActiveSessionForInternalEvent() {
        return currentSession;
    }

    public long getRunningTime() {
        return TimeLineProvider.getSystemTime() - this.sessionStartTime;
    }

    public long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public synchronized void updateLastInteractionTime(long j) {
        if (j > this.lastInteractionTime) {
            this.lastInteractionTime = j;
        }
    }

    public void handleTrafficLimitation(ServerConfiguration serverConfiguration) {
        if (this.state != SessionState.CREATED) {
            return;
        }
        int multiplicity = serverConfiguration.getMultiplicity();
        boolean z = multiplicity > 0;
        if (!z && Global.DEBUG) {
            Utility.zlogD(TAG, "Session disabled by overload prevention (mp=0)");
        }
        if (z && !(z = rollDice(100, serverConfiguration.getTrafficControlPercentage())) && Global.DEBUG) {
            Utility.zlogD(TAG, "Session disabled by traffic control: tc=" + serverConfiguration.getTrafficControlPercentage());
        }
        this.state = z ? SessionState.ENABLED : SessionState.DISABLED;
        this.multiplicity = multiplicity;
    }

    private boolean rollDice(int i, int i2) {
        return this.random.nextInt(i) < i2;
    }

    public boolean isConfigurationApplied() {
        return this.state.isConfigurationApplied();
    }

    public boolean isActive() {
        return this.state.isActive();
    }

    public void addSelfMonitoringEvent() {
        this.selfMonitoringCount++;
    }

    public boolean isSelfMonitoringLimitReached() {
        return this.selfMonitoringCount >= 20;
    }

    public PrivacyRules getPrivacyRules() {
        return this.privacyRules;
    }

    public RageTapConfiguration getRageTapConfiguration() {
        return this.rageTapConfiguration;
    }

    @Deprecated
    public void internalSetPrivacyRules(PrivacyRules privacyRules) {
        this.privacyRules = privacyRules;
    }

    public String getUserTag() {
        return this.userTag;
    }

    public void setUserTag(String str) {
        this.userTag = str;
    }

    public boolean isGrailEventsShouldBeCaptured() {
        return this.isGrailEventsShouldBeCaptured;
    }

    public void setGrailEventsShouldBeCaptured(boolean z) {
        this.isGrailEventsShouldBeCaptured = z;
    }
}

package io.sentry.android.core;

import android.os.SystemClock;
import java.util.Date;

/* loaded from: classes2.dex */
final class AppStartState {
    private static AppStartState instance = new AppStartState();
    private Long appStartEndMillis;
    private Long appStartMillis;
    private Date appStartTime;
    private boolean coldStart;

    private AppStartState() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AppStartState getInstance() {
        return instance;
    }

    void resetInstance() {
        instance = new AppStartState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setAppStartEnd() {
        setAppStartEnd(SystemClock.uptimeMillis());
    }

    void setAppStartEnd(final long appStartEndMillis) {
        this.appStartEndMillis = Long.valueOf(appStartEndMillis);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Long getAppStartInterval() {
        Long l;
        if (this.appStartMillis != null && (l = this.appStartEndMillis) != null) {
            return Long.valueOf(l.longValue() - this.appStartMillis.longValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isColdStart() {
        return this.coldStart;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setColdStart(final boolean coldStart) {
        this.coldStart = coldStart;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Date getAppStartTime() {
        return this.appStartTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setAppStartTime(final long appStartMillis, final Date appStartTime) {
        if (this.appStartTime == null || this.appStartMillis == null) {
            this.appStartTime = appStartTime;
            this.appStartMillis = Long.valueOf(appStartMillis);
        }
    }
}

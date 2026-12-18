package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ConnectionAttemptMonitor {
    private static final String TAG = Global.LOG_PREFIX + "ConnectionAttemptMonitor";
    private Date currentWhen;
    private long initialConnAttempts;
    private boolean lastConnected;
    private long nextAttemptTime;
    private boolean onceConnected;
    private AtomicBoolean timeToConnect;
    private Timer timer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectionAttemptMonitor(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("Connection attempts must be greater than zero");
        }
        this.initialConnAttempts = i + 1;
        this.timeToConnect = new AtomicBoolean(true);
        this.nextAttemptTime = 0L;
        setTimer(getNextAttemptTime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean reconnAttemptInProgress() {
        return this.onceConnected && !this.lastConnected && this.nextAttemptTime > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void cancelTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer.purge();
            this.timer = null;
        }
    }

    synchronized void setTimer(Date date) {
        cancelTimer();
        this.currentWhen = date;
        if (date != null) {
            String str = TAG;
            Timer timer = new Timer(str);
            this.timer = timer;
            try {
                timer.schedule(new AttemptTimer(), this.currentWhen);
                if (Global.DEBUG) {
                    Utility.zlogD(str, "Connection attempt is scheduled for " + this.currentWhen);
                }
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, "Failed to schedule a connection attempt ... " + e.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void restartTimer() {
        setTimer(this.currentWhen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Date getNextAttemptTime() {
        Date date = new Date(TimeLineProvider.getSystemTime() + this.nextAttemptTime);
        long j = this.initialConnAttempts - 1;
        this.initialConnAttempts = j;
        if (j > 0) {
            this.nextAttemptTime = 60000L;
            return date;
        }
        if (j == 0) {
            this.nextAttemptTime = 0L;
            return null;
        }
        long j2 = this.nextAttemptTime;
        if (j2 == 1920000) {
            this.nextAttemptTime = 3420000L;
            return date;
        }
        if (j2 == 3420000 || j2 <= 0) {
            return null;
        }
        this.nextAttemptTime = j2 * 2;
        return date;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isTimeToConnect() {
        return this.timeToConnect.getAndSet(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        if (r6.nextAttemptTime >= 3420000) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean moreAttemptsAllowed() {
        if (this.timeToConnect.get()) {
            return true;
        }
        if (!this.lastConnected && this.timer == null) {
            if (this.initialConnAttempts > 0) {
            }
            return false;
        }
        return true;
    }

    public synchronized void stop() {
        try {
            this.lastConnected = false;
            this.timeToConnect.set(false);
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Connection stop notification");
            }
            cancelTimer();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void notifyStateTooManyRequests(int i) {
        try {
            this.lastConnected = false;
            this.timeToConnect.set(false);
            if (this.onceConnected && this.timer == null && this.nextAttemptTime == 0) {
                this.nextAttemptTime = 60000L;
            }
            if (this.timer != null || getNextAttemptTime() != null) {
                setTimer(new Date(TimeLineProvider.getSystemTime() + (i * 1000)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void notifyConnectionState(boolean z, boolean z2) {
        try {
            this.lastConnected = z;
            this.timeToConnect.set(false);
            if (z) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, "Connection ok notification");
                }
                this.onceConnected = true;
                this.initialConnAttempts = -1L;
                this.nextAttemptTime = 0L;
                cancelTimer();
            } else {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, "No connection notification");
                }
                if (this.onceConnected && this.timer == null && this.nextAttemptTime == 0) {
                    this.nextAttemptTime = 60000L;
                    setTimer(getNextAttemptTime());
                } else if (z2 && this.timer == null) {
                    setTimer(getNextAttemptTime());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AttemptTimer extends TimerTask {
        private AttemptTimer() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (ConnectionAttemptMonitor.this) {
                ConnectionAttemptMonitor.this.timeToConnect.set(true);
                ConnectionAttemptMonitor connectionAttemptMonitor = ConnectionAttemptMonitor.this;
                connectionAttemptMonitor.setTimer(connectionAttemptMonitor.getNextAttemptTime());
            }
        }
    }
}

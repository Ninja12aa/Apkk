package zendesk.messaging.components;

import android.os.Handler;

/* loaded from: classes3.dex */
public class Timer {
    private final Handler handler;
    private final Runnable runnable;
    private final int timeout;
    private boolean isEnabled = true;
    private boolean isCompleted = false;

    /* loaded from: classes3.dex */
    public static class Factory {
        private final Handler handler;

        public Factory(Handler handler) {
            this.handler = handler;
        }

        public Timer create(Runnable runnable, int i) {
            return new Timer(this.handler, runnable, i);
        }
    }

    public Timer(Handler handler, final Runnable runnable, int i) {
        this.handler = handler;
        this.runnable = new Runnable() { // from class: zendesk.messaging.components.Timer.1
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
                Timer.this.isCompleted = true;
            }
        };
        this.timeout = i;
    }

    public boolean start() {
        if (!this.isEnabled || this.isCompleted) {
            return false;
        }
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, this.timeout);
        return true;
    }

    public void disable() {
        this.handler.removeCallbacks(this.runnable);
        this.isEnabled = false;
    }
}

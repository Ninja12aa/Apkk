package com.twilio.voice;

/* loaded from: classes3.dex */
class ThreadUtils {
    ThreadUtils() {
    }

    /* loaded from: classes3.dex */
    public static class ThreadChecker {
        private final long threadId;

        public void checkIsOnValidThread() {
        }

        public ThreadChecker(Thread thread) {
            this.threadId = thread.getId();
        }
    }
}

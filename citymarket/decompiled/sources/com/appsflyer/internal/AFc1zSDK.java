package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class AFc1zSDK implements AFb1aSDK {
    private ScheduledExecutorService AFInAppEventParameterName;
    private ExecutorService AFKeystoreWrapper;
    private AFb1ySDK AFLogger;
    private AFc1gSDK AFLogger$LogLevel;
    private AFe1aSDK AFVersionDeclaration;
    private CreateOneLinkHttpTask afDebugLog;
    private AFc1ySDK afErrorLog;
    private AFa1mSDK afErrorLogForExcManagerOnly;
    private PurchaseHandler afInfoLog;
    private AFe1vSDK afRDLog;
    private AFc1sSDK afWarnLog;
    private AFd1fSDK getLevel;
    private ExecutorService valueOf;
    private final int values = (int) TimeUnit.SECONDS.toMillis(30);
    public final AFc1xSDK AFInAppEventType = new AFc1xSDK();

    static class AFa1wSDK implements ThreadFactory {
        private static final AtomicInteger values = new AtomicInteger();
        private final AtomicInteger AFInAppEventType = new AtomicInteger();

        public AFa1wSDK() {
            values.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i10 = values.get();
            int incrementAndGet = this.AFInAppEventType.incrementAndGet();
            StringBuilder sb2 = new StringBuilder("queue-");
            sb2.append(i10);
            sb2.append("-");
            sb2.append(incrementAndGet);
            return new Thread(runnable, sb2.toString());
        }
    }

    private synchronized AFb1ySDK onAppOpenAttributionNative() {
        try {
            if (this.AFLogger == null) {
                this.AFLogger = new AFb1ySDK(new AFc1pSDK(this.values), AFKeystoreWrapper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFLogger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFb1aSDK
    /* renamed from: onInstallConversionDataLoadedNative, reason: merged with bridge method [inline-methods] */
    public synchronized AFc1sSDK init() {
        try {
            if (this.afWarnLog == null) {
                this.afWarnLog = new AFc1sSDK();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afWarnLog;
    }

    public final synchronized ScheduledExecutorService AFInAppEventParameterName() {
        try {
            if (this.AFInAppEventParameterName == null) {
                this.AFInAppEventParameterName = Executors.newScheduledThreadPool(2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFInAppEventParameterName;
    }

    public final synchronized ExecutorService AFInAppEventType() {
        try {
            if (this.valueOf == null) {
                this.valueOf = Executors.newSingleThreadExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.valueOf;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized ExecutorService AFKeystoreWrapper() {
        try {
            if (this.AFKeystoreWrapper == null) {
                this.AFKeystoreWrapper = Executors.newCachedThreadPool();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFKeystoreWrapper;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFe1vSDK AFLogger() {
        try {
            if (this.afRDLog == null) {
                this.afRDLog = new AFe1vSDK(afInfoLog());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afRDLog;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFd1fSDK AFLogger$LogLevel() {
        try {
            if (this.getLevel == null) {
                this.getLevel = new AFd1fSDK(afWarnLog(), new AFd1hSDK());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFe1aSDK AFVersionDeclaration() {
        try {
            if (this.AFVersionDeclaration == null) {
                this.AFVersionDeclaration = new AFe1aSDK();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFVersionDeclaration;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFc1gSDK afDebugLog() {
        try {
            if (this.AFLogger$LogLevel == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFc1zSDK.2
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                    /* renamed from: values, reason: merged with bridge method [inline-methods] */
                    public boolean offer(Runnable runnable) {
                        if (isEmpty()) {
                            return super.offer(runnable);
                        }
                        return false;
                    }
                }, new AFa1wSDK());
                threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.g
                    @Override // java.util.concurrent.RejectedExecutionHandler
                    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                        AFc1zSDK.AFInAppEventParameterName(runnable, threadPoolExecutor2);
                    }
                });
                this.AFLogger$LogLevel = new AFc1gSDK(threadPoolExecutor);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFLogger$LogLevel;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized PurchaseHandler afErrorLog() {
        try {
            if (this.afInfoLog == null) {
                this.afInfoLog = new PurchaseHandler(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFa1mSDK afErrorLogForExcManagerOnly() {
        try {
            if (this.afErrorLogForExcManagerOnly == null) {
                this.afErrorLogForExcManagerOnly = new AFa1mSDK(afWarnLog());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afErrorLogForExcManagerOnly;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final AFd1mSDK afInfoLog() {
        Context context = this.AFInAppEventType.valueOf;
        if (context != null) {
            return new AFb1bSDK(AFb1zSDK.AFKeystoreWrapper(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized CreateOneLinkHttpTask afRDLog() {
        try {
            if (this.afDebugLog == null) {
                AFd1eSDK aFd1eSDK = new AFd1eSDK(afInfoLog());
                this.afDebugLog = new CreateOneLinkHttpTask(new AFd1iSDK(), values(), AFLogger$LogLevel(), aFd1eSDK, new AFc1vSDK(onAppOpenAttributionNative(), values(), AppsFlyerProperties.getInstance()), new AFd1gSDK(values(), aFd1eSDK), afDebugLog());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afDebugLog;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFc1xSDK afWarnLog() {
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFb1nSDK getLevel() {
        return AFb1nSDK.AFInAppEventType();
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final AFc1vSDK valueOf() {
        return new AFc1vSDK(onAppOpenAttributionNative(), values(), AppsFlyerProperties.getInstance());
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized AFc1ySDK values() {
        try {
            if (this.afErrorLog == null) {
                AFc1xSDK afWarnLog = afWarnLog();
                Context context = this.AFInAppEventType.valueOf;
                if (context == null) {
                    throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                }
                this.afErrorLog = new AFc1ySDK(afWarnLog, new AFb1bSDK(AFb1zSDK.AFKeystoreWrapper(context)));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afErrorLog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AFInAppEventParameterName(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e10) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e10);
            Thread.currentThread().interrupt();
        }
    }
}

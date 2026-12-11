package com.google.firebase.remoteconfig.internal;

import N1.z;
import X0.c;
import X2.AbstractC0352x4;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k3.AbstractC1497j;
import k3.InterfaceC1490c;
import k3.InterfaceC1492e;
import k3.InterfaceC1493f;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public class ConfigCacheClient {
    static final long DISK_READ_TIMEOUT_IN_SECONDS = 5;
    private AbstractC1497j cachedContainerTask = null;
    private final Executor executor;
    private final ConfigStorageClient storageClient;
    private static final Map<String, ConfigCacheClient> clientInstances = new HashMap();
    private static final Executor DIRECT_EXECUTOR = new c();

    public static class AwaitListener<TResult> implements InterfaceC1493f, InterfaceC1492e, InterfaceC1490c {
        private final CountDownLatch latch;

        private AwaitListener() {
            this.latch = new CountDownLatch(1);
        }

        public void await() {
            this.latch.await();
        }

        @Override // k3.InterfaceC1490c
        public void onCanceled() {
            this.latch.countDown();
        }

        @Override // k3.InterfaceC1492e
        public void onFailure(Exception exc) {
            this.latch.countDown();
        }

        @Override // k3.InterfaceC1493f
        public void onSuccess(TResult tresult) {
            this.latch.countDown();
        }

        public boolean await(long j, TimeUnit timeUnit) {
            return this.latch.await(j, timeUnit);
        }
    }

    private ConfigCacheClient(Executor executor, ConfigStorageClient configStorageClient) {
        this.executor = executor;
        this.storageClient = configStorageClient;
    }

    private static <TResult> TResult await(AbstractC1497j abstractC1497j, long j, TimeUnit timeUnit) {
        AwaitListener awaitListener = new AwaitListener();
        Executor executor = DIRECT_EXECUTOR;
        abstractC1497j.e(executor, awaitListener);
        abstractC1497j.d(executor, awaitListener);
        abstractC1497j.a(executor, awaitListener);
        if (!awaitListener.await(j, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (abstractC1497j.k()) {
            return (TResult) abstractC1497j.i();
        }
        throw new ExecutionException(abstractC1497j.h());
    }

    public static synchronized void clearInstancesForTest() {
        synchronized (ConfigCacheClient.class) {
            clientInstances.clear();
        }
    }

    public static synchronized ConfigCacheClient getInstance(Executor executor, ConfigStorageClient configStorageClient) {
        ConfigCacheClient configCacheClient;
        synchronized (ConfigCacheClient.class) {
            try {
                String fileName = configStorageClient.getFileName();
                Map<String, ConfigCacheClient> map = clientInstances;
                if (!map.containsKey(fileName)) {
                    map.put(fileName, new ConfigCacheClient(executor, configStorageClient));
                }
                configCacheClient = map.get(fileName);
            } catch (Throwable th) {
                throw th;
            }
        }
        return configCacheClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$put$0(ConfigContainer configContainer) {
        return this.storageClient.write(configContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC1497j lambda$put$1(boolean z2, ConfigContainer configContainer, Void r32) {
        if (z2) {
            updateInMemoryConfigContainer(configContainer);
        }
        return AbstractC0352x4.e(configContainer);
    }

    private synchronized void updateInMemoryConfigContainer(ConfigContainer configContainer) {
        this.cachedContainerTask = AbstractC0352x4.e(configContainer);
    }

    public void clear() {
        synchronized (this) {
            this.cachedContainerTask = AbstractC0352x4.e(null);
        }
        this.storageClient.clear();
    }

    public synchronized AbstractC1497j get() {
        try {
            AbstractC1497j abstractC1497j = this.cachedContainerTask;
            if (abstractC1497j != null) {
                if (abstractC1497j.j() && !this.cachedContainerTask.k()) {
                }
            }
            Executor executor = this.executor;
            ConfigStorageClient configStorageClient = this.storageClient;
            Objects.requireNonNull(configStorageClient);
            this.cachedContainerTask = AbstractC0352x4.c(executor, new g(2, configStorageClient));
        } catch (Throwable th) {
            throw th;
        }
        return this.cachedContainerTask;
    }

    public ConfigContainer getBlocking() {
        return getBlocking(DISK_READ_TIMEOUT_IN_SECONDS);
    }

    public synchronized AbstractC1497j getCachedContainerTask() {
        return this.cachedContainerTask;
    }

    public AbstractC1497j put(ConfigContainer configContainer) {
        return put(configContainer, true);
    }

    public ConfigContainer getBlocking(long j) {
        synchronized (this) {
            try {
                AbstractC1497j abstractC1497j = this.cachedContainerTask;
                if (abstractC1497j != null && abstractC1497j.k()) {
                    return (ConfigContainer) this.cachedContainerTask.i();
                }
                try {
                    return (ConfigContainer) await(get(), j, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e6) {
                    Log.d(FirebaseRemoteConfig.TAG, "Reading from storage file failed.", e6);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC1497j put(final ConfigContainer configContainer, final boolean z2) {
        return AbstractC0352x4.c(this.executor, new z(3, this, configContainer)).l(this.executor, new InterfaceC1496i() { // from class: com.google.firebase.remoteconfig.internal.b
            @Override // k3.InterfaceC1496i
            public final AbstractC1497j then(Object obj) {
                AbstractC1497j lambda$put$1;
                lambda$put$1 = ConfigCacheClient.this.lambda$put$1(z2, configContainer, (Void) obj);
                return lambda$put$1;
            }
        });
    }
}

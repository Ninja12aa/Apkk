package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class AFc1gSDK implements Runnable {
    final ExecutorService AFInAppEventParameterName;
    public Executor valueOf = Executors.newSingleThreadExecutor();
    private Timer afRDLog = new Timer(true);
    public final List<AFc1hSDK> AFInAppEventType = new CopyOnWriteArrayList();
    final Set<AFc1fSDK> AFKeystoreWrapper = new CopyOnWriteArraySet();
    final Set<AFc1fSDK> values = Collections.newSetFromMap(new ConcurrentHashMap());
    final NavigableSet<AFc1eSDK<?>> afInfoLog = new ConcurrentSkipListSet();
    final NavigableSet<AFc1eSDK<?>> AFLogger = new ConcurrentSkipListSet();
    final List<AFc1eSDK<?>> afDebugLog = new ArrayList();
    final Set<AFc1eSDK<?>> afErrorLog = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: com.appsflyer.internal.AFc1gSDK$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        private /* synthetic */ AFc1eSDK AFInAppEventType;

        public AnonymousClass1(AFc1eSDK aFc1eSDK) {
            this.AFInAppEventType = aFc1eSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean add;
            synchronized (AFc1gSDK.this.afInfoLog) {
                try {
                    if (AFc1gSDK.this.afErrorLog.contains(this.AFInAppEventType)) {
                        StringBuilder sb2 = new StringBuilder("QUEUE: tried to add already running task: ");
                        sb2.append(this.AFInAppEventType);
                        AFLogger.afDebugLog(sb2.toString());
                        return;
                    }
                    if (!AFc1gSDK.this.afInfoLog.contains(this.AFInAppEventType) && !AFc1gSDK.this.AFLogger.contains(this.AFInAppEventType)) {
                        AFc1gSDK.AFInAppEventType(AFc1gSDK.this, this.AFInAppEventType);
                        if (AFc1gSDK.this.AFInAppEventParameterName(this.AFInAppEventType)) {
                            add = AFc1gSDK.this.afInfoLog.add(this.AFInAppEventType);
                        } else {
                            add = AFc1gSDK.this.AFLogger.add(this.AFInAppEventType);
                            if (add) {
                                StringBuilder sb3 = new StringBuilder("QUEUE: new task was blocked: ");
                                sb3.append(this.AFInAppEventType);
                                AFLogger.afDebugLog(sb3.toString());
                                this.AFInAppEventType.values();
                            }
                        }
                        if (add) {
                            AFc1gSDK aFc1gSDK = AFc1gSDK.this;
                            aFc1gSDK.afInfoLog.addAll(aFc1gSDK.afDebugLog);
                            AFc1gSDK.this.afDebugLog.clear();
                        } else {
                            StringBuilder sb4 = new StringBuilder("QUEUE: task not added, it's already in the queue: ");
                            sb4.append(this.AFInAppEventType);
                            AFLogger.afDebugLog(sb4.toString());
                        }
                        if (!add) {
                            StringBuilder sb5 = new StringBuilder("QUEUE: tried to add already pending task: ");
                            sb5.append(this.AFInAppEventType);
                            AFLogger.afWarnLog(sb5.toString());
                            return;
                        }
                        AFc1gSDK.this.values.add(this.AFInAppEventType.AFInAppEventParameterName);
                        StringBuilder sb6 = new StringBuilder("QUEUE: new task added: ");
                        sb6.append(this.AFInAppEventType);
                        AFLogger.afDebugLog(sb6.toString());
                        Iterator<AFc1hSDK> it = AFc1gSDK.this.AFInAppEventType.iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        AFc1gSDK aFc1gSDK2 = AFc1gSDK.this;
                        aFc1gSDK2.AFInAppEventParameterName.submit(aFc1gSDK2);
                        AFc1gSDK.valueOf(AFc1gSDK.this);
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder("QUEUE: tried to add already scheduled task: ");
                    sb7.append(this.AFInAppEventType);
                    AFLogger.afDebugLog(sb7.toString());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public AFc1gSDK(ExecutorService executorService) {
        this.AFInAppEventParameterName = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean AFInAppEventParameterName(AFc1eSDK<?> aFc1eSDK) {
        return this.AFKeystoreWrapper.containsAll(aFc1eSDK.values);
    }

    static /* synthetic */ void AFInAppEventType(AFc1gSDK aFc1gSDK, AFc1eSDK aFc1eSDK) {
        for (AFc1fSDK aFc1fSDK : aFc1eSDK.AFInAppEventType) {
            if (aFc1gSDK.values.contains(aFc1fSDK)) {
                aFc1eSDK.values.add(aFc1fSDK);
            }
        }
    }

    static /* synthetic */ void valueOf(AFc1gSDK aFc1gSDK) {
        NavigableSet<AFc1eSDK<?>> navigableSet;
        synchronized (aFc1gSDK.afInfoLog) {
            try {
                for (int size = (aFc1gSDK.afInfoLog.size() + aFc1gSDK.AFLogger.size()) - 40; size > 0; size--) {
                    boolean z10 = !aFc1gSDK.AFLogger.isEmpty();
                    boolean z11 = !aFc1gSDK.afInfoLog.isEmpty();
                    if (z11 && z10) {
                        navigableSet = aFc1gSDK.afInfoLog.first().compareTo(aFc1gSDK.AFLogger.first()) > 0 ? aFc1gSDK.afInfoLog : aFc1gSDK.AFLogger;
                    } else if (z11) {
                        navigableSet = aFc1gSDK.afInfoLog;
                    } else if (z10) {
                        navigableSet = aFc1gSDK.AFLogger;
                    }
                    aFc1gSDK.values(navigableSet);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* synthetic */ void values(AFc1gSDK aFc1gSDK) {
        synchronized (aFc1gSDK.afInfoLog) {
            try {
                Iterator<AFc1eSDK<?>> it = aFc1gSDK.AFLogger.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    AFc1eSDK<?> next = it.next();
                    if (aFc1gSDK.AFInAppEventParameterName(next)) {
                        it.remove();
                        aFc1gSDK.afInfoLog.add(next);
                        z10 = true;
                    }
                }
                if (z10) {
                    aFc1gSDK.AFInAppEventParameterName.submit(aFc1gSDK);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Runnable runnable;
        synchronized (this.afInfoLog) {
            try {
                final AFc1eSDK<?> pollFirst = this.afInfoLog.pollFirst();
                if (pollFirst == null) {
                    return;
                }
                this.afErrorLog.add(pollFirst);
                long AFInAppEventParameterName = pollFirst.AFInAppEventParameterName();
                AFc1dSDK aFc1dSDK = new AFc1dSDK(Thread.currentThread());
                if (AFInAppEventParameterName > 0) {
                    this.afRDLog.schedule(aFc1dSDK, AFInAppEventParameterName);
                }
                this.valueOf.execute(new Runnable() { // from class: com.appsflyer.internal.AFc1gSDK.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<AFc1hSDK> it = AFc1gSDK.this.AFInAppEventType.iterator();
                        while (it.hasNext()) {
                            it.next().values(pollFirst);
                        }
                    }
                });
                if (!this.afInfoLog.isEmpty()) {
                    this.AFInAppEventParameterName.submit(this);
                }
                try {
                    AFLogger.afDebugLog("QUEUE: starting task execution: ".concat(String.valueOf(pollFirst)));
                    final AFc1lSDK call = pollFirst.call();
                    aFc1dSDK.cancel();
                    this.valueOf.execute(new Runnable() { // from class: com.appsflyer.internal.AFc1gSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(call);
                            AFLogger.afDebugLog(sb2.toString());
                            AFc1gSDK.this.afErrorLog.remove(pollFirst);
                            Iterator<AFc1hSDK> it = AFc1gSDK.this.AFInAppEventType.iterator();
                            while (it.hasNext()) {
                                it.next().AFInAppEventType(pollFirst, call);
                            }
                            if (call == AFc1lSDK.SUCCESS || !pollFirst.valueOf()) {
                                AFc1gSDK.this.AFKeystoreWrapper.add(pollFirst.AFInAppEventParameterName);
                                AFc1gSDK.values(AFc1gSDK.this);
                                return;
                            }
                            synchronized (AFc1gSDK.this.afInfoLog) {
                                try {
                                    AFc1gSDK.this.afDebugLog.add(pollFirst);
                                    Iterator<AFc1hSDK> it2 = AFc1gSDK.this.AFInAppEventType.iterator();
                                    while (it2.hasNext()) {
                                        it2.next();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                } catch (InterruptedIOException | InterruptedException unused) {
                    AFLogger.afDebugLog("QUEUE: task was interrupted: ".concat(String.valueOf(pollFirst)));
                    final AFc1lSDK aFc1lSDK = AFc1lSDK.TIMEOUT;
                    pollFirst.AFKeystoreWrapper = aFc1lSDK;
                    executor = this.valueOf;
                    runnable = new Runnable() { // from class: com.appsflyer.internal.AFc1gSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(aFc1lSDK);
                            AFLogger.afDebugLog(sb2.toString());
                            AFc1gSDK.this.afErrorLog.remove(pollFirst);
                            Iterator<AFc1hSDK> it = AFc1gSDK.this.AFInAppEventType.iterator();
                            while (it.hasNext()) {
                                it.next().AFInAppEventType(pollFirst, aFc1lSDK);
                            }
                            if (aFc1lSDK == AFc1lSDK.SUCCESS || !pollFirst.valueOf()) {
                                AFc1gSDK.this.AFKeystoreWrapper.add(pollFirst.AFInAppEventParameterName);
                                AFc1gSDK.values(AFc1gSDK.this);
                                return;
                            }
                            synchronized (AFc1gSDK.this.afInfoLog) {
                                try {
                                    AFc1gSDK.this.afDebugLog.add(pollFirst);
                                    Iterator<AFc1hSDK> it2 = AFc1gSDK.this.AFInAppEventType.iterator();
                                    while (it2.hasNext()) {
                                        it2.next();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    executor.execute(runnable);
                } catch (Throwable unused2) {
                    aFc1dSDK.cancel();
                    final AFc1lSDK aFc1lSDK2 = AFc1lSDK.FAILURE;
                    executor = this.valueOf;
                    runnable = new Runnable() { // from class: com.appsflyer.internal.AFc1gSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = new StringBuilder("QUEUE: execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(aFc1lSDK2);
                            AFLogger.afDebugLog(sb2.toString());
                            AFc1gSDK.this.afErrorLog.remove(pollFirst);
                            Iterator<AFc1hSDK> it = AFc1gSDK.this.AFInAppEventType.iterator();
                            while (it.hasNext()) {
                                it.next().AFInAppEventType(pollFirst, aFc1lSDK2);
                            }
                            if (aFc1lSDK2 == AFc1lSDK.SUCCESS || !pollFirst.valueOf()) {
                                AFc1gSDK.this.AFKeystoreWrapper.add(pollFirst.AFInAppEventParameterName);
                                AFc1gSDK.values(AFc1gSDK.this);
                                return;
                            }
                            synchronized (AFc1gSDK.this.afInfoLog) {
                                try {
                                    AFc1gSDK.this.afDebugLog.add(pollFirst);
                                    Iterator<AFc1hSDK> it2 = AFc1gSDK.this.AFInAppEventType.iterator();
                                    while (it2.hasNext()) {
                                        it2.next();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    executor.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void values(NavigableSet<AFc1eSDK<?>> navigableSet) {
        AFc1eSDK<?> pollFirst = navigableSet.pollFirst();
        this.AFKeystoreWrapper.add(pollFirst.AFInAppEventParameterName);
        Iterator<AFc1hSDK> it = this.AFInAppEventType.iterator();
        while (it.hasNext()) {
            it.next().AFInAppEventParameterName(pollFirst);
        }
    }
}

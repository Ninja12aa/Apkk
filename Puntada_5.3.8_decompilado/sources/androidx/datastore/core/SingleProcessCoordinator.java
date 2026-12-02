package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class SingleProcessCoordinator implements InterProcessCoordinator {
    private final String filePath;
    private final Mutex mutex;
    private final Flow updateNotifications;
    private final AtomicInt version;

    public SingleProcessCoordinator(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.version = new AtomicInt(0);
        this.updateNotifications = FlowKt.flow(new SingleProcessCoordinator$updateNotifications$1(null));
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Flow getUpdateNotifications() {
        return this.updateNotifications;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object lock(Function1 function1, Continuation continuation) {
        SingleProcessCoordinator$lock$1 singleProcessCoordinator$lock$1;
        Object coroutine_suspended;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object invoke;
        try {
            if (continuation instanceof SingleProcessCoordinator$lock$1) {
                singleProcessCoordinator$lock$1 = (SingleProcessCoordinator$lock$1) continuation;
                int i2 = singleProcessCoordinator$lock$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessCoordinator$lock$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = singleProcessCoordinator$lock$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = singleProcessCoordinator$lock$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = this.mutex;
                        singleProcessCoordinator$lock$1.L$0 = function1;
                        singleProcessCoordinator$lock$1.L$1 = mutex;
                        singleProcessCoordinator$lock$1.label = 1;
                        if (mutex.lock(null, singleProcessCoordinator$lock$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex2 = (Mutex) singleProcessCoordinator$lock$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                mutex2.unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.unlock(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) singleProcessCoordinator$lock$1.L$1;
                        Function1 function12 = (Function1) singleProcessCoordinator$lock$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutex = mutex3;
                        function1 = function12;
                    }
                    singleProcessCoordinator$lock$1.L$0 = mutex;
                    singleProcessCoordinator$lock$1.L$1 = null;
                    singleProcessCoordinator$lock$1.label = 2;
                    invoke = function1.invoke(singleProcessCoordinator$lock$1);
                    if (invoke != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Mutex mutex4 = mutex;
                    obj = invoke;
                    mutex2 = mutex4;
                    mutex2.unlock(null);
                    return obj;
                }
            }
            singleProcessCoordinator$lock$1.L$0 = mutex;
            singleProcessCoordinator$lock$1.L$1 = null;
            singleProcessCoordinator$lock$1.label = 2;
            invoke = function1.invoke(singleProcessCoordinator$lock$1);
            if (invoke != coroutine_suspended) {
            }
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
        singleProcessCoordinator$lock$1 = new SingleProcessCoordinator$lock$1(this, continuation);
        Object obj2 = singleProcessCoordinator$lock$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessCoordinator$lock$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object tryLock(Function2 function2, Continuation continuation) {
        SingleProcessCoordinator$tryLock$1 singleProcessCoordinator$tryLock$1;
        int i;
        Mutex mutex;
        Throwable th;
        boolean z;
        if (continuation instanceof SingleProcessCoordinator$tryLock$1) {
            singleProcessCoordinator$tryLock$1 = (SingleProcessCoordinator$tryLock$1) continuation;
            int i2 = singleProcessCoordinator$tryLock$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessCoordinator$tryLock$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessCoordinator$tryLock$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessCoordinator$tryLock$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex2 = this.mutex;
                    boolean tryLock = mutex2.tryLock(null);
                    try {
                        Boolean boxBoolean = Boxing.boxBoolean(tryLock);
                        singleProcessCoordinator$tryLock$1.L$0 = mutex2;
                        singleProcessCoordinator$tryLock$1.Z$0 = tryLock;
                        singleProcessCoordinator$tryLock$1.label = 1;
                        Object invoke = function2.invoke(boxBoolean, singleProcessCoordinator$tryLock$1);
                        if (invoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = mutex2;
                        obj = invoke;
                        z = tryLock;
                    } catch (Throwable th2) {
                        mutex = mutex2;
                        th = th2;
                        z = tryLock;
                        if (z) {
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = singleProcessCoordinator$tryLock$1.Z$0;
                    mutex = (Mutex) singleProcessCoordinator$tryLock$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                            mutex.unlock(null);
                        }
                        throw th;
                    }
                }
                if (z) {
                    mutex.unlock(null);
                }
                return obj;
            }
        }
        singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, continuation);
        Object obj2 = singleProcessCoordinator$tryLock$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessCoordinator$tryLock$1.label;
        if (i != 0) {
        }
        if (z) {
        }
        return obj2;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object getVersion(Continuation continuation) {
        return Boxing.boxInt(this.version.get());
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object incrementAndGetVersion(Continuation continuation) {
        return Boxing.boxInt(this.version.incrementAndGet());
    }
}

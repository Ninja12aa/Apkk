package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class SingleProcessDataStore$readAndInit$api$1 implements InitializerApi {
    final /* synthetic */ Ref$ObjectRef $initData;
    final /* synthetic */ Ref$BooleanRef $initializationComplete;
    final /* synthetic */ Mutex $updateLock;
    final /* synthetic */ SingleProcessDataStore this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleProcessDataStore$readAndInit$api$1(Mutex mutex, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, SingleProcessDataStore singleProcessDataStore) {
        this.$updateLock = mutex;
        this.$initializationComplete = ref$BooleanRef;
        this.$initData = ref$ObjectRef;
        this.this$0 = singleProcessDataStore;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0091, code lost:
    
        if (r10.lock(null, r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:27:0x0052, B:28:0x00b0, B:30:0x00b8), top: B:26:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:40:0x0094, B:42:0x0098, B:45:0x00d6, B:46:0x00dd), top: B:39:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6 A[Catch: all -> 0x00d3, TRY_ENTER, TryCatch #0 {all -> 0x00d3, blocks: (B:40:0x0094, B:42:0x0098, B:45:0x00d6, B:46:0x00dd), top: B:39:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // androidx.datastore.core.InitializerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateData(Function2 function2, Continuation continuation) {
        SingleProcessDataStore$readAndInit$api$1$updateData$1 singleProcessDataStore$readAndInit$api$1$updateData$1;
        int i;
        Mutex mutex;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        SingleProcessDataStore singleProcessDataStore;
        Mutex mutex2;
        Mutex mutex3;
        Ref$ObjectRef ref$ObjectRef2;
        Object obj;
        try {
            if (continuation instanceof SingleProcessDataStore$readAndInit$api$1$updateData$1) {
                singleProcessDataStore$readAndInit$api$1$updateData$1 = (SingleProcessDataStore$readAndInit$api$1$updateData$1) continuation;
                int i2 = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = singleProcessDataStore$readAndInit$api$1$updateData$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        mutex = this.$updateLock;
                        ref$BooleanRef = this.$initializationComplete;
                        ref$ObjectRef = this.$initData;
                        singleProcessDataStore = this.this$0;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = function2;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = mutex;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = ref$BooleanRef;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = ref$ObjectRef;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = singleProcessDataStore;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                                ref$ObjectRef2 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                                mutex2 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    ref$ObjectRef2.element = obj;
                                    Object obj3 = ref$ObjectRef2.element;
                                    mutex2.unlock(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    mutex2.unlock(null);
                                    throw th;
                                }
                            }
                            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                            ref$ObjectRef2 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                            mutex3 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                if (Intrinsics.areEqual(obj2, ref$ObjectRef2.element)) {
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = mutex3;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = ref$ObjectRef2;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = obj2;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 3;
                                    if (singleProcessDataStore.writeData$datastore_core(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) != coroutine_suspended) {
                                        obj = obj2;
                                        mutex2 = mutex3;
                                        ref$ObjectRef2.element = obj;
                                        Object obj32 = ref$ObjectRef2.element;
                                        mutex2.unlock(null);
                                        return obj32;
                                    }
                                    return coroutine_suspended;
                                }
                                mutex2 = mutex3;
                                Object obj322 = ref$ObjectRef2.element;
                                mutex2.unlock(null);
                                return obj322;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2 = mutex3;
                                mutex2.unlock(null);
                                throw th;
                            }
                        }
                        singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.L$4;
                        Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                        Mutex mutex4 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                        Function2 function22 = (Function2) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        ref$ObjectRef = ref$ObjectRef3;
                        function2 = function22;
                        mutex = mutex4;
                    }
                    if (!ref$BooleanRef.element) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ref$ObjectRef.element;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = mutex;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = ref$ObjectRef;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = singleProcessDataStore;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = null;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = null;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 2;
                    Object invoke = function2.invoke(obj4, singleProcessDataStore$readAndInit$api$1$updateData$1);
                    if (invoke != coroutine_suspended) {
                        mutex3 = mutex;
                        obj2 = invoke;
                        ref$ObjectRef2 = ref$ObjectRef;
                        if (Intrinsics.areEqual(obj2, ref$ObjectRef2.element)) {
                        }
                    }
                    return coroutine_suspended;
                }
            }
            if (!ref$BooleanRef.element) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
        singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, continuation);
        Object obj22 = singleProcessDataStore$readAndInit$api$1$updateData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
        if (i != 0) {
        }
    }
}

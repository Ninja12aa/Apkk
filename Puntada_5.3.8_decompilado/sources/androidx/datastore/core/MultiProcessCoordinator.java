package androidx.datastore.core;

import androidx.datastore.core.SharedCounter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class MultiProcessCoordinator implements InterProcessCoordinator {
    public static final Companion Companion = new Companion(null);
    private static final String DEADLOCK_ERROR_MESSAGE = "Resource deadlock would occur";
    private static final long INITIAL_WAIT_MILLIS = 10;
    private static final long MAX_WAIT_MILLIS = 60000;
    private final String LOCK_ERROR_MESSAGE;
    private final String LOCK_SUFFIX;
    private final String VERSION_SUFFIX;
    private final CoroutineContext context;
    private final File file;
    private final Mutex inMemoryMutex;
    private final Lazy lazySharedCounter;
    private final Lazy lockFile$delegate;
    private final Flow updateNotifications;

    public MultiProcessCoordinator(CoroutineContext context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        this.context = context;
        this.file = file;
        this.updateNotifications = MulticastFileObserver.Companion.observe(file);
        this.LOCK_SUFFIX = ".lock";
        this.VERSION_SUFFIX = ".version";
        this.LOCK_ERROR_MESSAGE = "fcntl failed: EAGAIN";
        this.inMemoryMutex = MutexKt.Mutex$default(false, 1, null);
        this.lockFile$delegate = LazyKt.lazy(new Function0() { // from class: androidx.datastore.core.MultiProcessCoordinator$lockFile$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                String str;
                File fileWithSuffix;
                MultiProcessCoordinator multiProcessCoordinator = MultiProcessCoordinator.this;
                str = multiProcessCoordinator.LOCK_SUFFIX;
                fileWithSuffix = multiProcessCoordinator.fileWithSuffix(str);
                MultiProcessCoordinator.this.createIfNotExists(fileWithSuffix);
                return fileWithSuffix;
            }
        });
        this.lazySharedCounter = LazyKt.lazy(new Function0() { // from class: androidx.datastore.core.MultiProcessCoordinator$lazySharedCounter$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final SharedCounter invoke() {
                SharedCounter.Factory factory = SharedCounter.Factory;
                factory.loadLib();
                final MultiProcessCoordinator multiProcessCoordinator = MultiProcessCoordinator.this;
                return factory.create$datastore_core_release(new Function0() { // from class: androidx.datastore.core.MultiProcessCoordinator$lazySharedCounter$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final File invoke() {
                        String str;
                        File fileWithSuffix;
                        MultiProcessCoordinator multiProcessCoordinator2 = MultiProcessCoordinator.this;
                        str = multiProcessCoordinator2.VERSION_SUFFIX;
                        fileWithSuffix = multiProcessCoordinator2.fileWithSuffix(str);
                        MultiProcessCoordinator.this.createIfNotExists(fileWithSuffix);
                        return fileWithSuffix;
                    }
                });
            }
        });
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Flow getUpdateNotifications() {
        return this.updateNotifications;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bf, blocks: (B:16:0x00bb, B:30:0x00d9, B:31:0x00dc), top: B:7:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #7 {all -> 0x00bf, blocks: (B:16:0x00bb, B:30:0x00d9, B:31:0x00dc), top: B:7:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable, java.lang.Object] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object lock(Function1 function1, Continuation continuation) {
        MultiProcessCoordinator$lock$1 multiProcessCoordinator$lock$1;
        ?? r10;
        ?? coroutine_suspended;
        int i;
        MultiProcessCoordinator multiProcessCoordinator;
        Throwable th;
        Object exclusiveFileLockWithRetryIfDeadlock;
        Function1 function12;
        java.io.Closeable closeable;
        Mutex mutex;
        Object obj;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        java.io.Closeable closeable2;
        Object obj2;
        Mutex mutex2;
        try {
            try {
                try {
                    if (continuation instanceof MultiProcessCoordinator$lock$1) {
                        multiProcessCoordinator$lock$1 = (MultiProcessCoordinator$lock$1) continuation;
                        int i2 = multiProcessCoordinator$lock$1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            multiProcessCoordinator$lock$1.label = i2 - Integer.MIN_VALUE;
                            r10 = multiProcessCoordinator$lock$1.result;
                            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = multiProcessCoordinator$lock$1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(r10);
                                Mutex mutex3 = this.inMemoryMutex;
                                multiProcessCoordinator$lock$1.L$0 = this;
                                multiProcessCoordinator$lock$1.L$1 = function1;
                                multiProcessCoordinator$lock$1.L$2 = mutex3;
                                multiProcessCoordinator$lock$1.label = 1;
                                if (mutex3.lock(null, multiProcessCoordinator$lock$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                multiProcessCoordinator = this;
                                r10 = mutex3;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        fileLock = (FileLock) multiProcessCoordinator$lock$1.L$2;
                                        closeable2 = (java.io.Closeable) multiProcessCoordinator$lock$1.L$1;
                                        mutex2 = (Mutex) multiProcessCoordinator$lock$1.L$0;
                                        try {
                                            ResultKt.throwOnFailure(r10);
                                            obj2 = r10;
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                kotlin.io.CloseableKt.closeFinally(closeable2, null);
                                                mutex2.unlock(null);
                                                return obj2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r10 = mutex2;
                                                r10.unlock(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (java.io.Closeable) multiProcessCoordinator$lock$1.L$2;
                                    mutex = (Mutex) multiProcessCoordinator$lock$1.L$1;
                                    function12 = (Function1) multiProcessCoordinator$lock$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r10);
                                        obj = r10;
                                        fileLock2 = (FileLock) obj;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileLock = null;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                    try {
                                        multiProcessCoordinator$lock$1.L$0 = mutex;
                                        multiProcessCoordinator$lock$1.L$1 = closeable;
                                        multiProcessCoordinator$lock$1.L$2 = fileLock2;
                                        multiProcessCoordinator$lock$1.label = 3;
                                        invoke = function12.invoke(multiProcessCoordinator$lock$1);
                                        if (invoke != coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        closeable2 = closeable;
                                        fileLock = fileLock2;
                                        obj2 = invoke;
                                        mutex2 = mutex;
                                        if (fileLock != null) {
                                        }
                                        kotlin.io.CloseableKt.closeFinally(closeable2, null);
                                        mutex2.unlock(null);
                                        return obj2;
                                    } catch (Throwable th5) {
                                        fileLock = fileLock2;
                                        th = th5;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                }
                                Mutex mutex4 = (Mutex) multiProcessCoordinator$lock$1.L$2;
                                Function1 function13 = (Function1) multiProcessCoordinator$lock$1.L$1;
                                multiProcessCoordinator = (MultiProcessCoordinator) multiProcessCoordinator$lock$1.L$0;
                                ResultKt.throwOnFailure(r10);
                                r10 = mutex4;
                                function1 = function13;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(multiProcessCoordinator.getLockFile());
                            Companion companion = Companion;
                            multiProcessCoordinator$lock$1.L$0 = function1;
                            multiProcessCoordinator$lock$1.L$1 = r10;
                            multiProcessCoordinator$lock$1.L$2 = fileOutputStream;
                            multiProcessCoordinator$lock$1.label = 2;
                            exclusiveFileLockWithRetryIfDeadlock = companion.getExclusiveFileLockWithRetryIfDeadlock(fileOutputStream, multiProcessCoordinator$lock$1);
                            if (exclusiveFileLockWithRetryIfDeadlock != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function12 = function1;
                            closeable = fileOutputStream;
                            mutex = r10;
                            obj = exclusiveFileLockWithRetryIfDeadlock;
                            fileLock2 = (FileLock) obj;
                            multiProcessCoordinator$lock$1.L$0 = mutex;
                            multiProcessCoordinator$lock$1.L$1 = closeable;
                            multiProcessCoordinator$lock$1.L$2 = fileLock2;
                            multiProcessCoordinator$lock$1.label = 3;
                            invoke = function12.invoke(multiProcessCoordinator$lock$1);
                            if (invoke != coroutine_suspended) {
                            }
                        }
                    }
                    Companion companion2 = Companion;
                    multiProcessCoordinator$lock$1.L$0 = function1;
                    multiProcessCoordinator$lock$1.L$1 = r10;
                    multiProcessCoordinator$lock$1.L$2 = fileOutputStream;
                    multiProcessCoordinator$lock$1.label = 2;
                    exclusiveFileLockWithRetryIfDeadlock = companion2.getExclusiveFileLockWithRetryIfDeadlock(fileOutputStream, multiProcessCoordinator$lock$1);
                    if (exclusiveFileLockWithRetryIfDeadlock != coroutine_suspended) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(multiProcessCoordinator.getLockFile());
            } catch (Throwable th7) {
                th = th7;
                r10.unlock(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th8) {
            r10 = multiProcessCoordinator$lock$1;
            try {
                throw th8;
            } catch (Throwable th9) {
                kotlin.io.CloseableKt.closeFinally(coroutine_suspended, th8);
                throw th9;
            }
        }
        multiProcessCoordinator$lock$1 = new MultiProcessCoordinator$lock$1(this, continuation);
        r10 = multiProcessCoordinator$lock$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = multiProcessCoordinator$lock$1.label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e4 A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00e8, blocks: (B:15:0x00e4, B:24:0x00fd, B:25:0x0100), top: B:7:0x0029, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fd A[Catch: all -> 0x00e8, TRY_ENTER, TryCatch #6 {all -> 0x00e8, blocks: (B:15:0x00e4, B:24:0x00fd, B:25:0x0100), top: B:7:0x0029, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.datastore.core.MultiProcessCoordinator$tryLock$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Closeable, int] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object tryLock(Function2 function2, Continuation continuation) {
        ?? r3;
        ?? r5;
        String message;
        FileLock fileLock;
        FileLock fileLock2;
        Mutex mutex;
        boolean z;
        java.io.Closeable closeable;
        Mutex mutex2;
        boolean z2;
        Function2 function22 = function2;
        try {
            try {
                if (continuation instanceof MultiProcessCoordinator$tryLock$1) {
                    MultiProcessCoordinator$tryLock$1 multiProcessCoordinator$tryLock$1 = (MultiProcessCoordinator$tryLock$1) continuation;
                    int i = multiProcessCoordinator$tryLock$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        multiProcessCoordinator$tryLock$1.label = i - Integer.MIN_VALUE;
                        r3 = multiProcessCoordinator$tryLock$1;
                        Object obj = r3.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        r5 = r3.label;
                        if (r5 == 0) {
                            if (r5 == 1) {
                                z2 = r3.Z$0;
                                mutex2 = (Mutex) r3.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (z2) {
                                    mutex2.unlock(null);
                                }
                                return obj;
                            }
                            if (r5 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z = r3.Z$0;
                            fileLock2 = (FileLock) r3.L$2;
                            closeable = (java.io.Closeable) r3.L$1;
                            mutex = (Mutex) r3.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                if (fileLock2 != null) {
                                    fileLock2.release();
                                }
                                kotlin.io.CloseableKt.closeFinally(closeable, null);
                                if (z) {
                                    mutex.unlock(null);
                                }
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                if (fileLock2 != null) {
                                }
                                throw th;
                            }
                        }
                        ResultKt.throwOnFailure(obj);
                        Mutex mutex3 = this.inMemoryMutex;
                        boolean tryLock = mutex3.tryLock(null);
                        try {
                            if (!tryLock) {
                                Boolean boxBoolean = Boxing.boxBoolean(false);
                                r3.L$0 = mutex3;
                                r3.Z$0 = tryLock;
                                r3.label = 1;
                                obj = function22.invoke(boxBoolean, r3);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex2 = mutex3;
                                z2 = tryLock ? 1 : 0;
                                if (z2) {
                                }
                                return obj;
                            }
                            FileInputStream fileInputStream = new FileInputStream(getLockFile());
                            try {
                                try {
                                    fileLock = fileInputStream.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileLock2 = null;
                                    if (fileLock2 != null) {
                                        fileLock2.release();
                                    }
                                    throw th;
                                }
                            } catch (IOException e) {
                                String message2 = e.getMessage();
                                if ((message2 == null || !StringsKt.startsWith$default(message2, this.LOCK_ERROR_MESSAGE, false, 2, (Object) null)) && ((message = e.getMessage()) == null || !StringsKt.startsWith$default(message, DEADLOCK_ERROR_MESSAGE, false, 2, (Object) null))) {
                                    throw e;
                                }
                                fileLock = null;
                            }
                            try {
                                Boolean boxBoolean2 = Boxing.boxBoolean(fileLock != null);
                                r3.L$0 = mutex3;
                                r3.L$1 = fileInputStream;
                                r3.L$2 = fileLock;
                                r3.Z$0 = tryLock;
                                r3.label = 2;
                                obj = function22.invoke(boxBoolean2, r3);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex = mutex3;
                                z = tryLock ? 1 : 0;
                                closeable = fileInputStream;
                                fileLock2 = fileLock;
                                if (fileLock2 != null) {
                                }
                                kotlin.io.CloseableKt.closeFinally(closeable, null);
                                if (z) {
                                }
                                return obj;
                            } catch (Throwable th3) {
                                th = th3;
                                fileLock2 = fileLock;
                                if (fileLock2 != null) {
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r3 = mutex3;
                            function22 = tryLock ? 1 : 0;
                            if (function22 != null) {
                            }
                            throw th;
                        }
                    }
                }
                if (r5 == 0) {
                }
            } finally {
            }
        } catch (Throwable th5) {
            th = th5;
            if (function22 != null) {
                r3.unlock(null);
            }
            throw th;
        }
        r3 = new MultiProcessCoordinator$tryLock$1(this, continuation);
        Object obj2 = r3.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r5 = r3.label;
    }

    private final File getLockFile() {
        return (File) this.lockFile$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedCounter getSharedCounter() {
        return (SharedCounter) this.lazySharedCounter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File fileWithSuffix(String str) {
        return new File(this.file.getAbsolutePath() + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createIfNotExists(File file) {
        createParentDirectories(file);
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    private final void createParentDirectories(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object getVersion(Continuation continuation) {
        if (this.lazySharedCounter.isInitialized()) {
            return Boxing.boxInt(getSharedCounter().getValue());
        }
        return BuildersKt.withContext(this.context, new MultiProcessCoordinator$getVersion$$inlined$withLazyCounter$1(this, null), continuation);
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object incrementAndGetVersion(Continuation continuation) {
        if (this.lazySharedCounter.isInitialized()) {
            return Boxing.boxInt(getSharedCounter().incrementAndGetValue());
        }
        return BuildersKt.withContext(this.context, new MultiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$1(this, null), continuation);
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007a -> B:10:0x007d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getExclusiveFileLockWithRetryIfDeadlock(FileOutputStream fileOutputStream, Continuation continuation) {
            MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1;
            int i;
            long j;
            if (continuation instanceof MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) {
                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 = (MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) continuation;
                int i2 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label;
                    if (i == 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.J$0;
                        fileOutputStream = (FileOutputStream) multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        j *= 2;
                        if (j > MultiProcessCoordinator.MAX_WAIT_MILLIS) {
                            try {
                            } catch (IOException e) {
                                String message = e.getMessage();
                                if (message == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) MultiProcessCoordinator.DEADLOCK_ERROR_MESSAGE, false, 2, (Object) null)) {
                                    throw e;
                                }
                                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.L$0 = fileOutputStream;
                                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.J$0 = j;
                                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label = 1;
                                if (DelayKt.delay(j, multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            FileLock lock = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                            Intrinsics.checkNotNullExpressionValue(lock, "lockFileStream.getChanne…LUE, /* shared= */ false)");
                            return lock;
                        }
                        FileLock lock2 = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                        Intrinsics.checkNotNullExpressionValue(lock2, "lockFileStream.getChanne…LUE, /* shared= */ false)");
                        return lock2;
                    }
                    ResultKt.throwOnFailure(obj);
                    j = MultiProcessCoordinator.INITIAL_WAIT_MILLIS;
                    if (j > MultiProcessCoordinator.MAX_WAIT_MILLIS) {
                    }
                }
            }
            multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 = new MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1(this, continuation);
            Object obj2 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label;
            if (i == 0) {
            }
        }
    }
}

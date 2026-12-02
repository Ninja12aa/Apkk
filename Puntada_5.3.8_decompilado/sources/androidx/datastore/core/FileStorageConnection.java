package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class FileStorageConnection implements StorageConnection {
    private final AtomicBoolean closed;
    private final InterProcessCoordinator coordinator;
    private final File file;
    private final Function0 onClose;
    private final Serializer serializer;
    private final Mutex transactionMutex;

    public FileStorageConnection(File file, Serializer serializer, InterProcessCoordinator coordinator, Function0 onClose) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.file = file;
        this.serializer = serializer;
        this.coordinator = coordinator;
        this.onClose = onClose;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // androidx.datastore.core.StorageConnection
    public InterProcessCoordinator getCoordinator() {
        return this.coordinator;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(6:34|35|36|38|39|(1:41)(1:42))|13|14|15|(2:(1:18)|19)(1:21)))|7|(0)(0)|13|14|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:21:0x007b, B:31:0x0089, B:28:0x008c, B:27:0x0084), top: B:7:0x0022, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.FileStorageConnection$readScope$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readScope(Function3 function3, Continuation continuation) {
        ?? r0;
        int i;
        Closeable closeable;
        Throwable th;
        FileStorageConnection fileStorageConnection;
        boolean z;
        try {
            if (continuation instanceof FileStorageConnection$readScope$1) {
                FileStorageConnection$readScope$1 fileStorageConnection$readScope$1 = (FileStorageConnection$readScope$1) continuation;
                int i2 = fileStorageConnection$readScope$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    fileStorageConnection$readScope$1.label = i2 - Integer.MIN_VALUE;
                    r0 = fileStorageConnection$readScope$1;
                    Object obj = r0.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = r0.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        checkNotClosed();
                        boolean tryLock$default = Mutex.DefaultImpls.tryLock$default(this.transactionMutex, null, 1, null);
                        try {
                            FileReadScope fileReadScope = new FileReadScope(this.file, this.serializer);
                            try {
                                Boolean boxBoolean = Boxing.boxBoolean(tryLock$default);
                                r0.L$0 = this;
                                r0.L$1 = fileReadScope;
                                r0.Z$0 = tryLock$default;
                                r0.label = 1;
                                Object invoke = function3.invoke(fileReadScope, boxBoolean, r0);
                                if (invoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                fileStorageConnection = this;
                                closeable = fileReadScope;
                                obj = invoke;
                                z = tryLock$default;
                            } catch (Throwable th2) {
                                r0 = this;
                                closeable = fileReadScope;
                                th = th2;
                                function3 = tryLock$default;
                                closeable.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            r0 = this;
                            th = th3;
                            function3 = tryLock$default;
                            if (function3 != 0) {
                            }
                            throw th;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        function3 = r0.Z$0;
                        closeable = (Closeable) r0.L$1;
                        r0 = (FileStorageConnection) r0.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            fileStorageConnection = r0;
                            z = function3;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                closeable.close();
                            } catch (Throwable th5) {
                                ExceptionsKt.addSuppressed(th, th5);
                            }
                            throw th;
                        }
                    }
                    closeable.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (z) {
                        Mutex.DefaultImpls.unlock$default(fileStorageConnection.transactionMutex, null, 1, null);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            closeable.close();
            th = null;
            if (th == null) {
            }
        } catch (Throwable th6) {
            th = th6;
            if (function3 != 0) {
                Mutex.DefaultImpls.unlock$default(r0.transactionMutex, null, 1, null);
            }
            throw th;
        }
        r0 = new FileStorageConnection$readScope$1(this, continuation);
        Object obj2 = r0.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r0.label;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(6:(2:3|(10:5|6|7|(1:(1:(8:11|12|13|14|15|16|17|(5:19|(2:24|25)|27|28|29)(1:30))(2:41|42))(1:43))(2:61|(1:63)(1:64))|44|45|46|47|48|(1:50)(6:51|14|15|16|17|(0)(0))))|45|46|47|48|(0)(0))|70|6|7|(0)(0)|44|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f2, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f3, code lost:
    
        r11 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:19:0x00bb, B:21:0x00c1, B:24:0x00ca, B:25:0x00ef, B:27:0x00f5, B:30:0x00fd, B:57:0x010c, B:59:0x0112, B:60:0x0115, B:40:0x0107, B:37:0x010a, B:44:0x007a, B:46:0x0096), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:19:0x00bb, B:21:0x00c1, B:24:0x00ca, B:25:0x00ef, B:27:0x00f5, B:30:0x00fd, B:57:0x010c, B:59:0x0112, B:60:0x0115, B:40:0x0107, B:37:0x010a, B:44:0x007a, B:46:0x0096), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeScope(Function2 function2, Continuation continuation) {
        FileStorageConnection$writeScope$1 fileStorageConnection$writeScope$1;
        Object coroutine_suspended;
        ?? r2;
        File file;
        FileStorageConnection fileStorageConnection;
        Mutex mutex;
        FileWriteScope fileWriteScope;
        Throwable th;
        Closeable closeable;
        File file2;
        FileStorageConnection fileStorageConnection2;
        try {
            try {
                try {
                    if (continuation instanceof FileStorageConnection$writeScope$1) {
                        fileStorageConnection$writeScope$1 = (FileStorageConnection$writeScope$1) continuation;
                        int i = fileStorageConnection$writeScope$1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            fileStorageConnection$writeScope$1.label = i - Integer.MIN_VALUE;
                            Object obj = fileStorageConnection$writeScope$1.result;
                            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            r2 = fileStorageConnection$writeScope$1.label;
                            if (r2 != 0) {
                                ResultKt.throwOnFailure(obj);
                                checkNotClosed();
                                createParentDirectories(this.file);
                                Mutex mutex2 = this.transactionMutex;
                                fileStorageConnection$writeScope$1.L$0 = this;
                                fileStorageConnection$writeScope$1.L$1 = function2;
                                fileStorageConnection$writeScope$1.L$2 = mutex2;
                                fileStorageConnection$writeScope$1.label = 1;
                                if (mutex2.lock(null, fileStorageConnection$writeScope$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                fileStorageConnection = this;
                                mutex = mutex2;
                            } else {
                                if (r2 != 1) {
                                    if (r2 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    closeable = (Closeable) fileStorageConnection$writeScope$1.L$3;
                                    file2 = (File) fileStorageConnection$writeScope$1.L$2;
                                    mutex = (Mutex) fileStorageConnection$writeScope$1.L$1;
                                    fileStorageConnection2 = (FileStorageConnection) fileStorageConnection$writeScope$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        Unit unit = Unit.INSTANCE;
                                        try {
                                            closeable.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists() && !FileMoves_androidKt.atomicMoveTo(file2, fileStorageConnection2.file)) {
                                            throw new IOException("Unable to rename " + file2 + " to " + fileStorageConnection2.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                        Unit unit2 = Unit.INSTANCE;
                                        mutex.unlock(null);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            closeable.close();
                                        } catch (Throwable th4) {
                                            ExceptionsKt.addSuppressed(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                Mutex mutex3 = (Mutex) fileStorageConnection$writeScope$1.L$2;
                                Function2 function22 = (Function2) fileStorageConnection$writeScope$1.L$1;
                                fileStorageConnection = (FileStorageConnection) fileStorageConnection$writeScope$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                mutex = mutex3;
                                function2 = function22;
                            }
                            file = new File(fileStorageConnection.file.getAbsolutePath() + ".tmp");
                            fileWriteScope = new FileWriteScope(file, fileStorageConnection.serializer);
                            fileStorageConnection$writeScope$1.L$0 = fileStorageConnection;
                            fileStorageConnection$writeScope$1.L$1 = mutex;
                            fileStorageConnection$writeScope$1.L$2 = file;
                            fileStorageConnection$writeScope$1.L$3 = fileWriteScope;
                            fileStorageConnection$writeScope$1.label = 2;
                            if (function2.invoke(fileWriteScope, fileStorageConnection$writeScope$1) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            file2 = file;
                            fileStorageConnection2 = fileStorageConnection;
                            closeable = fileWriteScope;
                            Unit unit3 = Unit.INSTANCE;
                            closeable.close();
                            th = null;
                            if (th == null) {
                            }
                        }
                    }
                    fileStorageConnection$writeScope$1.L$0 = fileStorageConnection;
                    fileStorageConnection$writeScope$1.L$1 = mutex;
                    fileStorageConnection$writeScope$1.L$2 = file;
                    fileStorageConnection$writeScope$1.L$3 = fileWriteScope;
                    fileStorageConnection$writeScope$1.label = 2;
                    if (function2.invoke(fileWriteScope, fileStorageConnection$writeScope$1) != coroutine_suspended) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    closeable = fileWriteScope;
                    closeable.close();
                    throw th;
                }
                fileWriteScope = new FileWriteScope(file, fileStorageConnection.serializer);
            } catch (IOException e) {
                e = e;
                if (file.exists()) {
                    file.delete();
                }
                throw e;
            }
            if (r2 != 0) {
            }
            file = new File(fileStorageConnection.file.getAbsolutePath() + ".tmp");
        } catch (Throwable th6) {
            r2.unlock(null);
            throw th6;
        }
        fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuation);
        Object obj2 = fileStorageConnection$writeScope$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = fileStorageConnection$writeScope$1.label;
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    private final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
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
}

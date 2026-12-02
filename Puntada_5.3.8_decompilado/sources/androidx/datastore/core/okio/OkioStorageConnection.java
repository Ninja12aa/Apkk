package androidx.datastore.core.okio;

import androidx.datastore.core.Closeable;
import androidx.datastore.core.InterProcessCoordinator;
import androidx.datastore.core.StorageConnection;
import java.io.IOException;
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
import okio.FileSystem;
import okio.Path;

/* loaded from: classes.dex */
public final class OkioStorageConnection implements StorageConnection {
    private final AtomicBoolean closed;
    private final InterProcessCoordinator coordinator;
    private final FileSystem fileSystem;
    private final Function0 onClose;
    private final Path path;
    private final OkioSerializer serializer;
    private final Mutex transactionMutex;

    public OkioStorageConnection(FileSystem fileSystem, Path path, OkioSerializer serializer, InterProcessCoordinator coordinator, Function0 onClose) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.fileSystem = fileSystem;
        this.path = path;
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

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(6:34|35|36|37|38|(1:40)(1:41))|13|14|15|(2:(1:18)|19)(1:21)))|7|(0)(0)|13|14|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:21:0x007d, B:31:0x008b, B:28:0x008e, B:27:0x0086), top: B:7:0x0022, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.okio.OkioStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.okio.OkioStorageConnection$readScope$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.okio.OkioStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readScope(Function3 function3, Continuation continuation) {
        ?? r0;
        int i;
        Closeable closeable;
        Throwable th;
        OkioStorageConnection okioStorageConnection;
        boolean z;
        try {
            if (continuation instanceof OkioStorageConnection$readScope$1) {
                OkioStorageConnection$readScope$1 okioStorageConnection$readScope$1 = (OkioStorageConnection$readScope$1) continuation;
                int i2 = okioStorageConnection$readScope$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    okioStorageConnection$readScope$1.label = i2 - Integer.MIN_VALUE;
                    r0 = okioStorageConnection$readScope$1;
                    Object obj = r0.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = r0.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        checkNotClosed();
                        boolean tryLock$default = Mutex.DefaultImpls.tryLock$default(this.transactionMutex, null, 1, null);
                        try {
                            OkioReadScope okioReadScope = new OkioReadScope(this.fileSystem, this.path, this.serializer);
                            try {
                                Boolean boxBoolean = Boxing.boxBoolean(tryLock$default);
                                r0.L$0 = this;
                                r0.L$1 = okioReadScope;
                                r0.Z$0 = tryLock$default;
                                r0.label = 1;
                                Object invoke = function3.invoke(okioReadScope, boxBoolean, r0);
                                if (invoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                okioStorageConnection = this;
                                closeable = okioReadScope;
                                obj = invoke;
                                z = tryLock$default;
                            } catch (Throwable th2) {
                                r0 = this;
                                closeable = okioReadScope;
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
                        r0 = (OkioStorageConnection) r0.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            okioStorageConnection = r0;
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
                        Mutex.DefaultImpls.unlock$default(okioStorageConnection.transactionMutex, null, 1, null);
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
        r0 = new OkioStorageConnection$readScope$1(this, continuation);
        Object obj2 = r0.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r0.label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #2 {IOException -> 0x00e2, blocks: (B:19:0x00cf, B:21:0x00d7, B:26:0x00ef, B:36:0x00fb, B:33:0x00fe), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:19:0x00cf, B:21:0x00d7, B:26:0x00ef, B:36:0x00fb, B:33:0x00fe), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeScope(Function2 function2, Continuation continuation) {
        OkioStorageConnection$writeScope$1 okioStorageConnection$writeScope$1;
        Object coroutine_suspended;
        ?? r2;
        Mutex mutex;
        OkioStorageConnection okioStorageConnection;
        Path path;
        Path parent;
        OkioWriteScope okioWriteScope;
        Throwable th;
        Closeable closeable;
        Path path2;
        OkioStorageConnection okioStorageConnection2;
        Mutex mutex2;
        try {
            try {
                try {
                    try {
                        try {
                            if (continuation instanceof OkioStorageConnection$writeScope$1) {
                                OkioStorageConnection$writeScope$1 okioStorageConnection$writeScope$12 = (OkioStorageConnection$writeScope$1) continuation;
                                int i = okioStorageConnection$writeScope$12.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    okioStorageConnection$writeScope$12.label = i - Integer.MIN_VALUE;
                                    okioStorageConnection$writeScope$1 = okioStorageConnection$writeScope$12;
                                    Object obj = okioStorageConnection$writeScope$1.result;
                                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    r2 = okioStorageConnection$writeScope$1.label;
                                    if (r2 != 0) {
                                        ResultKt.throwOnFailure(obj);
                                        checkNotClosed();
                                        parent = this.path.parent();
                                        if (parent == null) {
                                            throw new IllegalStateException("must have a parent path");
                                        }
                                        this.fileSystem.createDirectories(parent, false);
                                        Mutex mutex3 = this.transactionMutex;
                                        okioStorageConnection$writeScope$1.L$0 = this;
                                        okioStorageConnection$writeScope$1.L$1 = function2;
                                        okioStorageConnection$writeScope$1.L$2 = parent;
                                        okioStorageConnection$writeScope$1.L$3 = mutex3;
                                        okioStorageConnection$writeScope$1.label = 1;
                                        if (mutex3.lock(null, okioStorageConnection$writeScope$1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        okioStorageConnection = this;
                                        mutex = mutex3;
                                    } else {
                                        if (r2 != 1) {
                                            if (r2 != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            closeable = (Closeable) okioStorageConnection$writeScope$1.L$3;
                                            path2 = (Path) okioStorageConnection$writeScope$1.L$2;
                                            mutex2 = (Mutex) okioStorageConnection$writeScope$1.L$1;
                                            okioStorageConnection2 = (OkioStorageConnection) okioStorageConnection$writeScope$1.L$0;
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
                                                if (okioStorageConnection2.fileSystem.exists(path2)) {
                                                    okioStorageConnection2.fileSystem.atomicMove(path2, okioStorageConnection2.path);
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                                mutex2.unlock(null);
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
                                        Mutex mutex4 = (Mutex) okioStorageConnection$writeScope$1.L$3;
                                        parent = (Path) okioStorageConnection$writeScope$1.L$2;
                                        Function2 function22 = (Function2) okioStorageConnection$writeScope$1.L$1;
                                        okioStorageConnection = (OkioStorageConnection) okioStorageConnection$writeScope$1.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        mutex = mutex4;
                                        function2 = function22;
                                    }
                                    path = parent.resolve(okioStorageConnection.path.name() + ".tmp");
                                    okioStorageConnection.fileSystem.delete(path, false);
                                    okioWriteScope = new OkioWriteScope(okioStorageConnection.fileSystem, path, okioStorageConnection.serializer);
                                    okioStorageConnection$writeScope$1.L$0 = okioStorageConnection;
                                    okioStorageConnection$writeScope$1.L$1 = mutex;
                                    okioStorageConnection$writeScope$1.L$2 = path;
                                    okioStorageConnection$writeScope$1.L$3 = okioWriteScope;
                                    okioStorageConnection$writeScope$1.label = 2;
                                    if (function2.invoke(okioWriteScope, okioStorageConnection$writeScope$1) != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    path2 = path;
                                    closeable = okioWriteScope;
                                    okioStorageConnection2 = okioStorageConnection;
                                    mutex2 = mutex;
                                    Unit unit3 = Unit.INSTANCE;
                                    closeable.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                            }
                            okioStorageConnection$writeScope$1.L$0 = okioStorageConnection;
                            okioStorageConnection$writeScope$1.L$1 = mutex;
                            okioStorageConnection$writeScope$1.L$2 = path;
                            okioStorageConnection$writeScope$1.L$3 = okioWriteScope;
                            okioStorageConnection$writeScope$1.label = 2;
                            if (function2.invoke(okioWriteScope, okioStorageConnection$writeScope$1) != coroutine_suspended) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            closeable = okioWriteScope;
                            closeable.close();
                            throw th;
                        }
                        okioStorageConnection.fileSystem.delete(path, false);
                        okioWriteScope = new OkioWriteScope(okioStorageConnection.fileSystem, path, okioStorageConnection.serializer);
                    } catch (IOException e) {
                        e = e;
                        if (okioStorageConnection.fileSystem.exists(path)) {
                            try {
                                okioStorageConnection.fileSystem.delete(path);
                            } catch (IOException unused) {
                            }
                        }
                        throw e;
                    }
                    path = parent.resolve(okioStorageConnection.path.name() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    mutex.unlock(null);
                    throw th;
                }
                if (r2 != 0) {
                }
            } catch (IOException e2) {
                e = e2;
                okioStorageConnection = okioStorageConnection$writeScope$1;
                mutex = r2;
                path = coroutine_suspended;
            }
        } catch (Throwable th7) {
            th = th7;
            mutex = r2;
            mutex.unlock(null);
            throw th;
        }
        okioStorageConnection$writeScope$1 = new OkioStorageConnection$writeScope$1(this, continuation);
        Object obj2 = okioStorageConnection$writeScope$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = okioStorageConnection$writeScope$1.label;
    }

    private final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }
}

package androidx.datastore.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class FileReadScope implements ReadScope {
    private final AtomicBoolean closed;
    private final File file;
    private final Serializer serializer;

    @Override // androidx.datastore.core.ReadScope
    public Object readData(Continuation continuation) {
        return readData$suspendImpl(this, continuation);
    }

    public FileReadScope(File file, Serializer serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.file = file;
        this.serializer = serializer;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final File getFile() {
        return this.file;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Serializer getSerializer() {
        return this.serializer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(6:40|41|42|43|44|(1:46)(1:47))|30|31))|67|6|7|(0)(0)|30|31|(3:(1:36)|(1:21)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x006f, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.datastore.core.FileReadScope] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object readData$suspendImpl(FileReadScope fileReadScope, Continuation continuation) {
        FileReadScope$readData$1 fileReadScope$readData$1;
        ?? r2;
        Throwable th;
        java.io.Closeable closeable;
        Throwable th2;
        java.io.Closeable closeable2;
        if (continuation instanceof FileReadScope$readData$1) {
            fileReadScope$readData$1 = (FileReadScope$readData$1) continuation;
            int i = fileReadScope$readData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileReadScope$readData$1.label = i - Integer.MIN_VALUE;
                Object obj = fileReadScope$readData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r2 = fileReadScope$readData$1.label;
                if (r2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    fileReadScope.checkNotClosed();
                    try {
                        FileInputStream fileInputStream = new FileInputStream(fileReadScope.file);
                        try {
                            Serializer serializer = fileReadScope.serializer;
                            fileReadScope$readData$1.L$0 = fileReadScope;
                            fileReadScope$readData$1.L$1 = fileInputStream;
                            fileReadScope$readData$1.label = 1;
                            Object readFrom = serializer.readFrom(fileInputStream, fileReadScope$readData$1);
                            if (readFrom == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            closeable2 = fileInputStream;
                            obj = readFrom;
                        } catch (Throwable th3) {
                            r2 = fileReadScope;
                            closeable2 = fileInputStream;
                            th2 = th3;
                            throw th2;
                        }
                    } catch (FileNotFoundException unused) {
                        if (fileReadScope.file.exists()) {
                            FileInputStream fileInputStream2 = new FileInputStream(fileReadScope.file);
                            try {
                                Serializer serializer2 = fileReadScope.serializer;
                                fileReadScope$readData$1.L$0 = fileInputStream2;
                                fileReadScope$readData$1.L$1 = null;
                                fileReadScope$readData$1.label = 2;
                                Object readFrom2 = serializer2.readFrom(fileInputStream2, fileReadScope$readData$1);
                                if (readFrom2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = readFrom2;
                                closeable = fileInputStream2;
                                kotlin.io.CloseableKt.closeFinally(closeable, null);
                                return obj;
                            } catch (Throwable th4) {
                                th = th4;
                                closeable = fileInputStream2;
                                throw th2;
                            }
                        }
                        return fileReadScope.serializer.getDefaultValue();
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        closeable = (java.io.Closeable) fileReadScope$readData$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            kotlin.io.CloseableKt.closeFinally(closeable, null);
                            return obj;
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                throw th2;
                            } finally {
                            }
                        }
                    }
                    closeable2 = (java.io.Closeable) fileReadScope$readData$1.L$1;
                    r2 = (FileReadScope) fileReadScope$readData$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th6) {
                        th2 = th6;
                        try {
                            throw th2;
                        } finally {
                        }
                    }
                }
                kotlin.io.CloseableKt.closeFinally(closeable2, null);
                return obj;
            }
        }
        fileReadScope$readData$1 = new FileReadScope$readData$1(fileReadScope, continuation);
        Object obj2 = fileReadScope$readData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = fileReadScope$readData$1.label;
        if (r2 != 0) {
        }
        kotlin.io.CloseableKt.closeFinally(closeable2, null);
        return obj2;
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }
}

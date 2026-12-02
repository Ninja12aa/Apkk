package androidx.datastore.core.okio;

import androidx.datastore.core.WriteScope;
import java.io.Closeable;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.FileHandle;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* loaded from: classes.dex */
public final class OkioWriteScope extends OkioReadScope implements WriteScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioWriteScope(FileSystem fileSystem, Path path, OkioSerializer serializer) {
        super(fileSystem, path, serializer);
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:42|43))(6:44|45|46|47|48|(1:50)(1:51))|13|(2:29|30)|15|(3:17|(2:24|25)|(2:20|21)(1:23))(1:28)))|66|6|7|(0)(0)|13|(0)|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0090, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0091, code lost:
    
        r10 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0097 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:17:0x0097, B:28:0x00a4, B:41:0x008c, B:38:0x0087), top: B:7:0x0022, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4 A[Catch: all -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:17:0x0097, B:28:0x00a4, B:41:0x008c, B:38:0x0087), top: B:7:0x0022, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.coroutines.Continuation, androidx.datastore.core.okio.OkioWriteScope$writeData$1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.datastore.core.okio.OkioSerializer] */
    @Override // androidx.datastore.core.WriteScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeData(Object obj, Continuation continuation) {
        ?? r0;
        int i;
        Unit unit;
        Throwable th;
        Closeable closeable;
        FileHandle fileHandle;
        Throwable th2;
        Unit unit2;
        if (continuation instanceof OkioWriteScope$writeData$1) {
            OkioWriteScope$writeData$1 okioWriteScope$writeData$1 = (OkioWriteScope$writeData$1) continuation;
            int i2 = okioWriteScope$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okioWriteScope$writeData$1.label = i2 - Integer.MIN_VALUE;
                r0 = okioWriteScope$writeData$1;
                Object obj2 = r0.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = r0.label;
                Throwable th3 = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    checkClose();
                    FileHandle fileHandle2 = getFileSystem().openReadWrite(getPath());
                    try {
                        BufferedSink buffer = Okio.buffer(FileHandle.sink$default(fileHandle2, 0L, 1, null));
                        try {
                            ?? serializer = getSerializer();
                            r0.L$0 = fileHandle2;
                            r0.L$1 = fileHandle2;
                            r0.L$2 = buffer;
                            r0.label = 1;
                            if (serializer.writeTo(obj, buffer, r0) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            FileHandle fileHandle3 = fileHandle2;
                            fileHandle = fileHandle3;
                            closeable = buffer;
                            r0 = fileHandle3;
                        } catch (Throwable th4) {
                            r0 = fileHandle2;
                            th = th4;
                            closeable = buffer;
                            if (closeable != null) {
                                try {
                                    closeable.close();
                                } catch (Throwable th5) {
                                    ExceptionsKt.addSuppressed(th, th5);
                                }
                            }
                            th2 = th;
                            unit2 = null;
                            if (th2 == null) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (fileHandle2 != null) {
                            try {
                                fileHandle2.close();
                            } catch (Throwable th7) {
                                ExceptionsKt.addSuppressed(th, th7);
                            }
                        }
                        th3 = th;
                        unit = null;
                        if (th3 == null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) r0.L$2;
                    fileHandle = (FileHandle) r0.L$1;
                    r0 = (Closeable) r0.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        r0 = r0;
                    } catch (Throwable th8) {
                        th = th8;
                        if (closeable != null) {
                        }
                        th2 = th;
                        unit2 = null;
                        if (th2 == null) {
                        }
                    }
                }
                fileHandle.flush();
                unit2 = Unit.INSTANCE;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th9) {
                        th2 = th9;
                    }
                }
                th2 = null;
                if (th2 == null) {
                    throw th2;
                }
                Intrinsics.checkNotNull(unit2);
                unit = Unit.INSTANCE;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (Throwable th10) {
                        th3 = th10;
                    }
                }
                if (th3 == null) {
                    throw th3;
                }
                Intrinsics.checkNotNull(unit);
                return Unit.INSTANCE;
            }
        }
        r0 = new OkioWriteScope$writeData$1(this, continuation);
        Object obj22 = r0.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r0.label;
        Throwable th32 = null;
        if (i != 0) {
        }
        fileHandle.flush();
        unit2 = Unit.INSTANCE;
        if (closeable != null) {
        }
        th2 = null;
        if (th2 == null) {
        }
    }
}

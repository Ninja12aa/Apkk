package androidx.datastore.core;

import java.io.File;
import java.io.FileOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FileWriteScope extends FileReadScope implements WriteScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileWriteScope(File file, Serializer serializer) {
        super(file, serializer);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.datastore.core.WriteScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeData(Object obj, Continuation continuation) {
        FileWriteScope$writeData$1 fileWriteScope$writeData$1;
        int i;
        java.io.Closeable closeable;
        FileOutputStream fileOutputStream;
        if (continuation instanceof FileWriteScope$writeData$1) {
            fileWriteScope$writeData$1 = (FileWriteScope$writeData$1) continuation;
            int i2 = fileWriteScope$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileWriteScope$writeData$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = fileWriteScope$writeData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = fileWriteScope$writeData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    checkNotClosed();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
                    try {
                        Serializer serializer = getSerializer();
                        UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream2);
                        fileWriteScope$writeData$1.L$0 = fileOutputStream2;
                        fileWriteScope$writeData$1.L$1 = fileOutputStream2;
                        fileWriteScope$writeData$1.label = 1;
                        if (serializer.writeTo(obj, uncloseableOutputStream, fileWriteScope$writeData$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fileOutputStream = fileOutputStream2;
                        closeable = fileOutputStream;
                    } catch (Throwable th) {
                        th = th;
                        closeable = fileOutputStream2;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fileOutputStream = (FileOutputStream) fileWriteScope$writeData$1.L$1;
                    closeable = (java.io.Closeable) fileWriteScope$writeData$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            kotlin.io.CloseableKt.closeFinally(closeable, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream.getFD().sync();
                Unit unit = Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(closeable, null);
                return Unit.INSTANCE;
            }
        }
        fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuation);
        Object obj22 = fileWriteScope$writeData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = fileWriteScope$writeData$1.label;
        if (i != 0) {
        }
        fileOutputStream.getFD().sync();
        Unit unit2 = Unit.INSTANCE;
        kotlin.io.CloseableKt.closeFinally(closeable, null);
        return Unit.INSTANCE;
    }
}

package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.debug.internal.logging.Logging;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileLogStore.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.debug.internal.logging.logger.android.FileLogStore$deleteUnrecognizedEntries$2", f = "FileLogStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class FileLogStore$deleteUnrecognizedEntries$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ long $minAgeMillis;
    int label;
    final /* synthetic */ FileLogStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLogStore$deleteUnrecognizedEntries$2(FileLogStore fileLogStore, long j, Continuation<? super FileLogStore$deleteUnrecognizedEntries$2> continuation) {
        super(2, continuation);
        this.this$0 = fileLogStore;
        this.$minAgeMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLogStore$deleteUnrecognizedEntries$2(this.this$0, this.$minAgeMillis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((FileLogStore$deleteUnrecognizedEntries$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File rootDir;
        ArrayList arrayList;
        List<CrashDirEntry> selectUnrecognizedEntries$default;
        File rootDir2;
        File rootDir3;
        File rootDir4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = 0;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            rootDir = this.this$0.getRootDir();
            File[] listFiles = rootDir.listFiles();
            if (listFiles != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList2.add(file);
                    }
                }
                ArrayList<File> arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (File file2 : arrayList3) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    arrayList4.add(new CrashDirEntry(name, file2.lastModified(), file2.length()));
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = CollectionsKt.emptyList();
            }
            selectUnrecognizedEntries$default = CrashDirCleanupKt.selectUnrecognizedEntries$default(arrayList, currentTimeMillis, this.$minAgeMillis, null, 8, null);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            Logging.warn$default("FileLogStore: deleteUnrecognizedEntries failed: " + th.getMessage(), null, 2, null);
        }
        if (selectUnrecognizedEntries$default.isEmpty()) {
            StringBuilder append = new StringBuilder().append("FileLogStore: no unrecognized files to purge in ");
            rootDir4 = this.this$0.getRootDir();
            Logging.debug$default(append.append(rootDir4.getPath()).toString(), null, 2, null);
            return Boxing.boxInt(0);
        }
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        for (CrashDirEntry crashDirEntry : selectUnrecognizedEntries$default) {
            rootDir3 = this.this$0.getRootDir();
            if (new File(rootDir3, crashDirEntry.getName()).delete()) {
                i2++;
                arrayList5.add(crashDirEntry.getName());
            } else {
                Logging.warn$default("FileLogStore: failed to purge unrecognized file " + crashDirEntry.getName(), null, 2, null);
            }
        }
        StringBuilder append2 = new StringBuilder().append("FileLogStore: purged ").append(i2).append(" unrecognized file(s) in ");
        rootDir2 = this.this$0.getRootDir();
        Logging.info$default(append2.append(rootDir2.getPath()).append(": ").append(arrayList5).toString(), null, 2, null);
        i = i2;
        return Boxing.boxInt(i);
    }
}

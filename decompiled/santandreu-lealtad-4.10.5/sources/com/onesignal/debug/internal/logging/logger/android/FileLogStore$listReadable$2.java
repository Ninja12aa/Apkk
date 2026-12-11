package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.logger.StoredLogFile;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileLogStore.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/onesignal/logger/StoredLogFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.debug.internal.logging.logger.android.FileLogStore$listReadable$2", f = "FileLogStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class FileLogStore$listReadable$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StoredLogFile>>, Object> {
    final /* synthetic */ long $minAgeMillis;
    int label;
    final /* synthetic */ FileLogStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLogStore$listReadable$2(FileLogStore fileLogStore, long j, Continuation<? super FileLogStore$listReadable$2> continuation) {
        super(2, continuation);
        this.this$0 = fileLogStore;
        this.$minAgeMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLogStore$listReadable$2(this.this$0, this.$minAgeMillis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StoredLogFile>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StoredLogFile>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StoredLogFile>> continuation) {
        return ((FileLogStore$listReadable$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File rootDir;
        ArrayList arrayList;
        StoredLogFile readRecord;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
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
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                String name = ((File) obj2).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (CrashDirCleanupKt.isOwnedCrashFile$default(name, null, 2, null)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            long j = this.$minAgeMillis;
            ArrayList<File> arrayList5 = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (currentTimeMillis - ((File) obj3).lastModified() >= j) {
                    arrayList5.add(obj3);
                }
            }
            FileLogStore fileLogStore = this.this$0;
            ArrayList arrayList6 = new ArrayList();
            for (File file2 : arrayList5) {
                Intrinsics.checkNotNull(file2);
                readRecord = fileLogStore.readRecord(file2);
                if (readRecord != null) {
                    arrayList6.add(readRecord);
                }
            }
            ArrayList arrayList7 = arrayList6;
            Logging.debug$default("FileLogStore: listReadable minAgeMs=" + this.$minAgeMillis + " total=" + arrayList.size() + " suffix=" + arrayList4.size() + " readable=" + arrayList7.size() + " legacy=" + (arrayList.size() - arrayList4.size()), null, 2, null);
            return arrayList7;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            Logging.warn$default("FileLogStore: listReadable failed: " + th.getMessage(), null, 2, null);
            return CollectionsKt.emptyList();
        }
    }
}

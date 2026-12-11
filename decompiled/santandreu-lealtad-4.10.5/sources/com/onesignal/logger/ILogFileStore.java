package com.onesignal.logger;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: ILogFileStore.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/onesignal/logger/ILogFileStore;", "", "delete", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUnrecognizedEntries", "", "minAgeMillis", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listReadable", "", "Lcom/onesignal/logger/StoredLogFile;", "save", "", "bytes", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ILogFileStore {
    Object delete(String str, Continuation<? super Unit> continuation) throws Exception;

    Object deleteUnrecognizedEntries(long j, Continuation<? super Integer> continuation) throws Exception;

    Object listReadable(long j, Continuation<? super List<StoredLogFile>> continuation) throws Exception;

    boolean save(byte[] bytes);

    /* compiled from: ILogFileStore.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object deleteUnrecognizedEntries(ILogFileStore iLogFileStore, long j, Continuation<? super Integer> continuation) throws Exception {
            return Boxing.boxInt(0);
        }
    }
}

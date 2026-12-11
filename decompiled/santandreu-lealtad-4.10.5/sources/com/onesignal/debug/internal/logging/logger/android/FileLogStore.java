package com.onesignal.debug.internal.logging.logger.android;

import android.util.Log;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.onesignal.core.BuildConfig;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.logger.ILogFileStore;
import com.onesignal.logger.StoredLogFile;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FileLogStore.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/FileLogStore;", "Lcom/onesignal/logger/ILogFileStore;", "rootPath", "", "(Ljava/lang/String;)V", "rootDir", "Ljava/io/File;", "getRootDir", "()Ljava/io/File;", "delete", "", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUnrecognizedEntries", "", "minAgeMillis", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listReadable", "", "Lcom/onesignal/logger/StoredLogFile;", "readRecord", "file", "save", "", "bytes", "", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileLogStore implements ILogFileStore {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String TAG = "OneSignal";
    private final String rootPath;

    public FileLogStore(String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        this.rootPath = rootPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getRootDir() {
        return new File(this.rootPath);
    }

    /* compiled from: FileLogStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/FileLogStore$Companion;", "", "()V", "TAG", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.onesignal.logger.ILogFileStore
    public boolean save(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            File rootDir = getRootDir();
            if (!rootDir.exists()) {
                rootDir.mkdirs();
            }
            File file = new File(rootDir, System.currentTimeMillis() + '-' + UUID.randomUUID() + CrashDirCleanupKt.CRASH_OWNED_SUFFIX);
            File file2 = new File(rootDir, file.getName() + DefaultDiskStorage.FileType.TEMP);
            FilesKt.writeBytes(file2, bytes);
            if (!file2.renameTo(file)) {
                FilesKt.writeBytes(file, bytes);
                file2.delete();
            }
            Log.i("OneSignal", "FileLogStore: saved name=" + file.getName() + " bytes=" + bytes.length + " dir=" + rootDir.getPath());
            return true;
        } catch (Throwable th) {
            Log.w("OneSignal", "FileLogStore: save failed: " + th.getMessage());
            return false;
        }
    }

    @Override // com.onesignal.logger.ILogFileStore
    public Object listReadable(long j, Continuation<? super List<StoredLogFile>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileLogStore$listReadable$2(this, j, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoredLogFile readRecord(File file) {
        try {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new StoredLogFile(name, FilesKt.readBytes(file));
        } catch (Throwable th) {
            Logging.warn$default("FileLogStore: failed to read " + file.getName() + ": " + th.getMessage(), null, 2, null);
            return null;
        }
    }

    @Override // com.onesignal.logger.ILogFileStore
    public Object delete(String str, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FileLogStore$delete$2(this, str, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Override // com.onesignal.logger.ILogFileStore
    public Object deleteUnrecognizedEntries(long j, Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileLogStore$deleteUnrecognizedEntries$2(this, j, null), continuation);
    }
}

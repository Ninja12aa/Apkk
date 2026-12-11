package expo.modules.filesystem;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.google.common.net.HttpHeaders;
import expo.modules.filesystem.unifiedfile.JavaFile;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: FileSystemDownloadTask.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001bJ2\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020 H\u0016J0\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010(J?\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\f2\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0-H\u0082\bJ \u0010.\u001a\u00020 2\u0006\u0010%\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\fH\u0002J\u0018\u00100\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00101\u001a\u00020\fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u00063"}, d2 = {"Lexpo/modules/filesystem/FileSystemDownloadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "<init>", "()V", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "isPausing", "", "isCancelling", "destinationFile", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "bytesWritten", "", "lastProgressTime", "progressThrottleInterval", "Lkotlin/time/Duration;", "J", "start", "", "url", "Ljava/net/URI;", "to", "Lexpo/modules/filesystem/FileSystemPath;", "options", "Lexpo/modules/filesystem/DownloadTaskOptions;", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/DownloadTaskOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "", "resume", "resumeData", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Ljava/lang/String;Lexpo/modules/filesystem/DownloadTaskOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "sharedObjectDidRelease", "downloadToFile", "request", "Lokhttp3/Request;", "destination", "isResume", TypedValues.CycleType.S_WAVE_OFFSET, "(Lokhttp3/Request;Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDownloadResponse", "resp", "Lokhttp3/Response;", "onComplete", "Lkotlin/Function1;", "prepareDestinationForWrite", "append", "emitProgress", "totalBytes", "Companion", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSystemDownloadTask extends SharedObject {
    private static final OkHttpClient client = OkHttpClientProvider.createClientBuilder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).build();
    private volatile long bytesWritten;
    private Call call;
    private UnifiedFileInterface destinationFile;
    private volatile boolean isCancelling;
    private volatile boolean isPausing;
    private long lastProgressTime;
    private final long progressThrottleInterval;

    public FileSystemDownloadTask() {
        super(null, 1, null);
        Duration.Companion companion = Duration.INSTANCE;
        this.progressThrottleInterval = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);
    }

    public final Object start(URI uri, FileSystemPath fileSystemPath, DownloadTaskOptions downloadTaskOptions, Continuation<? super String> continuation) {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        this.bytesWritten = 0L;
        UnifiedFileInterface resolveDownloadDestination = FileSystemDownloadTaskKt.resolveDownloadDestination(fileSystemPath, uri);
        this.destinationFile = resolveDownloadDestination;
        Request.Builder builder = new Request.Builder();
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        Request.Builder url = builder.url(uri2);
        if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                url.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return downloadToFile(url.build(), resolveDownloadDestination, false, 0L, continuation);
    }

    public final Map<String, String> pause() {
        long j;
        this.isPausing = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
        UnifiedFileInterface unifiedFileInterface = this.destinationFile;
        if (unifiedFileInterface != null) {
            Long valueOf = Long.valueOf(unifiedFileInterface.length());
            if (valueOf.longValue() <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                j = valueOf.longValue();
                return MapsKt.mapOf(TuplesKt.to("resumeData", String.valueOf(j)));
            }
        }
        j = this.bytesWritten;
        return MapsKt.mapOf(TuplesKt.to("resumeData", String.valueOf(j)));
    }

    public final Object resume(URI uri, FileSystemPath fileSystemPath, String str, DownloadTaskOptions downloadTaskOptions, Continuation<? super String> continuation) {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        try {
            long parseLong = Long.parseLong(str);
            this.bytesWritten = parseLong;
            UnifiedFileInterface resolveDownloadDestination = FileSystemDownloadTaskKt.resolveDownloadDestination(fileSystemPath, uri);
            this.destinationFile = resolveDownloadDestination;
            Request.Builder builder = new Request.Builder();
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            Request.Builder url = builder.url(uri2);
            url.addHeader(HttpHeaders.RANGE, "bytes=" + parseLong + "-");
            if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    url.addHeader(entry.getKey(), entry.getValue());
                }
            }
            return downloadToFile(url.build(), resolveDownloadDestination, true, parseLong, continuation);
        } catch (NumberFormatException unused) {
            throw new InvalidResumeDataException();
        }
    }

    public final void cancel() {
        this.isPausing = false;
        this.isCancelling = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadToFile(Request request, UnifiedFileInterface unifiedFileInterface, boolean z, long j, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileSystemDownloadTask$downloadToFile$2(this, request, unifiedFileInterface, z, j, null), continuation);
    }

    private final void processDownloadResponse(Response resp, UnifiedFileInterface destination, boolean isResume, long offset, Function1<? super String, Unit> onComplete) {
        if (!resp.isSuccessful()) {
            throw new UnableToDownloadException("HTTP " + resp.code());
        }
        ResponseBody body = resp.body();
        if (body == null) {
            throw new UnableToDownloadException("Empty response body");
        }
        boolean z = true;
        boolean z2 = resp.code() == 206;
        long j = (isResume && z2) ? offset : 0L;
        long calculateDownloadTotalBytes = FileSystemDownloadTaskKt.calculateDownloadTotalBytes(resp.code(), body.getContentLength(), j);
        prepareDestinationForWrite(destination, isResume && z2, j);
        OutputStream bufferedInputStream = new BufferedInputStream(body.byteStream());
        try {
            BufferedInputStream bufferedInputStream2 = bufferedInputStream;
            if (!isResume || !z2) {
                z = false;
            }
            bufferedInputStream = destination.outputStream(z);
            try {
                OutputStream outputStream = bufferedInputStream;
                byte[] bArr = new byte[8192];
                Ref.IntRef intRef = new Ref.IntRef();
                this.bytesWritten = j;
                while (true) {
                    int read = bufferedInputStream2.read(bArr);
                    intRef.element = read;
                    if (read != -1) {
                        if (!this.isCancelling) {
                            if (this.isPausing) {
                                onComplete.invoke(null);
                                CloseableKt.closeFinally(bufferedInputStream, null);
                                CloseableKt.closeFinally(bufferedInputStream, null);
                                return;
                            } else {
                                outputStream.write(bArr, 0, intRef.element);
                                j += intRef.element;
                                this.bytesWritten = j;
                                emitProgress(j, calculateDownloadTotalBytes);
                            }
                        } else {
                            CloseableKt.closeFinally(bufferedInputStream, null);
                            CloseableKt.closeFinally(bufferedInputStream, null);
                            return;
                        }
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedInputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedInputStream, null);
                        this.lastProgressTime = 0L;
                        this.bytesWritten = destination.length();
                        emitProgress(this.bytesWritten, this.bytesWritten);
                        onComplete.invoke(destination.getUri().toString());
                        return;
                    }
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void prepareDestinationForWrite(UnifiedFileInterface destination, boolean append, long offset) {
        OutputStream outputStream;
        if (!(destination instanceof JavaFile)) {
            if (append && destination.length() != offset) {
                throw new UnableToDownloadException("Cannot resume download: destination length does not match resume data");
            }
            if (append) {
                return;
            }
            outputStream = destination.outputStream(false);
            try {
                OutputStream outputStream2 = outputStream;
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                return;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        UnifiedFileInterface parentFile = ((JavaFile) destination).getParentFile();
        if (parentFile != null && (parentFile instanceof JavaFile)) {
            ((JavaFile) parentFile).mkdirs();
        }
        if (append) {
            outputStream = new RandomAccessFile((File) destination, "rw");
            try {
                outputStream.setLength(offset);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
            } finally {
            }
        } else {
            outputStream = new FileOutputStream((File) destination, false);
            try {
                FileOutputStream fileOutputStream = outputStream;
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitProgress(long bytesWritten, long totalBytes) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastProgressTime >= Duration.m3256getInWholeMillisecondsimpl(this.progressThrottleInterval) || bytesWritten == totalBytes) {
            this.lastProgressTime = currentTimeMillis;
            emit("progress", MapsKt.mapOf(TuplesKt.to("bytesWritten", Long.valueOf(bytesWritten)), TuplesKt.to("totalBytes", Long.valueOf(totalBytes))));
        }
    }
}

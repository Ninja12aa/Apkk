package expo.modules.filesystem;

import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: FileSystemDownloadTask.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2", f = "FileSystemDownloadTask.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class FileSystemDownloadTask$downloadToFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ UnifiedFileInterface $destination;
    final /* synthetic */ boolean $isResume;
    final /* synthetic */ long $offset;
    final /* synthetic */ Request $request;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ FileSystemDownloadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileSystemDownloadTask$downloadToFile$2(FileSystemDownloadTask fileSystemDownloadTask, Request request, UnifiedFileInterface unifiedFileInterface, boolean z, long j, Continuation<? super FileSystemDownloadTask$downloadToFile$2> continuation) {
        super(2, continuation);
        this.this$0 = fileSystemDownloadTask;
        this.$request = request;
        this.$destination = unifiedFileInterface;
        this.$isResume = z;
        this.$offset = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileSystemDownloadTask$downloadToFile$2(this.this$0, this.$request, this.$destination, this.$isResume, this.$offset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((FileSystemDownloadTask$downloadToFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OkHttpClient okHttpClient;
        Call call;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        final FileSystemDownloadTask fileSystemDownloadTask = this.this$0;
        Request request = this.$request;
        final UnifiedFileInterface unifiedFileInterface = this.$destination;
        final boolean z = this.$isResume;
        final long j = this.$offset;
        this.L$0 = fileSystemDownloadTask;
        this.L$1 = request;
        this.L$2 = unifiedFileInterface;
        this.Z$0 = z;
        this.J$0 = j;
        this.label = 1;
        FileSystemDownloadTask$downloadToFile$2 fileSystemDownloadTask$downloadToFile$2 = this;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(fileSystemDownloadTask$downloadToFile$2), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        okHttpClient = FileSystemDownloadTask.client;
        fileSystemDownloadTask.call = okHttpClient.newCall(request);
        call = fileSystemDownloadTask.call;
        if (call != null) {
            call.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2$1$1
                @Override // okhttp3.Callback
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (!FileSystemDownloadTask.this.isPausing) {
                        if (FileSystemDownloadTask.this.isCancelling) {
                            FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuationImpl2, new DownloadCancelledException());
                            return;
                        }
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Download failed";
                        }
                        FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean2, cancellableContinuation, new UnableToDownloadException(message));
                        return;
                    }
                    FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuationImpl2, null);
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call2, Response response) {
                    String str = "Download failed";
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    Response response2 = response;
                    FileSystemDownloadTask fileSystemDownloadTask2 = FileSystemDownloadTask.this;
                    UnifiedFileInterface unifiedFileInterface2 = unifiedFileInterface;
                    boolean z2 = z;
                    long j2 = j;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                    try {
                        Response response3 = response2;
                        try {
                            try {
                            } catch (IOException e) {
                                e = e;
                                if (!fileSystemDownloadTask2.isPausing) {
                                    if (fileSystemDownloadTask2.isCancelling) {
                                        FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean2, cancellableContinuation, new DownloadCancelledException());
                                    } else {
                                        String message = e.getMessage();
                                        FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean2, cancellableContinuation, new UnableToDownloadException(message == null ? "Download failed" : message));
                                    }
                                } else {
                                    FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResume(atomicBoolean2, cancellableContinuation, null);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(response2, null);
                            } catch (Exception e2) {
                                e = e2;
                                String message2 = e.getMessage();
                                FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean2, cancellableContinuation, new UnableToDownloadException(message2 == null ? "Download failed" : message2));
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(response2, null);
                            }
                        } catch (IOException e3) {
                            e = e3;
                        } catch (Exception e4) {
                            e = e4;
                        }
                        if (!response3.isSuccessful()) {
                            throw new UnableToDownloadException("HTTP " + response3.code());
                        }
                        ResponseBody body = response3.body();
                        if (body == null) {
                            throw new UnableToDownloadException("Empty response body");
                        }
                        boolean z3 = response3.code() == 206;
                        if (!z2 || !z3) {
                            j2 = 0;
                        }
                        long calculateDownloadTotalBytes = FileSystemDownloadTaskKt.calculateDownloadTotalBytes(response3.code(), body.getContentLength(), j2);
                        fileSystemDownloadTask2.prepareDestinationForWrite(unifiedFileInterface2, z2 && z3, j2);
                        OutputStream bufferedInputStream = new BufferedInputStream(body.byteStream());
                        try {
                            BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                            try {
                                bufferedInputStream = unifiedFileInterface2.outputStream(z2 && z3);
                                try {
                                    OutputStream outputStream = bufferedInputStream;
                                    byte[] bArr = new byte[8192];
                                    Ref.IntRef intRef = new Ref.IntRef();
                                    fileSystemDownloadTask2.bytesWritten = j2;
                                    while (true) {
                                        int read = bufferedInputStream2.read(bArr);
                                        intRef.element = read;
                                        String str2 = str;
                                        if (read != -1) {
                                            try {
                                                if (!fileSystemDownloadTask2.isCancelling) {
                                                    if (fileSystemDownloadTask2.isPausing) {
                                                        FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResume(atomicBoolean2, cancellableContinuation, null);
                                                        CloseableKt.closeFinally(bufferedInputStream, null);
                                                        CloseableKt.closeFinally(bufferedInputStream, null);
                                                        break;
                                                    } else {
                                                        outputStream.write(bArr, 0, intRef.element);
                                                        j2 += intRef.element;
                                                        fileSystemDownloadTask2.bytesWritten = j2;
                                                        fileSystemDownloadTask2.emitProgress(j2, calculateDownloadTotalBytes);
                                                        bufferedInputStream2 = bufferedInputStream2;
                                                        str = str2;
                                                    }
                                                } else {
                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                    break;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        } else {
                                            Unit unit3 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(bufferedInputStream, null);
                                            Unit unit4 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(bufferedInputStream, null);
                                            fileSystemDownloadTask2.lastProgressTime = 0L;
                                            fileSystemDownloadTask2.bytesWritten = unifiedFileInterface2.length();
                                            fileSystemDownloadTask2.emitProgress(fileSystemDownloadTask2.bytesWritten, fileSystemDownloadTask2.bytesWritten);
                                            FileSystemDownloadTask$downloadToFile$2.invokeSuspend$lambda$0$safeResume(atomicBoolean2, cancellableContinuation, unifiedFileInterface2.getUri().toString());
                                            break;
                                        }
                                    }
                                    Unit unit22 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(response2, null);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            CloseableKt.closeFinally(response2, th5);
                            throw th6;
                        }
                    }
                }
            });
        }
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (FileSystemDownloadTask.this.isPausing) {
                    return;
                }
                FileSystemDownloadTask.this.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(fileSystemDownloadTask$downloadToFile$2);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$safeResume(AtomicBoolean atomicBoolean, CancellableContinuation<? super String> cancellableContinuation, String str) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m1873constructorimpl(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$safeResumeWithException(AtomicBoolean atomicBoolean, CancellableContinuation<? super String> cancellableContinuation, Exception exc) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m1873constructorimpl(ResultKt.createFailure(exc)));
        }
    }
}

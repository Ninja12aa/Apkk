package io.sentry.android.core;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import androidx.media3.exoplayer.dash.offline.DashDownloader$$ExternalSyntheticLambda0;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.profiling.ChunkRecord;
import io.sentry.profiling.ProfileRecordingState;
import java.io.File;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public class PerfettoProfiler {
    private static final String KEY_DURATION_MS = "KEY_DURATION_MS";
    private static final String KEY_FREQUENCY_HZ = "KEY_FREQUENCY_HZ";
    private static final int PROFILING_FREQUENCY_HZ = 101;
    private static final long RESULT_TIMEOUT_MS = 5000;
    private final CancellationSignal cancellationSignal;
    private volatile ChunkRecord chunkRecord;
    private final ISentryExecutorService executorService;
    private final ILogger logger;
    private final ProfilingManager profilingManager;
    private volatile ProfilingResult profilingResult;
    private final Object profilingResultLock;
    private Consumer<File> resultListener;
    private volatile boolean started;

    public PerfettoProfiler(Context context, ILogger iLogger, ISentryExecutorService iSentryExecutorService) {
        this(iLogger, iSentryExecutorService, (ProfilingManager) context.getSystemService("profiling"));
    }

    PerfettoProfiler(ILogger iLogger, ISentryExecutorService iSentryExecutorService, ProfilingManager profilingManager) {
        this.cancellationSignal = new CancellationSignal();
        this.profilingResultLock = new Object();
        this.profilingResult = null;
        this.resultListener = null;
        this.started = false;
        this.chunkRecord = null;
        this.logger = iLogger;
        this.executorService = iSentryExecutorService;
        this.profilingManager = profilingManager;
    }

    boolean start(ChunkRecord chunkRecord, long j) {
        if (this.started) {
            this.logger.log(SentryLevel.WARNING, "PerfettoProfiler was already started.", new Object[0]);
            return false;
        }
        this.started = true;
        if (this.profilingManager == null) {
            this.logger.log(SentryLevel.WARNING, "ProfilingManager is not available.", new Object[0]);
            return false;
        }
        this.chunkRecord = chunkRecord;
        Bundle bundle = new Bundle();
        bundle.putInt(KEY_DURATION_MS, (int) j);
        bundle.putInt(KEY_FREQUENCY_HZ, 101);
        try {
            this.profilingManager.requestProfiling(3, bundle, "sentry-profiling", this.cancellationSignal, new DashDownloader$$ExternalSyntheticLambda0(), new Consumer() { // from class: io.sentry.android.core.PerfettoProfiler$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    PerfettoProfiler.this.onProfilingResult((ProfilingResult) obj);
                }
            });
            return true;
        } catch (Throwable th) {
            this.logger.log(SentryLevel.ERROR, "Failed to request Profiling.", th);
            this.chunkRecord = null;
            return false;
        }
    }

    public void endAndCollect(Consumer<File> consumer) {
        if (!this.started) {
            this.logger.log(SentryLevel.WARNING, "PerfettoProfiler was never started", new Object[0]);
            consumer.accept(null);
            return;
        }
        this.cancellationSignal.cancel();
        synchronized (this.profilingResultLock) {
            ProfilingResult profilingResult = this.profilingResult;
            if (profilingResult != null) {
                consumer.accept(processResult(profilingResult));
                return;
            }
            this.resultListener = consumer;
            try {
                this.executorService.schedule(new Runnable() { // from class: io.sentry.android.core.PerfettoProfiler$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        PerfettoProfiler.this.m1781lambda$endAndCollect$0$iosentryandroidcorePerfettoProfiler();
                    }
                }, 5000L);
            } catch (RejectedExecutionException e) {
                this.logger.log(SentryLevel.DEBUG, "Failed to schedule profiling result timeout.", e);
            }
        }
    }

    /* renamed from: lambda$endAndCollect$0$io-sentry-android-core-PerfettoProfiler, reason: not valid java name */
    /* synthetic */ void m1781lambda$endAndCollect$0$iosentryandroidcorePerfettoProfiler() {
        boolean z;
        ChunkRecord chunkRecord;
        synchronized (this.profilingResultLock) {
            z = false;
            if (this.resultListener != null) {
                this.logger.log(SentryLevel.WARNING, "Timed out waiting for Perfetto profiling result.", new Object[0]);
                this.resultListener.accept(null);
                this.resultListener = new Consumer() { // from class: io.sentry.android.core.PerfettoProfiler$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PerfettoProfiler.this.deleteTraceFile((File) obj);
                    }
                };
                z = true;
            }
        }
        if (!z || (chunkRecord = this.chunkRecord) == null) {
            return;
        }
        chunkRecord.setRecordingState(ProfileRecordingState.NOT_RECORDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProfilingResult(ProfilingResult profilingResult) {
        this.logger.log(SentryLevel.DEBUG, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s", Integer.valueOf(profilingResult.getErrorCode()), profilingResult.getResultFilePath());
        ChunkRecord chunkRecord = this.chunkRecord;
        if (chunkRecord != null && profilingResult.getErrorCode() != 0) {
            chunkRecord.setRecordingState(ProfileRecordingState.NOT_RECORDED);
        }
        synchronized (this.profilingResultLock) {
            this.profilingResult = profilingResult;
            Consumer<File> consumer = this.resultListener;
            if (consumer != null) {
                consumer.accept(processResult(profilingResult));
                this.resultListener = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteTraceFile(File file) {
        if (file == null || file.delete()) {
            return;
        }
        this.logger.log(SentryLevel.WARNING, "Failed to delete late Perfetto trace file %s", file.getPath());
    }

    private File processResult(ProfilingResult profilingResult) {
        int errorCode = profilingResult.getErrorCode();
        ChunkRecord chunkRecord = this.chunkRecord;
        if (errorCode != 0) {
            if (errorCode == 1 || errorCode == 2) {
                this.logger.log(SentryLevel.INFO, "Perfetto profiling failed: %s. To disable during development run: adb shell device_config put profiling_testing rate_limiter.disabled true", errorCodeToString(errorCode));
            } else {
                this.logger.log(SentryLevel.WARNING, "Perfetto profiling failed with %s (error code %d): %s. See https://developer.android.com/reference/android/os/ProfilingResult", errorCodeToString(errorCode), Integer.valueOf(errorCode), profilingResult.getErrorMessage());
            }
            return null;
        }
        String resultFilePath = profilingResult.getResultFilePath();
        if (resultFilePath == null) {
            if (chunkRecord != null) {
                chunkRecord.setRecordingState(ProfileRecordingState.NOT_RECORDED);
            }
            this.logger.log(SentryLevel.WARNING, "Perfetto profiling result file path is null.", new Object[0]);
            return null;
        }
        File file = new File(resultFilePath);
        if (file.exists() && file.length() != 0) {
            return file;
        }
        if (chunkRecord != null) {
            chunkRecord.setRecordingState(ProfileRecordingState.NOT_RECORDED);
        }
        this.logger.log(SentryLevel.WARNING, "Perfetto trace file does not exist or is empty.", new Object[0]);
        return null;
    }

    private static String errorCodeToString(int i) {
        if (i == 1) {
            return "ERROR_FAILED_RATE_LIMIT_SYSTEM";
        }
        if (i == 2) {
            return "ERROR_FAILED_RATE_LIMIT_PROCESS";
        }
        if (i == 3) {
            return "ERROR_FAILED_PROFILING_IN_PROGRESS";
        }
        if (i == 5) {
            return "ERROR_FAILED_POST_PROCESSING";
        }
        if (i == 7) {
            return "ERROR_FAILED_INVALID_REQUEST";
        }
        if (i == 8) {
            return "ERROR_UNKNOWN";
        }
        return "UNKNOWN_ERROR_CODE";
    }
}

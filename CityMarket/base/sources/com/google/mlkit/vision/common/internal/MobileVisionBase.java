package com.google.mlkit.vision.common.internal;

import J5.C0689a5;
import J6.b;
import W5.C1237b;
import W5.InterfaceC1241f;
import W5.m;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC1493p;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.vision.common.InputImage;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p275r5.C3241j;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, InterfaceC1493p {
    public static final /* synthetic */ int zza = 0;
    private static final C3241j zzb = new C3241j("MobileVisionBase", "");
    private final AtomicBoolean zzc = new AtomicBoolean(false);
    private final MLTask zzd;
    private final C1237b zze;
    private final Executor zzf;
    private final Task zzg;

    public MobileVisionBase(@NonNull MLTask<DetectionResultT, InputImage> mLTask, @NonNull Executor executor) {
        this.zzd = mLTask;
        C1237b c1237b = new C1237b();
        this.zze = c1237b;
        this.zzf = executor;
        mLTask.pin();
        this.zzg = mLTask.callAfterLoad(executor, new Callable() { // from class: com.google.mlkit.vision.common.internal.zzb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = MobileVisionBase.zza;
                return null;
            }
        }, c1237b.f8919a).c(new InterfaceC1241f() { // from class: com.google.mlkit.vision.common.internal.zzc
            @Override // W5.InterfaceC1241f
            public final void onFailure(Exception exc) {
                MobileVisionBase.zzb.c("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    @B(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (this.zzc.getAndSet(true)) {
            return;
        }
        this.zze.a();
        this.zzd.unpin(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> closeWithTask() {
        if (this.zzc.getAndSet(true)) {
            return m.e(null);
        }
        this.zze.a();
        return this.zzd.unpinWithTask(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> getInitTaskBase() {
        return this.zzg;
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Bitmap bitmap, int i10) {
        return processBase(InputImage.fromBitmap(bitmap, i10));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i10) {
        return processBase(InputImage.fromMediaImage(image, i10));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i10, @NonNull Matrix matrix) {
        return processBase(InputImage.fromMediaImage(image, i10, matrix));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        return processBase(InputImage.fromByteBuffer(byteBuffer, i10, i11, i12, i13));
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull final b bVar) {
        C3247p.i(bVar, "MlImage can not be null");
        if (this.zzc.get()) {
            return m.d(new MlKitException("This detector is already closed!", 14));
        }
        if (bVar.f3803c < 32 || bVar.f3804d < 32) {
            return m.d(new MlKitException("MlImage width and height should be at least 32!", 3));
        }
        b bVar2 = new b.a(bVar, null).f3806a;
        synchronized (bVar2) {
            bVar2.f3805e++;
        }
        return this.zzd.callAfterLoad(this.zzf, new Callable() { // from class: com.google.mlkit.vision.common.internal.zzd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzb(bVar);
            }
        }, this.zze.f8919a).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.vision.common.internal.zze
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                b bVar3 = bVar;
                int i10 = MobileVisionBase.zza;
                bVar3.close();
            }
        });
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull final InputImage inputImage) {
        C3247p.i(inputImage, "InputImage can not be null");
        if (this.zzc.get()) {
            return m.d(new MlKitException("This detector is already closed!", 14));
        }
        if (inputImage.getWidth() < 32 || inputImage.getHeight() < 32) {
            return m.d(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.zzd.callAfterLoad(this.zzf, new Callable() { // from class: com.google.mlkit.vision.common.internal.zza
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(inputImage);
            }
        }, this.zze.f8919a);
    }

    public final /* synthetic */ Object zza(InputImage inputImage) {
        C0689a5 c0689a5E = C0689a5.e();
        c0689a5E.a();
        try {
            Object objRun = this.zzd.run(inputImage);
            c0689a5E.close();
            return objRun;
        } catch (Throwable th) {
            try {
                c0689a5E.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final /* synthetic */ Object zzb(b bVar) throws MlKitException {
        InputImage inputImageConvertMlImagetoInputImage = CommonConvertUtils.convertMlImagetoInputImage(bVar);
        if (inputImageConvertMlImagetoInputImage != null) {
            return this.zzd.run(inputImageConvertMlImagetoInputImage);
        }
        throw new MlKitException("Current type of MlImage is not supported.", 13);
    }
}

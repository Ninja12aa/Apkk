package com.google.android.gms.tflite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.tensorflow.lite.InterpreterApi;
import org.tensorflow.lite.Tensor;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
final class zzd implements InterpreterApi {
    NativeInterpreterWrapper zza;
    private final String[] zzb = getSignatureKeys();

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(File file, zzc zzcVar) {
        this.zza = new NativeInterpreterWrapper(file.getAbsolutePath(), zzcVar);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final void allocateTensors() {
        zza();
        this.zza.zzj();
    }

    @Override // org.tensorflow.lite.InterpreterApi, java.lang.AutoCloseable
    public final void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.zza;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.zza = null;
        }
    }

    protected final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final int getInputIndex(String str) {
        zza();
        return this.zza.zza(str);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final Tensor getInputTensor(int i) {
        zza();
        return this.zza.zze(i);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final int getInputTensorCount() {
        zza();
        return this.zza.zzb();
    }

    public final Tensor getInputTensorFromSignature(String str, String str2) {
        zza();
        if (str2 == null) {
            String[] strArr = this.zzb;
            if (strArr.length == 1) {
                str2 = strArr[0];
            }
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: ".concat(String.valueOf(Arrays.toString(this.zzb))));
        }
        return this.zza.zzf(str, str2);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final Long getLastNativeInferenceDurationNanoseconds() {
        zza();
        return this.zza.zzi();
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final int getOutputIndex(String str) {
        zza();
        return this.zza.zzc(str);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final Tensor getOutputTensor(int i) {
        zza();
        return this.zza.zzg(i);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final int getOutputTensorCount() {
        zza();
        return this.zza.zzd();
    }

    public final Tensor getOutputTensorFromSignature(String str, String str2) {
        zza();
        if (str2 == null) {
            String[] strArr = this.zzb;
            if (strArr.length == 1) {
                str2 = strArr[0];
            }
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: ".concat(String.valueOf(Arrays.toString(this.zzb))));
        }
        return this.zza.zzh(str, str2);
    }

    public final String[] getSignatureInputs(String str) {
        zza();
        return this.zza.zzn(str);
    }

    public final String[] getSignatureKeys() {
        zza();
        return this.zza.zzo();
    }

    public final String[] getSignatureOutputs(String str) {
        zza();
        return this.zza.zzp(str);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final void resizeInput(int i, int[] iArr) {
        zza();
        this.zza.zzk(i, iArr, false);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final void run(Object obj, Object obj2) {
        Object[] objArr = {obj};
        HashMap hashMap = new HashMap();
        hashMap.put(0, obj2);
        runForMultipleInputsOutputs(objArr, hashMap);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final void runForMultipleInputsOutputs(Object[] objArr, Map map) {
        zza();
        this.zza.zzl(objArr, map);
    }

    public final void runSignature(Map map, Map map2) {
        zza();
        runSignature(map, map2, null);
    }

    final void zza() {
        if (this.zza == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(ByteBuffer byteBuffer, zzc zzcVar) {
        this.zza = new NativeInterpreterWrapper(byteBuffer, zzcVar);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public final void resizeInput(int i, int[] iArr, boolean z) {
        zza();
        this.zza.zzk(i, iArr, z);
    }

    public final void runSignature(Map map, Map map2, String str) {
        zza();
        if (str == null) {
            String[] strArr = this.zzb;
            if (strArr.length == 1) {
                str = strArr[0];
            }
        }
        if (str == null) {
            throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: ".concat(String.valueOf(Arrays.toString(this.zzb))));
        }
        this.zza.zzm(map, map2, str);
    }
}

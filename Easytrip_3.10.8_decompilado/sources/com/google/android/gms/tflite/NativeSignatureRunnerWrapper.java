package com.google.android.gms.tflite;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
final class NativeSignatureRunnerWrapper {
    private final long zza;
    private final long zzb;
    private boolean zzc = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeSignatureRunnerWrapper(long j, long j2, String str) {
        this.zzb = j2;
        long nativeGetSignatureRunner = nativeGetSignatureRunner(j, str);
        this.zza = nativeGetSignatureRunner;
        if (nativeGetSignatureRunner != -1) {
            return;
        }
        throw new IllegalArgumentException("Input error: Signature " + str + " not found.");
    }

    private static native void nativeAllocateTensors(long j, long j2);

    private static native int nativeGetInputIndex(long j, String str);

    private static native int nativeGetOutputIndex(long j, String str);

    private static native long nativeGetSignatureRunner(long j, String str);

    private static native int nativeGetSubgraphIndex(long j);

    private static native String[] nativeInputNames(long j);

    private static native void nativeInvoke(long j, long j2);

    private static native String[] nativeOutputNames(long j);

    private static native boolean nativeResizeInput(long j, long j2, String str, int[] iArr);

    public final int zza(String str) {
        int nativeGetInputIndex = nativeGetInputIndex(this.zza, str);
        if (nativeGetInputIndex != -1) {
            return nativeGetInputIndex;
        }
        throw new IllegalArgumentException("Input error: input " + str + " not found.");
    }

    public final int zzb(String str) {
        int nativeGetOutputIndex = nativeGetOutputIndex(this.zza, str);
        if (nativeGetOutputIndex != -1) {
            return nativeGetOutputIndex;
        }
        throw new IllegalArgumentException("Input error: output " + str + " not found.");
    }

    public final int zzc() {
        return nativeGetSubgraphIndex(this.zza);
    }

    public final TensorImpl zzd(String str) {
        return TensorImpl.zzc(this.zza, str);
    }

    public final TensorImpl zze(String str) {
        return TensorImpl.zzd(this.zza, str);
    }

    public final void zzf() {
        if (this.zzc) {
            return;
        }
        nativeAllocateTensors(this.zza, this.zzb);
        this.zzc = true;
    }

    public final void zzg() {
        nativeInvoke(this.zza, this.zzb);
    }

    public final boolean zzh(String str, int[] iArr) {
        this.zzc = false;
        return nativeResizeInput(this.zza, this.zzb, str, iArr);
    }

    public final String[] zzi() {
        return nativeInputNames(this.zza);
    }

    public final String[] zzj() {
        return nativeOutputNames(this.zza);
    }
}

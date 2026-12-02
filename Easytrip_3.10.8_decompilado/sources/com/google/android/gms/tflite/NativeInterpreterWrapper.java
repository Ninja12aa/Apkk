package com.google.android.gms.tflite;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.DelegateFactory;
import org.tensorflow.lite.InterpreterApi;
import org.tensorflow.lite.RuntimeFlavor;
import org.tensorflow.lite.TensorFlowLite;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
class NativeInterpreterWrapper implements AutoCloseable {
    private static final RuntimeFlavor zzc = RuntimeFlavor.SYSTEM;
    long zza;
    long zzb;
    private long zzd;
    private ByteBuffer zzf;
    private Map zzg;
    private Map zzh;
    private Map zzi;
    private TensorImpl[] zzj;
    private TensorImpl[] zzk;
    private long zze = 0;
    private long inferenceDurationNanoseconds = -1;
    private boolean zzl = false;
    private final List zzm = new ArrayList();
    private final List zzn = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeInterpreterWrapper(String str, zzc zzcVar) {
        TensorFlowLite.init();
        long createErrorReporter = createErrorReporter(512);
        zzs(createErrorReporter, createModel(str, createErrorReporter), zzcVar);
    }

    private static native long allocateTensors(long j, long j2);

    private static native long createCancellationFlag(long j);

    private static native long createErrorReporter(int i);

    private static native long createInterpreter(long j, long j2, int i, boolean z, List<Long> list);

    private static native long createModel(String str, long j);

    private static native long createModelWithBuffer(ByteBuffer byteBuffer, long j);

    private static native void delete(long j, long j2, long j3);

    private static native long deleteCancellationFlag(long j);

    private static native int getInputCount(long j);

    private static native String[] getInputNames(long j);

    private static native int getInputTensorIndex(long j, int i);

    private static native int getOutputCount(long j);

    private static native String[] getOutputNames(long j);

    private static native int getOutputTensorIndex(long j, int i);

    private static native String[] getSignatureKeys(long j);

    private static native boolean hasUnresolvedFlexOp(long j);

    private static native boolean resizeInput(long j, long j2, int i, int[] iArr, boolean z);

    private static native void run(long j, long j2);

    private final NativeSignatureRunnerWrapper zzq(String str) {
        if (this.zzi == null) {
            this.zzi = new HashMap();
        }
        if (!this.zzi.containsKey(str)) {
            this.zzi.put(str, new NativeSignatureRunnerWrapper(this.zzb, this.zza, str));
        }
        return (NativeSignatureRunnerWrapper) this.zzi.get(str);
    }

    private static Delegate zzr(List list) {
        try {
            Class<?> cls = Class.forName("com.google.android.gms.tflite.flex.FlexDelegate");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (cls.isInstance((Delegate) it.next())) {
                    return null;
                }
            }
            return (Delegate) cls.getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private final void zzs(long j, long j2, zzc zzcVar) {
        Delegate zzr;
        if (zzcVar == null) {
            zzcVar = new zzc();
        }
        if (zzcVar.getAccelerationConfig() != null) {
            zzcVar.getAccelerationConfig().apply(zzcVar);
        }
        this.zza = j;
        this.zzd = j2;
        ArrayList arrayList = new ArrayList();
        long createInterpreter = createInterpreter(j2, j, zzcVar.getNumThreads(), zzcVar.getUseXNNPACK(), arrayList);
        this.zzb = createInterpreter;
        if (hasUnresolvedFlexOp(createInterpreter) && (zzr = zzr(zzcVar.getDelegates())) != null) {
            this.zzn.add(zzr);
            this.zzm.add(zzr);
        }
        for (Delegate delegate : zzcVar.getDelegates()) {
            if (zzcVar.getRuntime() == InterpreterApi.Options.TfLiteRuntime.FROM_APPLICATION_ONLY || (delegate instanceof NnApiDelegate)) {
                this.zzm.add(delegate);
            } else {
                throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
            }
        }
        Iterator<DelegateFactory> it = zzcVar.getDelegateFactories().iterator();
        while (it.hasNext()) {
            Delegate create = it.next().create(zzc);
            this.zzn.add(create);
            this.zzm.add(create);
        }
        if (zzcVar.getUseNNAPI()) {
            NnApiDelegate nnApiDelegate = new NnApiDelegate();
            this.zzn.add(nnApiDelegate);
            this.zzm.add(nnApiDelegate);
        }
        InterpreterFactoryImpl interpreterFactoryImpl = new InterpreterFactoryImpl();
        for (Delegate delegate2 : this.zzm) {
            if (delegate2 instanceof NnApiDelegate) {
                ((NnApiDelegate) delegate2).initWithInterpreterFactoryApi(interpreterFactoryImpl);
            }
        }
        arrayList.ensureCapacity(this.zzm.size());
        Iterator it2 = this.zzm.iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((Delegate) it2.next()).getNativeHandle()));
        }
        if (!arrayList.isEmpty()) {
            delete(0L, 0L, this.zzb);
            this.zzb = createInterpreter(j2, j, zzcVar.getNumThreads(), zzcVar.getUseXNNPACK(), arrayList);
        }
        if (zzcVar.isCancellable()) {
            this.zze = createCancellationFlag(this.zzb);
        }
        this.zzj = new TensorImpl[getInputCount(this.zzb)];
        this.zzk = new TensorImpl[getOutputCount(this.zzb)];
        allocateTensors(this.zzb, j);
        this.zzl = true;
    }

    private final boolean zzt() {
        if (this.zzl) {
            return false;
        }
        this.zzl = true;
        allocateTensors(this.zzb, this.zza);
        for (TensorImpl tensorImpl : this.zzk) {
            if (tensorImpl != null) {
                tensorImpl.zzh();
            }
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.zzj;
            if (i >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i];
            if (tensorImpl != null) {
                tensorImpl.zze();
                this.zzj[i] = null;
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.zzk;
            if (i2 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i2];
            if (tensorImpl2 != null) {
                tensorImpl2.zze();
                this.zzk[i2] = null;
            }
            i2++;
        }
        delete(this.zza, this.zzd, this.zzb);
        deleteCancellationFlag(this.zze);
        this.zza = 0L;
        this.zzd = 0L;
        this.zzb = 0L;
        this.zze = 0L;
        this.zzf = null;
        this.zzg = null;
        this.zzh = null;
        this.zzl = false;
        this.zzm.clear();
        Iterator it = this.zzn.iterator();
        while (it.hasNext()) {
            ((Delegate) it.next()).close();
        }
        this.zzn.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zza(String str) {
        if (this.zzg == null) {
            String[] inputNames = getInputNames(this.zzb);
            this.zzg = new HashMap();
            if (inputNames != null) {
                for (int i = 0; i < inputNames.length; i++) {
                    this.zzg.put(inputNames[i], Integer.valueOf(i));
                }
            }
        }
        if (!this.zzg.containsKey(str)) {
            throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any input. Names of inputs and their indexes are %s", str, this.zzg));
        }
        return ((Integer) this.zzg.get(str)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzb() {
        return this.zzj.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzc(String str) {
        if (this.zzh == null) {
            String[] outputNames = getOutputNames(this.zzb);
            this.zzh = new HashMap();
            if (outputNames != null) {
                for (int i = 0; i < outputNames.length; i++) {
                    this.zzh.put(outputNames[i], Integer.valueOf(i));
                }
            }
        }
        if (!this.zzh.containsKey(str)) {
            throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any output. Names of outputs and their indexes are %s", str, this.zzh));
        }
        return ((Integer) this.zzh.get(str)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzd() {
        return this.zzk.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TensorImpl zze(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.zzj;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.zzb;
                TensorImpl zzb = TensorImpl.zzb(j, getInputTensorIndex(j, i));
                tensorImplArr[i] = zzb;
                return zzb;
            }
        }
        throw new IllegalArgumentException("Invalid input Tensor index: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TensorImpl zzg(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.zzk;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.zzb;
                TensorImpl zzb = TensorImpl.zzb(j, getOutputTensorIndex(j, i));
                tensorImplArr[i] = zzb;
                return zzb;
            }
        }
        throw new IllegalArgumentException("Invalid output Tensor index: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Long zzi() {
        long j = this.inferenceDurationNanoseconds;
        if (j < 0) {
            return null;
        }
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzj() {
        zzt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzk(int i, int[] iArr, boolean z) {
        if (resizeInput(this.zzb, this.zza, i, iArr, z)) {
            this.zzl = false;
            TensorImpl tensorImpl = this.zzj[i];
            if (tensorImpl != null) {
                tensorImpl.zzh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzl(Object[] objArr, Map map) {
        this.inferenceDurationNanoseconds = -1L;
        if (objArr == null || objArr.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map != null) {
            for (int i = 0; i < objArr.length; i++) {
                int[] zzj = zze(i).zzj(objArr[i]);
                if (zzj != null) {
                    zzk(i, zzj, false);
                }
            }
            boolean zzt = zzt();
            for (int i2 = 0; i2 < objArr.length; i2++) {
                zze(i2).zzi(objArr[i2]);
            }
            long nanoTime = System.nanoTime();
            run(this.zzb, this.zza);
            long nanoTime2 = System.nanoTime() - nanoTime;
            if (zzt) {
                for (TensorImpl tensorImpl : this.zzk) {
                    if (tensorImpl != null) {
                        tensorImpl.zzh();
                    }
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    zzg(((Integer) entry.getKey()).intValue()).zzf(entry.getValue());
                }
            }
            this.inferenceDurationNanoseconds = nanoTime2;
            return;
        }
        throw new IllegalArgumentException("Input error: Outputs should not be null.");
    }

    public final void zzm(Map map, Map map2, String str) {
        this.inferenceDurationNanoseconds = -1L;
        if (map == null || map.isEmpty()) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map2 == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        NativeSignatureRunnerWrapper zzq = zzq(str);
        if (zzq.zzc() == 0) {
            Object[] objArr = new Object[map.size()];
            for (Map.Entry entry : map.entrySet()) {
                objArr[zzq.zza((String) entry.getKey())] = entry.getValue();
            }
            TreeMap treeMap = new TreeMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                treeMap.put(Integer.valueOf(zzq.zzb((String) entry2.getKey())), entry2.getValue());
            }
            zzl(objArr, treeMap);
            return;
        }
        for (Map.Entry entry3 : map.entrySet()) {
            int[] zzj = zzf((String) entry3.getKey(), str).zzj(entry3.getValue());
            if (zzj != null) {
                try {
                    zzq.zzh((String) entry3.getKey(), zzj);
                } catch (IllegalArgumentException e) {
                    throw ((IllegalArgumentException) new IllegalArgumentException(String.format("Tensor passed for input '%s' of signature '%s' has different shape than expected", entry3.getKey(), str)).initCause(e));
                }
            }
        }
        zzq.zzf();
        for (Map.Entry entry4 : map.entrySet()) {
            zzq.zzd((String) entry4.getKey()).zzi(entry4.getValue());
        }
        long nanoTime = System.nanoTime();
        zzq.zzg();
        long nanoTime2 = System.nanoTime() - nanoTime;
        for (Map.Entry entry5 : map2.entrySet()) {
            if (entry5.getValue() != null) {
                zzq.zze((String) entry5.getKey()).zzf(entry5.getValue());
            }
        }
        this.inferenceDurationNanoseconds = nanoTime2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String[] zzn(String str) {
        return zzq(str).zzi();
    }

    public final String[] zzo() {
        return getSignatureKeys(this.zzb);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String[] zzp(String str) {
        return zzq(str).zzj();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TensorImpl zzf(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Invalid input tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper zzq = zzq(str2);
        if (zzq.zzc() == 0) {
            return zze(zzq.zza(str));
        }
        return zzq.zzd(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TensorImpl zzh(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Invalid output tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper zzq = zzq(str2);
        if (zzq.zzc() == 0) {
            return zzg(zzq.zzb(str));
        }
        return zzq.zze(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeInterpreterWrapper(ByteBuffer byteBuffer, zzc zzcVar) {
        TensorFlowLite.init();
        if (byteBuffer == null || (!(byteBuffer instanceof MappedByteBuffer) && (!byteBuffer.isDirect() || byteBuffer.order() != ByteOrder.nativeOrder()))) {
            throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
        }
        this.zzf = byteBuffer;
        long createErrorReporter = createErrorReporter(512);
        zzs(createErrorReporter, createModelWithBuffer(this.zzf, createErrorReporter), zzcVar);
    }
}

package com.google.mlkit.vision.face.internal;

import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_face.zzda;
import com.google.android.gms.internal.mlkit_vision_face.zzdb;
import com.google.android.gms.internal.mlkit_vision_face.zzdc;
import com.google.android.gms.internal.mlkit_vision_face.zzhw;
import com.google.android.gms.internal.mlkit_vision_face.zzig;
import com.google.android.gms.internal.mlkit_vision_face.zzih;
import com.google.android.gms.internal.mlkit_vision_face.zzil;
import com.google.android.gms.internal.mlkit_vision_face.zzis;
import com.google.android.gms.internal.mlkit_vision_face.zzit;
import com.google.android.gms.internal.mlkit_vision_face.zziv;
import com.google.android.gms.internal.mlkit_vision_face.zzjh;
import com.google.android.gms.internal.mlkit_vision_face.zzji;
import com.google.android.gms.internal.mlkit_vision_face.zzky;
import com.google.android.gms.internal.mlkit_vision_face.zzla;
import com.google.android.gms.internal.mlkit_vision_face.zzlc;
import com.google.android.gms.internal.mlkit_vision_face.zzld;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.BitmapInStreamingChecker;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes2.dex */
public final class zzh extends MLTask<List<Face>, InputImage> {
    static final AtomicBoolean zza = new AtomicBoolean(true);
    private static final ImageUtils zzb = ImageUtils.getInstance();
    private final FaceDetectorOptions zzc;
    private final zzla zzd;
    private final zzlc zze;
    private final zzb zzf;
    private boolean zzg;
    private final BitmapInStreamingChecker zzh = new BitmapInStreamingChecker();

    public zzh(zzla zzlaVar, FaceDetectorOptions faceDetectorOptions, zzb zzbVar) {
        Preconditions.checkNotNull(faceDetectorOptions, "FaceDetectorOptions can not be null");
        this.zzc = faceDetectorOptions;
        this.zzd = zzlaVar;
        this.zzf = zzbVar;
        this.zze = zzlc.zza(MlKitContext.getInstance().getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzd(List<Face> list) {
        Iterator<Face> it = list.iterator();
        while (it.hasNext()) {
            it.next().zzc(-1);
        }
    }

    private final synchronized void zzg(final zzis zzisVar, long j, final InputImage inputImage, final int i, final int i2) {
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.zzd.zzb(new zzky() { // from class: com.google.mlkit.vision.face.internal.zzg
            @Override // com.google.android.gms.internal.mlkit_vision_face.zzky
            public final zzld zza() {
                return zzh.this.zze(elapsedRealtime, zzisVar, i, i2, inputImage);
            }
        }, zzit.ON_DEVICE_FACE_DETECT);
        zzdb zzdbVar = new zzdb();
        zzdbVar.zzc(zzisVar);
        zzdbVar.zzd(Boolean.valueOf(zza.get()));
        zzdbVar.zza(Integer.valueOf(i));
        zzdbVar.zze(Integer.valueOf(i2));
        zzdbVar.zzb(zzj.zza(this.zzc));
        this.zzd.zzf(zzdbVar.zzf(), elapsedRealtime, zzit.AGGREGATED_ON_DEVICE_FACE_DETECTION, new zzf(this));
        long currentTimeMillis = System.currentTimeMillis();
        this.zze.zzc(true != this.zzg ? 24303 : 24304, zzisVar.zza(), currentTimeMillis - elapsedRealtime, currentTimeMillis);
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    public final synchronized void load() throws MlKitException {
        this.zzg = this.zzf.zzd();
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    public final synchronized void release() {
        this.zzf.zzb();
        zza.set(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r2 = (java.util.List) com.google.android.gms.common.internal.Preconditions.checkNotNull(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0116 A[Catch: MlKitException -> 0x012c, all -> 0x014b, TryCatch #1 {MlKitException -> 0x012c, blocks: (B:16:0x0107, B:21:0x011b, B:32:0x0116, B:33:0x010d, B:51:0x00ac, B:53:0x00d2, B:55:0x00e1, B:62:0x00f4, B:67:0x00ff), top: B:50:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010d A[Catch: MlKitException -> 0x012c, all -> 0x014b, TryCatch #1 {MlKitException -> 0x012c, blocks: (B:16:0x0107, B:21:0x011b, B:32:0x0116, B:33:0x010d, B:51:0x00ac, B:53:0x00d2, B:55:0x00e1, B:62:0x00f4, B:67:0x00ff), top: B:50:0x00ac }] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    @Override // com.google.mlkit.common.sdkinternal.MLTask
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<Face> run(InputImage inputImage) throws MlKitException {
        long j;
        zzis zzisVar;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.zzh.check(inputImage);
        try {
            Pair<List<Face>, List<Face>> zza2 = this.zzf.zza(inputImage);
            List list = (List) zza2.first;
            List list2 = (List) zza2.second;
            if (list == null && list2 == null) {
                throw new MlKitException("No detector is enabled", 13);
            }
            if (list2 == null) {
                ArrayList arrayList2 = (List) Preconditions.checkNotNull(list);
                arrayList = arrayList2;
                j = elapsedRealtime;
                zzg(zzis.NO_ERROR, j, inputImage, list2 != null ? 0 : list2.size(), list != null ? 0 : list.size());
                zza.set(false);
            } else {
                HashSet hashSet = new HashSet();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    Face face = (Face) it3.next();
                    Iterator it4 = list.iterator();
                    boolean z = false;
                    while (it4.hasNext()) {
                        Face face2 = (Face) it4.next();
                        if (face.getBoundingBox() != null && face2.getBoundingBox() != null) {
                            Rect boundingBox = face.getBoundingBox();
                            Rect boundingBox2 = face2.getBoundingBox();
                            if (boundingBox.intersect(boundingBox2)) {
                                it = it3;
                                it2 = it4;
                                j = elapsedRealtime;
                                double min = (Math.min(boundingBox.right, boundingBox2.right) - Math.max(boundingBox.left, boundingBox2.left)) * (Math.min(boundingBox.bottom, boundingBox2.bottom) - Math.max(boundingBox.top, boundingBox2.top));
                                try {
                                    if (min / ((((boundingBox.right - boundingBox.left) * (boundingBox.bottom - boundingBox.top)) + ((boundingBox2.right - boundingBox2.left) * (boundingBox2.bottom - boundingBox2.top))) - min) > 0.6d) {
                                        face2.zzb(face.zza());
                                        z = true;
                                    }
                                    hashSet.add(face2);
                                    it3 = it;
                                    it4 = it2;
                                    elapsedRealtime = j;
                                } catch (MlKitException e) {
                                    e = e;
                                    if (e.getErrorCode() == 14) {
                                        zzisVar = zzis.MODEL_NOT_DOWNLOADED;
                                    } else {
                                        zzisVar = zzis.UNKNOWN_ERROR;
                                    }
                                    zzg(zzisVar, j, inputImage, 0, 0);
                                    throw e;
                                }
                            }
                        }
                        it = it3;
                        it2 = it4;
                        j = elapsedRealtime;
                        hashSet.add(face2);
                        it3 = it;
                        it4 = it2;
                        elapsedRealtime = j;
                    }
                    Iterator it5 = it3;
                    long j2 = elapsedRealtime;
                    if (!z) {
                        hashSet.add(face);
                    }
                    it3 = it5;
                    elapsedRealtime = j2;
                }
                j = elapsedRealtime;
                arrayList = new ArrayList(hashSet);
                zzg(zzis.NO_ERROR, j, inputImage, list2 != null ? 0 : list2.size(), list != null ? 0 : list.size());
                zza.set(false);
            }
        } catch (MlKitException e2) {
            e = e2;
            j = elapsedRealtime;
        }
        return arrayList;
    }

    public final /* synthetic */ zzld zze(long j, zzis zzisVar, int i, int i2, InputImage inputImage) {
        zzih zzihVar;
        zzjh zzjhVar = new zzjh();
        zzil zzilVar = new zzil();
        zzilVar.zzc(Long.valueOf(j));
        zzilVar.zzd(zzisVar);
        zzilVar.zze(Boolean.valueOf(zza.get()));
        zzilVar.zza(true);
        zzilVar.zzb(true);
        zzjhVar.zzg(zzilVar.zzf());
        zzjhVar.zze(zzj.zza(this.zzc));
        zzjhVar.zzd(Integer.valueOf(i));
        zzjhVar.zzh(Integer.valueOf(i2));
        ImageUtils imageUtils = zzb;
        int mobileVisionImageFormat = imageUtils.getMobileVisionImageFormat(inputImage);
        int mobileVisionImageSize = imageUtils.getMobileVisionImageSize(inputImage);
        zzig zzigVar = new zzig();
        if (mobileVisionImageFormat == -1) {
            zzihVar = zzih.BITMAP;
        } else if (mobileVisionImageFormat == 35) {
            zzihVar = zzih.YUV_420_888;
        } else if (mobileVisionImageFormat == 842094169) {
            zzihVar = zzih.YV12;
        } else if (mobileVisionImageFormat == 16) {
            zzihVar = zzih.NV16;
        } else if (mobileVisionImageFormat == 17) {
            zzihVar = zzih.NV21;
        } else {
            zzihVar = zzih.UNKNOWN_FORMAT;
        }
        zzigVar.zza(zzihVar);
        zzigVar.zzb(Integer.valueOf(mobileVisionImageSize));
        zzjhVar.zzf(zzigVar.zzd());
        zzji zzi = zzjhVar.zzi();
        zziv zzivVar = new zziv();
        zzivVar.zze(Boolean.valueOf(this.zzg));
        zzivVar.zzf(zzi);
        return zzld.zzd(zzivVar);
    }

    public final /* synthetic */ zzld zzf(zzdc zzdcVar, int i, zzhw zzhwVar) {
        zziv zzivVar = new zziv();
        zzivVar.zze(Boolean.valueOf(this.zzg));
        zzda zzdaVar = new zzda();
        zzdaVar.zza(Integer.valueOf(i));
        zzdaVar.zzc(zzdcVar);
        zzdaVar.zzb(zzhwVar);
        zzivVar.zzc(zzdaVar.zze());
        return zzld.zzd(zzivVar);
    }
}

package com.google.android.gms.vision.face.mlkit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.media.Image;
import android.os.Build;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzaa;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzaf;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzah;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzai;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzal;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzan;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzao;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzau;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzax;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzay;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzba;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbb;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbd;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbh;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbi;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbj;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbm;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbn;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbo;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzbp;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlb;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlk;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlm;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlo;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlq;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzls;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlx;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzqs;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzqu;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzrb;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzrf;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzrg;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzrk;
import com.google.android.gms.vision.face.FaceDetectorV2Jni;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zza extends zzls {
    private static final GmsLogger zza = new GmsLogger("FaceDetector", "");
    private final Context zzb;
    private final zzlo zzc;
    private final zzbc zzd;
    private final FaceDetectorV2Jni zze;
    private final zzb zzf;
    private final zzlb zzg;
    private long zzh = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(Context context, zzlo zzloVar, FaceDetectorV2Jni faceDetectorV2Jni, zzb zzbVar) {
        this.zzb = context;
        this.zzc = zzloVar;
        boolean z = false;
        boolean z2 = zzloVar.zzc() == 2;
        zzbn zza2 = zzbo.zza();
        zza2.zza("models");
        zzbo zzp = zza2.zzp();
        zzbb zzb = zzbc.zzb();
        zzbd zza3 = zzbe.zza();
        zza3.zzb(zzp);
        zza3.zza(zzp);
        zza3.zzc(zzp);
        zzb.zzd(zza3);
        zzan zza4 = zzao.zza();
        zza4.zza(zzp);
        zza4.zzb(zzp);
        zzb.zza(zza4);
        zzbi zza5 = zzbj.zza();
        zza5.zzb(zzp);
        zza5.zzc(zzp);
        zza5.zzd(zzp);
        zza5.zza(zzp);
        zzb.zzf(zza5);
        zzb.zzi(z2);
        if (!z2 && zzloVar.zzf()) {
            z = true;
        }
        zzb.zzc(z);
        zzb.zzg(zzloVar.zza());
        zzb.zzj(true);
        if (z2) {
            zzb.zzh(zzbm.SELFIE);
            zzb.zze(zzbh.CONTOUR_LANDMARKS);
        } else {
            int zze = zzloVar.zze();
            if (zze == 1) {
                zzb.zzh(zzbm.FAST);
            } else if (zze == 2) {
                zzb.zzh(zzbm.ACCURATE);
            }
            int zzd = zzloVar.zzd();
            if (zzd == 1) {
                zzb.zze(zzbh.NO_LANDMARK);
            } else if (zzd == 2) {
                zzb.zze(zzbh.ALL_LANDMARKS);
            }
            int zzb2 = zzloVar.zzb();
            if (zzb2 == 1) {
                zzb.zzb(zzar.NO_CLASSIFICATION);
            } else if (zzb2 == 2) {
                zzb.zzb(zzar.ALL_CLASSIFICATIONS);
            }
        }
        this.zzd = zzb.zzp();
        this.zze = faceDetectorV2Jni;
        this.zzf = zzbVar;
        this.zzg = zzlb.zza(context);
        zzaa.zze(context);
    }

    static void zzd(zzlb zzlbVar, int i, long j, long j2) {
        if (zzrk.zzc()) {
            zzlbVar.zzc(25503, i, j, j2);
        }
    }

    private static zzal zzf(int i) {
        if (i == 0) {
            return zzal.ROTATION_0;
        }
        if (i == 1) {
            return zzal.ROTATION_270;
        }
        if (i == 2) {
            return zzal.ROTATION_180;
        }
        if (i == 3) {
            return zzal.ROTATION_90;
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Unsupported rotation degree: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private final List<zzlq> zzg(zzba zzbaVar) {
        float f;
        float f2;
        float f3;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        char c;
        ArrayList arrayList3 = new ArrayList();
        for (zzrg zzrgVar : zzbaVar.zzc().zzf()) {
            int i3 = -1;
            int i4 = 1;
            if (this.zzd.zza() == zzar.ALL_CLASSIFICATIONS) {
                float f4 = -1.0f;
                float f5 = -1.0f;
                float f6 = -1.0f;
                for (zzqs zzqsVar : zzrgVar.zzo()) {
                    String zzf = zzqsVar.zzf();
                    int hashCode = zzf.hashCode();
                    if (hashCode == -1940789646) {
                        if (zzf.equals("left_eye_closed")) {
                            c = 1;
                        }
                        c = 65535;
                    } else if (hashCode != -1837755075) {
                        if (hashCode == 105428 && zzf.equals("joy")) {
                            c = 0;
                        }
                        c = 65535;
                    } else {
                        if (zzf.equals("right_eye_closed")) {
                            c = 2;
                        }
                        c = 65535;
                    }
                    if (c == 0) {
                        f5 = zzqsVar.zzc();
                    } else if (c == 1) {
                        f6 = 1.0f - zzqsVar.zzc();
                    } else if (c == 2) {
                        f4 = 1.0f - zzqsVar.zzc();
                    }
                }
                f2 = f4;
                f3 = f5;
                f = f6;
            } else {
                f = -1.0f;
                f2 = -1.0f;
                f3 = -1.0f;
            }
            int i5 = 7;
            if (this.zzd.zzd() == zzbh.ALL_LANDMARKS) {
                List<zzrf> zzE = zzrgVar.zzE();
                ArrayList arrayList4 = new ArrayList();
                for (zzrf zzrfVar : zzE) {
                    zzrb zzf2 = zzrfVar.zzf();
                    zzax zzaxVar = zzax.CONTOUR_UNKNOWN;
                    zzrb zzrbVar = zzrb.LEFT_EYE;
                    int ordinal = zzf2.ordinal();
                    if (ordinal == 0) {
                        i2 = 4;
                    } else if (ordinal == i4) {
                        i2 = 10;
                    } else if (ordinal == i5) {
                        i2 = 6;
                    } else if (ordinal == 26) {
                        i2 = 3;
                    } else if (ordinal != 27) {
                        switch (ordinal) {
                            case 9:
                                i2 = 0;
                                break;
                            case 10:
                                i2 = 5;
                                break;
                            case 11:
                                i2 = 11;
                                break;
                            default:
                                switch (ordinal) {
                                    case 34:
                                        i2 = 1;
                                        break;
                                    case 35:
                                        i2 = 7;
                                        break;
                                    case 36:
                                        i2 = 2;
                                        break;
                                    case 37:
                                        i2 = 8;
                                        break;
                                    default:
                                        GmsLogger gmsLogger = zza;
                                        String valueOf = String.valueOf(zzf2);
                                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
                                        sb.append("Unknown landmark type: ");
                                        sb.append(valueOf);
                                        gmsLogger.d("FaceDetector", sb.toString());
                                        i2 = -1;
                                        break;
                                }
                        }
                    } else {
                        i2 = 9;
                    }
                    if (i2 >= 0) {
                        arrayList4.add(new zzlx(i2, new PointF(zzrfVar.zzc(), zzrfVar.zze())));
                    }
                    i5 = 7;
                    i4 = 1;
                }
                arrayList = arrayList4;
            } else {
                arrayList = new ArrayList();
            }
            if (this.zzd.zzd() == zzbh.CONTOUR_LANDMARKS) {
                List<zzay> list = (List) zzrgVar.zze(zzbp.zza);
                ArrayList arrayList5 = new ArrayList();
                for (zzay zzayVar : list) {
                    zzax zza2 = zzayVar.zza();
                    zzax zzaxVar2 = zzax.CONTOUR_UNKNOWN;
                    zzrb zzrbVar2 = zzrb.LEFT_EYE;
                    switch (zza2.ordinal()) {
                        case 1:
                            i = 1;
                            break;
                        case 2:
                            i = 2;
                            break;
                        case 3:
                            i = 3;
                            break;
                        case 4:
                            i = 4;
                            break;
                        case 5:
                            i = 5;
                            break;
                        case 6:
                            i = 6;
                            break;
                        case 7:
                            i = 7;
                            break;
                        case 8:
                            i = 8;
                            break;
                        case 9:
                            i = 9;
                            break;
                        case 10:
                            i = 10;
                            break;
                        case 11:
                            i = 11;
                            break;
                        case 12:
                            i = 12;
                            break;
                        case 13:
                            i = 13;
                            break;
                        case 14:
                            i = 14;
                            break;
                        case 15:
                            i = 15;
                            break;
                        default:
                            GmsLogger gmsLogger2 = zza;
                            int zza3 = zza2.zza();
                            StringBuilder sb2 = new StringBuilder(33);
                            sb2.append("Unknown contour type: ");
                            sb2.append(zza3);
                            gmsLogger2.d("FaceDetector", sb2.toString());
                            i = -1;
                            break;
                    }
                    if (i != i3) {
                        ArrayList arrayList6 = new ArrayList();
                        for (zzau zzauVar : zzayVar.zzd()) {
                            arrayList6.add(new PointF(zzauVar.zza(), zzauVar.zzb()));
                        }
                        arrayList5.add(new zzlm(i, arrayList6));
                        i3 = -1;
                    }
                }
                arrayList2 = arrayList5;
            } else {
                arrayList2 = new ArrayList();
            }
            zzqu zzl = zzrgVar.zzl();
            arrayList3.add(new zzlq((int) zzrgVar.zzk(), new Rect((int) zzl.zzc(), (int) zzl.zzf(), (int) zzl.zze(), (int) zzl.zzg()), zzrgVar.zzi(), zzrgVar.zzg(), zzrgVar.zzj(), f, f2, f3, zzrgVar.zzF() ? zzrgVar.zzf() : -1.0f, arrayList, arrayList2));
        }
        return arrayList3;
    }

    private final List<zzlq> zzh(ByteBuffer byteBuffer, zzlk zzlkVar, zzaf zzafVar) throws RemoteException {
        zzba zzb;
        zzah zza2 = zzai.zza();
        zza2.zze(zzlkVar.zzd());
        zza2.zzb(zzlkVar.zza());
        zza2.zzc(zzf(zzlkVar.zzc()));
        zza2.zza(zzafVar);
        if (zzlkVar.zze() > 0) {
            zza2.zzd(zzlkVar.zze() * 1000);
        }
        zzai zzp = zza2.zzp();
        if (byteBuffer.isDirect()) {
            zzb = this.zze.zzd(this.zzh, byteBuffer, zzp);
        } else if (!byteBuffer.hasArray() || byteBuffer.arrayOffset() != 0) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            zzb = this.zze.zzb(this.zzh, bArr, zzp);
        } else {
            zzb = this.zze.zzb(this.zzh, byteBuffer.array(), zzp);
        }
        return zzb != null ? zzg(zzb) : new ArrayList();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlt
    public final List<zzlq> zzb(IObjectWrapper iObjectWrapper, zzlk zzlkVar) throws RemoteException {
        long j;
        List<zzlq> zzh;
        List<zzlq> zzh2;
        zzba zzc;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentTimeMillis = System.currentTimeMillis();
        int zzb = zzlkVar.zzb();
        if (zzb != -1) {
            if (zzb != 17) {
                if (zzb == 35) {
                    if (Build.VERSION.SDK_INT >= 19) {
                        Image.Plane[] planes = ((Image) ObjectWrapper.unwrap(iObjectWrapper)).getPlanes();
                        ByteBuffer buffer = planes[0].getBuffer();
                        ByteBuffer buffer2 = planes[1].getBuffer();
                        ByteBuffer buffer3 = planes[2].getBuffer();
                        zzah zza2 = zzai.zza();
                        zza2.zze(zzlkVar.zzd());
                        zza2.zzb(zzlkVar.zza());
                        zza2.zzc(zzf(zzlkVar.zzc()));
                        if (zzlkVar.zze() > 0) {
                            zza2.zzd(zzlkVar.zze() * 1000);
                        }
                        zzai zzp = zza2.zzp();
                        if (buffer.isDirect()) {
                            zzc = this.zze.zze(this.zzh, buffer, buffer2, buffer3, planes[0].getPixelStride(), planes[1].getPixelStride(), planes[2].getPixelStride(), planes[0].getRowStride(), planes[1].getRowStride(), planes[2].getRowStride(), zzp);
                        } else if (!buffer.hasArray() || buffer.arrayOffset() != 0) {
                            byte[] bArr = new byte[buffer.remaining()];
                            buffer.get(bArr);
                            byte[] bArr2 = new byte[buffer2.remaining()];
                            buffer.get(bArr);
                            byte[] bArr3 = new byte[buffer3.remaining()];
                            buffer.get(bArr);
                            zzc = this.zze.zzc(this.zzh, bArr, bArr2, bArr3, planes[0].getPixelStride(), planes[1].getPixelStride(), planes[2].getPixelStride(), planes[0].getRowStride(), planes[1].getRowStride(), planes[2].getRowStride(), zzp);
                        } else {
                            zzc = this.zze.zzc(this.zzh, buffer.array(), buffer2.array(), buffer3.array(), planes[0].getPixelStride(), planes[1].getPixelStride(), planes[2].getPixelStride(), planes[0].getRowStride(), planes[1].getRowStride(), planes[2].getRowStride(), zzp);
                        }
                        zzh2 = zzc != null ? zzg(zzc) : new ArrayList<>();
                    }
                    int zzb2 = zzlkVar.zzb();
                    int i = Build.VERSION.SDK_INT;
                    StringBuilder sb = new StringBuilder(55);
                    sb.append("Unsupported image format ");
                    sb.append(zzb2);
                    sb.append(" at API ");
                    sb.append(i);
                    String sb2 = sb.toString();
                    Log.e("FaceDetector", sb2);
                    zzd(this.zzg, 1, currentTimeMillis, System.currentTimeMillis());
                    throw zze.zza(sb2);
                }
                if (zzb == 842094169) {
                    zzh2 = zzh((ByteBuffer) ObjectWrapper.unwrap(iObjectWrapper), zzlkVar, zzaf.YV12);
                }
                int zzb22 = zzlkVar.zzb();
                int i2 = Build.VERSION.SDK_INT;
                StringBuilder sb3 = new StringBuilder(55);
                sb3.append("Unsupported image format ");
                sb3.append(zzb22);
                sb3.append(" at API ");
                sb3.append(i2);
                String sb22 = sb3.toString();
                Log.e("FaceDetector", sb22);
                zzd(this.zzg, 1, currentTimeMillis, System.currentTimeMillis());
                throw zze.zza(sb22);
            }
            zzh2 = zzh((ByteBuffer) ObjectWrapper.unwrap(iObjectWrapper), zzlkVar, zzaf.NV21);
            zzh = zzh2;
            j = currentTimeMillis;
        } else {
            Bitmap bitmap = (Bitmap) ObjectWrapper.unwrap(iObjectWrapper);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = width * height;
            int[] iArr = new int[i3];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int ceil = (int) Math.ceil(height / 2.0d);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i3 + ((ceil + ceil) * ((int) Math.ceil(width / 2.0d))));
            int i4 = i3;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i5 < height) {
                int i8 = i7;
                int i9 = i6;
                int i10 = 0;
                while (i10 < width) {
                    int i11 = iArr[i9];
                    int i12 = width;
                    int i13 = (i11 >> 16) & 255;
                    int i14 = height;
                    int i15 = (i11 >> 8) & 255;
                    int i16 = i11 & 255;
                    int i17 = (((((i13 * (-38)) - (i15 * 74)) + (i16 * 112)) + 128) >> 8) + 128;
                    long j2 = currentTimeMillis;
                    int i18 = (((((i13 * 112) - (i15 * 94)) - (i16 * 18)) + 128) >> 8) + 128;
                    int i19 = i8 + 1;
                    allocateDirect.put(i8, (byte) Math.min(255, (((((i13 * 66) + (i15 * 129)) + (i16 * 25)) + 128) >> 8) + 16));
                    if (i5 % 2 == 0 && i9 % 2 == 0) {
                        int i20 = i4 + 1;
                        allocateDirect.put(i4, (byte) Math.min(255, i18));
                        i4 = i20 + 1;
                        allocateDirect.put(i20, (byte) Math.min(255, i17));
                    }
                    i9++;
                    i10++;
                    width = i12;
                    i8 = i19;
                    height = i14;
                    currentTimeMillis = j2;
                }
                i5++;
                i6 = i9;
                i7 = i8;
            }
            j = currentTimeMillis;
            zzh = zzh(allocateDirect, zzlkVar, zzaf.NV21);
        }
        this.zzf.zza(this.zzc, zzlkVar, zzh, SystemClock.elapsedRealtime() - elapsedRealtime);
        zzd(this.zzg, 0, j, System.currentTimeMillis());
        return zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlt
    public final void zzc() {
        this.zzh = this.zze.zza(this.zzd, this.zzb.getAssets());
        this.zzf.zzc(this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlt
    public final void zze() {
        long j = this.zzh;
        if (j > 0) {
            this.zze.zzf(j);
            this.zzh = -1L;
        }
    }
}

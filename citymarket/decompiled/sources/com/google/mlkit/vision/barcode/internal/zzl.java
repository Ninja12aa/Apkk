package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzna;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.barcode.Barcode;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import com.google.mlkit.vision.common.internal.ImageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
final class zzl implements zzi {
    private zzmr zza;
    private boolean zzb;
    private boolean zzc;
    private final Context zzd;
    private final BarcodeScannerOptions zze;

    zzl(Context context, BarcodeScannerOptions barcodeScannerOptions) {
        this.zzd = context;
        this.zze = barcodeScannerOptions;
    }

    static boolean zze(Context context) {
        return DynamiteModule.getLocalVersion(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzi
    public final boolean zza() {
        if (this.zza != null) {
            return this.zzb;
        }
        if (zze(this.zzd)) {
            this.zzb = true;
            try {
                zzmr zzd = zzd(DynamiteModule.PREFER_LOCAL, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.internal.ThickBarcodeScannerCreator");
                this.zza = zzd;
                zzd.zzd();
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init thick barcode scanner.", 14, e10);
            } catch (DynamiteModule.LoadingException e11) {
                throw new MlKitException("Failed to load the bundled barcode module.", 14, e11);
            }
        } else {
            this.zzb = false;
            try {
                zzmr zzd2 = zzd(DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
                this.zza = zzd2;
                zzd2.zzd();
            } catch (RemoteException e12) {
                throw new MlKitException("Failed to init thin barcode scanner.", 13, e12);
            } catch (DynamiteModule.LoadingException unused) {
                if (!this.zzc) {
                    OptionalModuleUtils.requestDownload(this.zzd, OptionalModuleUtils.BARCODE);
                    this.zzc = true;
                }
            }
        }
        return this.zzb;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzi
    public final List<Barcode> zzb(InputImage inputImage) {
        if (this.zza == null && !this.zzb) {
            zza();
        }
        if (this.zza == null) {
            throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
        }
        int width = inputImage.getWidth();
        if (inputImage.getFormat() == 35) {
            width = ((Image.Plane[]) Preconditions.checkNotNull(inputImage.getPlanes()))[0].getRowStride();
        }
        zzna zznaVar = new zzna(inputImage.getFormat(), width, inputImage.getHeight(), CommonConvertUtils.convertToMVRotation(inputImage.getRotationDegrees()), SystemClock.elapsedRealtime());
        try {
            List<zzmf> zzf = ((zzmr) Preconditions.checkNotNull(this.zza)).zzf(ImageUtils.getInstance().getImageDataWrapper(inputImage), zznaVar);
            ArrayList arrayList = new ArrayList();
            Iterator<zzmf> it = zzf.iterator();
            while (it.hasNext()) {
                arrayList.add(new Barcode(new zzk(it.next())));
            }
            return arrayList;
        } catch (RemoteException e10) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e10);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzi
    public final void zzc() {
        zzmr zzmrVar = this.zza;
        if (zzmrVar != null) {
            try {
                zzmrVar.zze();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.zza = null;
        }
    }

    final zzmr zzd(DynamiteModule.VersionPolicy versionPolicy, String str, String str2) {
        return zzmt.asInterface(DynamiteModule.load(this.zzd, versionPolicy, str).instantiate(str2)).newBarcodeScanner(ObjectWrapper.wrap(this.zzd), new zzmh(this.zze.zza()));
    }
}

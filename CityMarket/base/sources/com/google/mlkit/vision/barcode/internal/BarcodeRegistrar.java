package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.List;
import p261q7.a;
import p261q7.b;
import p261q7.d;
import p261q7.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        a.b bVarA = a.a(zzi.class);
        bVarA.a(i.e(MlKitContext.class));
        bVarA.f35217f = new d() { // from class: com.google.mlkit.vision.barcode.internal.zzc
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new zzi((MlKitContext) bVar.get(MlKitContext.class));
            }
        };
        a aVarB = bVarA.b();
        a.b bVarA2 = a.a(zzg.class);
        bVarA2.a(i.e(zzi.class));
        bVarA2.a(i.e(ExecutorSelector.class));
        bVarA2.a(i.e(MlKitContext.class));
        bVarA2.f35217f = new d() { // from class: com.google.mlkit.vision.barcode.internal.zzd
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new zzg((zzi) bVar.get(zzi.class), (ExecutorSelector) bVar.get(ExecutorSelector.class), (MlKitContext) bVar.get(MlKitContext.class));
            }
        };
        return zzcs.zzh(aVarB, bVarA2.b());
    }
}

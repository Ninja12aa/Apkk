package com.google.mlkit.vision.common.internal;

import J5.A5;
import J5.C5;
import J5.F5;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.z8;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p261q7.a;
import p261q7.b;
import p261q7.d;
import p261q7.i;
import p261q7.s;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        a.b bVarA = a.a(MultiFlavorDetectorCreator.class);
        bVarA.a(i.i(MultiFlavorDetectorCreator.Registration.class));
        bVarA.c(new d() { // from class: com.google.mlkit.vision.common.internal.zzf
            @Override // p261q7.d
            public final Object create(b bVar) {
                bVar.getClass();
                return new MultiFlavorDetectorCreator(bVar.e(s.a(MultiFlavorDetectorCreator.Registration.class)));
            }
        });
        a aVarB = bVarA.b();
        A5 a10 = C5.f3426b;
        Object[] objArr = {aVarB};
        z8.k(1, objArr);
        return new F5(objArr, 1);
    }
}

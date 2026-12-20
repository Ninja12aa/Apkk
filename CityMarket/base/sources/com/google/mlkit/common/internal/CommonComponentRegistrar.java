package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.AbstractC2049g;
import com.google.android.gms.internal.mlkit_common.C2029e;
import com.google.android.gms.internal.mlkit_common.C2096l;
import com.google.android.gms.internal.mlkit_common.C2105m;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.util.List;
import p261q7.a;
import p261q7.b;
import p261q7.d;
import p261q7.i;
import p261q7.s;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        a<?> aVar = SharedPrefManager.COMPONENT;
        a.b bVarA = a.a(ModelFileHelper.class);
        bVarA.a(i.e(MlKitContext.class));
        bVarA.f35217f = new d() { // from class: com.google.mlkit.common.internal.zza
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new ModelFileHelper((MlKitContext) bVar.get(MlKitContext.class));
            }
        };
        a aVarB = bVarA.b();
        a.b bVarA2 = a.a(MlKitThreadPool.class);
        bVarA2.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzb
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new MlKitThreadPool();
            }
        };
        a aVarB2 = bVarA2.b();
        a.b bVarA3 = a.a(RemoteModelManager.class);
        bVarA3.a(i.i(RemoteModelManager.RemoteModelManagerRegistration.class));
        bVarA3.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzc
            @Override // p261q7.d
            public final Object create(b bVar) {
                bVar.getClass();
                return new RemoteModelManager(bVar.e(s.a(RemoteModelManager.RemoteModelManagerRegistration.class)));
            }
        };
        a aVarB3 = bVarA3.b();
        a.b bVarA4 = a.a(ExecutorSelector.class);
        bVarA4.a(i.g(MlKitThreadPool.class));
        bVarA4.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzd
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new ExecutorSelector(bVar.b(MlKitThreadPool.class));
            }
        };
        a aVarB4 = bVarA4.b();
        a.b bVarA5 = a.a(Cleaner.class);
        bVarA5.f35217f = new d() { // from class: com.google.mlkit.common.internal.zze
            @Override // p261q7.d
            public final Object create(b bVar) {
                return Cleaner.create();
            }
        };
        a aVarB5 = bVarA5.b();
        a.b bVarA6 = a.a(CloseGuard.Factory.class);
        bVarA6.a(i.e(Cleaner.class));
        bVarA6.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzf
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new CloseGuard.Factory((Cleaner) bVar.get(Cleaner.class));
            }
        };
        a aVarB6 = bVarA6.b();
        a.b bVarA7 = a.a(com.google.mlkit.common.internal.model.zzg.class);
        bVarA7.a(i.e(MlKitContext.class));
        bVarA7.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzg
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new com.google.mlkit.common.internal.model.zzg((MlKitContext) bVar.get(MlKitContext.class));
            }
        };
        a aVarB7 = bVarA7.b();
        a.b bVarA8 = a.a(RemoteModelManager.RemoteModelManagerRegistration.class);
        bVarA8.f35216e = 1;
        bVarA8.a(i.g(com.google.mlkit.common.internal.model.zzg.class));
        bVarA8.f35217f = new d() { // from class: com.google.mlkit.common.internal.zzh
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new RemoteModelManager.RemoteModelManagerRegistration(CustomRemoteModel.class, bVar.b(com.google.mlkit.common.internal.model.zzg.class));
            }
        };
        a aVarB8 = bVarA8.b();
        C2029e c2029e = AbstractC2049g.f18809b;
        Object[] objArr = {aVar, aVarB, aVarB2, aVarB3, aVarB4, aVarB5, aVarB6, aVarB7, aVarB8};
        C2096l.a(9, objArr);
        return new C2105m(objArr, 9);
    }
}

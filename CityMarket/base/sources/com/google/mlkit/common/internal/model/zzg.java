package com.google.mlkit.common.internal.model;

import W5.C1246k;
import W5.InterfaceC1245j;
import W5.K;
import W5.m;
import com.google.android.gms.internal.mlkit_common.C2155r5;
import com.google.android.gms.internal.mlkit_common.C2173t5;
import com.google.android.gms.internal.mlkit_common.D5;
import com.google.android.gms.internal.mlkit_common.V4;
import com.google.android.gms.internal.mlkit_common.X4;
import com.google.android.gms.internal.mlkit_common.k8;
import com.google.android.gms.internal.mlkit_common.o8;
import com.google.android.gms.internal.mlkit_common.r8;
import com.google.android.gms.internal.mlkit_common.z8;
import com.google.android.gms.internal.mlkit_common.zzmv;
import com.google.android.gms.internal.mlkit_common.zzne;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import java.util.Set;
import java.util.concurrent.Callable;
import p275r5.C3244m;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzg implements RemoteModelManagerInterface {
    private final MlKitContext zza;
    private final o8 zzb;

    public zzg(MlKitContext mlKitContext) {
        o8 o8VarL = z8.l();
        this.zza = mlKitContext;
        this.zzb = o8VarL;
    }

    private final RemoteModelDownloadManager zze(CustomRemoteModel customRemoteModel) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.zza, customRemoteModel, null, new ModelFileHelper(this.zza), new zza(this.zza, customRemoteModel.getUniqueModelNameForPersist()));
        MlKitContext mlKitContext = this.zza;
        return RemoteModelDownloadManager.getInstance(this.zza, customRemoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.get(ModelInfoRetrieverInterop.class));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final Task deleteDownloadedModel(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        final C1246k c1246k = new C1246k();
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.mlkit.common.internal.model.zzb
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(customRemoteModel, c1246k);
            }
        });
        OnCompleteListener onCompleteListener = new OnCompleteListener() { // from class: com.google.mlkit.common.internal.model.zzc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.zza.zzc(task);
            }
        };
        K k10 = c1246k.f8920a;
        k10.addOnCompleteListener(onCompleteListener);
        return k10;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ Task download(RemoteModel remoteModel, DownloadConditions downloadConditions) {
        final RemoteModelDownloadManager remoteModelDownloadManagerZze = zze((CustomRemoteModel) remoteModel);
        remoteModelDownloadManagerZze.setDownloadConditions(downloadConditions);
        return m.e(null).m(MLTaskExecutor.workerThreadExecutor(), new InterfaceC1245j() { // from class: com.google.mlkit.common.internal.model.zzd
            @Override // W5.InterfaceC1245j
            public final Task then(Object obj) {
                return remoteModelDownloadManagerZze.ensureModelDownloaded();
            }
        });
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final Task<Set<CustomRemoteModel>> getDownloadedModels() {
        return m.d(new MlKitException("Custom Remote model does not support listing downloaded models", 12));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ Task isModelDownloaded(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        return MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.mlkit.common.internal.model.zze
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(customRemoteModel);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.common.internal.model.zzf
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.zza.zzd(task);
            }
        });
    }

    public final /* synthetic */ Boolean zza(CustomRemoteModel customRemoteModel) {
        return Boolean.valueOf(zze(customRemoteModel).isModelDownloadedAndValid());
    }

    public final /* synthetic */ void zzb(CustomRemoteModel customRemoteModel, C1246k c1246k) {
        try {
            ModelFileHelper modelFileHelper = new ModelFileHelper(this.zza);
            ModelType modelType = ModelType.CUSTOM;
            String modelName = customRemoteModel.getModelName();
            C3247p.h(modelName);
            modelFileHelper.deleteAllModels(modelType, modelName);
            c1246k.b(null);
        } catch (RuntimeException e10) {
            c1246k.a(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10));
        }
    }

    public final void zzc(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        D5 d10 = new D5();
        V4 v10 = new V4();
        v10.f18735a = zzne.CUSTOM;
        v10.f18736b = Boolean.valueOf(zIsSuccessful);
        d10.f18601e = new X4(v10, null);
        r8 r8VarA = r8.a(d10);
        o8 o8Var = this.zzb;
        zzmv zzmvVar = zzmv.REMOTE_MODEL_DELETE_ON_DEVICE;
        Task task2 = o8Var.f18887e;
        MLTaskExecutor.workerThreadExecutor().execute(new k8(o8Var, r8VarA, zzmvVar, task2.isSuccessful() ? (String) task2.getResult() : C3244m.f35614c.a(o8Var.f18889g)));
    }

    public final void zzd(Task task) {
        Boolean bool = (Boolean) task.getResult();
        bool.getClass();
        D5 d10 = new D5();
        C2155r5 c2155r5 = new C2155r5();
        c2155r5.f18927a = zzne.CUSTOM;
        c2155r5.f18928b = bool;
        d10.f18600d = new C2173t5(c2155r5, null);
        r8 r8VarA = r8.a(d10);
        o8 o8Var = this.zzb;
        zzmv zzmvVar = zzmv.REMOTE_MODEL_IS_DOWNLOADED;
        Task task2 = o8Var.f18887e;
        MLTaskExecutor.workerThreadExecutor().execute(new k8(o8Var, r8VarA, zzmvVar, task2.isSuccessful() ? (String) task2.getResult() : C3244m.f35614c.a(o8Var.f18889g)));
    }
}

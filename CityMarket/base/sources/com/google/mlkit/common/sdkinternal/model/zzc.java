package com.google.mlkit.common.sdkinternal.model;

import W5.C1246k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.mlkit_common.C2018c8;
import com.google.android.gms.internal.mlkit_common.C2038e8;
import com.google.android.gms.internal.mlkit_common.n8;
import com.google.android.gms.internal.mlkit_common.o8;
import com.google.android.gms.internal.mlkit_common.q8;
import com.google.android.gms.internal.mlkit_common.r8;
import com.google.android.gms.internal.mlkit_common.zzmu;
import com.google.android.gms.internal.mlkit_common.zzna;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelType;
import p275r5.C3241j;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzc extends BroadcastReceiver {
    final /* synthetic */ RemoteModelDownloadManager zza;
    private final long zzb;
    private final C1246k zzc;

    public /* synthetic */ zzc(RemoteModelDownloadManager remoteModelDownloadManager, long j10, C1246k c1246k, zzb zzbVar) {
        this.zza = remoteModelDownloadManager;
        this.zzb = j10;
        this.zzc = c1246k;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("extra_download_id", -1L);
        if (longExtra != this.zzb) {
            return;
        }
        RemoteModelDownloadManager remoteModelDownloadManager = this.zza;
        Integer downloadingModelStatusCode = remoteModelDownloadManager.getDownloadingModelStatusCode();
        synchronized (remoteModelDownloadManager) {
            try {
                this.zza.zze.getApplicationContext().unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                C3241j c3241j = RemoteModelDownloadManager.zza;
                if (Log.isLoggable(c3241j.f35598a, 5)) {
                    Log.w("ModelDownloadManager", c3241j.f("Exception thrown while trying to unregister the broadcast receiver for the download"), e10);
                }
            }
            this.zza.zzc.remove(this.zzb);
            this.zza.zzd.remove(this.zzb);
        }
        if (downloadingModelStatusCode != null) {
            if (downloadingModelStatusCode.intValue() == 16) {
                RemoteModelDownloadManager remoteModelDownloadManager2 = this.zza;
                o8 o8Var = remoteModelDownloadManager2.zzi;
                r8 r8VarB = r8.b();
                RemoteModel remoteModel = remoteModelDownloadManager2.zzg;
                Long lValueOf = Long.valueOf(longExtra);
                o8Var.a(r8VarB, remoteModel, remoteModelDownloadManager2.getFailureReason(lValueOf));
                this.zzc.a(this.zza.zzl(lValueOf));
                return;
            }
            if (downloadingModelStatusCode.intValue() == 8) {
                RemoteModelDownloadManager remoteModelDownloadManager3 = this.zza;
                o8 o8Var2 = remoteModelDownloadManager3.zzi;
                r8 r8VarB2 = r8.b();
                RemoteModel remoteModel2 = remoteModelDownloadManager3.zzg;
                C2018c8 c2018c8H = q8.h();
                zzmu zzmuVar = zzmu.NO_ERROR;
                if (zzmuVar == null) {
                    throw new NullPointerException("Null errorCode");
                }
                c2018c8H.f18776a = zzmuVar;
                c2018c8H.f18779d = true;
                c2018c8H.f18783h = (byte) (c2018c8H.f18783h | 2);
                ModelType modelType = this.zza.zzg.getModelType();
                if (modelType == null) {
                    throw new NullPointerException("Null modelType");
                }
                c2018c8H.f18780e = modelType;
                zzna zznaVar = zzna.SUCCEEDED;
                if (zznaVar == null) {
                    throw new NullPointerException("Null downloadStatus");
                }
                c2018c8H.f18781f = zznaVar;
                C2038e8 c2038e8A = c2018c8H.a();
                o8Var2.getClass();
                MLTaskExecutor.workerThreadExecutor().execute(new n8(o8Var2, r8VarB2, c2038e8A, remoteModel2));
                this.zzc.b(null);
                return;
            }
        }
        RemoteModelDownloadManager remoteModelDownloadManager4 = this.zza;
        remoteModelDownloadManager4.zzi.a(r8.b(), remoteModelDownloadManager4.zzg, 0);
        this.zzc.a(new MlKitException("Model downloading failed", 13));
    }
}

package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import p275r5.C3241j;
import p275r5.C3244m;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o8 f18870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2048f8 f18871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q8 f18872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemoteModel f18873d;

    public /* synthetic */ n8(o8 o8Var, InterfaceC2048f8 interfaceC2048f8, q8 q8Var, RemoteModel remoteModel) {
        this.f18870a = o8Var;
        this.f18871b = interfaceC2048f8;
        this.f18872c = q8Var;
        this.f18873d = remoteModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzne zzneVar;
        o8 o8Var = this.f18870a;
        o8Var.getClass();
        zzmv zzmvVar = zzmv.MODEL_DOWNLOAD;
        InterfaceC2048f8 interfaceC2048f8 = this.f18871b;
        r8 r8Var = (r8) interfaceC2048f8;
        r8Var.f18929a.f18598b = zzmvVar;
        q8 q8Var = this.f18872c;
        String strE = q8Var.e();
        Task task = o8Var.f18887e;
        r8Var.f18930b = o8Var.c(strE, task.isSuccessful() ? (String) task.getResult() : C3244m.f35614c.a(o8Var.f18889g));
        C3241j c3241j = A8.f18562a;
        ModelType modelTypeB = q8Var.b();
        RemoteModel remoteModel = this.f18873d;
        String modelHash = remoteModel.getModelHash();
        N5 n10 = new N5();
        K5 k10 = new K5();
        k10.f18678a = remoteModel.getModelNameForBackend();
        k10.f18679b = zznf.CLOUD;
        if (modelHash == null) {
            modelHash = "";
        }
        k10.f18680c = modelHash;
        int iOrdinal = modelTypeB.ordinal();
        if (iOrdinal == 2) {
            zzneVar = zzne.BASE_TRANSLATE;
        } else if (iOrdinal != 4) {
            zzneVar = iOrdinal != 5 ? zzne.TYPE_UNKNOWN : zzne.BASE_DIGITAL_INK;
        } else {
            zzneVar = zzne.CUSTOM;
        }
        k10.f18681d = zzneVar;
        n10.f18698a = new M5(k10, null);
        Q5 q10 = new Q5(n10, null);
        G5 g10 = new G5();
        g10.f18645c = q8Var.c();
        g10.f18647e = q8Var.d();
        g10.f18648f = Long.valueOf(q8Var.a());
        g10.f18643a = q10;
        boolean zG = q8Var.g();
        C3241j c3241j2 = A8.f18562a;
        SharedPrefManager sharedPrefManager = o8Var.f18886d;
        if (zG) {
            long modelDownloadBeginTimeMs = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
            if (modelDownloadBeginTimeMs == 0) {
                c3241j2.e("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long modelFirstUseTimeMs = sharedPrefManager.getModelFirstUseTimeMs(remoteModel);
                if (modelFirstUseTimeMs == 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    sharedPrefManager.setModelFirstUseTimeMs(remoteModel, jElapsedRealtime);
                    modelFirstUseTimeMs = jElapsedRealtime;
                }
                g10 = g10;
                g10.f18644b = Long.valueOf((modelFirstUseTimeMs - modelDownloadBeginTimeMs) & Long.MAX_VALUE);
            }
        }
        if (q8Var.f()) {
            long modelDownloadBeginTimeMs2 = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
            if (modelDownloadBeginTimeMs2 == 0) {
                c3241j2.e("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                g10.f18646d = Long.valueOf((SystemClock.elapsedRealtime() - modelDownloadBeginTimeMs2) & Long.MAX_VALUE);
            }
        }
        r8Var.f18929a.f18599c = new J5(g10, null);
        o8Var.f18885c.a(interfaceC2048f8);
    }
}

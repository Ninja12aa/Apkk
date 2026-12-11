package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: com.google.android.gms.internal.measurement.z6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1016z6 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7700S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f7701T;

    public /* synthetic */ RunnableC1016z6(int i5, Object obj) {
        this.f7700S = i5;
        this.f7701T = obj;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f7700S) {
            case 0:
                throw new RuntimeException(((ExecutionException) this.f7701T).getCause());
            case 1:
                try {
                    r3.K.b((ListenableFuture) this.f7701T);
                    return;
                } catch (ExecutionException e6) {
                    AbstractC0926p5.g().post(new RunnableC1016z6(0, e6));
                    return;
                }
            case 2:
                try {
                    r3.K.b((r3.F) this.f7701T);
                    return;
                } catch (Exception e7) {
                    Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e7);
                    return;
                }
            case 3:
                if (((Boolean) ((G6) this.f7701T).f6855c.get()).booleanValue()) {
                    Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    return;
                }
                return;
            default:
                try {
                    r3.K.b((r3.G) this.f7701T);
                    return;
                } catch (Exception e8) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e8);
                        return;
                    }
                    return;
                }
        }
    }
}

package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class H extends zzb {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0571f f10112a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10113b;

    public H(AbstractC0571f abstractC0571f, int i9) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f10112a = abstractC0571f;
        this.f10113b = i9;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) {
        int i11 = this.f10113b;
        if (i9 == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) zzc.zzb(parcel, Bundle.CREATOR);
            zzc.zzf(parcel);
            D.h(this.f10112a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f10112a.onPostInitHandler(readInt, readStrongBinder, bundle, i11);
            this.f10112a = null;
        } else if (i9 == 2) {
            parcel.readInt();
            zzc.zzf(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i9 != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            L l = (L) zzc.zzb(parcel, L.CREATOR);
            zzc.zzf(parcel);
            AbstractC0571f abstractC0571f = this.f10112a;
            D.h(abstractC0571f, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            D.g(l);
            abstractC0571f.zzc(l);
            Bundle bundle2 = l.f10119a;
            D.h(this.f10112a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f10112a.onPostInitHandler(readInt2, readStrongBinder2, bundle2, i11);
            this.f10112a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}

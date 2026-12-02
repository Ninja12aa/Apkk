package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import t1.f0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new u();

    /* renamed from: b, reason: collision with root package name */
    private final String f7595b;

    /* renamed from: e, reason: collision with root package name */
    private final n f7596e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7597f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f7598g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzs(String str, n nVar, boolean z6, boolean z7) {
        this.f7595b = str;
        this.f7596e = nVar;
        this.f7597f = z6;
        this.f7598g = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f7595b;
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 1, str, false);
        n nVar = this.f7596e;
        if (nVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            nVar = null;
        }
        u1.b.l(parcel, 2, nVar, false);
        u1.b.c(parcel, 3, this.f7597f);
        u1.b.c(parcel, 4, this.f7598g);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzs(String str, IBinder iBinder, boolean z6, boolean z7) {
        this.f7595b = str;
        o oVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper zzd = f0.D0(iBinder).zzd();
                byte[] bArr = zzd == null ? null : (byte[]) com.google.android.gms.dynamic.b.E0(zzd);
                if (bArr != null) {
                    oVar = new o(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e6) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e6);
            }
        }
        this.f7596e = oVar;
        this.f7597f = z6;
        this.f7598g = z7;
    }
}

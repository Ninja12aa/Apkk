package p227o5;

import A5.b;
import A5.c;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import p275r5.q0;
import p275r5.r0;
import p275r5.s0;
import p291s5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f33872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33874d;

    public E(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f33871a = str;
        v vVar = null;
        if (iBinder != null) {
            try {
                int i10 = r0.f35645e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                b bVarZzd = (iInterfaceQueryLocalInterface instanceof s0 ? (s0) iInterfaceQueryLocalInterface : new q0(iBinder)).zzd();
                byte[] bArr = bVarZzd == null ? null : (byte[]) c.T3(bVarZzd);
                if (bArr != null) {
                    vVar = new v(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f33872b = vVar;
        this.f33873c = z10;
        this.f33874d = z11;
    }

    public E(String str, u uVar, boolean z10, boolean z11) {
        this.f33871a = str;
        this.f33872b = uVar;
        this.f33873c = z10;
        this.f33874d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f33871a);
        u uVar = this.f33872b;
        if (uVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            uVar = null;
        }
        p291s5.c.e(parcel, 2, uVar);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f33873c ? 1 : 0);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f33874d ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}

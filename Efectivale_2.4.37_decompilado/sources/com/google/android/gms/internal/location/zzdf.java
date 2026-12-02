package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.zzr;
import com.google.android.gms.location.zzu;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes.dex */
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = new y();

    /* renamed from: b, reason: collision with root package name */
    private final int f7684b;

    /* renamed from: e, reason: collision with root package name */
    private final zzdd f7685e;

    /* renamed from: f, reason: collision with root package name */
    private final zzu f7686f;

    /* renamed from: g, reason: collision with root package name */
    private final zzr f7687g;

    /* renamed from: h, reason: collision with root package name */
    private final PendingIntent f7688h;

    /* renamed from: i, reason: collision with root package name */
    private final zzk f7689i;

    /* renamed from: j, reason: collision with root package name */
    private final String f7690j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdf(int i6, zzdd zzddVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        zzu zzuVar;
        zzr zzrVar;
        this.f7684b = i6;
        this.f7685e = zzddVar;
        zzk zzkVar = null;
        if (iBinder != null) {
            zzuVar = m2.t.D0(iBinder);
        } else {
            zzuVar = null;
        }
        this.f7686f = zzuVar;
        this.f7688h = pendingIntent;
        if (iBinder2 != null) {
            zzrVar = m2.r.D0(iBinder2);
        } else {
            zzrVar = null;
        }
        this.f7687g = zzrVar;
        if (iBinder3 != null) {
            IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface instanceof zzk) {
                zzkVar = (zzk) queryLocalInterface;
            } else {
                zzkVar = new p0(iBinder3);
            }
        }
        this.f7689i = zzkVar;
        this.f7690j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        IBinder asBinder2;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7684b);
        u1.b.t(parcel, 2, this.f7685e, i6, false);
        zzu zzuVar = this.f7686f;
        IBinder iBinder = null;
        if (zzuVar == null) {
            asBinder = null;
        } else {
            asBinder = zzuVar.asBinder();
        }
        u1.b.l(parcel, 3, asBinder, false);
        u1.b.t(parcel, 4, this.f7688h, i6, false);
        zzr zzrVar = this.f7687g;
        if (zzrVar == null) {
            asBinder2 = null;
        } else {
            asBinder2 = zzrVar.asBinder();
        }
        u1.b.l(parcel, 5, asBinder2, false);
        zzk zzkVar = this.f7689i;
        if (zzkVar != null) {
            iBinder = zzkVar.asBinder();
        }
        u1.b.l(parcel, 6, iBinder, false);
        u1.b.v(parcel, 8, this.f7690j, false);
        u1.b.b(parcel, a7);
    }
}

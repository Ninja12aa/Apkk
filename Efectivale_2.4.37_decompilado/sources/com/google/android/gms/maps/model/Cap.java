package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class Cap extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Cap> CREATOR = new c();

    /* renamed from: g, reason: collision with root package name */
    private static final String f7890g = "Cap";

    /* renamed from: b, reason: collision with root package name */
    private final int f7891b;

    /* renamed from: e, reason: collision with root package name */
    private final p2.a f7892e;

    /* renamed from: f, reason: collision with root package name */
    private final Float f7893f;

    /* JADX INFO: Access modifiers changed from: protected */
    public Cap(int i6) {
        this(i6, (p2.a) null, (Float) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        if (this.f7891b == cap.f7891b && t1.d.a(this.f7892e, cap.f7892e) && t1.d.a(this.f7893f, cap.f7893f)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7891b), this.f7892e, this.f7893f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Cap t0() {
        boolean z6;
        int i6 = this.f7891b;
        if (i6 != 0) {
            boolean z7 = true;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        Log.w(f7890g, "Unknown Cap type: " + i6);
                        return this;
                    }
                    if (this.f7892e != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    t1.e.r(z6, "bitmapDescriptor must not be null");
                    if (this.f7893f == null) {
                        z7 = false;
                    }
                    t1.e.r(z7, "bitmapRefWidth must not be null");
                    return new CustomCap(this.f7892e, this.f7893f.floatValue());
                }
                return new RoundCap();
            }
            return new SquareCap();
        }
        return new ButtCap();
    }

    public String toString() {
        return "[Cap: type=" + this.f7891b + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 2, this.f7891b);
        p2.a aVar = this.f7892e;
        if (aVar == null) {
            asBinder = null;
        } else {
            asBinder = aVar.a().asBinder();
        }
        u1.b.l(parcel, 3, asBinder, false);
        u1.b.k(parcel, 4, this.f7893f, false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cap(int i6, IBinder iBinder, Float f6) {
        this(i6, iBinder == null ? null : new p2.a(IObjectWrapper.a.D0(iBinder)), f6);
    }

    private Cap(int i6, p2.a aVar, Float f6) {
        boolean z6;
        boolean z7 = f6 != null && f6.floatValue() > 0.0f;
        if (i6 == 3) {
            z6 = aVar != null && z7;
            i6 = 3;
        } else {
            z6 = true;
        }
        t1.e.b(z6, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i6), aVar, f6));
        this.f7891b = i6;
        this.f7892e = aVar;
        this.f7893f = f6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Cap(p2.a aVar, float f6) {
        this(3, aVar, Float.valueOf(f6));
    }
}

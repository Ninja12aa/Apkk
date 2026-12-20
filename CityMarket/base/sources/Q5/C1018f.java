package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p275r5.C3246o;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1018f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1018f> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1015c f6230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f6231c;

    public C1018f(int i10) {
        this(i10, (C1015c) null, (Float) null);
    }

    private C1018f(int i10, C1015c c1015c, Float f10) {
        boolean z10 = true;
        boolean z11 = f10 != null && f10.floatValue() > 0.0f;
        if (i10 == 3) {
            z10 = c1015c != null && z11;
            i10 = 3;
        }
        C3247p.a("Invalid Cap: type=" + i10 + " bitmapDescriptor=" + c1015c + " bitmapRefWidth=" + f10, z10);
        this.f6229a = i10;
        this.f6230b = c1015c;
        this.f6231c = f10;
    }

    public C1018f(int i10, IBinder iBinder, Float f10) {
        this(i10, iBinder == null ? null : new C1015c(A5.b.a.M3(iBinder)), f10);
    }

    public C1018f(@NonNull C1015c c1015c, float f10) {
        this(3, c1015c, Float.valueOf(f10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018f)) {
            return false;
        }
        C1018f c1018f = (C1018f) obj;
        return this.f6229a == c1018f.f6229a && C3246o.a(this.f6230b, c1018f.f6230b) && C3246o.a(this.f6231c, c1018f.f6231c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6229a), this.f6230b, this.f6231c});
    }

    public final C1018f t() {
        int i10 = this.f6229a;
        if (i10 == 0) {
            return new C1017e();
        }
        if (i10 == 1) {
            return new A();
        }
        if (i10 == 2) {
            return new C1036y();
        }
        if (i10 != 3) {
            Log.w("f", "Unknown Cap type: " + i10);
            return this;
        }
        C1015c c1015c = this.f6230b;
        C3247p.j("bitmapDescriptor must not be null", c1015c != null);
        Float f10 = this.f6231c;
        C3247p.j("bitmapRefWidth must not be null", f10 != null);
        return new C1021i(c1015c, f10.floatValue());
    }

    @NonNull
    public String toString() {
        return p183l7.h.g(new StringBuilder("[Cap: type="), this.f6229a, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f6229a);
        C1015c c1015c = this.f6230b;
        p291s5.c.e(parcel, 3, c1015c == null ? null : c1015c.f6227a.asBinder());
        p291s5.c.d(parcel, 4, this.f6231c);
        p291s5.c.q(iP, parcel);
    }
}

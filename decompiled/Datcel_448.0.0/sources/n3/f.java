package n3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import com.google.android.material.datepicker.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import z3.C1554a;

/* loaded from: classes.dex */
public final class f extends zzbz {
    public static final Parcelable.Creator<f> CREATOR = new n(16);

    /* renamed from: u, reason: collision with root package name */
    public static final HashMap f14369u;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f14370a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14371b;

    /* renamed from: c, reason: collision with root package name */
    public String f14372c;

    /* renamed from: d, reason: collision with root package name */
    public int f14373d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f14374e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f14375f;

    /* renamed from: t, reason: collision with root package name */
    public final C1006a f14376t;

    static {
        HashMap hashMap = new HashMap();
        f14369u = hashMap;
        hashMap.put("accountType", new C1554a(7, false, 7, false, "accountType", 2, null));
        hashMap.put("status", new C1554a(0, false, 0, false, "status", 3, null));
        hashMap.put("transferBytes", new C1554a(8, false, 8, false, "transferBytes", 4, null));
    }

    public f(HashSet hashSet, int i9, String str, int i10, byte[] bArr, PendingIntent pendingIntent, C1006a c1006a) {
        this.f14370a = hashSet;
        this.f14371b = i9;
        this.f14372c = str;
        this.f14373d = i10;
        this.f14374e = bArr;
        this.f14375f = pendingIntent;
        this.f14376t = c1006a;
    }

    @Override // z3.b
    public final /* synthetic */ Map getFieldMappings() {
        return f14369u;
    }

    @Override // z3.b
    public final Object getFieldValue(C1554a c1554a) {
        int i9 = c1554a.f18024t;
        if (i9 == 1) {
            return Integer.valueOf(this.f14371b);
        }
        if (i9 == 2) {
            return this.f14372c;
        }
        if (i9 == 3) {
            return Integer.valueOf(this.f14373d);
        }
        if (i9 == 4) {
            return this.f14374e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c1554a.f18024t);
    }

    @Override // z3.b
    public final boolean isFieldSet(C1554a c1554a) {
        return this.f14370a.contains(Integer.valueOf(c1554a.f18024t));
    }

    @Override // z3.b
    public final void setDecodedBytesInternal(C1554a c1554a, String str, byte[] bArr) {
        int i9 = c1554a.f18024t;
        if (i9 != 4) {
            throw new IllegalArgumentException(U4.e.g("Field with id=", i9, " is not known to be a byte array."));
        }
        this.f14374e = bArr;
        this.f14370a.add(Integer.valueOf(i9));
    }

    @Override // z3.b
    public final void setIntegerInternal(C1554a c1554a, String str, int i9) {
        int i10 = c1554a.f18024t;
        if (i10 != 3) {
            throw new IllegalArgumentException(U4.e.g("Field with id=", i10, " is not known to be an int."));
        }
        this.f14373d = i9;
        this.f14370a.add(Integer.valueOf(i10));
    }

    @Override // z3.b
    public final void setStringInternal(C1554a c1554a, String str, String str2) {
        int i9 = c1554a.f18024t;
        if (i9 != 2) {
            throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i9)));
        }
        this.f14372c = str2;
        this.f14370a.add(Integer.valueOf(i9));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        HashSet hashSet = this.f14370a;
        if (hashSet.contains(1)) {
            p8.a.Q(parcel, 1, 4);
            parcel.writeInt(this.f14371b);
        }
        if (hashSet.contains(2)) {
            p8.a.L(parcel, 2, this.f14372c, true);
        }
        if (hashSet.contains(3)) {
            int i10 = this.f14373d;
            p8.a.Q(parcel, 3, 4);
            parcel.writeInt(i10);
        }
        if (hashSet.contains(4)) {
            p8.a.F(parcel, 4, this.f14374e, true);
        }
        if (hashSet.contains(5)) {
            p8.a.K(parcel, 5, this.f14375f, i9, true);
        }
        if (hashSet.contains(6)) {
            p8.a.K(parcel, 6, this.f14376t, i9, true);
        }
        p8.a.S(R8, parcel);
    }
}

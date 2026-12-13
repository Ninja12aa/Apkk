package n3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import com.google.android.material.datepicker.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import z3.C1554a;

/* loaded from: classes.dex */
public final class e extends zzbz {
    public static final Parcelable.Creator<e> CREATOR = new n(15);

    /* renamed from: t, reason: collision with root package name */
    public static final HashMap f14362t;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f14363a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14364b;

    /* renamed from: c, reason: collision with root package name */
    public f f14365c;

    /* renamed from: d, reason: collision with root package name */
    public String f14366d;

    /* renamed from: e, reason: collision with root package name */
    public String f14367e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14368f;

    static {
        HashMap hashMap = new HashMap();
        f14362t = hashMap;
        hashMap.put("authenticatorInfo", new C1554a(11, false, 11, false, "authenticatorInfo", 2, f.class));
        hashMap.put("signature", new C1554a(7, false, 7, false, "signature", 3, null));
        hashMap.put("package", new C1554a(7, false, 7, false, "package", 4, null));
    }

    public e(HashSet hashSet, int i9, f fVar, String str, String str2, String str3) {
        this.f14363a = hashSet;
        this.f14364b = i9;
        this.f14365c = fVar;
        this.f14366d = str;
        this.f14367e = str2;
        this.f14368f = str3;
    }

    @Override // z3.b
    public final void addConcreteTypeInternal(C1554a c1554a, String str, z3.b bVar) {
        int i9 = c1554a.f18024t;
        if (i9 != 2) {
            throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i9), bVar.getClass().getCanonicalName()));
        }
        this.f14365c = (f) bVar;
        this.f14363a.add(Integer.valueOf(i9));
    }

    @Override // z3.b
    public final /* synthetic */ Map getFieldMappings() {
        return f14362t;
    }

    @Override // z3.b
    public final Object getFieldValue(C1554a c1554a) {
        int i9 = c1554a.f18024t;
        if (i9 == 1) {
            return Integer.valueOf(this.f14364b);
        }
        if (i9 == 2) {
            return this.f14365c;
        }
        if (i9 == 3) {
            return this.f14366d;
        }
        if (i9 == 4) {
            return this.f14367e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c1554a.f18024t);
    }

    @Override // z3.b
    public final boolean isFieldSet(C1554a c1554a) {
        return this.f14363a.contains(Integer.valueOf(c1554a.f18024t));
    }

    @Override // z3.b
    public final void setStringInternal(C1554a c1554a, String str, String str2) {
        int i9 = c1554a.f18024t;
        if (i9 == 3) {
            this.f14366d = str2;
        } else {
            if (i9 != 4) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i9)));
            }
            this.f14367e = str2;
        }
        this.f14363a.add(Integer.valueOf(i9));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        HashSet hashSet = this.f14363a;
        if (hashSet.contains(1)) {
            p8.a.Q(parcel, 1, 4);
            parcel.writeInt(this.f14364b);
        }
        if (hashSet.contains(2)) {
            p8.a.K(parcel, 2, this.f14365c, i9, true);
        }
        if (hashSet.contains(3)) {
            p8.a.L(parcel, 3, this.f14366d, true);
        }
        if (hashSet.contains(4)) {
            p8.a.L(parcel, 4, this.f14367e, true);
        }
        if (hashSet.contains(5)) {
            p8.a.L(parcel, 5, this.f14368f, true);
        }
        p8.a.S(R8, parcel);
    }
}

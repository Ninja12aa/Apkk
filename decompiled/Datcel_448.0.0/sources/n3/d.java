package n3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.Map;
import x.C1427e;
import z3.C1554a;

/* loaded from: classes.dex */
public final class d extends zzbz {
    public static final Parcelable.Creator<d> CREATOR = new n(14);

    /* renamed from: t, reason: collision with root package name */
    public static final C1427e f14355t;

    /* renamed from: a, reason: collision with root package name */
    public final int f14356a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f14357b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f14358c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f14359d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f14360e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f14361f;

    static {
        C1427e c1427e = new C1427e(0);
        f14355t = c1427e;
        c1427e.put("registered", C1554a.h(2, "registered"));
        c1427e.put("in_progress", C1554a.h(3, "in_progress"));
        c1427e.put("success", C1554a.h(4, "success"));
        c1427e.put("failed", C1554a.h(5, "failed"));
        c1427e.put("escrowed", C1554a.h(6, "escrowed"));
    }

    public d(int i9, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f14356a = i9;
        this.f14357b = arrayList;
        this.f14358c = arrayList2;
        this.f14359d = arrayList3;
        this.f14360e = arrayList4;
        this.f14361f = arrayList5;
    }

    @Override // z3.b
    public final Map getFieldMappings() {
        return f14355t;
    }

    @Override // z3.b
    public final Object getFieldValue(C1554a c1554a) {
        switch (c1554a.f18024t) {
            case 1:
                return Integer.valueOf(this.f14356a);
            case 2:
                return this.f14357b;
            case 3:
                return this.f14358c;
            case 4:
                return this.f14359d;
            case 5:
                return this.f14360e;
            case 6:
                return this.f14361f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + c1554a.f18024t);
        }
    }

    @Override // z3.b
    public final boolean isFieldSet(C1554a c1554a) {
        return true;
    }

    @Override // z3.b
    public final void setStringsInternal(C1554a c1554a, String str, ArrayList arrayList) {
        int i9 = c1554a.f18024t;
        if (i9 == 2) {
            this.f14357b = arrayList;
            return;
        }
        if (i9 == 3) {
            this.f14358c = arrayList;
            return;
        }
        if (i9 == 4) {
            this.f14359d = arrayList;
        } else if (i9 == 5) {
            this.f14360e = arrayList;
        } else {
            if (i9 != 6) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string list.", Integer.valueOf(i9)));
            }
            this.f14361f = arrayList;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14356a);
        p8.a.M(parcel, 2, this.f14357b);
        p8.a.M(parcel, 3, this.f14358c);
        p8.a.M(parcel, 4, this.f14359d);
        p8.a.M(parcel, 5, this.f14360e);
        p8.a.M(parcel, 6, this.f14361f);
        p8.a.S(R8, parcel);
    }
}

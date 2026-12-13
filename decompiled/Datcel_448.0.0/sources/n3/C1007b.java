package n3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import z3.C1554a;

/* renamed from: n3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1007b extends zzbz {
    public static final Parcelable.Creator<C1007b> CREATOR = new n(13);

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f14349f;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f14350a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14351b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f14352c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14353d;

    /* renamed from: e, reason: collision with root package name */
    public d f14354e;

    static {
        HashMap hashMap = new HashMap();
        f14349f = hashMap;
        hashMap.put("authenticatorData", new C1554a(11, true, 11, true, "authenticatorData", 2, e.class));
        hashMap.put("progress", new C1554a(11, false, 11, false, "progress", 4, d.class));
    }

    public C1007b(HashSet hashSet, int i9, ArrayList arrayList, int i10, d dVar) {
        this.f14350a = hashSet;
        this.f14351b = i9;
        this.f14352c = arrayList;
        this.f14353d = i10;
        this.f14354e = dVar;
    }

    @Override // z3.b
    public final void addConcreteTypeArrayInternal(C1554a c1554a, String str, ArrayList arrayList) {
        int i9 = c1554a.f18024t;
        if (i9 != 2) {
            throw new IllegalArgumentException(String.format("Field with id=%d is not a known ConcreteTypeArray type. Found %s", Integer.valueOf(i9), arrayList.getClass().getCanonicalName()));
        }
        this.f14352c = arrayList;
        this.f14350a.add(Integer.valueOf(i9));
    }

    @Override // z3.b
    public final void addConcreteTypeInternal(C1554a c1554a, String str, z3.b bVar) {
        int i9 = c1554a.f18024t;
        if (i9 != 4) {
            throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i9), bVar.getClass().getCanonicalName()));
        }
        this.f14354e = (d) bVar;
        this.f14350a.add(Integer.valueOf(i9));
    }

    @Override // z3.b
    public final /* synthetic */ Map getFieldMappings() {
        return f14349f;
    }

    @Override // z3.b
    public final Object getFieldValue(C1554a c1554a) {
        int i9 = c1554a.f18024t;
        if (i9 == 1) {
            return Integer.valueOf(this.f14351b);
        }
        if (i9 == 2) {
            return this.f14352c;
        }
        if (i9 == 4) {
            return this.f14354e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c1554a.f18024t);
    }

    @Override // z3.b
    public final boolean isFieldSet(C1554a c1554a) {
        return this.f14350a.contains(Integer.valueOf(c1554a.f18024t));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        HashSet hashSet = this.f14350a;
        if (hashSet.contains(1)) {
            p8.a.Q(parcel, 1, 4);
            parcel.writeInt(this.f14351b);
        }
        if (hashSet.contains(2)) {
            p8.a.O(parcel, 2, this.f14352c, true);
        }
        if (hashSet.contains(3)) {
            p8.a.Q(parcel, 3, 4);
            parcel.writeInt(this.f14353d);
        }
        if (hashSet.contains(4)) {
            p8.a.K(parcel, 4, this.f14354e, i9, true);
        }
        p8.a.S(R8, parcel);
    }
}

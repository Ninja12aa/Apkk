package U1;

import M1.T;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0612b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4327a;

    /* JADX WARN: Type inference failed for: r0v14, types: [U1.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, U1.j] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LinkedHashMap linkedHashMap;
        switch (this.f4327a) {
            case 0:
                G5.i.f("source", parcel);
                return new C0613c(parcel);
            case 1:
                G5.i.f("parcel", parcel);
                ?? obj = new Object();
                obj.f4351H = parcel.readString();
                obj.f4352L = parcel.readString();
                obj.f4353M = parcel.readString();
                obj.f4354Q = parcel.readLong();
                obj.f4355X = parcel.readLong();
                return obj;
            case 2:
                G5.i.f("source", parcel);
                return new m(parcel);
            case 3:
                G5.i.f("source", parcel);
                return new o(parcel);
            case 4:
                G5.i.f("source", parcel);
                return new p(parcel);
            case 5:
                G5.i.f("source", parcel);
                return new q(parcel);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                G5.i.f("source", parcel);
                ?? obj2 = new Object();
                obj2.f4399L = -1;
                Parcelable[] readParcelableArray = parcel.readParcelableArray(F.class.getClassLoader());
                if (readParcelableArray == null) {
                    readParcelableArray = new Parcelable[0];
                }
                ArrayList arrayList = new ArrayList();
                int length = readParcelableArray.length;
                int i6 = 0;
                while (true) {
                    LinkedHashMap linkedHashMap2 = null;
                    F f2 = null;
                    if (i6 < length) {
                        Parcelable parcelable = readParcelableArray[i6];
                        if (parcelable instanceof F) {
                            f2 = (F) parcelable;
                        }
                        if (f2 != null) {
                            f2.f4313L = obj2;
                        }
                        if (f2 != null) {
                            arrayList.add(f2);
                        }
                        i6++;
                    } else {
                        obj2.f4398H = (F[]) arrayList.toArray(new F[0]);
                        obj2.f4399L = parcel.readInt();
                        obj2.f4404Z = (s) parcel.readParcelable(s.class.getClassLoader());
                        HashMap G4 = T.G(parcel);
                        if (G4 != null) {
                            linkedHashMap = t5.s.i(G4);
                        } else {
                            linkedHashMap = null;
                        }
                        obj2.f4405a0 = linkedHashMap;
                        HashMap G6 = T.G(parcel);
                        if (G6 != null) {
                            linkedHashMap2 = t5.s.i(G6);
                        }
                        obj2.f4406b0 = linkedHashMap2;
                        return obj2;
                    }
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                G5.i.f("source", parcel);
                return new s(parcel);
            case 8:
                G5.i.f("source", parcel);
                return new u(parcel);
            default:
                G5.i.f("source", parcel);
                return new L(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f4327a) {
            case 0:
                return new C0613c[i6];
            case 1:
                return new C0620j[i6];
            case 2:
                return new m[i6];
            case 3:
                return new o[i6];
            case 4:
                return new p[i6];
            case 5:
                return new q[i6];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new v[i6];
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new s[i6];
            case 8:
                return new u[i6];
            default:
                return new L[i6];
        }
    }
}

package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0645b implements Parcelable {
    public static final Parcelable.Creator<C0645b> CREATOR = new U2.x(19);

    /* renamed from: S, reason: collision with root package name */
    public final int[] f5913S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f5914T;

    /* renamed from: U, reason: collision with root package name */
    public final int[] f5915U;

    /* renamed from: V, reason: collision with root package name */
    public final int[] f5916V;

    /* renamed from: W, reason: collision with root package name */
    public final int f5917W;

    /* renamed from: X, reason: collision with root package name */
    public final String f5918X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f5919Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f5920Z;

    /* renamed from: a0, reason: collision with root package name */
    public final CharSequence f5921a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f5922b0;

    /* renamed from: c0, reason: collision with root package name */
    public final CharSequence f5923c0;

    /* renamed from: d0, reason: collision with root package name */
    public final ArrayList f5924d0;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f5925e0;

    /* renamed from: f0, reason: collision with root package name */
    public final boolean f5926f0;

    public C0645b(C0643a c0643a) {
        int size = c0643a.f5895a.size();
        this.f5913S = new int[size * 6];
        if (!c0643a.f5901g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f5914T = new ArrayList(size);
        this.f5915U = new int[size];
        this.f5916V = new int[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            s0 s0Var = (s0) c0643a.f5895a.get(i6);
            int i7 = i5 + 1;
            this.f5913S[i5] = s0Var.f6065a;
            ArrayList arrayList = this.f5914T;
            H h6 = s0Var.f6066b;
            arrayList.add(h6 != null ? h6.mWho : null);
            int[] iArr = this.f5913S;
            iArr[i7] = s0Var.f6067c ? 1 : 0;
            iArr[i5 + 2] = s0Var.f6068d;
            iArr[i5 + 3] = s0Var.f6069e;
            int i8 = i5 + 5;
            iArr[i5 + 4] = s0Var.f6070f;
            i5 += 6;
            iArr[i8] = s0Var.f6071g;
            this.f5915U[i6] = s0Var.f6072h.ordinal();
            this.f5916V[i6] = s0Var.f6073i.ordinal();
        }
        this.f5917W = c0643a.f5900f;
        this.f5918X = c0643a.f5902h;
        this.f5919Y = c0643a.f5911r;
        this.f5920Z = c0643a.f5903i;
        this.f5921a0 = c0643a.j;
        this.f5922b0 = c0643a.f5904k;
        this.f5923c0 = c0643a.f5905l;
        this.f5924d0 = c0643a.f5906m;
        this.f5925e0 = c0643a.f5907n;
        this.f5926f0 = c0643a.f5908o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeIntArray(this.f5913S);
        parcel.writeStringList(this.f5914T);
        parcel.writeIntArray(this.f5915U);
        parcel.writeIntArray(this.f5916V);
        parcel.writeInt(this.f5917W);
        parcel.writeString(this.f5918X);
        parcel.writeInt(this.f5919Y);
        parcel.writeInt(this.f5920Z);
        TextUtils.writeToParcel(this.f5921a0, parcel, 0);
        parcel.writeInt(this.f5922b0);
        TextUtils.writeToParcel(this.f5923c0, parcel, 0);
        parcel.writeStringList(this.f5924d0);
        parcel.writeStringList(this.f5925e0);
        parcel.writeInt(this.f5926f0 ? 1 : 0);
    }

    public C0645b(Parcel parcel) {
        this.f5913S = parcel.createIntArray();
        this.f5914T = parcel.createStringArrayList();
        this.f5915U = parcel.createIntArray();
        this.f5916V = parcel.createIntArray();
        this.f5917W = parcel.readInt();
        this.f5918X = parcel.readString();
        this.f5919Y = parcel.readInt();
        this.f5920Z = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f5921a0 = (CharSequence) creator.createFromParcel(parcel);
        this.f5922b0 = parcel.readInt();
        this.f5923c0 = (CharSequence) creator.createFromParcel(parcel);
        this.f5924d0 = parcel.createStringArrayList();
        this.f5925e0 = parcel.createStringArrayList();
        this.f5926f0 = parcel.readInt() != 0;
    }
}

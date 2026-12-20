package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecordState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C1465b implements Parcelable {
    public static final Parcelable.Creator<C1465b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f14987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f14988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f14989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f14990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f14995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f14997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<String> f14998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f14999m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f15000n;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: BackStackRecordState.java */
    public class a implements Parcelable.Creator<C1465b> {
        @Override // android.os.Parcelable.Creator
        public final C1465b createFromParcel(Parcel parcel) {
            return new C1465b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C1465b[] newArray(int i10) {
            return new C1465b[i10];
        }
    }

    public C1465b(Parcel parcel) {
        this.f14987a = parcel.createIntArray();
        this.f14988b = parcel.createStringArrayList();
        this.f14989c = parcel.createIntArray();
        this.f14990d = parcel.createIntArray();
        this.f14991e = parcel.readInt();
        this.f14992f = parcel.readString();
        this.f14993g = parcel.readInt();
        this.f14994h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f14995i = (CharSequence) creator.createFromParcel(parcel);
        this.f14996j = parcel.readInt();
        this.f14997k = (CharSequence) creator.createFromParcel(parcel);
        this.f14998l = parcel.createStringArrayList();
        this.f14999m = parcel.createStringArrayList();
        this.f15000n = parcel.readInt() != 0;
    }

    public C1465b(C1464a c1464a) {
        int size = c1464a.f14900a.size();
        this.f14987a = new int[size * 6];
        if (!c1464a.f14906g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f14988b = new ArrayList<>(size);
        this.f14989c = new int[size];
        this.f14990d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            B.a aVar = c1464a.f14900a.get(i11);
            int i12 = i10 + 1;
            this.f14987a[i10] = aVar.f14916a;
            ArrayList<String> arrayList = this.f14988b;
            ComponentCallbacksC1470g componentCallbacksC1470g = aVar.f14917b;
            arrayList.add(componentCallbacksC1470g != null ? componentCallbacksC1470g.mWho : null);
            int[] iArr = this.f14987a;
            iArr[i12] = aVar.f14918c ? 1 : 0;
            iArr[i10 + 2] = aVar.f14919d;
            iArr[i10 + 3] = aVar.f14920e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f14921f;
            i10 += 6;
            iArr[i13] = aVar.f14922g;
            this.f14989c[i11] = aVar.f14923h.ordinal();
            this.f14990d[i11] = aVar.f14924i.ordinal();
        }
        this.f14991e = c1464a.f14905f;
        this.f14992f = c1464a.f14907h;
        this.f14993g = c1464a.f14986s;
        this.f14994h = c1464a.f14908i;
        this.f14995i = c1464a.f14909j;
        this.f14996j = c1464a.f14910k;
        this.f14997k = c1464a.f14911l;
        this.f14998l = c1464a.f14912m;
        this.f14999m = c1464a.f14913n;
        this.f15000n = c1464a.f14914o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f14987a);
        parcel.writeStringList(this.f14988b);
        parcel.writeIntArray(this.f14989c);
        parcel.writeIntArray(this.f14990d);
        parcel.writeInt(this.f14991e);
        parcel.writeString(this.f14992f);
        parcel.writeInt(this.f14993g);
        parcel.writeInt(this.f14994h);
        TextUtils.writeToParcel(this.f14995i, parcel, 0);
        parcel.writeInt(this.f14996j);
        TextUtils.writeToParcel(this.f14997k, parcel, 0);
        parcel.writeStringList(this.f14998l);
        parcel.writeStringList(this.f14999m);
        parcel.writeInt(this.f15000n ? 1 : 0);
    }
}

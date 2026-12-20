package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.w;
import androidx.lifecycle.i;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int[] f3493a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f3494b;

    /* renamed from: c, reason: collision with root package name */
    final int[] f3495c;

    /* renamed from: d, reason: collision with root package name */
    final int[] f3496d;

    /* renamed from: e, reason: collision with root package name */
    final int f3497e;

    /* renamed from: f, reason: collision with root package name */
    final String f3498f;

    /* renamed from: g, reason: collision with root package name */
    final int f3499g;

    /* renamed from: h, reason: collision with root package name */
    final int f3500h;

    /* renamed from: i, reason: collision with root package name */
    final CharSequence f3501i;

    /* renamed from: j, reason: collision with root package name */
    final int f3502j;

    /* renamed from: k, reason: collision with root package name */
    final CharSequence f3503k;

    /* renamed from: l, reason: collision with root package name */
    final ArrayList f3504l;

    /* renamed from: m, reason: collision with root package name */
    final ArrayList f3505m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f3506n;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(Parcel parcel) {
        this.f3493a = parcel.createIntArray();
        this.f3494b = parcel.createStringArrayList();
        this.f3495c = parcel.createIntArray();
        this.f3496d = parcel.createIntArray();
        this.f3497e = parcel.readInt();
        this.f3498f = parcel.readString();
        this.f3499g = parcel.readInt();
        this.f3500h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3501i = (CharSequence) creator.createFromParcel(parcel);
        this.f3502j = parcel.readInt();
        this.f3503k = (CharSequence) creator.createFromParcel(parcel);
        this.f3504l = parcel.createStringArrayList();
        this.f3505m = parcel.createStringArrayList();
        this.f3506n = parcel.readInt() != 0;
    }

    public androidx.fragment.app.a a(n nVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(nVar);
        int i10 = 0;
        int i11 = 0;
        while (i10 < this.f3493a.length) {
            w.a aVar2 = new w.a();
            int i12 = i10 + 1;
            aVar2.f3737a = this.f3493a[i10];
            if (n.F0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f3493a[i12]);
            }
            String str = (String) this.f3494b.get(i11);
            aVar2.f3738b = str != null ? nVar.g0(str) : null;
            aVar2.f3743g = i.b.values()[this.f3495c[i11]];
            aVar2.f3744h = i.b.values()[this.f3496d[i11]];
            int[] iArr = this.f3493a;
            int i13 = iArr[i12];
            aVar2.f3739c = i13;
            int i14 = iArr[i10 + 2];
            aVar2.f3740d = i14;
            int i15 = i10 + 4;
            int i16 = iArr[i10 + 3];
            aVar2.f3741e = i16;
            i10 += 5;
            int i17 = iArr[i15];
            aVar2.f3742f = i17;
            aVar.f3721d = i13;
            aVar.f3722e = i14;
            aVar.f3723f = i16;
            aVar.f3724g = i17;
            aVar.f(aVar2);
            i11++;
        }
        aVar.f3725h = this.f3497e;
        aVar.f3728k = this.f3498f;
        aVar.f3487v = this.f3499g;
        aVar.f3726i = true;
        aVar.f3729l = this.f3500h;
        aVar.f3730m = this.f3501i;
        aVar.f3731n = this.f3502j;
        aVar.f3732o = this.f3503k;
        aVar.f3733p = this.f3504l;
        aVar.f3734q = this.f3505m;
        aVar.f3735r = this.f3506n;
        aVar.v(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f3493a);
        parcel.writeStringList(this.f3494b);
        parcel.writeIntArray(this.f3495c);
        parcel.writeIntArray(this.f3496d);
        parcel.writeInt(this.f3497e);
        parcel.writeString(this.f3498f);
        parcel.writeInt(this.f3499g);
        parcel.writeInt(this.f3500h);
        TextUtils.writeToParcel(this.f3501i, parcel, 0);
        parcel.writeInt(this.f3502j);
        TextUtils.writeToParcel(this.f3503k, parcel, 0);
        parcel.writeStringList(this.f3504l);
        parcel.writeStringList(this.f3505m);
        parcel.writeInt(this.f3506n ? 1 : 0);
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f3720c.size();
        this.f3493a = new int[size * 5];
        if (!aVar.f3726i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3494b = new ArrayList(size);
        this.f3495c = new int[size];
        this.f3496d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            w.a aVar2 = (w.a) aVar.f3720c.get(i11);
            int i12 = i10 + 1;
            this.f3493a[i10] = aVar2.f3737a;
            ArrayList arrayList = this.f3494b;
            Fragment fragment = aVar2.f3738b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f3493a;
            iArr[i12] = aVar2.f3739c;
            iArr[i10 + 2] = aVar2.f3740d;
            int i13 = i10 + 4;
            iArr[i10 + 3] = aVar2.f3741e;
            i10 += 5;
            iArr[i13] = aVar2.f3742f;
            this.f3495c[i11] = aVar2.f3743g.ordinal();
            this.f3496d[i11] = aVar2.f3744h.ordinal();
        }
        this.f3497e = aVar.f3725h;
        this.f3498f = aVar.f3728k;
        this.f3499g = aVar.f3487v;
        this.f3500h = aVar.f3729l;
        this.f3501i = aVar.f3730m;
        this.f3502j = aVar.f3731n;
        this.f3503k = aVar.f3732o;
        this.f3504l = aVar.f3733p;
        this.f3505m = aVar.f3734q;
        this.f3506n = aVar.f3735r;
    }
}

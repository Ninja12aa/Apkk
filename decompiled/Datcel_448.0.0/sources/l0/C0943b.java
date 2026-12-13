package l0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: l0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0943b implements Parcelable {
    public static final Parcelable.Creator<C0943b> CREATOR = new com.google.android.material.datepicker.n(8);

    /* renamed from: A, reason: collision with root package name */
    public final boolean f13882A;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f13883a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13884b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f13885c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f13886d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13887e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13888f;

    /* renamed from: t, reason: collision with root package name */
    public final int f13889t;

    /* renamed from: u, reason: collision with root package name */
    public final int f13890u;

    /* renamed from: v, reason: collision with root package name */
    public final CharSequence f13891v;

    /* renamed from: w, reason: collision with root package name */
    public final int f13892w;

    /* renamed from: x, reason: collision with root package name */
    public final CharSequence f13893x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f13894y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f13895z;

    public C0943b(C0942a c0942a) {
        int size = c0942a.f13854a.size();
        this.f13883a = new int[size * 6];
        if (!c0942a.f13860g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f13884b = new ArrayList(size);
        this.f13885c = new int[size];
        this.f13886d = new int[size];
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C0939W c0939w = (C0939W) c0942a.f13854a.get(i10);
            int i11 = i9 + 1;
            this.f13883a[i9] = c0939w.f13836a;
            ArrayList arrayList = this.f13884b;
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0939w.f13837b;
            arrayList.add(abstractComponentCallbacksC0965x != null ? abstractComponentCallbacksC0965x.f13997e : null);
            int[] iArr = this.f13883a;
            iArr[i11] = c0939w.f13838c ? 1 : 0;
            iArr[i9 + 2] = c0939w.f13839d;
            iArr[i9 + 3] = c0939w.f13840e;
            int i12 = i9 + 5;
            iArr[i9 + 4] = c0939w.f13841f;
            i9 += 6;
            iArr[i12] = c0939w.f13842g;
            this.f13885c[i10] = c0939w.f13843h.ordinal();
            this.f13886d[i10] = c0939w.f13844i.ordinal();
        }
        this.f13887e = c0942a.f13859f;
        this.f13888f = c0942a.f13861h;
        this.f13889t = c0942a.f13870s;
        this.f13890u = c0942a.f13862i;
        this.f13891v = c0942a.f13863j;
        this.f13892w = c0942a.f13864k;
        this.f13893x = c0942a.l;
        this.f13894y = c0942a.m;
        this.f13895z = c0942a.f13865n;
        this.f13882A = c0942a.f13866o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeIntArray(this.f13883a);
        parcel.writeStringList(this.f13884b);
        parcel.writeIntArray(this.f13885c);
        parcel.writeIntArray(this.f13886d);
        parcel.writeInt(this.f13887e);
        parcel.writeString(this.f13888f);
        parcel.writeInt(this.f13889t);
        parcel.writeInt(this.f13890u);
        TextUtils.writeToParcel(this.f13891v, parcel, 0);
        parcel.writeInt(this.f13892w);
        TextUtils.writeToParcel(this.f13893x, parcel, 0);
        parcel.writeStringList(this.f13894y);
        parcel.writeStringList(this.f13895z);
        parcel.writeInt(this.f13882A ? 1 : 0);
    }

    public C0943b(Parcel parcel) {
        this.f13883a = parcel.createIntArray();
        this.f13884b = parcel.createStringArrayList();
        this.f13885c = parcel.createIntArray();
        this.f13886d = parcel.createIntArray();
        this.f13887e = parcel.readInt();
        this.f13888f = parcel.readString();
        this.f13889t = parcel.readInt();
        this.f13890u = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f13891v = (CharSequence) creator.createFromParcel(parcel);
        this.f13892w = parcel.readInt();
        this.f13893x = (CharSequence) creator.createFromParcel(parcel);
        this.f13894y = parcel.createStringArrayList();
        this.f13895z = parcel.createStringArrayList();
        this.f13882A = parcel.readInt() != 0;
    }
}

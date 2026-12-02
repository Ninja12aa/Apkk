package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.h0;
import androidx.lifecycle.e;
import j$.util.Objects;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int[] f3364b;

    /* renamed from: e, reason: collision with root package name */
    final ArrayList f3365e;

    /* renamed from: f, reason: collision with root package name */
    final int[] f3366f;

    /* renamed from: g, reason: collision with root package name */
    final int[] f3367g;

    /* renamed from: h, reason: collision with root package name */
    final int f3368h;

    /* renamed from: i, reason: collision with root package name */
    final String f3369i;

    /* renamed from: j, reason: collision with root package name */
    final int f3370j;

    /* renamed from: k, reason: collision with root package name */
    final int f3371k;

    /* renamed from: l, reason: collision with root package name */
    final CharSequence f3372l;

    /* renamed from: m, reason: collision with root package name */
    final int f3373m;

    /* renamed from: n, reason: collision with root package name */
    final CharSequence f3374n;

    /* renamed from: o, reason: collision with root package name */
    final ArrayList f3375o;

    /* renamed from: p, reason: collision with root package name */
    final ArrayList f3376p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f3377q;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i6) {
            return new BackStackRecordState[i6];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.f3541c.size();
        this.f3364b = new int[size * 6];
        if (aVar.f3547i) {
            this.f3365e = new ArrayList(size);
            this.f3366f = new int[size];
            this.f3367g = new int[size];
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                h0.a aVar2 = (h0.a) aVar.f3541c.get(i7);
                int i8 = i6 + 1;
                this.f3364b[i6] = aVar2.f3558a;
                ArrayList arrayList = this.f3365e;
                Fragment fragment = aVar2.f3559b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f3364b;
                iArr[i8] = aVar2.f3560c ? 1 : 0;
                iArr[i6 + 2] = aVar2.f3561d;
                iArr[i6 + 3] = aVar2.f3562e;
                int i9 = i6 + 5;
                iArr[i6 + 4] = aVar2.f3563f;
                i6 += 6;
                iArr[i9] = aVar2.f3564g;
                this.f3366f[i7] = aVar2.f3565h.ordinal();
                this.f3367g[i7] = aVar2.f3566i.ordinal();
            }
            this.f3368h = aVar.f3546h;
            this.f3369i = aVar.f3549k;
            this.f3370j = aVar.f3495v;
            this.f3371k = aVar.f3550l;
            this.f3372l = aVar.f3551m;
            this.f3373m = aVar.f3552n;
            this.f3374n = aVar.f3553o;
            this.f3375o = aVar.f3554p;
            this.f3376p = aVar.f3555q;
            this.f3377q = aVar.f3556r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    private void a(androidx.fragment.app.a aVar) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean z6 = true;
            if (i6 < this.f3364b.length) {
                h0.a aVar2 = new h0.a();
                int i8 = i6 + 1;
                aVar2.f3558a = this.f3364b[i6];
                if (FragmentManager.K0(2)) {
                    Objects.toString(aVar);
                    int i9 = this.f3364b[i8];
                }
                aVar2.f3565h = e.b.values()[this.f3366f[i7]];
                aVar2.f3566i = e.b.values()[this.f3367g[i7]];
                int[] iArr = this.f3364b;
                int i10 = i6 + 2;
                if (iArr[i8] == 0) {
                    z6 = false;
                }
                aVar2.f3560c = z6;
                int i11 = iArr[i10];
                aVar2.f3561d = i11;
                int i12 = iArr[i6 + 3];
                aVar2.f3562e = i12;
                int i13 = i6 + 5;
                int i14 = iArr[i6 + 4];
                aVar2.f3563f = i14;
                i6 += 6;
                int i15 = iArr[i13];
                aVar2.f3564g = i15;
                aVar.f3542d = i11;
                aVar.f3543e = i12;
                aVar.f3544f = i14;
                aVar.f3545g = i15;
                aVar.f(aVar2);
                i7++;
            } else {
                aVar.f3546h = this.f3368h;
                aVar.f3549k = this.f3369i;
                aVar.f3547i = true;
                aVar.f3550l = this.f3371k;
                aVar.f3551m = this.f3372l;
                aVar.f3552n = this.f3373m;
                aVar.f3553o = this.f3374n;
                aVar.f3554p = this.f3375o;
                aVar.f3555q = this.f3376p;
                aVar.f3556r = this.f3377q;
                return;
            }
        }
    }

    public androidx.fragment.app.a d(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f3495v = this.f3370j;
        for (int i6 = 0; i6 < this.f3365e.size(); i6++) {
            String str = (String) this.f3365e.get(i6);
            if (str != null) {
                ((h0.a) aVar.f3541c.get(i6)).f3559b = fragmentManager.h0(str);
            }
        }
        aVar.s(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f3364b);
        parcel.writeStringList(this.f3365e);
        parcel.writeIntArray(this.f3366f);
        parcel.writeIntArray(this.f3367g);
        parcel.writeInt(this.f3368h);
        parcel.writeString(this.f3369i);
        parcel.writeInt(this.f3370j);
        parcel.writeInt(this.f3371k);
        TextUtils.writeToParcel(this.f3372l, parcel, 0);
        parcel.writeInt(this.f3373m);
        TextUtils.writeToParcel(this.f3374n, parcel, 0);
        parcel.writeStringList(this.f3375o);
        parcel.writeStringList(this.f3376p);
        parcel.writeInt(this.f3377q ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f3364b = parcel.createIntArray();
        this.f3365e = parcel.createStringArrayList();
        this.f3366f = parcel.createIntArray();
        this.f3367g = parcel.createIntArray();
        this.f3368h = parcel.readInt();
        this.f3369i = parcel.readString();
        this.f3370j = parcel.readInt();
        this.f3371k = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3372l = (CharSequence) creator.createFromParcel(parcel);
        this.f3373m = parcel.readInt();
        this.f3374n = (CharSequence) creator.createFromParcel(parcel);
        this.f3375o = parcel.createStringArrayList();
        this.f3376p = parcel.createStringArrayList();
        this.f3377q = parcel.readInt() != 0;
    }
}

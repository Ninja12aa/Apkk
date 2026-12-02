package n2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.RecognitionOptions;
import q2.C1557a;
import t1.C1696b;
import t1.C1701g;
import t1.C1702h;
import t1.C1703i;
import t1.G;
import t1.r;
import t1.z;
import u0.j;
import v2.C1834D;
import v2.C1841c;
import v2.C1842d;
import v2.C1843e;
import v2.C1847i;
import v2.l;
import v2.m;
import v2.s;
import z2.C1941a;
import z2.C1942b;
import z2.C1943c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1483f implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12158a;

    public /* synthetic */ C1483f(int i6) {
        this.f12158a = i6;
    }

    public static void a(C1843e c1843e, Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = c1843e.f13744H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        int i8 = c1843e.f13745L;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i8);
        int i9 = c1843e.f13746M;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(i9);
        AbstractC0332r8.g(parcel, 4, c1843e.f13747Q);
        AbstractC0332r8.d(parcel, 5, c1843e.f13748X);
        AbstractC0332r8.i(parcel, 6, c1843e.f13749Y, i6);
        AbstractC0332r8.a(parcel, 7, c1843e.f13750Z);
        AbstractC0332r8.f(parcel, 8, c1843e.f13751a0, i6);
        AbstractC0332r8.i(parcel, 10, c1843e.f13752b0, i6);
        AbstractC0332r8.i(parcel, 11, c1843e.f13753c0, i6);
        boolean z3 = c1843e.f13754d0;
        AbstractC0332r8.k(parcel, 12, 4);
        parcel.writeInt(z3 ? 1 : 0);
        int i10 = c1843e.f13755e0;
        AbstractC0332r8.k(parcel, 13, 4);
        parcel.writeInt(i10);
        boolean z4 = c1843e.f13756f0;
        AbstractC0332r8.k(parcel, 14, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0332r8.g(parcel, 15, c1843e.f13757g0);
        AbstractC0332r8.m(parcel, l4);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 582
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r24) {
        /*
            Method dump skipped, instructions count: 1648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C1483f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f12158a) {
            case 0:
                return new TokenData[i6];
            case 1:
                return new q0.g[i6];
            case 2:
                return new C1557a[i6];
            case 3:
                return new SignInConfiguration[i6];
            case 4:
                return new s2.b[i6];
            case 5:
                return new s2.d[i6];
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C1696b[i6];
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C1701g[i6];
            case 8:
                return new C1702h[i6];
            case 9:
                return new C1703i[i6];
            case 10:
                return new r[i6];
            case 11:
                return new z[i6];
            case 12:
                return new G[i6];
            case 13:
                return new Scope[i6];
            case 14:
                return new Status[i6];
            case 15:
                return new C1841c[i6];
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return new m[i6];
            case 17:
                return new C1847i[i6];
            case 18:
                return new v2.r[i6];
            case 19:
                return new s[i6];
            case 20:
                return new l[i6];
            case 21:
                return new C1834D[i6];
            case 22:
                return new C1842d[i6];
            case 23:
                return new C1843e[i6];
            case 24:
                return new C1941a[i6];
            case 25:
                return new C1942b[i6];
            default:
                return new C1943c[i6];
        }
    }
}

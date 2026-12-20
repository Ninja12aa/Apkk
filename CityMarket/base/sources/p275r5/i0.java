package p275r5;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import p227o5.C3127d;
import p291s5.b;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Parcelable.Creator {
    public static void a(C3238g c3238g, Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        int i11 = c3238g.f35579a;
        c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        c.o(parcel, 2, 4);
        parcel.writeInt(c3238g.f35580b);
        c.o(parcel, 3, 4);
        parcel.writeInt(c3238g.f35581c);
        c.j(parcel, 4, c3238g.f35582d);
        c.e(parcel, 5, c3238g.f35583e);
        c.m(parcel, 6, c3238g.f35584f, i10);
        c.a(parcel, 7, c3238g.f35585g);
        c.i(parcel, 8, c3238g.f35586h, i10);
        c.m(parcel, 10, c3238g.f35587i, i10);
        c.m(parcel, 11, c3238g.f35588j, i10);
        c.o(parcel, 12, 4);
        parcel.writeInt(c3238g.f35589k ? 1 : 0);
        c.o(parcel, 13, 4);
        parcel.writeInt(c3238g.f35590l);
        boolean z10 = c3238g.f35591m;
        c.o(parcel, 14, 4);
        parcel.writeInt(z10 ? 1 : 0);
        c.j(parcel, 15, c3238g.f35592n);
        c.q(iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        Scope[] scopeArr = C3238g.f35577o;
        Bundle bundle = new Bundle();
        C3127d[] c3127dArr = C3238g.f35578p;
        C3127d[] c3127dArr2 = c3127dArr;
        String strG = null;
        IBinder iBinderR = null;
        Account account = null;
        String strG2 = null;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        boolean zM = false;
        int iS4 = 0;
        boolean zM2 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = b.s(parcel, i10);
                    break;
                case 2:
                    iS2 = b.s(parcel, i10);
                    break;
                case 3:
                    iS3 = b.s(parcel, i10);
                    break;
                case 4:
                    strG = b.g(parcel, i10);
                    break;
                case 5:
                    iBinderR = b.r(parcel, i10);
                    break;
                case 6:
                    scopeArr = (Scope[]) b.j(parcel, i10, Scope.CREATOR);
                    break;
                case 7:
                    bundle = b.a(parcel, i10);
                    break;
                case '\b':
                    account = (Account) b.f(parcel, i10, Account.CREATOR);
                    break;
                case '\t':
                default:
                    b.w(parcel, i10);
                    break;
                case '\n':
                    c3127dArr = (C3127d[]) b.j(parcel, i10, C3127d.CREATOR);
                    break;
                case 11:
                    c3127dArr2 = (C3127d[]) b.j(parcel, i10, C3127d.CREATOR);
                    break;
                case '\f':
                    zM = b.m(parcel, i10);
                    break;
                case '\r':
                    iS4 = b.s(parcel, i10);
                    break;
                case 14:
                    zM2 = b.m(parcel, i10);
                    break;
                case 15:
                    strG2 = b.g(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new C3238g(iS, iS2, iS3, strG, iBinderR, scopeArr, bundle, account, c3127dArr, c3127dArr2, zM, iS4, zM2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3238g[i10];
    }
}

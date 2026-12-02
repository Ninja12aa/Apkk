package p2;

import O2.AbstractC0323q8;
import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import q2.C1557a;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1543e implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12363a;

    public /* synthetic */ C1543e(int i6) {
        this.f12363a = i6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f12363a) {
            case 0:
                int t6 = AbstractC0323q8.t(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Uri uri = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList = null;
                String str7 = null;
                String str8 = null;
                long j = 0;
                int i6 = 0;
                while (parcel.dataPosition() < t6) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            i6 = AbstractC0323q8.p(parcel, readInt);
                            break;
                        case 2:
                            str = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case 3:
                            str2 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case 4:
                            str3 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case 5:
                            str4 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            uri = (Uri) AbstractC0323q8.d(parcel, readInt, Uri.CREATOR);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            str5 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case '\b':
                            j = AbstractC0323q8.q(parcel, readInt);
                            break;
                        case '\t':
                            str6 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case '\n':
                            arrayList = AbstractC0323q8.h(parcel, readInt, Scope.CREATOR);
                            break;
                        case 11:
                            str7 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        case '\f':
                            str8 = AbstractC0323q8.e(parcel, readInt);
                            break;
                        default:
                            AbstractC0323q8.s(parcel, readInt);
                            break;
                    }
                }
                AbstractC0323q8.i(parcel, t6);
                return new GoogleSignInAccount(i6, str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
            case 1:
                int t7 = AbstractC0323q8.t(parcel);
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                Account account = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                int i7 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z6 = false;
                while (parcel.dataPosition() < t7) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i7 = AbstractC0323q8.p(parcel, readInt2);
                            break;
                        case 2:
                            arrayList3 = AbstractC0323q8.h(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) AbstractC0323q8.d(parcel, readInt2, Account.CREATOR);
                            break;
                        case 4:
                            z3 = AbstractC0323q8.j(parcel, readInt2);
                            break;
                        case 5:
                            z4 = AbstractC0323q8.j(parcel, readInt2);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            z6 = AbstractC0323q8.j(parcel, readInt2);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            str9 = AbstractC0323q8.e(parcel, readInt2);
                            break;
                        case '\b':
                            str10 = AbstractC0323q8.e(parcel, readInt2);
                            break;
                        case '\t':
                            arrayList2 = AbstractC0323q8.h(parcel, readInt2, C1557a.CREATOR);
                            break;
                        case '\n':
                            str11 = AbstractC0323q8.e(parcel, readInt2);
                            break;
                        default:
                            AbstractC0323q8.s(parcel, readInt2);
                            break;
                    }
                }
                AbstractC0323q8.i(parcel, t7);
                return new GoogleSignInOptions(i7, arrayList3, account, z3, z4, z6, str9, str10, GoogleSignInOptions.c(arrayList2), str11);
            default:
                int t8 = AbstractC0323q8.t(parcel);
                String str12 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String str13 = "";
                while (parcel.dataPosition() < t8) {
                    int readInt3 = parcel.readInt();
                    char c6 = (char) readInt3;
                    if (c6 != 4) {
                        if (c6 != 7) {
                            if (c6 != '\b') {
                                AbstractC0323q8.s(parcel, readInt3);
                            } else {
                                str13 = AbstractC0323q8.e(parcel, readInt3);
                            }
                        } else {
                            googleSignInAccount = (GoogleSignInAccount) AbstractC0323q8.d(parcel, readInt3, GoogleSignInAccount.CREATOR);
                        }
                    } else {
                        str12 = AbstractC0323q8.e(parcel, readInt3);
                    }
                }
                AbstractC0323q8.i(parcel, t8);
                return new SignInAccount(str12, googleSignInAccount, str13);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f12363a) {
            case 0:
                return new GoogleSignInAccount[i6];
            case 1:
                return new GoogleSignInOptions[i6];
            default:
                return new SignInAccount[i6];
        }
    }
}

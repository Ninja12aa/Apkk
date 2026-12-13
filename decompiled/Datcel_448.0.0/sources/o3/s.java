package o3;

import J3.C0120x;
import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.ArrayList;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import q.M;
import q2.C1156a;
import q2.C1161f;
import q2.C1162g;
import q2.C1163h;
import q2.F;
import q2.y;
import q3.C1165a;
import q3.C1166b;
import s3.C1236a;
import s4.AbstractC1237a;
import s4.C1238b;
import u3.C1283b;
import u3.C1285d;
import z3.C1554a;

/* loaded from: classes.dex */
public final class s implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14612a;

    public /* synthetic */ s(int i9) {
        this.f14612a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f14612a) {
            case 0:
                int Y3 = AbstractC1032b.Y(source);
                int i9 = 0;
                p pVar = null;
                String str = null;
                while (source.dataPosition() < Y3) {
                    int readInt = source.readInt();
                    char c3 = (char) readInt;
                    if (c3 == 1) {
                        pVar = (p) AbstractC1032b.j(source, readInt, p.CREATOR);
                    } else if (c3 == 2) {
                        str = AbstractC1032b.k(readInt, source);
                    } else if (c3 != 3) {
                        AbstractC1032b.W(readInt, source);
                    } else {
                        i9 = AbstractC1032b.N(readInt, source);
                    }
                }
                AbstractC1032b.p(Y3, source);
                return new l(pVar, str, i9);
            case 1:
                int Y8 = AbstractC1032b.Y(source);
                PendingIntent pendingIntent = null;
                while (source.dataPosition() < Y8) {
                    int readInt2 = source.readInt();
                    if (((char) readInt2) != 1) {
                        AbstractC1032b.W(readInt2, source);
                    } else {
                        pendingIntent = (PendingIntent) AbstractC1032b.j(source, readInt2, PendingIntent.CREATOR);
                    }
                }
                AbstractC1032b.p(Y8, source);
                return new m(pendingIntent);
            case 2:
                int Y9 = AbstractC1032b.Y(source);
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                Uri uri = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                C0120x c0120x = null;
                while (source.dataPosition() < Y9) {
                    int readInt3 = source.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            str2 = AbstractC1032b.k(readInt3, source);
                            break;
                        case 2:
                            str3 = AbstractC1032b.k(readInt3, source);
                            break;
                        case 3:
                            str4 = AbstractC1032b.k(readInt3, source);
                            break;
                        case 4:
                            str5 = AbstractC1032b.k(readInt3, source);
                            break;
                        case 5:
                            uri = (Uri) AbstractC1032b.j(source, readInt3, Uri.CREATOR);
                            break;
                        case 6:
                            str6 = AbstractC1032b.k(readInt3, source);
                            break;
                        case 7:
                            str7 = AbstractC1032b.k(readInt3, source);
                            break;
                        case '\b':
                            str8 = AbstractC1032b.k(readInt3, source);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            c0120x = (C0120x) AbstractC1032b.j(source, readInt3, C0120x.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt3, source);
                            break;
                    }
                }
                AbstractC1032b.p(Y9, source);
                return new o(str2, str3, str4, str5, uri, str6, str7, str8, c0120x);
            case 3:
                int Y10 = AbstractC1032b.Y(source);
                String str9 = null;
                String str10 = null;
                while (source.dataPosition() < Y10) {
                    int readInt4 = source.readInt();
                    char c9 = (char) readInt4;
                    if (c9 == 1) {
                        str9 = AbstractC1032b.k(readInt4, source);
                    } else if (c9 != 2) {
                        AbstractC1032b.W(readInt4, source);
                    } else {
                        str10 = AbstractC1032b.k(readInt4, source);
                    }
                }
                AbstractC1032b.p(Y10, source);
                return new p(str9, str10);
            case 4:
                M m = new M(source);
                m.f15172a = source.readByte() != 0;
                return m;
            case 5:
                kotlin.jvm.internal.k.f(source, "source");
                return new C1156a(source);
            case 6:
                kotlin.jvm.internal.k.f(source, "source");
                return new C1161f(source);
            case 7:
                kotlin.jvm.internal.k.f(source, "source");
                return new C1162g(source);
            case 8:
                kotlin.jvm.internal.k.f(source, "source");
                return new C1163h(source);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                kotlin.jvm.internal.k.f(source, "parcel");
                return new q2.p(source.readInt(), source.readInt(), source.readInt(), source.readString(), source.readString(), source.readString(), source.readString(), null, null, false);
            case 10:
                kotlin.jvm.internal.k.f(source, "source");
                return new y(source);
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                kotlin.jvm.internal.k.f(source, "source");
                return new F(source);
            case 12:
                int Y11 = AbstractC1032b.Y(source);
                String str11 = null;
                byte[] bArr = null;
                Bundle bundle = null;
                long j9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (source.dataPosition() < Y11) {
                    int readInt5 = source.readInt();
                    char c10 = (char) readInt5;
                    if (c10 == 1) {
                        str11 = AbstractC1032b.k(readInt5, source);
                    } else if (c10 == 2) {
                        i11 = AbstractC1032b.N(readInt5, source);
                    } else if (c10 == 3) {
                        j9 = AbstractC1032b.P(readInt5, source);
                    } else if (c10 == 4) {
                        bArr = AbstractC1032b.f(readInt5, source);
                    } else if (c10 == 5) {
                        bundle = AbstractC1032b.e(readInt5, source);
                    } else if (c10 != 1000) {
                        AbstractC1032b.W(readInt5, source);
                    } else {
                        i10 = AbstractC1032b.N(readInt5, source);
                    }
                }
                AbstractC1032b.p(Y11, source);
                return new C1165a(i10, str11, i11, j9, bArr, bundle);
            case 13:
                int Y12 = AbstractC1032b.Y(source);
                PendingIntent pendingIntent2 = null;
                Bundle bundle2 = null;
                byte[] bArr2 = null;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (source.dataPosition() < Y12) {
                    int readInt6 = source.readInt();
                    char c11 = (char) readInt6;
                    if (c11 == 1) {
                        i13 = AbstractC1032b.N(readInt6, source);
                    } else if (c11 == 2) {
                        pendingIntent2 = (PendingIntent) AbstractC1032b.j(source, readInt6, PendingIntent.CREATOR);
                    } else if (c11 == 3) {
                        i14 = AbstractC1032b.N(readInt6, source);
                    } else if (c11 == 4) {
                        bundle2 = AbstractC1032b.e(readInt6, source);
                    } else if (c11 == 5) {
                        bArr2 = AbstractC1032b.f(readInt6, source);
                    } else if (c11 != 1000) {
                        AbstractC1032b.W(readInt6, source);
                    } else {
                        i12 = AbstractC1032b.N(readInt6, source);
                    }
                }
                AbstractC1032b.p(Y12, source);
                return new C1166b(i12, i13, pendingIntent2, i14, bundle2, bArr2);
            case 14:
                int Y13 = AbstractC1032b.Y(source);
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                Uri uri2 = null;
                String str16 = null;
                String str17 = null;
                ArrayList arrayList = null;
                String str18 = null;
                String str19 = null;
                long j10 = 0;
                while (source.dataPosition() < Y13) {
                    int readInt7 = source.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            str12 = AbstractC1032b.k(readInt7, source);
                            break;
                        case 3:
                            str13 = AbstractC1032b.k(readInt7, source);
                            break;
                        case 4:
                            str14 = AbstractC1032b.k(readInt7, source);
                            break;
                        case 5:
                            str15 = AbstractC1032b.k(readInt7, source);
                            break;
                        case 6:
                            uri2 = (Uri) AbstractC1032b.j(source, readInt7, Uri.CREATOR);
                            break;
                        case 7:
                            str16 = AbstractC1032b.k(readInt7, source);
                            break;
                        case '\b':
                            j10 = AbstractC1032b.P(readInt7, source);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            str17 = AbstractC1032b.k(readInt7, source);
                            break;
                        case '\n':
                            arrayList = AbstractC1032b.n(source, readInt7, Scope.CREATOR);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            str18 = AbstractC1032b.k(readInt7, source);
                            break;
                        case '\f':
                            str19 = AbstractC1032b.k(readInt7, source);
                            break;
                        default:
                            AbstractC1032b.W(readInt7, source);
                            break;
                    }
                }
                AbstractC1032b.p(Y13, source);
                return new GoogleSignInAccount(str12, str13, str14, str15, uri2, str16, j10, str17, arrayList, str18, str19);
            case 15:
                int Y14 = AbstractC1032b.Y(source);
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                Account account = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                int i15 = 0;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                while (source.dataPosition() < Y14) {
                    int readInt8 = source.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i15 = AbstractC1032b.N(readInt8, source);
                            break;
                        case 2:
                            arrayList3 = AbstractC1032b.n(source, readInt8, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) AbstractC1032b.j(source, readInt8, Account.CREATOR);
                            break;
                        case 4:
                            z8 = AbstractC1032b.L(readInt8, source);
                            break;
                        case 5:
                            z9 = AbstractC1032b.L(readInt8, source);
                            break;
                        case 6:
                            z10 = AbstractC1032b.L(readInt8, source);
                            break;
                        case 7:
                            str20 = AbstractC1032b.k(readInt8, source);
                            break;
                        case '\b':
                            str21 = AbstractC1032b.k(readInt8, source);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            arrayList2 = AbstractC1032b.n(source, readInt8, C1236a.CREATOR);
                            break;
                        case '\n':
                            str22 = AbstractC1032b.k(readInt8, source);
                            break;
                        default:
                            AbstractC1032b.W(readInt8, source);
                            break;
                    }
                }
                AbstractC1032b.p(Y14, source);
                return new GoogleSignInOptions(i15, arrayList3, account, z8, z9, z10, str20, str21, GoogleSignInOptions.j(arrayList2), str22);
            case 16:
                int Y15 = AbstractC1032b.Y(source);
                String str23 = StringUtils.EMPTY;
                GoogleSignInAccount googleSignInAccount = null;
                String str24 = StringUtils.EMPTY;
                while (source.dataPosition() < Y15) {
                    int readInt9 = source.readInt();
                    char c12 = (char) readInt9;
                    if (c12 == 4) {
                        str23 = AbstractC1032b.k(readInt9, source);
                    } else if (c12 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC1032b.j(source, readInt9, GoogleSignInAccount.CREATOR);
                    } else if (c12 != '\b') {
                        AbstractC1032b.W(readInt9, source);
                    } else {
                        str24 = AbstractC1032b.k(readInt9, source);
                    }
                }
                AbstractC1032b.p(Y15, source);
                return new SignInAccount(str23, googleSignInAccount, str24);
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                int Y16 = AbstractC1032b.Y(source);
                Bundle bundle3 = null;
                int i16 = 0;
                int i17 = 0;
                while (source.dataPosition() < Y16) {
                    int readInt10 = source.readInt();
                    char c13 = (char) readInt10;
                    if (c13 == 1) {
                        i16 = AbstractC1032b.N(readInt10, source);
                    } else if (c13 == 2) {
                        i17 = AbstractC1032b.N(readInt10, source);
                    } else if (c13 != 3) {
                        AbstractC1032b.W(readInt10, source);
                    } else {
                        bundle3 = AbstractC1032b.e(readInt10, source);
                    }
                }
                AbstractC1032b.p(Y16, source);
                return new C1236a(i16, i17, bundle3);
            case 18:
                int Y17 = AbstractC1032b.Y(source);
                String str25 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (source.dataPosition() < Y17) {
                    int readInt11 = source.readInt();
                    char c14 = (char) readInt11;
                    if (c14 == 2) {
                        str25 = AbstractC1032b.k(readInt11, source);
                    } else if (c14 != 5) {
                        AbstractC1032b.W(readInt11, source);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) AbstractC1032b.j(source, readInt11, GoogleSignInOptions.CREATOR);
                    }
                }
                AbstractC1032b.p(Y17, source);
                return new SignInConfiguration(str25, googleSignInOptions);
            case 19:
                return new C1238b((PendingIntent) source.readParcelable(AbstractC1237a.class.getClassLoader()), source.readInt() != 0);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                int Y18 = AbstractC1032b.Y(source);
                PendingIntent pendingIntent3 = null;
                int i18 = 0;
                int i19 = 0;
                String str26 = null;
                while (source.dataPosition() < Y18) {
                    int readInt12 = source.readInt();
                    char c15 = (char) readInt12;
                    if (c15 == 1) {
                        i18 = AbstractC1032b.N(readInt12, source);
                    } else if (c15 == 2) {
                        i19 = AbstractC1032b.N(readInt12, source);
                    } else if (c15 == 3) {
                        pendingIntent3 = (PendingIntent) AbstractC1032b.j(source, readInt12, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        AbstractC1032b.W(readInt12, source);
                    } else {
                        str26 = AbstractC1032b.k(readInt12, source);
                    }
                }
                AbstractC1032b.p(Y18, source);
                return new C1283b(i18, i19, pendingIntent3, str26);
            case 21:
                int Y19 = AbstractC1032b.Y(source);
                long j11 = -1;
                int i20 = 0;
                String str27 = null;
                while (source.dataPosition() < Y19) {
                    int readInt13 = source.readInt();
                    char c16 = (char) readInt13;
                    if (c16 == 1) {
                        str27 = AbstractC1032b.k(readInt13, source);
                    } else if (c16 == 2) {
                        i20 = AbstractC1032b.N(readInt13, source);
                    } else if (c16 != 3) {
                        AbstractC1032b.W(readInt13, source);
                    } else {
                        j11 = AbstractC1032b.P(readInt13, source);
                    }
                }
                AbstractC1032b.p(Y19, source);
                return new C1285d(j11, str27, i20);
            case 22:
                return new u8.b(source);
            case 23:
                int Y20 = AbstractC1032b.Y(source);
                y3.a aVar = null;
                int i21 = 0;
                while (source.dataPosition() < Y20) {
                    int readInt14 = source.readInt();
                    char c17 = (char) readInt14;
                    if (c17 == 1) {
                        i21 = AbstractC1032b.N(readInt14, source);
                    } else if (c17 != 2) {
                        AbstractC1032b.W(readInt14, source);
                    } else {
                        aVar = (y3.a) AbstractC1032b.j(source, readInt14, y3.a.CREATOR);
                    }
                }
                AbstractC1032b.p(Y20, source);
                return new y3.b(i21, aVar);
            case 24:
                int Y21 = AbstractC1032b.Y(source);
                ArrayList arrayList4 = null;
                int i22 = 0;
                while (source.dataPosition() < Y21) {
                    int readInt15 = source.readInt();
                    char c18 = (char) readInt15;
                    if (c18 == 1) {
                        i22 = AbstractC1032b.N(readInt15, source);
                    } else if (c18 != 2) {
                        AbstractC1032b.W(readInt15, source);
                    } else {
                        arrayList4 = AbstractC1032b.n(source, readInt15, y3.c.CREATOR);
                    }
                }
                AbstractC1032b.p(Y21, source);
                return new y3.a(i22, arrayList4);
            case 25:
                int Y22 = AbstractC1032b.Y(source);
                int i23 = 0;
                String str28 = null;
                int i24 = 0;
                while (source.dataPosition() < Y22) {
                    int readInt16 = source.readInt();
                    char c19 = (char) readInt16;
                    if (c19 == 1) {
                        i23 = AbstractC1032b.N(readInt16, source);
                    } else if (c19 == 2) {
                        str28 = AbstractC1032b.k(readInt16, source);
                    } else if (c19 != 3) {
                        AbstractC1032b.W(readInt16, source);
                    } else {
                        i24 = AbstractC1032b.N(readInt16, source);
                    }
                }
                AbstractC1032b.p(Y22, source);
                return new y3.c(i23, str28, i24);
            case 26:
                int Y23 = AbstractC1032b.Y(source);
                String str29 = null;
                int i25 = 0;
                C1554a c1554a = null;
                while (source.dataPosition() < Y23) {
                    int readInt17 = source.readInt();
                    char c20 = (char) readInt17;
                    if (c20 == 1) {
                        i25 = AbstractC1032b.N(readInt17, source);
                    } else if (c20 == 2) {
                        str29 = AbstractC1032b.k(readInt17, source);
                    } else if (c20 != 3) {
                        AbstractC1032b.W(readInt17, source);
                    } else {
                        c1554a = (C1554a) AbstractC1032b.j(source, readInt17, C1554a.CREATOR);
                    }
                }
                AbstractC1032b.p(Y23, source);
                return new z3.g(c1554a, str29, i25);
            case 27:
                int Y24 = AbstractC1032b.Y(source);
                ArrayList arrayList5 = null;
                int i26 = 0;
                String str30 = null;
                while (source.dataPosition() < Y24) {
                    int readInt18 = source.readInt();
                    char c21 = (char) readInt18;
                    if (c21 == 1) {
                        i26 = AbstractC1032b.N(readInt18, source);
                    } else if (c21 == 2) {
                        arrayList5 = AbstractC1032b.n(source, readInt18, z3.f.CREATOR);
                    } else if (c21 != 3) {
                        AbstractC1032b.W(readInt18, source);
                    } else {
                        str30 = AbstractC1032b.k(readInt18, source);
                    }
                }
                AbstractC1032b.p(Y24, source);
                return new z3.h(i26, str30, arrayList5);
            case 28:
                int Y25 = AbstractC1032b.Y(source);
                String str31 = null;
                int i27 = 0;
                ArrayList arrayList6 = null;
                while (source.dataPosition() < Y25) {
                    int readInt19 = source.readInt();
                    char c22 = (char) readInt19;
                    if (c22 == 1) {
                        i27 = AbstractC1032b.N(readInt19, source);
                    } else if (c22 == 2) {
                        str31 = AbstractC1032b.k(readInt19, source);
                    } else if (c22 != 3) {
                        AbstractC1032b.W(readInt19, source);
                    } else {
                        arrayList6 = AbstractC1032b.n(source, readInt19, z3.g.CREATOR);
                    }
                }
                AbstractC1032b.p(Y25, source);
                return new z3.f(i27, str31, arrayList6);
            default:
                int Y26 = AbstractC1032b.Y(source);
                int i28 = 0;
                Parcel parcel = null;
                z3.h hVar = null;
                while (source.dataPosition() < Y26) {
                    int readInt20 = source.readInt();
                    char c23 = (char) readInt20;
                    if (c23 == 1) {
                        i28 = AbstractC1032b.N(readInt20, source);
                    } else if (c23 == 2) {
                        int R8 = AbstractC1032b.R(readInt20, source);
                        int dataPosition = source.dataPosition();
                        if (R8 == 0) {
                            parcel = null;
                        } else {
                            Parcel obtain = Parcel.obtain();
                            obtain.appendFrom(source, dataPosition, R8);
                            source.setDataPosition(dataPosition + R8);
                            parcel = obtain;
                        }
                    } else if (c23 != 3) {
                        AbstractC1032b.W(readInt20, source);
                    } else {
                        hVar = (z3.h) AbstractC1032b.j(source, readInt20, z3.h.CREATOR);
                    }
                }
                AbstractC1032b.p(Y26, source);
                return new z3.d(i28, parcel, hVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f14612a) {
            case 0:
                return new l[i9];
            case 1:
                return new m[i9];
            case 2:
                return new o[i9];
            case 3:
                return new p[i9];
            case 4:
                return new M[i9];
            case 5:
                return new C1156a[i9];
            case 6:
                return new C1161f[i9];
            case 7:
                return new C1162g[i9];
            case 8:
                return new C1163h[i9];
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new q2.p[i9];
            case 10:
                return new y[i9];
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new F[i9];
            case 12:
                return new C1165a[i9];
            case 13:
                return new C1166b[i9];
            case 14:
                return new GoogleSignInAccount[i9];
            case 15:
                return new GoogleSignInOptions[i9];
            case 16:
                return new SignInAccount[i9];
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new C1236a[i9];
            case 18:
                return new SignInConfiguration[i9];
            case 19:
                return new AbstractC1237a[i9];
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return new C1283b[i9];
            case 21:
                return new C1285d[i9];
            case 22:
                return new u8.b[i9];
            case 23:
                return new y3.b[i9];
            case 24:
                return new y3.a[i9];
            case 25:
                return new y3.c[i9];
            case 26:
                return new z3.g[i9];
            case 27:
                return new z3.h[i9];
            case 28:
                return new z3.f[i9];
            default:
                return new z3.d[i9];
        }
    }
}

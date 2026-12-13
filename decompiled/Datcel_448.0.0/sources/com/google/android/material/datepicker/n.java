package com.google.android.material.datepicker;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import e.BinderC0662c;
import e.C0660a;
import e.C0663d;
import e.InterfaceC0661b;
import h.C0776a;
import java.util.ArrayList;
import java.util.HashSet;
import k3.C0906a;
import k3.C0907b;
import k3.C0908c;
import l0.C0926I;
import l0.C0931N;
import l0.C0935S;
import l0.C0943b;
import l0.C0944c;
import n3.C1006a;
import n3.C1007b;
import o3.C1030a;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;

/* loaded from: classes.dex */
public final class n implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10426a;

    public /* synthetic */ n(int i9) {
        this.f10426a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i9 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        InterfaceC0661b interfaceC0661b = null;
        PendingIntent pendingIntent = null;
        byte[] bArr = null;
        String str = null;
        PendingIntent pendingIntent2 = null;
        ArrayList arrayList = null;
        String str2 = null;
        switch (this.f10426a) {
            case 0:
                return o.a(parcel.readInt(), parcel.readInt());
            case 1:
                C0663d c0663d = new C0663d();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i12 = BinderC0662c.f11501b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC0661b.f11500j);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0661b)) {
                        C0660a c0660a = new C0660a();
                        c0660a.f11499a = readStrongBinder;
                        interfaceC0661b = c0660a;
                    } else {
                        interfaceC0661b = (InterfaceC0661b) queryLocalInterface;
                    }
                }
                c0663d.f11503a = interfaceC0661b;
                return c0663d;
            case 2:
                kotlin.jvm.internal.k.f(parcel, "parcel");
                return new C0776a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 3:
                kotlin.jvm.internal.k.f(parcel, "inParcel");
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                kotlin.jvm.internal.k.c(readParcelable);
                return new h.i((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 4:
                int Y3 = AbstractC1032b.Y(parcel);
                long j9 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                String str3 = null;
                String str4 = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            i13 = AbstractC1032b.N(readInt, parcel);
                            break;
                        case 2:
                            j9 = AbstractC1032b.P(readInt, parcel);
                            break;
                        case 3:
                            str3 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 4:
                            i14 = AbstractC1032b.N(readInt, parcel);
                            break;
                        case 5:
                            i15 = AbstractC1032b.N(readInt, parcel);
                            break;
                        case 6:
                            str4 = AbstractC1032b.k(readInt, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new C0906a(i13, j9, str3, i14, i15, str4);
            case 5:
                int Y8 = AbstractC1032b.Y(parcel);
                int i16 = 0;
                Account account = null;
                while (parcel.dataPosition() < Y8) {
                    int readInt2 = parcel.readInt();
                    char c3 = (char) readInt2;
                    if (c3 == 1) {
                        i9 = AbstractC1032b.N(readInt2, parcel);
                    } else if (c3 == 2) {
                        i16 = AbstractC1032b.N(readInt2, parcel);
                    } else if (c3 == 3) {
                        str2 = AbstractC1032b.k(readInt2, parcel);
                    } else if (c3 != 4) {
                        AbstractC1032b.W(readInt2, parcel);
                    } else {
                        account = (Account) AbstractC1032b.j(parcel, readInt2, Account.CREATOR);
                    }
                }
                AbstractC1032b.p(Y8, parcel);
                return new C0907b(i9, i16, str2, account);
            case 6:
                int Y9 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y9) {
                    int readInt3 = parcel.readInt();
                    char c9 = (char) readInt3;
                    if (c9 == 1) {
                        i11 = AbstractC1032b.N(readInt3, parcel);
                    } else if (c9 != 2) {
                        AbstractC1032b.W(readInt3, parcel);
                    } else {
                        arrayList = AbstractC1032b.n(parcel, readInt3, C0906a.CREATOR);
                    }
                }
                AbstractC1032b.p(Y9, parcel);
                return new C0908c(i11, arrayList);
            case 7:
                int Y10 = AbstractC1032b.Y(parcel);
                int i17 = 0;
                boolean z11 = false;
                boolean z12 = false;
                String str5 = null;
                Long l = null;
                ArrayList arrayList2 = null;
                String str6 = null;
                while (parcel.dataPosition() < Y10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            i17 = AbstractC1032b.N(readInt4, parcel);
                            break;
                        case 2:
                            str5 = AbstractC1032b.k(readInt4, parcel);
                            break;
                        case 3:
                            l = AbstractC1032b.Q(readInt4, parcel);
                            break;
                        case 4:
                            z11 = AbstractC1032b.L(readInt4, parcel);
                            break;
                        case 5:
                            z12 = AbstractC1032b.L(readInt4, parcel);
                            break;
                        case 6:
                            arrayList2 = AbstractC1032b.l(readInt4, parcel);
                            break;
                        case 7:
                            str6 = AbstractC1032b.k(readInt4, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt4, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y10, parcel);
                return new TokenData(i17, str5, l, z11, z12, arrayList2, str6);
            case 8:
                return new C0943b(parcel);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new C0944c(parcel);
            case 10:
                C0926I c0926i = new C0926I();
                c0926i.f13750a = parcel.readString();
                c0926i.f13751b = parcel.readInt();
                return c0926i;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                C0931N c0931n = new C0931N();
                c0931n.f13798e = null;
                c0931n.f13799f = new ArrayList();
                c0931n.f13800t = new ArrayList();
                c0931n.f13794a = parcel.createStringArrayList();
                c0931n.f13795b = parcel.createStringArrayList();
                c0931n.f13796c = (C0943b[]) parcel.createTypedArray(C0943b.CREATOR);
                c0931n.f13797d = parcel.readInt();
                c0931n.f13798e = parcel.readString();
                c0931n.f13799f = parcel.createStringArrayList();
                c0931n.f13800t = parcel.createTypedArrayList(C0944c.CREATOR);
                c0931n.f13801u = parcel.createTypedArrayList(C0926I.CREATOR);
                return c0931n;
            case 12:
                return new C0935S(parcel);
            case 13:
                int Y11 = AbstractC1032b.Y(parcel);
                HashSet hashSet = new HashSet();
                int i18 = 0;
                int i19 = 0;
                ArrayList arrayList3 = null;
                n3.d dVar = null;
                while (parcel.dataPosition() < Y11) {
                    int readInt5 = parcel.readInt();
                    char c10 = (char) readInt5;
                    if (c10 == 1) {
                        i18 = AbstractC1032b.N(readInt5, parcel);
                        hashSet.add(1);
                    } else if (c10 == 2) {
                        arrayList3 = AbstractC1032b.n(parcel, readInt5, n3.e.CREATOR);
                        hashSet.add(2);
                    } else if (c10 == 3) {
                        i19 = AbstractC1032b.N(readInt5, parcel);
                        hashSet.add(3);
                    } else if (c10 != 4) {
                        AbstractC1032b.W(readInt5, parcel);
                    } else {
                        dVar = (n3.d) AbstractC1032b.j(parcel, readInt5, n3.d.CREATOR);
                        hashSet.add(4);
                    }
                }
                if (parcel.dataPosition() == Y11) {
                    return new C1007b(hashSet, i18, arrayList3, i19, dVar);
                }
                throw new B6.b(h.e.i(Y11, "Overread allowed size end="), parcel);
            case 14:
                int Y12 = AbstractC1032b.Y(parcel);
                int i20 = 0;
                ArrayList arrayList4 = null;
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                ArrayList arrayList7 = null;
                ArrayList arrayList8 = null;
                while (parcel.dataPosition() < Y12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            i20 = AbstractC1032b.N(readInt6, parcel);
                            break;
                        case 2:
                            arrayList4 = AbstractC1032b.l(readInt6, parcel);
                            break;
                        case 3:
                            arrayList5 = AbstractC1032b.l(readInt6, parcel);
                            break;
                        case 4:
                            arrayList6 = AbstractC1032b.l(readInt6, parcel);
                            break;
                        case 5:
                            arrayList7 = AbstractC1032b.l(readInt6, parcel);
                            break;
                        case 6:
                            arrayList8 = AbstractC1032b.l(readInt6, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt6, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y12, parcel);
                return new n3.d(i20, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8);
            case 15:
                int Y13 = AbstractC1032b.Y(parcel);
                HashSet hashSet2 = new HashSet();
                int i21 = 0;
                n3.f fVar = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                while (parcel.dataPosition() < Y13) {
                    int readInt7 = parcel.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 1) {
                        i21 = AbstractC1032b.N(readInt7, parcel);
                        hashSet2.add(1);
                    } else if (c11 == 2) {
                        fVar = (n3.f) AbstractC1032b.j(parcel, readInt7, n3.f.CREATOR);
                        hashSet2.add(2);
                    } else if (c11 == 3) {
                        str7 = AbstractC1032b.k(readInt7, parcel);
                        hashSet2.add(3);
                    } else if (c11 == 4) {
                        str8 = AbstractC1032b.k(readInt7, parcel);
                        hashSet2.add(4);
                    } else if (c11 != 5) {
                        AbstractC1032b.W(readInt7, parcel);
                    } else {
                        str9 = AbstractC1032b.k(readInt7, parcel);
                        hashSet2.add(5);
                    }
                }
                if (parcel.dataPosition() == Y13) {
                    return new n3.e(hashSet2, i21, fVar, str7, str8, str9);
                }
                throw new B6.b(h.e.i(Y13, "Overread allowed size end="), parcel);
            case 16:
                int Y14 = AbstractC1032b.Y(parcel);
                HashSet hashSet3 = new HashSet();
                int i22 = 0;
                int i23 = 0;
                String str10 = null;
                byte[] bArr2 = null;
                PendingIntent pendingIntent3 = null;
                C1006a c1006a = null;
                while (parcel.dataPosition() < Y14) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i22 = AbstractC1032b.N(readInt8, parcel);
                            hashSet3.add(1);
                            break;
                        case 2:
                            str10 = AbstractC1032b.k(readInt8, parcel);
                            hashSet3.add(2);
                            break;
                        case 3:
                            i23 = AbstractC1032b.N(readInt8, parcel);
                            hashSet3.add(3);
                            break;
                        case 4:
                            bArr2 = AbstractC1032b.f(readInt8, parcel);
                            hashSet3.add(4);
                            break;
                        case 5:
                            pendingIntent3 = (PendingIntent) AbstractC1032b.j(parcel, readInt8, PendingIntent.CREATOR);
                            hashSet3.add(5);
                            break;
                        case 6:
                            c1006a = (C1006a) AbstractC1032b.j(parcel, readInt8, C1006a.CREATOR);
                            hashSet3.add(6);
                            break;
                        default:
                            AbstractC1032b.W(readInt8, parcel);
                            break;
                    }
                }
                if (parcel.dataPosition() == Y14) {
                    return new n3.f(hashSet3, i22, str10, i23, bArr2, pendingIntent3, c1006a);
                }
                throw new B6.b(h.e.i(Y14, "Overread allowed size end="), parcel);
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                int Y15 = AbstractC1032b.Y(parcel);
                long j10 = 0;
                int i24 = 0;
                boolean z13 = false;
                boolean z14 = false;
                while (parcel.dataPosition() < Y15) {
                    int readInt9 = parcel.readInt();
                    char c12 = (char) readInt9;
                    if (c12 == 1) {
                        i24 = AbstractC1032b.N(readInt9, parcel);
                    } else if (c12 == 2) {
                        z13 = AbstractC1032b.L(readInt9, parcel);
                    } else if (c12 == 3) {
                        j10 = AbstractC1032b.P(readInt9, parcel);
                    } else if (c12 != 4) {
                        AbstractC1032b.W(readInt9, parcel);
                    } else {
                        z14 = AbstractC1032b.L(readInt9, parcel);
                    }
                }
                AbstractC1032b.p(Y15, parcel);
                return new C1006a(i24, z13, j10, z14);
            case 18:
                int Y16 = AbstractC1032b.Y(parcel);
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                ArrayList arrayList9 = null;
                String str11 = null;
                Account account2 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < Y16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            arrayList9 = AbstractC1032b.n(parcel, readInt10, Scope.CREATOR);
                            break;
                        case 2:
                            str11 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 3:
                            z15 = AbstractC1032b.L(readInt10, parcel);
                            break;
                        case 4:
                            z16 = AbstractC1032b.L(readInt10, parcel);
                            break;
                        case 5:
                            account2 = (Account) AbstractC1032b.j(parcel, readInt10, Account.CREATOR);
                            break;
                        case 6:
                            str12 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 7:
                            str13 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case '\b':
                            z17 = AbstractC1032b.L(readInt10, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt10, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y16, parcel);
                return new AuthorizationRequest(arrayList9, str11, z15, z16, account2, str12, str13, z17);
            case 19:
                int Y17 = AbstractC1032b.Y(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                ArrayList arrayList10 = null;
                GoogleSignInAccount googleSignInAccount = null;
                PendingIntent pendingIntent4 = null;
                while (parcel.dataPosition() < Y17) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            str14 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 2:
                            str15 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 3:
                            str16 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 4:
                            arrayList10 = AbstractC1032b.l(readInt11, parcel);
                            break;
                        case 5:
                            googleSignInAccount = (GoogleSignInAccount) AbstractC1032b.j(parcel, readInt11, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent4 = (PendingIntent) AbstractC1032b.j(parcel, readInt11, PendingIntent.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt11, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y17, parcel);
                return new C1030a(str14, str15, str16, arrayList10, googleSignInAccount, pendingIntent4);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                int Y18 = AbstractC1032b.Y(parcel);
                boolean z18 = false;
                int i25 = 0;
                o3.e eVar = null;
                o3.b bVar = null;
                String str17 = null;
                o3.d dVar2 = null;
                o3.c cVar = null;
                while (parcel.dataPosition() < Y18) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 1:
                            eVar = (o3.e) AbstractC1032b.j(parcel, readInt12, o3.e.CREATOR);
                            break;
                        case 2:
                            bVar = (o3.b) AbstractC1032b.j(parcel, readInt12, o3.b.CREATOR);
                            break;
                        case 3:
                            str17 = AbstractC1032b.k(readInt12, parcel);
                            break;
                        case 4:
                            z18 = AbstractC1032b.L(readInt12, parcel);
                            break;
                        case 5:
                            i25 = AbstractC1032b.N(readInt12, parcel);
                            break;
                        case 6:
                            dVar2 = (o3.d) AbstractC1032b.j(parcel, readInt12, o3.d.CREATOR);
                            break;
                        case 7:
                            cVar = (o3.c) AbstractC1032b.j(parcel, readInt12, o3.c.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt12, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y18, parcel);
                return new o3.f(eVar, bVar, str17, z18, i25, dVar2, cVar);
            case 21:
                int Y19 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 1) {
                        AbstractC1032b.W(readInt13, parcel);
                    } else {
                        pendingIntent2 = (PendingIntent) AbstractC1032b.j(parcel, readInt13, PendingIntent.CREATOR);
                    }
                }
                AbstractC1032b.p(Y19, parcel);
                return new o3.g(pendingIntent2);
            case 22:
                int Y20 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y20) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        AbstractC1032b.W(readInt14, parcel);
                    } else {
                        i10 = AbstractC1032b.N(readInt14, parcel);
                    }
                }
                AbstractC1032b.p(Y20, parcel);
                return new o3.i(i10);
            case 23:
                int Y21 = AbstractC1032b.Y(parcel);
                boolean z19 = false;
                int i26 = 0;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < Y21) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str18 = AbstractC1032b.k(readInt15, parcel);
                            break;
                        case 2:
                            str19 = AbstractC1032b.k(readInt15, parcel);
                            break;
                        case 3:
                            str20 = AbstractC1032b.k(readInt15, parcel);
                            break;
                        case 4:
                            str21 = AbstractC1032b.k(readInt15, parcel);
                            break;
                        case 5:
                            z19 = AbstractC1032b.L(readInt15, parcel);
                            break;
                        case 6:
                            i26 = AbstractC1032b.N(readInt15, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt15, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y21, parcel);
                return new o3.j(str18, str19, str20, str21, z19, i26);
            case 24:
                int Y22 = AbstractC1032b.Y(parcel);
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < Y22) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            z20 = AbstractC1032b.L(readInt16, parcel);
                            break;
                        case 2:
                            str22 = AbstractC1032b.k(readInt16, parcel);
                            break;
                        case 3:
                            str23 = AbstractC1032b.k(readInt16, parcel);
                            break;
                        case 4:
                            z21 = AbstractC1032b.L(readInt16, parcel);
                            break;
                        case 5:
                            str24 = AbstractC1032b.k(readInt16, parcel);
                            break;
                        case 6:
                            arrayList11 = AbstractC1032b.l(readInt16, parcel);
                            break;
                        case 7:
                            z22 = AbstractC1032b.L(readInt16, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt16, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y22, parcel);
                return new o3.b(z20, str22, str23, z21, str24, arrayList11, z22);
            case 25:
                int Y23 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y23) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 1) {
                        z10 = AbstractC1032b.L(readInt17, parcel);
                    } else if (c13 != 2) {
                        AbstractC1032b.W(readInt17, parcel);
                    } else {
                        str = AbstractC1032b.k(readInt17, parcel);
                    }
                }
                AbstractC1032b.p(Y23, parcel);
                return new o3.c(str, z10);
            case 26:
                int Y24 = AbstractC1032b.Y(parcel);
                String str25 = null;
                while (parcel.dataPosition() < Y24) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        z9 = AbstractC1032b.L(readInt18, parcel);
                    } else if (c14 == 2) {
                        bArr = AbstractC1032b.f(readInt18, parcel);
                    } else if (c14 != 3) {
                        AbstractC1032b.W(readInt18, parcel);
                    } else {
                        str25 = AbstractC1032b.k(readInt18, parcel);
                    }
                }
                AbstractC1032b.p(Y24, parcel);
                return new o3.d(z9, bArr, str25);
            case 27:
                int Y25 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y25) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        AbstractC1032b.W(readInt19, parcel);
                    } else {
                        z8 = AbstractC1032b.L(readInt19, parcel);
                    }
                }
                AbstractC1032b.p(Y25, parcel);
                return new o3.e(z8);
            case 28:
                int Y26 = AbstractC1032b.Y(parcel);
                int i27 = 0;
                PendingIntent pendingIntent5 = null;
                String str26 = null;
                String str27 = null;
                ArrayList arrayList12 = null;
                String str28 = null;
                while (parcel.dataPosition() < Y26) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 1:
                            pendingIntent5 = (PendingIntent) AbstractC1032b.j(parcel, readInt20, PendingIntent.CREATOR);
                            break;
                        case 2:
                            str26 = AbstractC1032b.k(readInt20, parcel);
                            break;
                        case 3:
                            str27 = AbstractC1032b.k(readInt20, parcel);
                            break;
                        case 4:
                            arrayList12 = AbstractC1032b.l(readInt20, parcel);
                            break;
                        case 5:
                            str28 = AbstractC1032b.k(readInt20, parcel);
                            break;
                        case 6:
                            i27 = AbstractC1032b.N(readInt20, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt20, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y26, parcel);
                return new SaveAccountLinkingTokenRequest(pendingIntent5, str26, str27, arrayList12, str28, i27);
            default:
                int Y27 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y27) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 1) {
                        AbstractC1032b.W(readInt21, parcel);
                    } else {
                        pendingIntent = (PendingIntent) AbstractC1032b.j(parcel, readInt21, PendingIntent.CREATOR);
                    }
                }
                AbstractC1032b.p(Y27, parcel);
                return new o3.k(pendingIntent);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f10426a) {
            case 0:
                return new o[i9];
            case 1:
                return new C0663d[i9];
            case 2:
                return new C0776a[i9];
            case 3:
                return new h.i[i9];
            case 4:
                return new C0906a[i9];
            case 5:
                return new C0907b[i9];
            case 6:
                return new C0908c[i9];
            case 7:
                return new TokenData[i9];
            case 8:
                return new C0943b[i9];
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new C0944c[i9];
            case 10:
                return new C0926I[i9];
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new C0931N[i9];
            case 12:
                return new C0935S[i9];
            case 13:
                return new C1007b[i9];
            case 14:
                return new n3.d[i9];
            case 15:
                return new n3.e[i9];
            case 16:
                return new n3.f[i9];
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new C1006a[i9];
            case 18:
                return new AuthorizationRequest[i9];
            case 19:
                return new C1030a[i9];
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return new o3.f[i9];
            case 21:
                return new o3.g[i9];
            case 22:
                return new o3.i[i9];
            case 23:
                return new o3.j[i9];
            case 24:
                return new o3.b[i9];
            case 25:
                return new o3.c[i9];
            case 26:
                return new o3.d[i9];
            case 27:
                return new o3.e[i9];
            case 28:
                return new SaveAccountLinkingTokenRequest[i9];
            default:
                return new o3.k[i9];
        }
    }
}

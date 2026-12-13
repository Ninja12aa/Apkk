package X4;

import X4.I;
import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0574i;
import com.google.android.gms.common.internal.C0575j;
import com.google.android.gms.common.internal.C0582q;
import com.google.android.gms.common.internal.C0584t;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzair;
import com.google.android.gms.internal.p002firebaseauthapi.zzait;
import java.util.ArrayList;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import u3.C1283b;
import u3.C1285d;

/* loaded from: classes.dex */
public final class I implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7502a;

    public /* synthetic */ I(int i9) {
        this.f7502a = i9;
    }

    public static void a(C0575j c0575j, Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(c0575j.f10164a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(c0575j.f10165b);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(c0575j.f10166c);
        p8.a.L(parcel, 4, c0575j.f10167d, false);
        IBinder iBinder = c0575j.f10168e;
        if (iBinder != null) {
            int R9 = p8.a.R(5, parcel);
            parcel.writeStrongBinder(iBinder);
            p8.a.S(R9, parcel);
        }
        p8.a.N(parcel, 6, c0575j.f10169f, i9);
        p8.a.E(parcel, 7, c0575j.f10170t, false);
        p8.a.K(parcel, 8, c0575j.f10171u, i9, false);
        p8.a.N(parcel, 10, c0575j.f10172v, i9);
        p8.a.N(parcel, 11, c0575j.f10173w, i9);
        p8.a.Q(parcel, 12, 4);
        parcel.writeInt(c0575j.f10174x ? 1 : 0);
        p8.a.Q(parcel, 13, 4);
        parcel.writeInt(c0575j.f10175y);
        boolean z8 = c0575j.f10176z;
        p8.a.Q(parcel, 14, 4);
        parcel.writeInt(z8 ? 1 : 0);
        p8.a.L(parcel, 15, c0575j.f10163A, false);
        p8.a.S(R8, parcel);
    }

    /* JADX WARN: Removed duplicated region for block: B:381:0x0404  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        switch (this.f7502a) {
            case 0:
                int Y3 = AbstractC1032b.Y(parcel);
                String str = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        AbstractC1032b.W(readInt, parcel);
                    } else {
                        str = AbstractC1032b.k(readInt, parcel);
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new C0317q(str);
            case 1:
                int Y8 = AbstractC1032b.Y(parcel);
                String str2 = null;
                String str3 = null;
                while (parcel.dataPosition() < Y8) {
                    int readInt2 = parcel.readInt();
                    char c3 = (char) readInt2;
                    if (c3 == 1) {
                        str2 = AbstractC1032b.k(readInt2, parcel);
                    } else if (c3 != 2) {
                        AbstractC1032b.W(readInt2, parcel);
                    } else {
                        str3 = AbstractC1032b.k(readInt2, parcel);
                    }
                }
                AbstractC1032b.p(Y8, parcel);
                return new r(str2, str3);
            case 2:
                int Y9 = AbstractC1032b.Y(parcel);
                String str4 = null;
                String str5 = null;
                String str6 = null;
                while (parcel.dataPosition() < Y9) {
                    int readInt3 = parcel.readInt();
                    char c9 = (char) readInt3;
                    if (c9 == 1) {
                        str4 = AbstractC1032b.k(readInt3, parcel);
                    } else if (c9 == 2) {
                        str5 = AbstractC1032b.k(readInt3, parcel);
                    } else if (c9 != 3) {
                        AbstractC1032b.W(readInt3, parcel);
                    } else {
                        str6 = AbstractC1032b.k(readInt3, parcel);
                    }
                }
                AbstractC1032b.p(Y9, parcel);
                return new J(str4, str5, str6);
            case 3:
                int Y10 = AbstractC1032b.Y(parcel);
                String str7 = null;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                boolean z8 = false;
                while (parcel.dataPosition() < Y10) {
                    int readInt4 = parcel.readInt();
                    char c10 = (char) readInt4;
                    if (c10 == 1) {
                        str7 = AbstractC1032b.k(readInt4, parcel);
                    } else if (c10 == 2) {
                        str8 = AbstractC1032b.k(readInt4, parcel);
                    } else if (c10 == 4) {
                        str9 = AbstractC1032b.k(readInt4, parcel);
                    } else if (c10 == 5) {
                        z8 = AbstractC1032b.L(readInt4, parcel);
                    } else if (c10 != 6) {
                        AbstractC1032b.W(readInt4, parcel);
                    } else {
                        str10 = AbstractC1032b.k(readInt4, parcel);
                    }
                }
                AbstractC1032b.p(Y10, parcel);
                return new u(str7, str8, str9, str10, z8);
            case 4:
                int Y11 = AbstractC1032b.Y(parcel);
                String str11 = null;
                String str12 = null;
                String str13 = null;
                long j9 = 0;
                while (parcel.dataPosition() < Y11) {
                    int readInt5 = parcel.readInt();
                    char c11 = (char) readInt5;
                    if (c11 == 1) {
                        str11 = AbstractC1032b.k(readInt5, parcel);
                    } else if (c11 == 2) {
                        str12 = AbstractC1032b.k(readInt5, parcel);
                    } else if (c11 == 3) {
                        j9 = AbstractC1032b.P(readInt5, parcel);
                    } else if (c11 != 4) {
                        AbstractC1032b.W(readInt5, parcel);
                    } else {
                        str13 = AbstractC1032b.k(readInt5, parcel);
                    }
                }
                AbstractC1032b.p(Y11, parcel);
                return new z(str11, str12, j9, str13);
            case 5:
                int Y12 = AbstractC1032b.Y(parcel);
                String str14 = null;
                while (parcel.dataPosition() < Y12) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        AbstractC1032b.W(readInt6, parcel);
                    } else {
                        str14 = AbstractC1032b.k(readInt6, parcel);
                    }
                }
                AbstractC1032b.p(Y12, parcel);
                return new A(str14);
            case 6:
                int Y13 = AbstractC1032b.Y(parcel);
                String str15 = null;
                String str16 = null;
                zzair zzairVar = null;
                long j10 = 0;
                while (parcel.dataPosition() < Y13) {
                    int readInt7 = parcel.readInt();
                    char c12 = (char) readInt7;
                    if (c12 == 1) {
                        str15 = AbstractC1032b.k(readInt7, parcel);
                    } else if (c12 == 2) {
                        str16 = AbstractC1032b.k(readInt7, parcel);
                    } else if (c12 == 3) {
                        j10 = AbstractC1032b.P(readInt7, parcel);
                    } else if (c12 != 4) {
                        AbstractC1032b.W(readInt7, parcel);
                    } else {
                        zzairVar = (zzair) AbstractC1032b.j(parcel, readInt7, zzair.CREATOR);
                    }
                }
                AbstractC1032b.p(Y13, parcel);
                return new C(str15, str16, j10, zzairVar);
            case 7:
                int Y14 = AbstractC1032b.Y(parcel);
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < Y14) {
                    int readInt8 = parcel.readInt();
                    char c13 = (char) readInt8;
                    if (c13 == 1) {
                        str17 = AbstractC1032b.k(readInt8, parcel);
                    } else if (c13 != 2) {
                        AbstractC1032b.W(readInt8, parcel);
                    } else {
                        str18 = AbstractC1032b.k(readInt8, parcel);
                    }
                }
                AbstractC1032b.p(Y14, parcel);
                return new D(str17, str18);
            case 8:
                int Y15 = AbstractC1032b.Y(parcel);
                String str19 = null;
                boolean z9 = false;
                boolean z10 = false;
                String str20 = null;
                while (parcel.dataPosition() < Y15) {
                    int readInt9 = parcel.readInt();
                    char c14 = (char) readInt9;
                    if (c14 == 2) {
                        str19 = AbstractC1032b.k(readInt9, parcel);
                    } else if (c14 == 3) {
                        str20 = AbstractC1032b.k(readInt9, parcel);
                    } else if (c14 == 4) {
                        z9 = AbstractC1032b.L(readInt9, parcel);
                    } else if (c14 != 5) {
                        AbstractC1032b.W(readInt9, parcel);
                    } else {
                        z10 = AbstractC1032b.L(readInt9, parcel);
                    }
                }
                AbstractC1032b.p(Y15, parcel);
                return new F(str19, str20, z9, z10);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int Y16 = AbstractC1032b.Y(parcel);
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                boolean z11 = false;
                boolean z12 = false;
                int i9 = 0;
                while (parcel.dataPosition() < Y16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str21 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 2:
                            str22 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 3:
                            str23 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 4:
                            str24 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 5:
                            z11 = AbstractC1032b.L(readInt10, parcel);
                            break;
                        case 6:
                            str25 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case 7:
                            z12 = AbstractC1032b.L(readInt10, parcel);
                            break;
                        case '\b':
                            str26 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            i9 = AbstractC1032b.N(readInt10, parcel);
                            break;
                        case '\n':
                            str27 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            str28 = AbstractC1032b.k(readInt10, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt10, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y16, parcel);
                return new C0302b(str21, str22, str23, str24, z11, str25, z12, str26, i9, str27, str28);
            case 10:
                int Y17 = AbstractC1032b.Y(parcel);
                while (parcel.dataPosition() < Y17) {
                    AbstractC1032b.W(parcel.readInt(), parcel);
                }
                AbstractC1032b.p(Y17, parcel);
                return new w();
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int Y18 = AbstractC1032b.Y(parcel);
                String str29 = null;
                String str30 = null;
                String str31 = null;
                zzait zzaitVar = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                while (parcel.dataPosition() < Y18) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            str29 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 2:
                            str30 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 3:
                            str31 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 4:
                            zzaitVar = (zzait) AbstractC1032b.j(parcel, readInt11, zzait.CREATOR);
                            break;
                        case 5:
                            str32 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 6:
                            str33 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        case 7:
                            str34 = AbstractC1032b.k(readInt11, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt11, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y18, parcel);
                return new K(str29, str30, str31, zzaitVar, str32, str33, str34);
            case 12:
                int Y19 = AbstractC1032b.Y(parcel);
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                boolean z13 = false;
                while (parcel.dataPosition() < Y19) {
                    int readInt12 = parcel.readInt();
                    char c15 = (char) readInt12;
                    if (c15 == 1) {
                        str35 = AbstractC1032b.k(readInt12, parcel);
                    } else if (c15 == 2) {
                        str36 = AbstractC1032b.k(readInt12, parcel);
                    } else if (c15 == 3) {
                        str37 = AbstractC1032b.k(readInt12, parcel);
                    } else if (c15 == 4) {
                        str38 = AbstractC1032b.k(readInt12, parcel);
                    } else if (c15 != 5) {
                        AbstractC1032b.W(readInt12, parcel);
                    } else {
                        z13 = AbstractC1032b.L(readInt12, parcel);
                    }
                }
                AbstractC1032b.p(Y19, parcel);
                return new C0305e(str35, str36, str37, str38, z13);
            case 13:
                int Y20 = AbstractC1032b.Y(parcel);
                String str39 = null;
                while (parcel.dataPosition() < Y20) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 1) {
                        AbstractC1032b.W(readInt13, parcel);
                    } else {
                        str39 = AbstractC1032b.k(readInt13, parcel);
                    }
                }
                AbstractC1032b.p(Y20, parcel);
                return new C0306f(str39);
            case 14:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new I(14);

                    /* renamed from: a, reason: collision with root package name */
                    public final int f8506a;

                    /* renamed from: b, reason: collision with root package name */
                    public final MediaDescriptionCompat f8507b;

                    {
                        this.f8506a = parcel.readInt();
                        this.f8507b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f8506a + ", mDescription=" + this.f8507b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i10) {
                        parcel2.writeInt(this.f8506a);
                        this.f8507b.writeToParcel(parcel2, i10);
                    }
                };
            case 15:
                Object createFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (createFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) createFromParcel;
                String g2 = android.support.v4.media.a.g(mediaDescription);
                CharSequence i10 = android.support.v4.media.a.i(mediaDescription);
                CharSequence h9 = android.support.v4.media.a.h(mediaDescription);
                CharSequence c16 = android.support.v4.media.a.c(mediaDescription);
                Bitmap e9 = android.support.v4.media.a.e(mediaDescription);
                Uri f9 = android.support.v4.media.a.f(mediaDescription);
                Bundle d4 = android.support.v4.media.a.d(mediaDescription);
                if (d4 != null) {
                    d4 = android.support.v4.media.session.b.C(d4);
                }
                Uri uri = d4 != null ? (Uri) d4.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uri != null) {
                    if (d4.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && d4.size() == 2) {
                        bundle = null;
                        if (uri == null) {
                            uri = android.support.v4.media.b.a(mediaDescription);
                        }
                        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(g2, i10, h9, c16, e9, f9, bundle, uri);
                        mediaDescriptionCompat.f8516v = mediaDescription;
                        return mediaDescriptionCompat;
                    }
                    d4.remove("android.support.v4.media.description.MEDIA_URI");
                    d4.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
                bundle = d4;
                if (uri == null) {
                }
                MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(g2, i10, h9, c16, e9, f9, bundle, uri);
                mediaDescriptionCompat2.f8516v = mediaDescription;
                return mediaDescriptionCompat2;
            case 16:
                return new MediaMetadataCompat(parcel);
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case 18:
                int Y21 = AbstractC1032b.Y(parcel);
                String str40 = null;
                int i11 = 0;
                while (parcel.dataPosition() < Y21) {
                    int readInt14 = parcel.readInt();
                    char c17 = (char) readInt14;
                    if (c17 == 1) {
                        i11 = AbstractC1032b.N(readInt14, parcel);
                    } else if (c17 != 2) {
                        AbstractC1032b.W(readInt14, parcel);
                    } else {
                        str40 = AbstractC1032b.k(readInt14, parcel);
                    }
                }
                AbstractC1032b.p(Y21, parcel);
                return new Scope(i11, str40);
            case 19:
                int Y22 = AbstractC1032b.Y(parcel);
                String str41 = null;
                C1283b c1283b = null;
                int i12 = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < Y22) {
                    int readInt15 = parcel.readInt();
                    char c18 = (char) readInt15;
                    if (c18 == 1) {
                        i12 = AbstractC1032b.N(readInt15, parcel);
                    } else if (c18 == 2) {
                        str41 = AbstractC1032b.k(readInt15, parcel);
                    } else if (c18 == 3) {
                        pendingIntent = (PendingIntent) AbstractC1032b.j(parcel, readInt15, PendingIntent.CREATOR);
                    } else if (c18 != 4) {
                        AbstractC1032b.W(readInt15, parcel);
                    } else {
                        c1283b = (C1283b) AbstractC1032b.j(parcel, readInt15, C1283b.CREATOR);
                    }
                }
                AbstractC1032b.p(Y22, parcel);
                return new Status(i12, str41, pendingIntent, c1283b);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                int Y23 = AbstractC1032b.Y(parcel);
                ArrayList arrayList = null;
                int i13 = 0;
                while (parcel.dataPosition() < Y23) {
                    int readInt16 = parcel.readInt();
                    char c19 = (char) readInt16;
                    if (c19 == 1) {
                        i13 = AbstractC1032b.N(readInt16, parcel);
                    } else if (c19 != 2) {
                        AbstractC1032b.W(readInt16, parcel);
                    } else {
                        arrayList = AbstractC1032b.n(parcel, readInt16, C0582q.CREATOR);
                    }
                }
                AbstractC1032b.p(Y23, parcel);
                return new com.google.android.gms.common.internal.u(i13, arrayList);
            case 21:
                int Y24 = AbstractC1032b.Y(parcel);
                int i14 = -1;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                String str42 = null;
                String str43 = null;
                long j11 = 0;
                long j12 = 0;
                while (parcel.dataPosition() < Y24) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 1:
                            i15 = AbstractC1032b.N(readInt17, parcel);
                            break;
                        case 2:
                            i16 = AbstractC1032b.N(readInt17, parcel);
                            break;
                        case 3:
                            i17 = AbstractC1032b.N(readInt17, parcel);
                            break;
                        case 4:
                            j11 = AbstractC1032b.P(readInt17, parcel);
                            break;
                        case 5:
                            j12 = AbstractC1032b.P(readInt17, parcel);
                            break;
                        case 6:
                            str42 = AbstractC1032b.k(readInt17, parcel);
                            break;
                        case 7:
                            str43 = AbstractC1032b.k(readInt17, parcel);
                            break;
                        case '\b':
                            i18 = AbstractC1032b.N(readInt17, parcel);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            i14 = AbstractC1032b.N(readInt17, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt17, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y24, parcel);
                return new C0582q(i15, i16, i17, j11, j12, str42, str43, i18, i14);
            case 22:
                int Y25 = AbstractC1032b.Y(parcel);
                Account account = null;
                int i19 = 0;
                int i20 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < Y25) {
                    int readInt18 = parcel.readInt();
                    char c20 = (char) readInt18;
                    if (c20 == 1) {
                        i19 = AbstractC1032b.N(readInt18, parcel);
                    } else if (c20 == 2) {
                        account = (Account) AbstractC1032b.j(parcel, readInt18, Account.CREATOR);
                    } else if (c20 == 3) {
                        i20 = AbstractC1032b.N(readInt18, parcel);
                    } else if (c20 != 4) {
                        AbstractC1032b.W(readInt18, parcel);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC1032b.j(parcel, readInt18, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC1032b.p(Y25, parcel);
                return new com.google.android.gms.common.internal.z(i19, account, i20, googleSignInAccount);
            case 23:
                int Y26 = AbstractC1032b.Y(parcel);
                int i21 = 0;
                boolean z14 = false;
                boolean z15 = false;
                IBinder iBinder = null;
                C1283b c1283b2 = null;
                while (parcel.dataPosition() < Y26) {
                    int readInt19 = parcel.readInt();
                    char c21 = (char) readInt19;
                    if (c21 == 1) {
                        i21 = AbstractC1032b.N(readInt19, parcel);
                    } else if (c21 == 2) {
                        int R8 = AbstractC1032b.R(readInt19, parcel);
                        int dataPosition = parcel.dataPosition();
                        if (R8 == 0) {
                            iBinder = null;
                        } else {
                            iBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(dataPosition + R8);
                        }
                    } else if (c21 == 3) {
                        c1283b2 = (C1283b) AbstractC1032b.j(parcel, readInt19, C1283b.CREATOR);
                    } else if (c21 == 4) {
                        z14 = AbstractC1032b.L(readInt19, parcel);
                    } else if (c21 != 5) {
                        AbstractC1032b.W(readInt19, parcel);
                    } else {
                        z15 = AbstractC1032b.L(readInt19, parcel);
                    }
                }
                AbstractC1032b.p(Y26, parcel);
                return new com.google.android.gms.common.internal.A(i21, iBinder, c1283b2, z14, z15);
            case 24:
                int Y27 = AbstractC1032b.Y(parcel);
                int i22 = 0;
                boolean z16 = false;
                boolean z17 = false;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < Y27) {
                    int readInt20 = parcel.readInt();
                    char c22 = (char) readInt20;
                    if (c22 == 1) {
                        i22 = AbstractC1032b.N(readInt20, parcel);
                    } else if (c22 == 2) {
                        z16 = AbstractC1032b.L(readInt20, parcel);
                    } else if (c22 == 3) {
                        z17 = AbstractC1032b.L(readInt20, parcel);
                    } else if (c22 == 4) {
                        i23 = AbstractC1032b.N(readInt20, parcel);
                    } else if (c22 != 5) {
                        AbstractC1032b.W(readInt20, parcel);
                    } else {
                        i24 = AbstractC1032b.N(readInt20, parcel);
                    }
                }
                AbstractC1032b.p(Y27, parcel);
                return new C0584t(i22, z16, z17, i23, i24);
            case 25:
                int Y28 = AbstractC1032b.Y(parcel);
                Bundle bundle2 = null;
                C0574i c0574i = null;
                int i25 = 0;
                C1285d[] c1285dArr = null;
                while (parcel.dataPosition() < Y28) {
                    int readInt21 = parcel.readInt();
                    char c23 = (char) readInt21;
                    if (c23 == 1) {
                        bundle2 = AbstractC1032b.e(readInt21, parcel);
                    } else if (c23 == 2) {
                        c1285dArr = (C1285d[]) AbstractC1032b.m(parcel, readInt21, C1285d.CREATOR);
                    } else if (c23 == 3) {
                        i25 = AbstractC1032b.N(readInt21, parcel);
                    } else if (c23 != 4) {
                        AbstractC1032b.W(readInt21, parcel);
                    } else {
                        c0574i = (C0574i) AbstractC1032b.j(parcel, readInt21, C0574i.CREATOR);
                    }
                }
                AbstractC1032b.p(Y28, parcel);
                com.google.android.gms.common.internal.L l = new com.google.android.gms.common.internal.L();
                l.f10119a = bundle2;
                l.f10120b = c1285dArr;
                l.f10121c = i25;
                l.f10122d = c0574i;
                return l;
            case 26:
                int Y29 = AbstractC1032b.Y(parcel);
                C0584t c0584t = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z18 = false;
                boolean z19 = false;
                int i26 = 0;
                while (parcel.dataPosition() < Y29) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            c0584t = (C0584t) AbstractC1032b.j(parcel, readInt22, C0584t.CREATOR);
                            break;
                        case 2:
                            z18 = AbstractC1032b.L(readInt22, parcel);
                            break;
                        case 3:
                            z19 = AbstractC1032b.L(readInt22, parcel);
                            break;
                        case 4:
                            iArr = AbstractC1032b.h(readInt22, parcel);
                            break;
                        case 5:
                            i26 = AbstractC1032b.N(readInt22, parcel);
                            break;
                        case 6:
                            iArr2 = AbstractC1032b.h(readInt22, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt22, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y29, parcel);
                return new C0574i(c0584t, z18, z19, iArr, i26, iArr2);
            case 27:
                int Y30 = AbstractC1032b.Y(parcel);
                Scope[] scopeArr = C0575j.f10161B;
                Bundle bundle3 = new Bundle();
                C1285d[] c1285dArr2 = C0575j.f10162C;
                C1285d[] c1285dArr3 = c1285dArr2;
                String str44 = null;
                IBinder iBinder2 = null;
                Account account2 = null;
                String str45 = null;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                boolean z20 = false;
                int i30 = 0;
                boolean z21 = false;
                while (parcel.dataPosition() < Y30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 1:
                            i27 = AbstractC1032b.N(readInt23, parcel);
                            break;
                        case 2:
                            i28 = AbstractC1032b.N(readInt23, parcel);
                            break;
                        case 3:
                            i29 = AbstractC1032b.N(readInt23, parcel);
                            break;
                        case 4:
                            str44 = AbstractC1032b.k(readInt23, parcel);
                            break;
                        case 5:
                            int R9 = AbstractC1032b.R(readInt23, parcel);
                            int dataPosition2 = parcel.dataPosition();
                            if (R9 != 0) {
                                IBinder readStrongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(dataPosition2 + R9);
                                iBinder2 = readStrongBinder;
                                break;
                            } else {
                                iBinder2 = null;
                                break;
                            }
                        case 6:
                            scopeArr = (Scope[]) AbstractC1032b.m(parcel, readInt23, Scope.CREATOR);
                            break;
                        case 7:
                            bundle3 = AbstractC1032b.e(readInt23, parcel);
                            break;
                        case '\b':
                            account2 = (Account) AbstractC1032b.j(parcel, readInt23, Account.CREATOR);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        default:
                            AbstractC1032b.W(readInt23, parcel);
                            break;
                        case '\n':
                            c1285dArr2 = (C1285d[]) AbstractC1032b.m(parcel, readInt23, C1285d.CREATOR);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            c1285dArr3 = (C1285d[]) AbstractC1032b.m(parcel, readInt23, C1285d.CREATOR);
                            break;
                        case '\f':
                            z20 = AbstractC1032b.L(readInt23, parcel);
                            break;
                        case '\r':
                            i30 = AbstractC1032b.N(readInt23, parcel);
                            break;
                        case 14:
                            z21 = AbstractC1032b.L(readInt23, parcel);
                            break;
                        case 15:
                            str45 = AbstractC1032b.k(readInt23, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y30, parcel);
                return new C0575j(i27, i28, i29, str44, iBinder2, scopeArr, bundle3, account2, c1285dArr2, c1285dArr3, z20, i30, z21, str45);
            case 28:
                return new com.google.android.material.datepicker.b((com.google.android.material.datepicker.o) parcel.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), (com.google.android.material.datepicker.o) parcel.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), (com.google.android.material.datepicker.d) parcel.readParcelable(com.google.android.material.datepicker.d.class.getClassLoader()), (com.google.android.material.datepicker.o) parcel.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), parcel.readInt());
            default:
                return new com.google.android.material.datepicker.d(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f7502a) {
            case 0:
                return new C0317q[i9];
            case 1:
                return new r[i9];
            case 2:
                return new J[i9];
            case 3:
                return new u[i9];
            case 4:
                return new z[i9];
            case 5:
                return new A[i9];
            case 6:
                return new C[i9];
            case 7:
                return new D[i9];
            case 8:
                return new F[i9];
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new C0302b[i9];
            case 10:
                return new w[i9];
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new K[i9];
            case 12:
                return new C0305e[i9];
            case 13:
                return new C0306f[i9];
            case 14:
                return new MediaBrowserCompat$MediaItem[i9];
            case 15:
                return new MediaDescriptionCompat[i9];
            case 16:
                return new MediaMetadataCompat[i9];
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new RatingCompat[i9];
            case 18:
                return new Scope[i9];
            case 19:
                return new Status[i9];
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return new com.google.android.gms.common.internal.u[i9];
            case 21:
                return new C0582q[i9];
            case 22:
                return new com.google.android.gms.common.internal.z[i9];
            case 23:
                return new com.google.android.gms.common.internal.A[i9];
            case 24:
                return new C0584t[i9];
            case 25:
                return new com.google.android.gms.common.internal.L[i9];
            case 26:
                return new C0574i[i9];
            case 27:
                return new C0575j[i9];
            case 28:
                return new com.google.android.material.datepicker.b[i9];
            default:
                return new com.google.android.material.datepicker.d[i9];
        }
    }
}

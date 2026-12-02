package X2;

import O2.AbstractC0323q8;
import X2.u;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d.BinderC0900c;
import d.C0901d;
import d.InterfaceC0899b;
import g.C0997a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5147a;

    public /* synthetic */ u(int i6) {
        this.f5147a = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013e  */
    /* JADX WARN: Type inference failed for: r1v1, types: [X2.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X2.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X2.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, X2.F] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, X2.G] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, X2.H] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, X2.v] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, X2.w] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, X2.x] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, X2.y] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, X2.z] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X2.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X2.B, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X2.C, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.support.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object, d.d] */
    /* JADX WARN: Type inference failed for: r9v55, types: [d.a, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createFromParcel(final Parcel parcel) {
        Uri uri;
        Bundle bundle;
        long j = 0;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        byte[] bArr = null;
        Intent intent = null;
        InterfaceC0899b interfaceC0899b = null;
        s2.b bVar = null;
        v2.r rVar = null;
        Intent intent2 = null;
        v[] vVarArr = null;
        s sVar = null;
        k[] kVarArr = null;
        C0656i[] c0656iArr = null;
        C0653f[] c0653fArr = null;
        byte[] bArr2 = null;
        z zVar = null;
        String str = null;
        String str2 = null;
        byte[] bArr3 = null;
        switch (this.f5147a) {
            case 0:
                int t6 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t6) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            AbstractC0323q8.s(parcel, readInt);
                        } else {
                            bArr = AbstractC0323q8.b(parcel, readInt);
                        }
                    } else {
                        z3 = AbstractC0323q8.j(parcel, readInt);
                    }
                }
                AbstractC0323q8.i(parcel, t6);
                ?? obj = new Object();
                obj.f5145H = z3;
                obj.f5146L = bArr;
                return obj;
            case 1:
                int t7 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t7) {
                    int readInt2 = parcel.readInt();
                    char c7 = (char) readInt2;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            AbstractC0323q8.s(parcel, readInt2);
                        } else {
                            j = AbstractC0323q8.q(parcel, readInt2);
                        }
                    } else {
                        bArr3 = AbstractC0323q8.b(parcel, readInt2);
                    }
                }
                AbstractC0323q8.i(parcel, t7);
                ?? obj2 = new Object();
                obj2.f5148H = bArr3;
                obj2.f5149L = j;
                return obj2;
            case 2:
                int t8 = AbstractC0323q8.t(parcel);
                Bitmap bitmap = null;
                Bitmap bitmap2 = null;
                String str3 = null;
                String str4 = null;
                PendingIntent pendingIntent = null;
                x xVar = null;
                while (parcel.dataPosition() < t8) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i12 = AbstractC0323q8.p(parcel, readInt3);
                            break;
                        case 2:
                            str2 = AbstractC0323q8.e(parcel, readInt3);
                            break;
                        case 3:
                            bitmap = (Bitmap) AbstractC0323q8.d(parcel, readInt3, Bitmap.CREATOR);
                            break;
                        case 4:
                            bitmap2 = (Bitmap) AbstractC0323q8.d(parcel, readInt3, Bitmap.CREATOR);
                            break;
                        case 5:
                            str3 = AbstractC0323q8.e(parcel, readInt3);
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            str4 = AbstractC0323q8.e(parcel, readInt3);
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            pendingIntent = (PendingIntent) AbstractC0323q8.d(parcel, readInt3, PendingIntent.CREATOR);
                            break;
                        case '\b':
                            xVar = (x) AbstractC0323q8.d(parcel, readInt3, x.CREATOR);
                            break;
                        default:
                            AbstractC0323q8.s(parcel, readInt3);
                            break;
                    }
                }
                AbstractC0323q8.i(parcel, t8);
                ?? obj3 = new Object();
                obj3.f5150H = i12;
                obj3.f5151L = str2;
                obj3.f5152M = bitmap;
                obj3.f5153Q = bitmap2;
                obj3.f5154X = str3;
                obj3.f5155Y = str4;
                obj3.f5156Z = pendingIntent;
                obj3.f5157a0 = xVar;
                return obj3;
            case 3:
                int t9 = AbstractC0323q8.t(parcel);
                String str5 = null;
                String str6 = null;
                PendingIntent pendingIntent2 = null;
                String str7 = null;
                PendingIntent pendingIntent3 = null;
                Bitmap bitmap3 = null;
                Bitmap[] bitmapArr = null;
                C0649b c0649b = null;
                while (parcel.dataPosition() < t9) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            str = AbstractC0323q8.e(parcel, readInt4);
                            break;
                        case 2:
                            str5 = AbstractC0323q8.e(parcel, readInt4);
                            break;
                        case 3:
                            str6 = AbstractC0323q8.e(parcel, readInt4);
                            break;
                        case 4:
                            pendingIntent2 = (PendingIntent) AbstractC0323q8.d(parcel, readInt4, PendingIntent.CREATOR);
                            break;
                        case 5:
                            str7 = AbstractC0323q8.e(parcel, readInt4);
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            pendingIntent3 = (PendingIntent) AbstractC0323q8.d(parcel, readInt4, PendingIntent.CREATOR);
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            bitmap3 = (Bitmap) AbstractC0323q8.d(parcel, readInt4, Bitmap.CREATOR);
                            break;
                        case '\b':
                            bitmapArr = (Bitmap[]) AbstractC0323q8.g(parcel, readInt4, Bitmap.CREATOR);
                            break;
                        case '\t':
                            c0649b = (C0649b) AbstractC0323q8.d(parcel, readInt4, C0649b.CREATOR);
                            break;
                        default:
                            AbstractC0323q8.s(parcel, readInt4);
                            break;
                    }
                }
                AbstractC0323q8.i(parcel, t9);
                ?? obj4 = new Object();
                obj4.f5158H = str;
                obj4.f5159L = str5;
                obj4.f5160M = str6;
                obj4.f5161Q = pendingIntent2;
                obj4.f5162X = str7;
                obj4.f5163Y = pendingIntent3;
                obj4.f5164Z = bitmap3;
                obj4.f5165a0 = bitmapArr;
                obj4.f5166b0 = c0649b;
                return obj4;
            case 4:
                int t10 = AbstractC0323q8.t(parcel);
                q qVar = null;
                n nVar = null;
                while (parcel.dataPosition() < t10) {
                    int readInt5 = parcel.readInt();
                    char c8 = (char) readInt5;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                AbstractC0323q8.s(parcel, readInt5);
                            } else {
                                nVar = (n) AbstractC0323q8.d(parcel, readInt5, n.CREATOR);
                            }
                        } else {
                            qVar = (q) AbstractC0323q8.d(parcel, readInt5, q.CREATOR);
                        }
                    } else {
                        zVar = (z) AbstractC0323q8.d(parcel, readInt5, z.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t10);
                ?? obj5 = new Object();
                obj5.f5167H = zVar;
                obj5.f5168L = qVar;
                obj5.f5169M = nVar;
                return obj5;
            case 5:
                int t11 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t11) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        AbstractC0323q8.s(parcel, readInt6);
                    } else {
                        i11 = AbstractC0323q8.p(parcel, readInt6);
                    }
                }
                AbstractC0323q8.i(parcel, t11);
                ?? obj6 = new Object();
                obj6.f5170H = i11;
                return obj6;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                int t12 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        AbstractC0323q8.s(parcel, readInt7);
                    } else {
                        bArr2 = AbstractC0323q8.b(parcel, readInt7);
                    }
                }
                AbstractC0323q8.i(parcel, t12);
                ?? obj7 = new Object();
                obj7.f5039H = bArr2;
                return obj7;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                int t13 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        AbstractC0323q8.s(parcel, readInt8);
                    } else {
                        j = AbstractC0323q8.q(parcel, readInt8);
                    }
                }
                AbstractC0323q8.i(parcel, t13);
                ?? obj8 = new Object();
                obj8.f5040H = j;
                return obj8;
            case 8:
                int t14 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        AbstractC0323q8.s(parcel, readInt9);
                    } else {
                        c0653fArr = (C0653f[]) AbstractC0323q8.g(parcel, readInt9, C0653f.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t14);
                ?? obj9 = new Object();
                obj9.f5041H = c0653fArr;
                return obj9;
            case 9:
                int t15 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        AbstractC0323q8.s(parcel, readInt10);
                    } else {
                        i10 = AbstractC0323q8.p(parcel, readInt10);
                    }
                }
                AbstractC0323q8.i(parcel, t15);
                ?? obj10 = new Object();
                obj10.f5042H = i10;
                return obj10;
            case 10:
                int t16 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t16) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        AbstractC0323q8.s(parcel, readInt11);
                    } else {
                        c0656iArr = (C0656i[]) AbstractC0323q8.g(parcel, readInt11, C0656i.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t16);
                ?? obj11 = new Object();
                obj11.f5043H = c0656iArr;
                return obj11;
            case 11:
                int t17 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t17) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 != 1) {
                        if (c9 != 2) {
                            AbstractC0323q8.s(parcel, readInt12);
                        } else {
                            i9 = AbstractC0323q8.p(parcel, readInt12);
                        }
                    } else {
                        kVarArr = (k[]) AbstractC0323q8.g(parcel, readInt12, k.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t17);
                ?? obj12 = new Object();
                obj12.f5044H = kVarArr;
                obj12.f5045L = i9;
                return obj12;
            case 12:
                int t18 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t18) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 1) {
                        AbstractC0323q8.s(parcel, readInt13);
                    } else {
                        sVar = (s) AbstractC0323q8.d(parcel, readInt13, s.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t18);
                ?? obj13 = new Object();
                obj13.f5046H = sVar;
                return obj13;
            case 13:
                int t19 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t19) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        AbstractC0323q8.s(parcel, readInt14);
                    } else {
                        vVarArr = (v[]) AbstractC0323q8.g(parcel, readInt14, v.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t19);
                ?? obj14 = new Object();
                obj14.f5047H = vVarArr;
                return obj14;
            case 14:
                int t20 = AbstractC0323q8.t(parcel);
                int i13 = 0;
                while (parcel.dataPosition() < t20) {
                    int readInt15 = parcel.readInt();
                    char c10 = (char) readInt15;
                    if (c10 != 1) {
                        if (c10 != 2) {
                            if (c10 != 3) {
                                AbstractC0323q8.s(parcel, readInt15);
                            } else {
                                intent2 = (Intent) AbstractC0323q8.d(parcel, readInt15, Intent.CREATOR);
                            }
                        } else {
                            i13 = AbstractC0323q8.p(parcel, readInt15);
                        }
                    } else {
                        i8 = AbstractC0323q8.p(parcel, readInt15);
                    }
                }
                AbstractC0323q8.i(parcel, t20);
                return new Z2.b(i8, i13, intent2);
            case 15:
                int t21 = AbstractC0323q8.t(parcel);
                ArrayList<String> arrayList = null;
                String str8 = null;
                while (parcel.dataPosition() < t21) {
                    int readInt16 = parcel.readInt();
                    char c11 = (char) readInt16;
                    if (c11 != 1) {
                        if (c11 != 2) {
                            AbstractC0323q8.s(parcel, readInt16);
                        } else {
                            str8 = AbstractC0323q8.e(parcel, readInt16);
                        }
                    } else {
                        int r6 = AbstractC0323q8.r(parcel, readInt16);
                        int dataPosition = parcel.dataPosition();
                        if (r6 == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(dataPosition + r6);
                            arrayList = createStringArrayList;
                        }
                    }
                }
                AbstractC0323q8.i(parcel, t21);
                return new Z2.e(str8, arrayList);
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                int t22 = AbstractC0323q8.t(parcel);
                while (parcel.dataPosition() < t22) {
                    int readInt17 = parcel.readInt();
                    char c12 = (char) readInt17;
                    if (c12 != 1) {
                        if (c12 != 2) {
                            AbstractC0323q8.s(parcel, readInt17);
                        } else {
                            rVar = (v2.r) AbstractC0323q8.d(parcel, readInt17, v2.r.CREATOR);
                        }
                    } else {
                        i7 = AbstractC0323q8.p(parcel, readInt17);
                    }
                }
                AbstractC0323q8.i(parcel, t22);
                return new Z2.f(i7, rVar);
            case 17:
                int t23 = AbstractC0323q8.t(parcel);
                v2.s sVar2 = null;
                while (parcel.dataPosition() < t23) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 != 1) {
                        if (c13 != 2) {
                            if (c13 != 3) {
                                AbstractC0323q8.s(parcel, readInt18);
                            } else {
                                sVar2 = (v2.s) AbstractC0323q8.d(parcel, readInt18, v2.s.CREATOR);
                            }
                        } else {
                            bVar = (s2.b) AbstractC0323q8.d(parcel, readInt18, s2.b.CREATOR);
                        }
                    } else {
                        i6 = AbstractC0323q8.p(parcel, readInt18);
                    }
                }
                AbstractC0323q8.i(parcel, t23);
                return new Z2.g(i6, bVar, sVar2);
            case 18:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new u(18);

                    /* renamed from: H, reason: collision with root package name */
                    public final int f5519H;

                    /* renamed from: L, reason: collision with root package name */
                    public final MediaDescriptionCompat f5520L;

                    {
                        this.f5519H = parcel.readInt();
                        this.f5520L = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f5519H + ", mDescription=" + this.f5520L + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i14) {
                        parcel2.writeInt(this.f5519H);
                        this.f5520L.writeToParcel(parcel2, i14);
                    }
                };
            case 19:
                Object createFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (createFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) createFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras.setClassLoader(android.support.v4.media.session.a.class.getClassLoader());
                    uri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                } else {
                    uri = null;
                }
                if (uri != null) {
                    if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                        bundle = null;
                        if (uri == null) {
                            uri = mediaDescription.getMediaUri();
                        }
                        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                        mediaDescriptionCompat.f5529b0 = mediaDescription;
                        return mediaDescriptionCompat;
                    }
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
                bundle = extras;
                if (uri == null) {
                }
                MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                mediaDescriptionCompat2.f5529b0 = mediaDescription;
                return mediaDescriptionCompat2;
            case 20:
                return new MediaMetadataCompat(parcel);
            case 21:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case 22:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new u(22);

                    /* renamed from: H, reason: collision with root package name */
                    public final MediaDescriptionCompat f5533H;

                    /* renamed from: L, reason: collision with root package name */
                    public final long f5534L;

                    {
                        this.f5533H = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f5534L = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaSession.QueueItem {Description=" + this.f5533H + ", Id=" + this.f5534L + " }";
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i14) {
                        this.f5533H.writeToParcel(parcel2, i14);
                        parcel2.writeLong(this.f5534L);
                    }
                };
            case 23:
                ?? obj15 = new Object();
                obj15.f5535H = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return obj15;
            case 24:
                final Parcelable readParcelable = parcel.readParcelable(null);
                return new Parcelable(readParcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new u(24);

                    /* renamed from: H, reason: collision with root package name */
                    public final Object f5536H;

                    {
                        this.f5536H = readParcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj16) {
                        if (this == obj16) {
                            return true;
                        }
                        if (!(obj16 instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj17 = ((MediaSessionCompat$Token) obj16).f5536H;
                        Object obj18 = this.f5536H;
                        if (obj18 == null) {
                            if (obj17 == null) {
                                return true;
                            }
                            return false;
                        }
                        if (obj17 == null) {
                            return false;
                        }
                        return obj18.equals(obj17);
                    }

                    public final int hashCode() {
                        Object obj16 = this.f5536H;
                        if (obj16 == null) {
                            return 0;
                        }
                        return obj16.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i14) {
                        parcel2.writeParcelable((Parcelable) this.f5536H, i14);
                    }
                };
            case 25:
                ?? obj16 = new Object();
                obj16.f5537H = parcel.readInt();
                obj16.f5539M = parcel.readInt();
                obj16.f5540Q = parcel.readInt();
                obj16.f5541X = parcel.readInt();
                obj16.f5538L = parcel.readInt();
                return obj16;
            case 26:
                return new PlaybackStateCompat(parcel);
            case 27:
                ?? obj17 = new Object();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i14 = BinderC0900c.f7111f;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC0899b.f7110d);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0899b)) {
                        interfaceC0899b = (InterfaceC0899b) queryLocalInterface;
                    } else {
                        ?? obj18 = new Object();
                        obj18.f7109e = readStrongBinder;
                        interfaceC0899b = obj18;
                    }
                }
                obj17.f7113H = interfaceC0899b;
                return obj17;
            case 28:
                G5.i.f("parcel", parcel);
                int readInt19 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                }
                return new C0997a(intent, readInt19);
            default:
                G5.i.f("inParcel", parcel);
                Parcelable readParcelable2 = parcel.readParcelable(IntentSender.class.getClassLoader());
                G5.i.c(readParcelable2);
                return new g.i((IntentSender) readParcelable2, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f5147a) {
            case 0:
                return new t[i6];
            case 1:
                return new v[i6];
            case 2:
                return new w[i6];
            case 3:
                return new x[i6];
            case 4:
                return new y[i6];
            case 5:
                return new z[i6];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new A[i6];
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new B[i6];
            case 8:
                return new C[i6];
            case 9:
                return new D[i6];
            case 10:
                return new E[i6];
            case 11:
                return new F[i6];
            case 12:
                return new G[i6];
            case 13:
                return new H[i6];
            case 14:
                return new Z2.b[i6];
            case 15:
                return new Z2.e[i6];
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return new Z2.f[i6];
            case 17:
                return new Z2.g[i6];
            case 18:
                return new MediaBrowserCompat$MediaItem[i6];
            case 19:
                return new MediaDescriptionCompat[i6];
            case 20:
                return new MediaMetadataCompat[i6];
            case 21:
                return new RatingCompat[i6];
            case 22:
                return new MediaSessionCompat$QueueItem[i6];
            case 23:
                return new MediaSessionCompat$ResultReceiverWrapper[i6];
            case 24:
                return new MediaSessionCompat$Token[i6];
            case 25:
                return new ParcelableVolumeInfo[i6];
            case 26:
                return new PlaybackStateCompat[i6];
            case 27:
                return new C0901d[i6];
            case 28:
                return new C0997a[i6];
            default:
                return new g.i[i6];
        }
    }
}

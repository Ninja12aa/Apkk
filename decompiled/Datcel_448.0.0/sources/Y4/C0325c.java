package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import java.util.ArrayList;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;

/* renamed from: Y4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0325c implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7951a;

    public /* synthetic */ C0325c(int i9) {
        this.f7951a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7951a) {
            case 0:
                int Y3 = AbstractC1032b.Y(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                boolean z8 = false;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            str = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 2:
                            str2 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 3:
                            str5 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 4:
                            str4 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 5:
                            str3 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 6:
                            str6 = AbstractC1032b.k(readInt, parcel);
                            break;
                        case 7:
                            z8 = AbstractC1032b.L(readInt, parcel);
                            break;
                        case '\b':
                            str7 = AbstractC1032b.k(readInt, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new C0326d(str, str2, str3, str4, str5, str6, z8, str7);
            case 1:
                int Y8 = AbstractC1032b.Y(parcel);
                y yVar = null;
                ArrayList arrayList = null;
                zzahn zzahnVar = null;
                C0326d c0326d = null;
                String str8 = null;
                String str9 = null;
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                String str10 = null;
                Boolean bool = null;
                C0330h c0330h = null;
                boolean z9 = false;
                X4.K k2 = null;
                while (parcel.dataPosition() < Y8) {
                    int readInt2 = parcel.readInt();
                    ArrayList arrayList4 = arrayList;
                    switch ((char) readInt2) {
                        case 1:
                            zzahnVar = (zzahn) AbstractC1032b.j(parcel, readInt2, zzahn.CREATOR);
                            break;
                        case 2:
                            c0326d = (C0326d) AbstractC1032b.j(parcel, readInt2, C0326d.CREATOR);
                            break;
                        case 3:
                            str8 = AbstractC1032b.k(readInt2, parcel);
                            break;
                        case 4:
                            str9 = AbstractC1032b.k(readInt2, parcel);
                            break;
                        case 5:
                            arrayList2 = AbstractC1032b.n(parcel, readInt2, C0326d.CREATOR);
                            break;
                        case 6:
                            arrayList3 = AbstractC1032b.l(readInt2, parcel);
                            break;
                        case 7:
                            str10 = AbstractC1032b.k(readInt2, parcel);
                            break;
                        case '\b':
                            int R8 = AbstractC1032b.R(readInt2, parcel);
                            if (R8 != 0) {
                                AbstractC1032b.b0(parcel, R8, 4);
                                bool = Boolean.valueOf(parcel.readInt() != 0);
                                break;
                            } else {
                                bool = null;
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            c0330h = (C0330h) AbstractC1032b.j(parcel, readInt2, C0330h.CREATOR);
                            break;
                        case '\n':
                            z9 = AbstractC1032b.L(readInt2, parcel);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            k2 = (X4.K) AbstractC1032b.j(parcel, readInt2, X4.K.CREATOR);
                            break;
                        case '\f':
                            yVar = (y) AbstractC1032b.j(parcel, readInt2, y.CREATOR);
                            break;
                        case '\r':
                            arrayList = AbstractC1032b.n(parcel, readInt2, X4.J.CREATOR);
                            continue;
                        default:
                            AbstractC1032b.W(readInt2, parcel);
                            break;
                    }
                    arrayList = arrayList4;
                }
                AbstractC1032b.p(Y8, parcel);
                C0329g c0329g = new C0329g();
                c0329g.f7965a = zzahnVar;
                c0329g.f7966b = c0326d;
                c0329g.f7967c = str8;
                c0329g.f7968d = str9;
                c0329g.f7969e = arrayList2;
                c0329g.f7970f = arrayList3;
                c0329g.f7971t = str10;
                c0329g.f7972u = bool;
                c0329g.f7973v = c0330h;
                c0329g.f7974w = z9;
                c0329g.f7975x = k2;
                c0329g.f7976y = yVar;
                c0329g.f7977z = arrayList;
                return c0329g;
            case 2:
                int Y9 = AbstractC1032b.Y(parcel);
                long j9 = 0;
                long j10 = 0;
                while (parcel.dataPosition() < Y9) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 1) {
                        j9 = AbstractC1032b.P(readInt3, parcel);
                    } else if (c3 != 2) {
                        AbstractC1032b.W(readInt3, parcel);
                    } else {
                        j10 = AbstractC1032b.P(readInt3, parcel);
                    }
                }
                AbstractC1032b.p(Y9, parcel);
                return new C0330h(j9, j10);
            case 3:
                int Y10 = AbstractC1032b.Y(parcel);
                ArrayList arrayList5 = null;
                C0333k c0333k = null;
                String str11 = null;
                X4.K k8 = null;
                C0329g c0329g2 = null;
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < Y10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            arrayList5 = AbstractC1032b.n(parcel, readInt4, X4.z.CREATOR);
                            break;
                        case 2:
                            c0333k = (C0333k) AbstractC1032b.j(parcel, readInt4, C0333k.CREATOR);
                            break;
                        case 3:
                            str11 = AbstractC1032b.k(readInt4, parcel);
                            break;
                        case 4:
                            k8 = (X4.K) AbstractC1032b.j(parcel, readInt4, X4.K.CREATOR);
                            break;
                        case 5:
                            c0329g2 = (C0329g) AbstractC1032b.j(parcel, readInt4, C0329g.CREATOR);
                            break;
                        case 6:
                            arrayList6 = AbstractC1032b.n(parcel, readInt4, X4.C.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt4, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y10, parcel);
                return new C0332j(arrayList5, c0333k, str11, k8, c0329g2, arrayList6);
            case 4:
                int Y11 = AbstractC1032b.Y(parcel);
                String str12 = null;
                String str13 = null;
                ArrayList arrayList7 = null;
                ArrayList arrayList8 = null;
                C0329g c0329g3 = null;
                while (parcel.dataPosition() < Y11) {
                    int readInt5 = parcel.readInt();
                    char c9 = (char) readInt5;
                    if (c9 == 1) {
                        str12 = AbstractC1032b.k(readInt5, parcel);
                    } else if (c9 == 2) {
                        str13 = AbstractC1032b.k(readInt5, parcel);
                    } else if (c9 == 3) {
                        arrayList7 = AbstractC1032b.n(parcel, readInt5, X4.z.CREATOR);
                    } else if (c9 == 4) {
                        arrayList8 = AbstractC1032b.n(parcel, readInt5, X4.C.CREATOR);
                    } else if (c9 != 5) {
                        AbstractC1032b.W(readInt5, parcel);
                    } else {
                        c0329g3 = (C0329g) AbstractC1032b.j(parcel, readInt5, C0329g.CREATOR);
                    }
                }
                AbstractC1032b.p(Y11, parcel);
                C0333k c0333k2 = new C0333k();
                c0333k2.f7987a = str12;
                c0333k2.f7988b = str13;
                c0333k2.f7989c = arrayList7;
                c0333k2.f7990d = arrayList8;
                c0333k2.f7991e = c0329g3;
                return c0333k2;
            case 5:
                int Y12 = AbstractC1032b.Y(parcel);
                ArrayList arrayList9 = null;
                ArrayList arrayList10 = null;
                while (parcel.dataPosition() < Y12) {
                    int readInt6 = parcel.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 1) {
                        arrayList9 = AbstractC1032b.n(parcel, readInt6, X4.z.CREATOR);
                    } else if (c10 != 2) {
                        AbstractC1032b.W(readInt6, parcel);
                    } else {
                        arrayList10 = AbstractC1032b.n(parcel, readInt6, X4.C.CREATOR);
                    }
                }
                AbstractC1032b.p(Y12, parcel);
                return new y(arrayList9, arrayList10);
            case 6:
                int Y13 = AbstractC1032b.Y(parcel);
                String str14 = null;
                boolean z10 = false;
                String str15 = null;
                while (parcel.dataPosition() < Y13) {
                    int readInt7 = parcel.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 1) {
                        str14 = AbstractC1032b.k(readInt7, parcel);
                    } else if (c11 == 2) {
                        str15 = AbstractC1032b.k(readInt7, parcel);
                    } else if (c11 != 3) {
                        AbstractC1032b.W(readInt7, parcel);
                    } else {
                        z10 = AbstractC1032b.L(readInt7, parcel);
                    }
                }
                AbstractC1032b.p(Y13, parcel);
                return new V(str14, str15, z10);
            default:
                int Y14 = AbstractC1032b.Y(parcel);
                C0329g c0329g4 = null;
                V v9 = null;
                X4.K k9 = null;
                while (parcel.dataPosition() < Y14) {
                    int readInt8 = parcel.readInt();
                    char c12 = (char) readInt8;
                    if (c12 == 1) {
                        c0329g4 = (C0329g) AbstractC1032b.j(parcel, readInt8, C0329g.CREATOR);
                    } else if (c12 == 2) {
                        v9 = (V) AbstractC1032b.j(parcel, readInt8, V.CREATOR);
                    } else if (c12 != 3) {
                        AbstractC1032b.W(readInt8, parcel);
                    } else {
                        k9 = (X4.K) AbstractC1032b.j(parcel, readInt8, X4.K.CREATOR);
                    }
                }
                AbstractC1032b.p(Y14, parcel);
                return new W(c0329g4, v9, k9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        switch (this.f7951a) {
            case 0:
                return new C0326d[i9];
            case 1:
                return new C0329g[i9];
            case 2:
                return new C0330h[i9];
            case 3:
                return new C0332j[i9];
            case 4:
                return new C0333k[i9];
            case 5:
                return new y[i9];
            case 6:
                return new V[i9];
            default:
                return new W[i9];
        }
    }
}

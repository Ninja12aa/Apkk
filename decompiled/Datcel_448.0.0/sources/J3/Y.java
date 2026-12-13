package J3;

import N1.C0158t;
import N1.d0;
import N1.e0;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import java.util.ArrayList;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import u3.C1283b;

/* loaded from: classes.dex */
public final class Y implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3705a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f3705a) {
            case 0:
                int Y3 = AbstractC1032b.Y(parcel);
                byte[] bArr = null;
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    char c3 = (char) readInt;
                    if (c3 == 2) {
                        bArr = AbstractC1032b.f(readInt, parcel);
                    } else if (c3 == 3) {
                        bArr2 = AbstractC1032b.f(readInt, parcel);
                    } else if (c3 == 4) {
                        bArr3 = AbstractC1032b.f(readInt, parcel);
                    } else if (c3 != 5) {
                        AbstractC1032b.W(readInt, parcel);
                    } else {
                        int R8 = AbstractC1032b.R(readInt, parcel);
                        int dataPosition = parcel.dataPosition();
                        if (R8 == 0) {
                            strArr = null;
                        } else {
                            String[] createStringArray = parcel.createStringArray();
                            parcel.setDataPosition(dataPosition + R8);
                            strArr = createStringArray;
                        }
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new C0107j(bArr, bArr2, bArr3, strArr);
            case 1:
                int Y8 = AbstractC1032b.Y(parcel);
                int i9 = 0;
                String str = null;
                int i10 = 0;
                while (parcel.dataPosition() < Y8) {
                    int readInt2 = parcel.readInt();
                    char c9 = (char) readInt2;
                    if (c9 == 2) {
                        i9 = AbstractC1032b.N(readInt2, parcel);
                    } else if (c9 == 3) {
                        str = AbstractC1032b.k(readInt2, parcel);
                    } else if (c9 != 4) {
                        AbstractC1032b.W(readInt2, parcel);
                    } else {
                        i10 = AbstractC1032b.N(readInt2, parcel);
                    }
                }
                AbstractC1032b.p(Y8, parcel);
                return new C0108k(i9, str, i10);
            case 2:
                int Y9 = AbstractC1032b.Y(parcel);
                String str2 = null;
                Boolean bool = null;
                String str3 = null;
                String str4 = null;
                while (parcel.dataPosition() < Y9) {
                    int readInt3 = parcel.readInt();
                    char c10 = (char) readInt3;
                    if (c10 == 2) {
                        str2 = AbstractC1032b.k(readInt3, parcel);
                    } else if (c10 == 3) {
                        int R9 = AbstractC1032b.R(readInt3, parcel);
                        if (R9 == 0) {
                            bool = null;
                        } else {
                            AbstractC1032b.b0(parcel, R9, 4);
                            bool = Boolean.valueOf(parcel.readInt() != 0);
                        }
                    } else if (c10 == 4) {
                        str3 = AbstractC1032b.k(readInt3, parcel);
                    } else if (c10 != 5) {
                        AbstractC1032b.W(readInt3, parcel);
                    } else {
                        str4 = AbstractC1032b.k(readInt3, parcel);
                    }
                }
                AbstractC1032b.p(Y9, parcel);
                return new C0110m(str2, bool, str3, str4);
            case 3:
                int Y10 = AbstractC1032b.Y(parcel);
                C0121y c0121y = null;
                Uri uri = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < Y10) {
                    int readInt4 = parcel.readInt();
                    char c11 = (char) readInt4;
                    if (c11 == 2) {
                        c0121y = (C0121y) AbstractC1032b.j(parcel, readInt4, C0121y.CREATOR);
                    } else if (c11 == 3) {
                        uri = (Uri) AbstractC1032b.j(parcel, readInt4, Uri.CREATOR);
                    } else if (c11 != 4) {
                        AbstractC1032b.W(readInt4, parcel);
                    } else {
                        bArr4 = AbstractC1032b.f(readInt4, parcel);
                    }
                }
                AbstractC1032b.p(Y10, parcel);
                return new C0111n(c0121y, uri, bArr4);
            case 4:
                int Y11 = AbstractC1032b.Y(parcel);
                B b9 = null;
                Uri uri2 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < Y11) {
                    int readInt5 = parcel.readInt();
                    char c12 = (char) readInt5;
                    if (c12 == 2) {
                        b9 = (B) AbstractC1032b.j(parcel, readInt5, B.CREATOR);
                    } else if (c12 == 3) {
                        uri2 = (Uri) AbstractC1032b.j(parcel, readInt5, Uri.CREATOR);
                    } else if (c12 != 4) {
                        AbstractC1032b.W(readInt5, parcel);
                    } else {
                        bArr5 = AbstractC1032b.f(readInt5, parcel);
                    }
                }
                AbstractC1032b.p(Y11, parcel);
                return new C0112o(b9, uri2, bArr5);
            case 5:
                try {
                    return r.a(parcel.readInt());
                } catch (C0114q e9) {
                    throw new RuntimeException(e9);
                }
            case 6:
                int Y12 = AbstractC1032b.Y(parcel);
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                long j9 = 0;
                while (parcel.dataPosition() < Y12) {
                    int readInt6 = parcel.readInt();
                    char c13 = (char) readInt6;
                    if (c13 == 1) {
                        j9 = AbstractC1032b.P(readInt6, parcel);
                    } else if (c13 == 2) {
                        bArr6 = AbstractC1032b.f(readInt6, parcel);
                    } else if (c13 == 3) {
                        bArr7 = AbstractC1032b.f(readInt6, parcel);
                    } else if (c13 != 4) {
                        AbstractC1032b.W(readInt6, parcel);
                    } else {
                        bArr8 = AbstractC1032b.f(readInt6, parcel);
                    }
                }
                AbstractC1032b.p(Y12, parcel);
                return new Z(j9, bArr6, bArr7, bArr8);
            case 7:
                int Y13 = AbstractC1032b.Y(parcel);
                ArrayList arrayList = null;
                while (parcel.dataPosition() < Y13) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        AbstractC1032b.W(readInt7, parcel);
                    } else {
                        arrayList = AbstractC1032b.n(parcel, readInt7, Z.CREATOR);
                    }
                }
                AbstractC1032b.p(Y13, parcel);
                return new a0(arrayList);
            case 8:
                int Y14 = AbstractC1032b.Y(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < Y14) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        AbstractC1032b.W(readInt8, parcel);
                    } else {
                        z8 = AbstractC1032b.L(readInt8, parcel);
                    }
                }
                AbstractC1032b.p(Y14, parcel);
                return new b0(z8);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                try {
                    return EnumC0117u.a(parcel.readInt());
                } catch (C0116t e10) {
                    throw new IllegalArgumentException(e10);
                }
            case 10:
                int Y15 = AbstractC1032b.Y(parcel);
                String str5 = null;
                while (parcel.dataPosition() < Y15) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 2) {
                        AbstractC1032b.W(readInt9, parcel);
                    } else {
                        str5 = AbstractC1032b.k(readInt9, parcel);
                    }
                }
                AbstractC1032b.p(Y15, parcel);
                return new C0118v(str5);
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int Y16 = AbstractC1032b.Y(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < Y16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        AbstractC1032b.W(readInt10, parcel);
                    } else {
                        bundle = AbstractC1032b.e(readInt10, parcel);
                    }
                }
                AbstractC1032b.p(Y16, parcel);
                return new J5.A(bundle);
            case 12:
                try {
                    return K3.c.h(parcel.readInt());
                } catch (K3.b e11) {
                    throw new RuntimeException(e11);
                }
            case 13:
                int Y17 = AbstractC1032b.Y(parcel);
                String str6 = null;
                int i11 = 0;
                String str7 = null;
                while (parcel.dataPosition() < Y17) {
                    int readInt11 = parcel.readInt();
                    char c14 = (char) readInt11;
                    if (c14 == 2) {
                        i11 = AbstractC1032b.N(readInt11, parcel);
                    } else if (c14 == 3) {
                        str6 = AbstractC1032b.k(readInt11, parcel);
                    } else if (c14 != 4) {
                        AbstractC1032b.W(readInt11, parcel);
                    } else {
                        str7 = AbstractC1032b.k(readInt11, parcel);
                    }
                }
                AbstractC1032b.p(Y17, parcel);
                return new K3.c(str6, i11, str7);
            case 14:
                int Y18 = AbstractC1032b.Y(parcel);
                byte[] bArr9 = null;
                ArrayList arrayList2 = null;
                int i12 = 0;
                String str8 = null;
                while (parcel.dataPosition() < Y18) {
                    int readInt12 = parcel.readInt();
                    char c15 = (char) readInt12;
                    if (c15 == 1) {
                        i12 = AbstractC1032b.N(readInt12, parcel);
                    } else if (c15 == 2) {
                        bArr9 = AbstractC1032b.f(readInt12, parcel);
                    } else if (c15 == 3) {
                        str8 = AbstractC1032b.k(readInt12, parcel);
                    } else if (c15 != 4) {
                        AbstractC1032b.W(readInt12, parcel);
                    } else {
                        arrayList2 = AbstractC1032b.n(parcel, readInt12, Transport.CREATOR);
                    }
                }
                AbstractC1032b.p(Y18, parcel);
                return new K3.d(i12, bArr9, str8, arrayList2);
            case 15:
                try {
                    return K3.f.a(parcel.readString());
                } catch (K3.e e12) {
                    throw new RuntimeException(e12);
                }
            case 16:
                int Y19 = AbstractC1032b.Y(parcel);
                String str9 = null;
                String str10 = null;
                int i13 = 0;
                byte[] bArr10 = null;
                while (parcel.dataPosition() < Y19) {
                    int readInt13 = parcel.readInt();
                    char c16 = (char) readInt13;
                    if (c16 == 1) {
                        i13 = AbstractC1032b.N(readInt13, parcel);
                    } else if (c16 == 2) {
                        str9 = AbstractC1032b.k(readInt13, parcel);
                    } else if (c16 == 3) {
                        bArr10 = AbstractC1032b.f(readInt13, parcel);
                    } else if (c16 != 4) {
                        AbstractC1032b.W(readInt13, parcel);
                    } else {
                        str10 = AbstractC1032b.k(readInt13, parcel);
                    }
                }
                AbstractC1032b.p(Y19, parcel);
                return new K3.g(i13, str9, str10, bArr10);
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                int Y20 = AbstractC1032b.Y(parcel);
                Integer num = null;
                Double d4 = null;
                Uri uri3 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                K3.c cVar = null;
                String str11 = null;
                while (parcel.dataPosition() < Y20) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 2:
                            num = AbstractC1032b.O(readInt14, parcel);
                            break;
                        case 3:
                            d4 = AbstractC1032b.M(readInt14, parcel);
                            break;
                        case 4:
                            uri3 = (Uri) AbstractC1032b.j(parcel, readInt14, Uri.CREATOR);
                            break;
                        case 5:
                            arrayList3 = AbstractC1032b.n(parcel, readInt14, K3.g.CREATOR);
                            break;
                        case 6:
                            arrayList4 = AbstractC1032b.n(parcel, readInt14, K3.h.CREATOR);
                            break;
                        case 7:
                            cVar = (K3.c) AbstractC1032b.j(parcel, readInt14, K3.c.CREATOR);
                            break;
                        case '\b':
                            str11 = AbstractC1032b.k(readInt14, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt14, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y20, parcel);
                return new RegisterRequestParams(num, d4, uri3, arrayList3, arrayList4, cVar, str11);
            case 18:
                int Y21 = AbstractC1032b.Y(parcel);
                K3.d dVar = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < Y21) {
                    int readInt15 = parcel.readInt();
                    char c17 = (char) readInt15;
                    if (c17 == 2) {
                        dVar = (K3.d) AbstractC1032b.j(parcel, readInt15, K3.d.CREATOR);
                    } else if (c17 == 3) {
                        str12 = AbstractC1032b.k(readInt15, parcel);
                    } else if (c17 != 4) {
                        AbstractC1032b.W(readInt15, parcel);
                    } else {
                        str13 = AbstractC1032b.k(readInt15, parcel);
                    }
                }
                AbstractC1032b.p(Y21, parcel);
                return new K3.h(dVar, str12, str13);
            case 19:
                int Y22 = AbstractC1032b.Y(parcel);
                Integer num2 = null;
                Double d7 = null;
                Uri uri4 = null;
                byte[] bArr11 = null;
                ArrayList arrayList5 = null;
                K3.c cVar2 = null;
                String str14 = null;
                while (parcel.dataPosition() < Y22) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            num2 = AbstractC1032b.O(readInt16, parcel);
                            break;
                        case 3:
                            d7 = AbstractC1032b.M(readInt16, parcel);
                            break;
                        case 4:
                            uri4 = (Uri) AbstractC1032b.j(parcel, readInt16, Uri.CREATOR);
                            break;
                        case 5:
                            bArr11 = AbstractC1032b.f(readInt16, parcel);
                            break;
                        case 6:
                            arrayList5 = AbstractC1032b.n(parcel, readInt16, K3.h.CREATOR);
                            break;
                        case 7:
                            cVar2 = (K3.c) AbstractC1032b.j(parcel, readInt16, K3.c.CREATOR);
                            break;
                        case '\b':
                            str14 = AbstractC1032b.k(readInt16, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt16, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y22, parcel);
                return new SignRequestParams(num2, d7, uri4, bArr11, arrayList5, cVar2, str14);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                int Y23 = AbstractC1032b.Y(parcel);
                Intent intent = null;
                int i14 = 0;
                int i15 = 0;
                while (parcel.dataPosition() < Y23) {
                    int readInt17 = parcel.readInt();
                    char c18 = (char) readInt17;
                    if (c18 == 1) {
                        i14 = AbstractC1032b.N(readInt17, parcel);
                    } else if (c18 == 2) {
                        i15 = AbstractC1032b.N(readInt17, parcel);
                    } else if (c18 != 3) {
                        AbstractC1032b.W(readInt17, parcel);
                    } else {
                        intent = (Intent) AbstractC1032b.j(parcel, readInt17, Intent.CREATOR);
                    }
                }
                AbstractC1032b.p(Y23, parcel);
                return new M3.b(i14, i15, intent);
            case 21:
                int Y24 = AbstractC1032b.Y(parcel);
                ArrayList arrayList6 = null;
                String str15 = null;
                while (parcel.dataPosition() < Y24) {
                    int readInt18 = parcel.readInt();
                    char c19 = (char) readInt18;
                    if (c19 == 1) {
                        arrayList6 = AbstractC1032b.l(readInt18, parcel);
                    } else if (c19 != 2) {
                        AbstractC1032b.W(readInt18, parcel);
                    } else {
                        str15 = AbstractC1032b.k(readInt18, parcel);
                    }
                }
                AbstractC1032b.p(Y24, parcel);
                return new M3.e(str15, arrayList6);
            case 22:
                int Y25 = AbstractC1032b.Y(parcel);
                com.google.android.gms.common.internal.z zVar = null;
                int i16 = 0;
                while (parcel.dataPosition() < Y25) {
                    int readInt19 = parcel.readInt();
                    char c20 = (char) readInt19;
                    if (c20 == 1) {
                        i16 = AbstractC1032b.N(readInt19, parcel);
                    } else if (c20 != 2) {
                        AbstractC1032b.W(readInt19, parcel);
                    } else {
                        zVar = (com.google.android.gms.common.internal.z) AbstractC1032b.j(parcel, readInt19, com.google.android.gms.common.internal.z.CREATOR);
                    }
                }
                AbstractC1032b.p(Y25, parcel);
                return new M3.f(i16, zVar);
            case 23:
                int Y26 = AbstractC1032b.Y(parcel);
                C1283b c1283b = null;
                int i17 = 0;
                com.google.android.gms.common.internal.A a2 = null;
                while (parcel.dataPosition() < Y26) {
                    int readInt20 = parcel.readInt();
                    char c21 = (char) readInt20;
                    if (c21 == 1) {
                        i17 = AbstractC1032b.N(readInt20, parcel);
                    } else if (c21 == 2) {
                        c1283b = (C1283b) AbstractC1032b.j(parcel, readInt20, C1283b.CREATOR);
                    } else if (c21 != 3) {
                        AbstractC1032b.W(readInt20, parcel);
                    } else {
                        a2 = (com.google.android.gms.common.internal.A) AbstractC1032b.j(parcel, readInt20, com.google.android.gms.common.internal.A.CREATOR);
                    }
                }
                AbstractC1032b.p(Y26, parcel);
                return new M3.g(i17, c1283b, a2);
            case 24:
                C0158t c0158t = new C0158t();
                c0158t.f4671a = parcel.readInt();
                c0158t.f4672b = parcel.readInt();
                c0158t.f4673c = parcel.readInt() == 1;
                return c0158t;
            case 25:
                d0 d0Var = new d0();
                d0Var.f4539a = parcel.readInt();
                d0Var.f4540b = parcel.readInt();
                d0Var.f4542d = parcel.readInt() == 1;
                int readInt21 = parcel.readInt();
                if (readInt21 > 0) {
                    int[] iArr = new int[readInt21];
                    d0Var.f4541c = iArr;
                    parcel.readIntArray(iArr);
                }
                return d0Var;
            case 26:
                e0 e0Var = new e0();
                e0Var.f4548a = parcel.readInt();
                e0Var.f4549b = parcel.readInt();
                int readInt22 = parcel.readInt();
                e0Var.f4550c = readInt22;
                if (readInt22 > 0) {
                    int[] iArr2 = new int[readInt22];
                    e0Var.f4551d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt23 = parcel.readInt();
                e0Var.f4552e = readInt23;
                if (readInt23 > 0) {
                    int[] iArr3 = new int[readInt23];
                    e0Var.f4553f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                e0Var.f4555u = parcel.readInt() == 1;
                e0Var.f4556v = parcel.readInt() == 1;
                e0Var.f4557w = parcel.readInt() == 1;
                e0Var.f4554t = parcel.readArrayList(d0.class.getClassLoader());
                return e0Var;
            case 27:
                return new ParcelImpl(parcel);
            case 28:
                W3.b bVar = new W3.b(parcel);
                bVar.f7270a = ((Integer) parcel.readValue(W3.b.class.getClassLoader())).intValue();
                return bVar;
            default:
                X.h hVar = new X.h(parcel);
                hVar.f7324a = parcel.readInt();
                return hVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f3705a) {
            case 0:
                return new C0107j[i9];
            case 1:
                return new C0108k[i9];
            case 2:
                return new C0110m[i9];
            case 3:
                return new C0111n[i9];
            case 4:
                return new C0112o[i9];
            case 5:
                return new r[i9];
            case 6:
                return new Z[i9];
            case 7:
                return new a0[i9];
            case 8:
                return new b0[i9];
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new EnumC0117u[i9];
            case 10:
                return new C0118v[i9];
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new J5.A[i9];
            case 12:
                return new K3.a[i9];
            case 13:
                return new K3.c[i9];
            case 14:
                return new K3.d[i9];
            case 15:
                return new K3.f[i9];
            case 16:
                return new K3.g[i9];
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new RegisterRequestParams[i9];
            case 18:
                return new K3.h[i9];
            case 19:
                return new SignRequestParams[i9];
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return new M3.b[i9];
            case 21:
                return new M3.e[i9];
            case 22:
                return new M3.f[i9];
            case 23:
                return new M3.g[i9];
            case 24:
                return new C0158t[i9];
            case 25:
                return new d0[i9];
            case 26:
                return new e0[i9];
            case 27:
                return new ParcelImpl[i9];
            case 28:
                return new W3.b[i9];
            default:
                return new X.h[i9];
        }
    }
}

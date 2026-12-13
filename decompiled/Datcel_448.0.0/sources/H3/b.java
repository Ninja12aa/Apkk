package H3;

import B2.v;
import J3.A;
import J3.B;
import J3.C;
import J3.C0099b;
import J3.C0101d;
import J3.C0103f;
import J3.C0104g;
import J3.C0105h;
import J3.C0106i;
import J3.C0107j;
import J3.C0108k;
import J3.C0110m;
import J3.C0118v;
import J3.C0119w;
import J3.C0120x;
import J3.C0121y;
import J3.C0122z;
import J3.D;
import J3.E;
import J3.EnumC0100c;
import J3.EnumC0102e;
import J3.F;
import J3.H;
import J3.I;
import J3.J;
import J3.K;
import J3.L;
import J3.M;
import J3.N;
import J3.O;
import J3.P;
import J3.Q;
import J3.S;
import J3.T;
import J3.U;
import J3.V;
import J3.W;
import J3.X;
import J3.a0;
import J3.b0;
import J3.c0;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2841a;

    public /* synthetic */ b(int i9) {
        this.f2841a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2841a) {
            case 0:
                String readString = parcel.readString();
                try {
                    for (Transport transport : Transport.values()) {
                        if (readString.equals(transport.f10217a)) {
                            return transport;
                        }
                    }
                    if (readString.equals("hybrid")) {
                        return Transport.HYBRID;
                    }
                    throw new a(v.k("Transport ", readString, " not supported"));
                } catch (a e9) {
                    throw new RuntimeException(e9);
                }
            case 1:
                try {
                    return EnumC0100c.a(parcel.readString());
                } catch (C0099b e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                int Y3 = AbstractC1032b.Y(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        AbstractC1032b.W(readInt, parcel);
                    } else {
                        z8 = AbstractC1032b.L(readInt, parcel);
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new c0(z8);
            case 3:
                int Y8 = AbstractC1032b.Y(parcel);
                long j9 = 0;
                while (parcel.dataPosition() < Y8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        AbstractC1032b.W(readInt2, parcel);
                    } else {
                        j9 = AbstractC1032b.P(readInt2, parcel);
                    }
                }
                AbstractC1032b.p(Y8, parcel);
                return new P(j9);
            case 4:
                int Y9 = AbstractC1032b.Y(parcel);
                boolean z9 = false;
                while (parcel.dataPosition() < Y9) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        AbstractC1032b.W(readInt3, parcel);
                    } else {
                        z9 = AbstractC1032b.L(readInt3, parcel);
                    }
                }
                AbstractC1032b.p(Y9, parcel);
                return new Q(z9);
            case 5:
                int Y10 = AbstractC1032b.Y(parcel);
                boolean z10 = false;
                while (parcel.dataPosition() < Y10) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        AbstractC1032b.W(readInt4, parcel);
                    } else {
                        z10 = AbstractC1032b.L(readInt4, parcel);
                    }
                }
                AbstractC1032b.p(Y10, parcel);
                return new C0119w(z10);
            case 6:
                int Y11 = AbstractC1032b.Y(parcel);
                String str = null;
                while (parcel.dataPosition() < Y11) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        AbstractC1032b.W(readInt5, parcel);
                    } else {
                        str = AbstractC1032b.k(readInt5, parcel);
                    }
                }
                AbstractC1032b.p(Y11, parcel);
                return new S(str);
            case 7:
                int Y12 = AbstractC1032b.Y(parcel);
                while (true) {
                    byte[][] bArr = null;
                    while (parcel.dataPosition() < Y12) {
                        int readInt6 = parcel.readInt();
                        if (((char) readInt6) != 1) {
                            AbstractC1032b.W(readInt6, parcel);
                        } else {
                            int R8 = AbstractC1032b.R(readInt6, parcel);
                            int dataPosition = parcel.dataPosition();
                            if (R8 == 0) {
                                break;
                            }
                            int readInt7 = parcel.readInt();
                            byte[][] bArr2 = new byte[readInt7][];
                            for (int i9 = 0; i9 < readInt7; i9++) {
                                bArr2[i9] = parcel.createByteArray();
                            }
                            parcel.setDataPosition(dataPosition + R8);
                            bArr = bArr2;
                        }
                    }
                    AbstractC1032b.p(Y12, parcel);
                    return new T(bArr);
                    break;
                }
            case 8:
                int Y13 = AbstractC1032b.Y(parcel);
                C c3 = null;
                F f9 = null;
                byte[] bArr3 = null;
                ArrayList arrayList = null;
                Double d4 = null;
                ArrayList arrayList2 = null;
                C0110m c0110m = null;
                Integer num = null;
                L l = null;
                String str2 = null;
                C0103f c0103f = null;
                while (parcel.dataPosition() < Y13) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            c3 = (C) AbstractC1032b.j(parcel, readInt8, C.CREATOR);
                            break;
                        case 3:
                            f9 = (F) AbstractC1032b.j(parcel, readInt8, F.CREATOR);
                            break;
                        case 4:
                            bArr3 = AbstractC1032b.f(readInt8, parcel);
                            break;
                        case 5:
                            arrayList = AbstractC1032b.n(parcel, readInt8, A.CREATOR);
                            break;
                        case 6:
                            d4 = AbstractC1032b.M(readInt8, parcel);
                            break;
                        case 7:
                            arrayList2 = AbstractC1032b.n(parcel, readInt8, C0122z.CREATOR);
                            break;
                        case '\b':
                            c0110m = (C0110m) AbstractC1032b.j(parcel, readInt8, C0110m.CREATOR);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            num = AbstractC1032b.O(readInt8, parcel);
                            break;
                        case '\n':
                            l = (L) AbstractC1032b.j(parcel, readInt8, L.CREATOR);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            str2 = AbstractC1032b.k(readInt8, parcel);
                            break;
                        case '\f':
                            c0103f = (C0103f) AbstractC1032b.j(parcel, readInt8, C0103f.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt8, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y13, parcel);
                return new C0121y(c3, f9, bArr3, arrayList, d4, arrayList2, c0110m, num, l, str2, c0103f);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int Y14 = AbstractC1032b.Y(parcel);
                String str3 = null;
                String str4 = null;
                byte[] bArr4 = null;
                C0107j c0107j = null;
                C0106i c0106i = null;
                C0108k c0108k = null;
                C0104g c0104g = null;
                String str5 = null;
                while (parcel.dataPosition() < Y14) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            str3 = AbstractC1032b.k(readInt9, parcel);
                            break;
                        case 2:
                            str4 = AbstractC1032b.k(readInt9, parcel);
                            break;
                        case 3:
                            bArr4 = AbstractC1032b.f(readInt9, parcel);
                            break;
                        case 4:
                            c0107j = (C0107j) AbstractC1032b.j(parcel, readInt9, C0107j.CREATOR);
                            break;
                        case 5:
                            c0106i = (C0106i) AbstractC1032b.j(parcel, readInt9, C0106i.CREATOR);
                            break;
                        case 6:
                            c0108k = (C0108k) AbstractC1032b.j(parcel, readInt9, C0108k.CREATOR);
                            break;
                        case 7:
                            c0104g = (C0104g) AbstractC1032b.j(parcel, readInt9, C0104g.CREATOR);
                            break;
                        case '\b':
                            str5 = AbstractC1032b.k(readInt9, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt9, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y14, parcel);
                return new C0120x(str3, str4, bArr4, c0107j, c0106i, c0108k, c0104g, str5);
            case 10:
                int Y15 = AbstractC1032b.Y(parcel);
                String str6 = null;
                byte[] bArr5 = null;
                ArrayList arrayList3 = null;
                while (parcel.dataPosition() < Y15) {
                    int readInt10 = parcel.readInt();
                    char c9 = (char) readInt10;
                    if (c9 == 2) {
                        str6 = AbstractC1032b.k(readInt10, parcel);
                    } else if (c9 == 3) {
                        bArr5 = AbstractC1032b.f(readInt10, parcel);
                    } else if (c9 != 4) {
                        AbstractC1032b.W(readInt10, parcel);
                    } else {
                        arrayList3 = AbstractC1032b.n(parcel, readInt10, Transport.CREATOR);
                    }
                }
                AbstractC1032b.p(Y15, parcel);
                return new C0122z(str6, bArr5, arrayList3);
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int Y16 = AbstractC1032b.Y(parcel);
                String str7 = null;
                Integer num2 = null;
                while (parcel.dataPosition() < Y16) {
                    int readInt11 = parcel.readInt();
                    char c10 = (char) readInt11;
                    if (c10 == 2) {
                        str7 = AbstractC1032b.k(readInt11, parcel);
                    } else if (c10 != 3) {
                        AbstractC1032b.W(readInt11, parcel);
                    } else {
                        num2 = AbstractC1032b.O(readInt11, parcel);
                    }
                }
                AbstractC1032b.p(Y16, parcel);
                return new A(str7, num2.intValue());
            case 12:
                int Y17 = AbstractC1032b.Y(parcel);
                byte[] bArr6 = null;
                Double d7 = null;
                String str8 = null;
                ArrayList arrayList4 = null;
                Integer num3 = null;
                L l8 = null;
                String str9 = null;
                C0103f c0103f2 = null;
                Long l9 = null;
                while (parcel.dataPosition() < Y17) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            bArr6 = AbstractC1032b.f(readInt12, parcel);
                            break;
                        case 3:
                            d7 = AbstractC1032b.M(readInt12, parcel);
                            break;
                        case 4:
                            str8 = AbstractC1032b.k(readInt12, parcel);
                            break;
                        case 5:
                            arrayList4 = AbstractC1032b.n(parcel, readInt12, C0122z.CREATOR);
                            break;
                        case 6:
                            num3 = AbstractC1032b.O(readInt12, parcel);
                            break;
                        case 7:
                            l8 = (L) AbstractC1032b.j(parcel, readInt12, L.CREATOR);
                            break;
                        case '\b':
                            str9 = AbstractC1032b.k(readInt12, parcel);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            c0103f2 = (C0103f) AbstractC1032b.j(parcel, readInt12, C0103f.CREATOR);
                            break;
                        case '\n':
                            l9 = AbstractC1032b.Q(readInt12, parcel);
                            break;
                        default:
                            AbstractC1032b.W(readInt12, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y17, parcel);
                return new B(bArr6, d7, str8, arrayList4, num3, l8, str9, c0103f2, l9);
            case 13:
                int Y18 = AbstractC1032b.Y(parcel);
                String str10 = null;
                String str11 = null;
                String str12 = null;
                while (parcel.dataPosition() < Y18) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        str10 = AbstractC1032b.k(readInt13, parcel);
                    } else if (c11 == 3) {
                        str11 = AbstractC1032b.k(readInt13, parcel);
                    } else if (c11 != 4) {
                        AbstractC1032b.W(readInt13, parcel);
                    } else {
                        str12 = AbstractC1032b.k(readInt13, parcel);
                    }
                }
                AbstractC1032b.p(Y18, parcel);
                return new C(str10, str11, str12);
            case 14:
                try {
                    return E.a(parcel.readString());
                } catch (D e11) {
                    throw new RuntimeException(e11);
                }
            case 15:
                int Y19 = AbstractC1032b.Y(parcel);
                byte[] bArr7 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                while (parcel.dataPosition() < Y19) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        bArr7 = AbstractC1032b.f(readInt14, parcel);
                    } else if (c12 == 3) {
                        str13 = AbstractC1032b.k(readInt14, parcel);
                    } else if (c12 == 4) {
                        str14 = AbstractC1032b.k(readInt14, parcel);
                    } else if (c12 != 5) {
                        AbstractC1032b.W(readInt14, parcel);
                    } else {
                        str15 = AbstractC1032b.k(readInt14, parcel);
                    }
                }
                AbstractC1032b.p(Y19, parcel);
                return new F(str13, str14, str15, bArr7);
            case 16:
                String readString2 = parcel.readString();
                if (readString2 == null) {
                    readString2 = StringUtils.EMPTY;
                }
                try {
                    return I.a(readString2);
                } catch (H e12) {
                    throw new RuntimeException(e12);
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                try {
                    return J.a(parcel.readString());
                } catch (K e13) {
                    throw new RuntimeException(e13);
                }
            case 18:
                int Y20 = AbstractC1032b.Y(parcel);
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < Y20) {
                    int readInt15 = parcel.readInt();
                    char c13 = (char) readInt15;
                    if (c13 == 2) {
                        str16 = AbstractC1032b.k(readInt15, parcel);
                    } else if (c13 != 3) {
                        AbstractC1032b.W(readInt15, parcel);
                    } else {
                        str17 = AbstractC1032b.k(readInt15, parcel);
                    }
                }
                AbstractC1032b.p(Y20, parcel);
                return new L(str16, str17);
            case 19:
                int Y21 = AbstractC1032b.Y(parcel);
                boolean z11 = false;
                while (parcel.dataPosition() < Y21) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        AbstractC1032b.W(readInt16, parcel);
                    } else {
                        z11 = AbstractC1032b.L(readInt16, parcel);
                    }
                }
                AbstractC1032b.p(Y21, parcel);
                return new M(z11);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                try {
                    return V.a(parcel.readString());
                } catch (U e14) {
                    throw new RuntimeException(e14);
                }
            case 21:
                int Y22 = AbstractC1032b.Y(parcel);
                ArrayList arrayList5 = null;
                while (parcel.dataPosition() < Y22) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        AbstractC1032b.W(readInt17, parcel);
                    } else {
                        arrayList5 = AbstractC1032b.n(parcel, readInt17, O.CREATOR);
                    }
                }
                AbstractC1032b.p(Y22, parcel);
                return new N(arrayList5);
            case 22:
                try {
                    return EnumC0102e.a(parcel.readString());
                } catch (C0101d e15) {
                    throw new RuntimeException(e15);
                }
            case 23:
                int Y23 = AbstractC1032b.Y(parcel);
                int i10 = 0;
                short s5 = 0;
                short s9 = 0;
                while (parcel.dataPosition() < Y23) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        i10 = AbstractC1032b.N(readInt18, parcel);
                    } else if (c14 == 2) {
                        AbstractC1032b.a0(parcel, readInt18, 4);
                        s5 = (short) parcel.readInt();
                    } else if (c14 != 3) {
                        AbstractC1032b.W(readInt18, parcel);
                    } else {
                        AbstractC1032b.a0(parcel, readInt18, 4);
                        s9 = (short) parcel.readInt();
                    }
                }
                AbstractC1032b.p(Y23, parcel);
                return new O(i10, s5, s9);
            case 24:
                int Y24 = AbstractC1032b.Y(parcel);
                N n2 = null;
                W w9 = null;
                C0105h c0105h = null;
                X x8 = null;
                while (parcel.dataPosition() < Y24) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 1) {
                        n2 = (N) AbstractC1032b.j(parcel, readInt19, N.CREATOR);
                    } else if (c15 == 2) {
                        w9 = (W) AbstractC1032b.j(parcel, readInt19, W.CREATOR);
                    } else if (c15 == 3) {
                        c0105h = (C0105h) AbstractC1032b.j(parcel, readInt19, C0105h.CREATOR);
                    } else if (c15 != 4) {
                        AbstractC1032b.W(readInt19, parcel);
                    } else {
                        x8 = (X) AbstractC1032b.j(parcel, readInt19, X.CREATOR);
                    }
                }
                AbstractC1032b.p(Y24, parcel);
                return new C0104g(n2, w9, c0105h, x8);
            case 25:
                int Y25 = AbstractC1032b.Y(parcel);
                C0118v c0118v = null;
                a0 a0Var = null;
                M m = null;
                c0 c0Var = null;
                P p9 = null;
                Q q4 = null;
                b0 b0Var = null;
                S s10 = null;
                C0119w c0119w = null;
                T t5 = null;
                while (parcel.dataPosition() < Y25) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 2:
                            c0118v = (C0118v) AbstractC1032b.j(parcel, readInt20, C0118v.CREATOR);
                            break;
                        case 3:
                            a0Var = (a0) AbstractC1032b.j(parcel, readInt20, a0.CREATOR);
                            break;
                        case 4:
                            m = (M) AbstractC1032b.j(parcel, readInt20, M.CREATOR);
                            break;
                        case 5:
                            c0Var = (c0) AbstractC1032b.j(parcel, readInt20, c0.CREATOR);
                            break;
                        case 6:
                            p9 = (P) AbstractC1032b.j(parcel, readInt20, P.CREATOR);
                            break;
                        case 7:
                            q4 = (Q) AbstractC1032b.j(parcel, readInt20, Q.CREATOR);
                            break;
                        case '\b':
                            b0Var = (b0) AbstractC1032b.j(parcel, readInt20, b0.CREATOR);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            s10 = (S) AbstractC1032b.j(parcel, readInt20, S.CREATOR);
                            break;
                        case '\n':
                            c0119w = (C0119w) AbstractC1032b.j(parcel, readInt20, C0119w.CREATOR);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            t5 = (T) AbstractC1032b.j(parcel, readInt20, T.CREATOR);
                            break;
                        default:
                            AbstractC1032b.W(readInt20, parcel);
                            break;
                    }
                }
                AbstractC1032b.p(Y25, parcel);
                return new C0103f(c0118v, a0Var, m, c0Var, p9, q4, b0Var, s10, c0119w, t5);
            case 26:
                int Y26 = AbstractC1032b.Y(parcel);
                boolean z12 = false;
                while (parcel.dataPosition() < Y26) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 1) {
                        AbstractC1032b.W(readInt21, parcel);
                    } else {
                        z12 = AbstractC1032b.L(readInt21, parcel);
                    }
                }
                AbstractC1032b.p(Y26, parcel);
                return new C0105h(z12);
            case 27:
                int Y27 = AbstractC1032b.Y(parcel);
                byte[] bArr8 = null;
                byte[] bArr9 = null;
                while (parcel.dataPosition() < Y27) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 1) {
                        bArr8 = AbstractC1032b.f(readInt22, parcel);
                    } else if (c16 != 2) {
                        AbstractC1032b.W(readInt22, parcel);
                    } else {
                        bArr9 = AbstractC1032b.f(readInt22, parcel);
                    }
                }
                AbstractC1032b.p(Y27, parcel);
                return new W(bArr8, bArr9);
            case 28:
                int Y28 = AbstractC1032b.Y(parcel);
                byte[] bArr10 = null;
                boolean z13 = false;
                while (parcel.dataPosition() < Y28) {
                    int readInt23 = parcel.readInt();
                    char c17 = (char) readInt23;
                    if (c17 == 1) {
                        z13 = AbstractC1032b.L(readInt23, parcel);
                    } else if (c17 != 2) {
                        AbstractC1032b.W(readInt23, parcel);
                    } else {
                        bArr10 = AbstractC1032b.f(readInt23, parcel);
                    }
                }
                AbstractC1032b.p(Y28, parcel);
                return new X(z13, bArr10);
            default:
                int Y29 = AbstractC1032b.Y(parcel);
                byte[] bArr11 = null;
                byte[] bArr12 = null;
                byte[] bArr13 = null;
                byte[] bArr14 = null;
                byte[] bArr15 = null;
                while (parcel.dataPosition() < Y29) {
                    int readInt24 = parcel.readInt();
                    char c18 = (char) readInt24;
                    if (c18 == 2) {
                        bArr11 = AbstractC1032b.f(readInt24, parcel);
                    } else if (c18 == 3) {
                        bArr12 = AbstractC1032b.f(readInt24, parcel);
                    } else if (c18 == 4) {
                        bArr13 = AbstractC1032b.f(readInt24, parcel);
                    } else if (c18 == 5) {
                        bArr14 = AbstractC1032b.f(readInt24, parcel);
                    } else if (c18 != 6) {
                        AbstractC1032b.W(readInt24, parcel);
                    } else {
                        bArr15 = AbstractC1032b.f(readInt24, parcel);
                    }
                }
                AbstractC1032b.p(Y29, parcel);
                return new C0106i(bArr11, bArr12, bArr13, bArr14, bArr15);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        switch (this.f2841a) {
            case 0:
                return new Transport[i9];
            case 1:
                return new EnumC0100c[i9];
            case 2:
                return new c0[i9];
            case 3:
                return new P[i9];
            case 4:
                return new Q[i9];
            case 5:
                return new C0119w[i9];
            case 6:
                return new S[i9];
            case 7:
                return new T[i9];
            case 8:
                return new C0121y[i9];
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new C0120x[i9];
            case 10:
                return new C0122z[i9];
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new A[i9];
            case 12:
                return new B[i9];
            case 13:
                return new C[i9];
            case 14:
                return new E[i9];
            case 15:
                return new F[i9];
            case 16:
                return new I[i9];
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new J[i9];
            case 18:
                return new L[i9];
            case 19:
                return new M[i9];
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return new V[i9];
            case 21:
                return new N[i9];
            case 22:
                return new EnumC0102e[i9];
            case 23:
                return new O[i9];
            case 24:
                return new C0104g[i9];
            case 25:
                return new C0103f[i9];
            case 26:
                return new C0105h[i9];
            case 27:
                return new W[i9];
            case 28:
                return new X[i9];
            default:
                return new C0106i[i9];
        }
    }
}

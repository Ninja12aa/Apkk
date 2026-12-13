package y1;

import a1.K;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.AbstractC1330t;
import v0.C1360c;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.C1521p;

/* renamed from: y1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1533f extends AbstractC1535h {

    /* renamed from: h, reason: collision with root package name */
    public final C1521p f17809h = new C1521p();

    /* renamed from: i, reason: collision with root package name */
    public final K f17810i = new K();

    /* renamed from: j, reason: collision with root package name */
    public int f17811j = -1;

    /* renamed from: k, reason: collision with root package name */
    public final int f17812k;
    public final C1532e[] l;
    public C1532e m;

    /* renamed from: n, reason: collision with root package name */
    public List f17813n;

    /* renamed from: o, reason: collision with root package name */
    public List f17814o;

    /* renamed from: p, reason: collision with root package name */
    public K f17815p;

    /* renamed from: q, reason: collision with root package name */
    public int f17816q;

    public C1533f(int i9, List list) {
        this.f17812k = i9 == -1 ? 1 : i9;
        if (list != null) {
            byte[] bArr = AbstractC1508c.f17675a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b9 = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new C1532e[8];
        for (int i10 = 0; i10 < 8; i10++) {
            this.l[i10] = new C1532e();
        }
        this.m = this.l[0];
    }

    @Override // y1.AbstractC1535h
    public final C1360c f() {
        List list = this.f17813n;
        this.f17814o = list;
        list.getClass();
        return new C1360c(list);
    }

    @Override // y1.AbstractC1535h, B0.d
    public final void flush() {
        super.flush();
        this.f17813n = null;
        this.f17814o = null;
        this.f17816q = 0;
        this.m = this.l[0];
        l();
        this.f17815p = null;
    }

    @Override // y1.AbstractC1535h
    public final void g(C1534g c1534g) {
        ByteBuffer byteBuffer = c1534g.f253e;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C1521p c1521p = this.f17809h;
        c1521p.H(array, limit);
        while (c1521p.a() >= 3) {
            int x8 = c1521p.x();
            int i9 = x8 & 3;
            boolean z8 = (x8 & 4) == 4;
            byte x9 = (byte) c1521p.x();
            byte x10 = (byte) c1521p.x();
            if (i9 == 2 || i9 == 3) {
                if (z8) {
                    if (i9 == 3) {
                        j();
                        int i10 = (x9 & 192) >> 6;
                        int i11 = this.f17811j;
                        if (i11 != -1 && i10 != (i11 + 1) % 4) {
                            l();
                            AbstractC1506a.A("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f17811j + " current=" + i10);
                        }
                        this.f17811j = i10;
                        int i12 = x9 & 63;
                        if (i12 == 0) {
                            i12 = 64;
                        }
                        K k2 = new K(i10, i12);
                        this.f17815p = k2;
                        k2.f8282e = 1;
                        k2.f8279b[0] = x10;
                    } else {
                        AbstractC1506a.c(i9 == 2);
                        K k8 = this.f17815p;
                        if (k8 == null) {
                            AbstractC1506a.m("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = k8.f8279b;
                            int i13 = k8.f8282e;
                            int i14 = i13 + 1;
                            k8.f8282e = i14;
                            bArr[i13] = x9;
                            k8.f8282e = i13 + 2;
                            bArr[i14] = x10;
                        }
                    }
                    K k9 = this.f17815p;
                    if (k9.f8282e == (k9.f8281d * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // y1.AbstractC1535h
    public final boolean i() {
        return this.f17813n != this.f17814o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void j() {
        boolean z8;
        char c3;
        int i9;
        boolean z9;
        K k2 = this.f17815p;
        if (k2 == null) {
            return;
        }
        int i10 = 2;
        if (k2.f8282e != (k2.f8281d * 2) - 1) {
            AbstractC1506a.l("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f17815p.f8281d * 2) - 1) + ", but current index is " + this.f17815p.f8282e + " (sequence number " + this.f17815p.f8280c + ");");
        }
        K k8 = this.f17815p;
        byte[] bArr = k8.f8279b;
        int i11 = k8.f8282e;
        K k9 = this.f17810i;
        k9.p(bArr, i11);
        boolean z10 = false;
        while (true) {
            if (k9.b() > 0) {
                int i12 = 3;
                int i13 = k9.i(3);
                int i14 = k9.i(5);
                if (i13 == 7) {
                    k9.t(i10);
                    i13 = k9.i(6);
                    if (i13 < 7) {
                        AbstractC1330t.i("Invalid extended service number: ", i13, "Cea708Decoder");
                    }
                }
                if (i14 == 0) {
                    if (i13 != 0) {
                        AbstractC1506a.A("Cea708Decoder", "serviceNumber is non-zero (" + i13 + ") when blockSize is 0");
                    }
                } else if (i13 != this.f17812k) {
                    k9.u(i14);
                } else {
                    int g2 = (i14 * 8) + k9.g();
                    while (k9.g() < g2) {
                        int i15 = k9.i(8);
                        if (i15 != 16) {
                            if (i15 <= 31) {
                                if (i15 != 0) {
                                    if (i15 == i12) {
                                        this.f17813n = k();
                                    } else if (i15 != 8) {
                                        switch (i15) {
                                            case 12:
                                                l();
                                                break;
                                            case 13:
                                                this.m.a('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (i15 < 17 || i15 > 23) {
                                                    if (i15 < 24 || i15 > 31) {
                                                        AbstractC1330t.i("Invalid C0 command: ", i15, "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        AbstractC1506a.A("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i15);
                                                        k9.t(16);
                                                        break;
                                                    }
                                                } else {
                                                    AbstractC1506a.A("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i15);
                                                    k9.t(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.m.f17791b;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i9 = i10;
                            } else if (i15 <= 127) {
                                if (i15 == 127) {
                                    this.m.a((char) 9835);
                                } else {
                                    this.m.a((char) (i15 & 255));
                                }
                                i9 = i10;
                                z10 = true;
                            } else {
                                if (i15 <= 159) {
                                    C1532e[] c1532eArr = this.l;
                                    switch (i15) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            z9 = false;
                                            z8 = true;
                                            int i16 = i15 - 128;
                                            if (this.f17816q != i16) {
                                                this.f17816q = i16;
                                                this.m = c1532eArr[i16];
                                                break;
                                            }
                                            break;
                                        case 136:
                                            z8 = true;
                                            for (int i17 = 1; i17 <= 8; i17++) {
                                                if (k9.h()) {
                                                    C1532e c1532e = c1532eArr[8 - i17];
                                                    c1532e.f17790a.clear();
                                                    c1532e.f17791b.clear();
                                                    c1532e.f17802o = -1;
                                                    c1532e.f17803p = -1;
                                                    c1532e.f17804q = -1;
                                                    c1532e.f17806s = -1;
                                                    c1532e.f17808u = 0;
                                                }
                                            }
                                            z9 = false;
                                            break;
                                        case 137:
                                            for (int i18 = 1; i18 <= 8; i18++) {
                                                if (k9.h()) {
                                                    c1532eArr[8 - i18].f17793d = true;
                                                }
                                            }
                                            z8 = true;
                                            z9 = false;
                                            break;
                                        case 138:
                                            for (int i19 = 1; i19 <= 8; i19++) {
                                                if (k9.h()) {
                                                    c1532eArr[8 - i19].f17793d = false;
                                                }
                                            }
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 139:
                                            for (int i20 = 1; i20 <= 8; i20++) {
                                                if (k9.h()) {
                                                    c1532eArr[8 - i20].f17793d = !r3.f17793d;
                                                }
                                            }
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 140:
                                            for (int i21 = 1; i21 <= 8; i21++) {
                                                if (k9.h()) {
                                                    c1532eArr[8 - i21].d();
                                                }
                                            }
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 141:
                                            k9.t(8);
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 142:
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 143:
                                            l();
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 144:
                                            if (!this.m.f17792c) {
                                                k9.t(16);
                                                z9 = false;
                                                i12 = 3;
                                                z8 = true;
                                                break;
                                            } else {
                                                k9.i(4);
                                                k9.i(2);
                                                k9.i(2);
                                                boolean h9 = k9.h();
                                                boolean h10 = k9.h();
                                                i12 = 3;
                                                k9.i(3);
                                                k9.i(3);
                                                this.m.e(h9, h10);
                                                z9 = false;
                                                z8 = true;
                                            }
                                        case 145:
                                            if (this.m.f17792c) {
                                                int c9 = C1532e.c(k9.i(2), k9.i(2), k9.i(2), k9.i(2));
                                                int c10 = C1532e.c(k9.i(2), k9.i(2), k9.i(2), k9.i(2));
                                                k9.t(2);
                                                C1532e.c(k9.i(2), k9.i(2), k9.i(2), 0);
                                                this.m.f(c9, c10);
                                            } else {
                                                k9.t(24);
                                            }
                                            z9 = false;
                                            i12 = 3;
                                            z8 = true;
                                            break;
                                        case 146:
                                            if (this.m.f17792c) {
                                                k9.t(4);
                                                int i22 = k9.i(4);
                                                k9.t(2);
                                                k9.i(6);
                                                C1532e c1532e2 = this.m;
                                                if (c1532e2.f17808u != i22) {
                                                    c1532e2.a('\n');
                                                }
                                                c1532e2.f17808u = i22;
                                            } else {
                                                k9.t(16);
                                            }
                                            z9 = false;
                                            i12 = 3;
                                            z8 = true;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            AbstractC1330t.i("Invalid C1 command: ", i15, "Cea708Decoder");
                                            z9 = false;
                                            z8 = true;
                                            break;
                                        case 151:
                                            if (this.m.f17792c) {
                                                int c11 = C1532e.c(k9.i(2), k9.i(2), k9.i(2), k9.i(2));
                                                k9.i(2);
                                                C1532e.c(k9.i(2), k9.i(2), k9.i(2), 0);
                                                k9.h();
                                                k9.h();
                                                k9.i(2);
                                                k9.i(2);
                                                int i23 = k9.i(2);
                                                k9.t(8);
                                                C1532e c1532e3 = this.m;
                                                c1532e3.f17801n = c11;
                                                c1532e3.f17800k = i23;
                                            } else {
                                                k9.t(32);
                                            }
                                            z9 = false;
                                            i12 = 3;
                                            z8 = true;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i24 = i15 - 152;
                                            C1532e c1532e4 = c1532eArr[i24];
                                            k9.t(i10);
                                            boolean h11 = k9.h();
                                            k9.t(i10);
                                            int i25 = k9.i(i12);
                                            boolean h12 = k9.h();
                                            int i26 = k9.i(7);
                                            int i27 = k9.i(8);
                                            int i28 = k9.i(4);
                                            int i29 = k9.i(4);
                                            k9.t(i10);
                                            k9.t(6);
                                            k9.t(i10);
                                            int i30 = k9.i(3);
                                            int i31 = k9.i(3);
                                            c1532e4.f17792c = true;
                                            c1532e4.f17793d = h11;
                                            c1532e4.f17794e = i25;
                                            c1532e4.f17795f = h12;
                                            c1532e4.f17796g = i26;
                                            c1532e4.f17797h = i27;
                                            c1532e4.f17798i = i28;
                                            int i32 = i29 + 1;
                                            if (c1532e4.f17799j != i32) {
                                                c1532e4.f17799j = i32;
                                                while (true) {
                                                    ArrayList arrayList = c1532e4.f17790a;
                                                    if (arrayList.size() >= c1532e4.f17799j || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (i30 != 0 && c1532e4.l != i30) {
                                                c1532e4.l = i30;
                                                int i33 = i30 - 1;
                                                int i34 = C1532e.f17781B[i33];
                                                boolean z11 = C1532e.f17780A[i33];
                                                int i35 = C1532e.f17788y[i33];
                                                int i36 = C1532e.f17789z[i33];
                                                int i37 = C1532e.f17787x[i33];
                                                c1532e4.f17801n = i34;
                                                c1532e4.f17800k = i37;
                                            }
                                            if (i31 != 0 && c1532e4.m != i31) {
                                                c1532e4.m = i31;
                                                int i38 = i31 - 1;
                                                int i39 = C1532e.f17783D[i38];
                                                int i40 = C1532e.f17782C[i38];
                                                c1532e4.e(false, false);
                                                c1532e4.f(C1532e.f17785v, C1532e.f17784E[i38]);
                                            }
                                            if (this.f17816q != i24) {
                                                this.f17816q = i24;
                                                this.m = c1532eArr[i24];
                                            }
                                            z9 = false;
                                            i12 = 3;
                                            z8 = true;
                                            break;
                                    }
                                } else {
                                    z9 = false;
                                    z8 = true;
                                    if (i15 <= 255) {
                                        this.m.a((char) (i15 & 255));
                                    } else {
                                        AbstractC1330t.i("Invalid base command: ", i15, "Cea708Decoder");
                                        i9 = 2;
                                        c3 = 7;
                                    }
                                }
                                z10 = z8;
                                i9 = 2;
                                c3 = 7;
                            }
                            z8 = true;
                            c3 = 7;
                        } else {
                            z8 = true;
                            int i41 = k9.i(8);
                            if (i41 <= 31) {
                                c3 = 7;
                                if (i41 > 7) {
                                    if (i41 <= 15) {
                                        k9.t(8);
                                    } else if (i41 <= 23) {
                                        k9.t(16);
                                    } else if (i41 <= 31) {
                                        k9.t(24);
                                    }
                                }
                            } else {
                                c3 = 7;
                                if (i41 <= 127) {
                                    if (i41 == 32) {
                                        this.m.a(' ');
                                    } else if (i41 == 33) {
                                        this.m.a((char) 160);
                                    } else if (i41 == 37) {
                                        this.m.a((char) 8230);
                                    } else if (i41 == 42) {
                                        this.m.a((char) 352);
                                    } else if (i41 == 44) {
                                        this.m.a((char) 338);
                                    } else if (i41 == 63) {
                                        this.m.a((char) 376);
                                    } else if (i41 == 57) {
                                        this.m.a((char) 8482);
                                    } else if (i41 == 58) {
                                        this.m.a((char) 353);
                                    } else if (i41 == 60) {
                                        this.m.a((char) 339);
                                    } else if (i41 != 61) {
                                        switch (i41) {
                                            case 48:
                                                this.m.a((char) 9608);
                                                break;
                                            case 49:
                                                this.m.a((char) 8216);
                                                break;
                                            case 50:
                                                this.m.a((char) 8217);
                                                break;
                                            case 51:
                                                this.m.a((char) 8220);
                                                break;
                                            case 52:
                                                this.m.a((char) 8221);
                                                break;
                                            case 53:
                                                this.m.a((char) 8226);
                                                break;
                                            default:
                                                switch (i41) {
                                                    case 118:
                                                        this.m.a((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.m.a((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.m.a((char) 8541);
                                                        break;
                                                    case 121:
                                                        this.m.a((char) 8542);
                                                        break;
                                                    case 122:
                                                        this.m.a((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.m.a((char) 9488);
                                                        break;
                                                    case 124:
                                                        this.m.a((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.m.a((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.m.a((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.m.a((char) 9484);
                                                        break;
                                                    default:
                                                        AbstractC1330t.i("Invalid G2 character: ", i41, "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.m.a((char) 8480);
                                    }
                                    z10 = true;
                                } else if (i41 > 159) {
                                    i9 = 2;
                                    if (i41 <= 255) {
                                        if (i41 == 160) {
                                            this.m.a((char) 13252);
                                        } else {
                                            AbstractC1330t.i("Invalid G3 character: ", i41, "Cea708Decoder");
                                            this.m.a('_');
                                        }
                                        z10 = true;
                                    } else {
                                        AbstractC1330t.i("Invalid extended command: ", i41, "Cea708Decoder");
                                    }
                                } else if (i41 <= 135) {
                                    k9.t(32);
                                } else if (i41 <= 143) {
                                    k9.t(40);
                                } else if (i41 <= 159) {
                                    i9 = 2;
                                    k9.t(2);
                                    k9.t(k9.i(6) * 8);
                                }
                            }
                            i9 = 2;
                        }
                        i10 = i9;
                    }
                }
            }
        }
        if (z10) {
            this.f17813n = k();
        }
        this.f17815p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List k() {
        C1531d c1531d;
        Layout.Alignment alignment;
        float f9;
        float f10;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < 8; i12++) {
            C1532e[] c1532eArr = this.l;
            C1532e c1532e = c1532eArr[i12];
            if (c1532e.f17792c && (!c1532e.f17790a.isEmpty() || c1532e.f17791b.length() != 0)) {
                C1532e c1532e2 = c1532eArr[i12];
                if (c1532e2.f17793d) {
                    if (c1532e2.f17792c) {
                        ArrayList arrayList2 = c1532e2.f17790a;
                        if (!arrayList2.isEmpty() || c1532e2.f17791b.length() != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                                spannableStringBuilder.append((CharSequence) arrayList2.get(i13));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence) c1532e2.b());
                            int i14 = c1532e2.f17800k;
                            if (i14 != 0) {
                                if (i14 == 1) {
                                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                } else if (i14 == 2) {
                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                } else if (i14 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + c1532e2.f17800k);
                                }
                                Layout.Alignment alignment2 = alignment;
                                if (c1532e2.f17795f) {
                                    f9 = c1532e2.f17797h / 209.0f;
                                    f10 = c1532e2.f17796g / 74.0f;
                                } else {
                                    f9 = c1532e2.f17797h / 99.0f;
                                    f10 = c1532e2.f17796g / 99.0f;
                                }
                                float f11 = (f9 * 0.9f) + 0.05f;
                                float f12 = (f10 * 0.9f) + 0.05f;
                                int i15 = c1532e2.f17798i;
                                i9 = i15 / 3;
                                if (i9 != 0) {
                                    i10 = i15;
                                    i11 = 0;
                                } else if (i9 == 1) {
                                    i10 = i15;
                                    i11 = 1;
                                } else {
                                    i10 = i15;
                                    i11 = 2;
                                }
                                int i16 = i10 % 3;
                                int i17 = i16 != 0 ? 0 : i16 == 1 ? 1 : 2;
                                int i18 = c1532e2.f17801n;
                                c1531d = new C1531d(spannableStringBuilder, alignment2, f12, i11, f11, i17, i18 == C1532e.f17786w, i18, c1532e2.f17794e);
                                if (c1531d != null) {
                                    arrayList.add(c1531d);
                                }
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            Layout.Alignment alignment22 = alignment;
                            if (c1532e2.f17795f) {
                            }
                            float f112 = (f9 * 0.9f) + 0.05f;
                            float f122 = (f10 * 0.9f) + 0.05f;
                            int i152 = c1532e2.f17798i;
                            i9 = i152 / 3;
                            if (i9 != 0) {
                            }
                            int i162 = i10 % 3;
                            if (i162 != 0) {
                            }
                            int i182 = c1532e2.f17801n;
                            c1531d = new C1531d(spannableStringBuilder, alignment22, f122, i11, f112, i17, i182 == C1532e.f17786w, i182, c1532e2.f17794e);
                            if (c1531d != null) {
                            }
                        }
                    }
                    c1531d = null;
                    if (c1531d != null) {
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, C1531d.f17777c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            arrayList3.add(((C1531d) arrayList.get(i19)).f17778a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i9 = 0; i9 < 8; i9++) {
            this.l[i9].d();
        }
    }
}

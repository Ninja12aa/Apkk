package vb;

import com.google.android.gms.location.places.Place;
import com.google.common.base.Ascii;
import hc.q;
import hc.u;
import hc.y;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Vector;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final String f35202a;

    /* renamed from: b, reason: collision with root package name */
    protected final q f35203b;

    /* renamed from: c, reason: collision with root package name */
    protected final c[] f35204c;

    /* renamed from: vb.a$a, reason: collision with other inner class name */
    class C0309a extends e {
        C0309a(q qVar) {
            super(qVar);
        }

        @Override // vb.a.e
        protected void a(g gVar, int i10) {
            if (i10 != 6 && i10 != 11 && i10 != 21 && i10 != 4 && i10 != 9 && i10 != 10 && i10 != 22 && i10 != 23 && i10 != 36 && i10 != 35 && i10 != 8) {
                throw new vb.b("c-general-xpath");
            }
            super.a(gVar, i10);
        }
    }

    public static class b implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public final short f35206a;

        protected b(b bVar) {
            this.f35206a = bVar.f35206a;
        }

        public Object clone() {
            return new b(this);
        }

        public String toString() {
            short s10 = this.f35206a;
            return s10 != 1 ? s10 != 2 ? s10 != 3 ? s10 != 4 ? "???" : "descendant" : "self" : "attribute" : "child";
        }

        public b(short s10) {
            this.f35206a = s10;
        }
    }

    public static class c implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public final f[] f35207a;

        protected c(c cVar) {
            this.f35207a = new f[cVar.f35207a.length];
            int i10 = 0;
            while (true) {
                f[] fVarArr = this.f35207a;
                if (i10 >= fVarArr.length) {
                    return;
                }
                fVarArr[i10] = (f) cVar.f35207a[i10].clone();
                i10++;
            }
        }

        public Object clone() {
            return new c(this);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            int i10 = 0;
            while (true) {
                f[] fVarArr = this.f35207a;
                if (i10 >= fVarArr.length) {
                    return stringBuffer.toString();
                }
                if (i10 > 0 && fVarArr[i10 - 1].f35233a.f35206a != 4 && fVarArr[i10].f35233a.f35206a != 4) {
                    stringBuffer.append('/');
                }
                stringBuffer.append(this.f35207a[i10].toString());
                i10++;
            }
        }

        public c(f[] fVarArr) {
            this.f35207a = fVarArr;
        }
    }

    public static class d implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public final short f35208a;

        /* renamed from: b, reason: collision with root package name */
        public final ic.c f35209b;

        public d(ic.c cVar) {
            ic.c cVar2 = new ic.c();
            this.f35209b = cVar2;
            this.f35208a = (short) 1;
            cVar2.b(cVar);
        }

        public Object clone() {
            return new d(this);
        }

        public String toString() {
            short s10 = this.f35208a;
            if (s10 == 1) {
                if (this.f35209b.f29468a.length() == 0) {
                    return this.f35209b.f29469b;
                }
                if (this.f35209b.f29471d != null) {
                    return this.f35209b.f29468a + ':' + this.f35209b.f29469b;
                }
                return "{" + this.f35209b.f29471d + '}' + this.f35209b.f29468a + ':' + this.f35209b.f29469b;
            }
            if (s10 == 2) {
                return "*";
            }
            if (s10 == 3) {
                return "node()";
            }
            if (s10 != 4) {
                return "???";
            }
            if (this.f35209b.f29468a.length() == 0) {
                return "???:*";
            }
            if (this.f35209b.f29471d != null) {
                return this.f35209b.f29468a + ":*";
            }
            return "{" + this.f35209b.f29471d + '}' + this.f35209b.f29468a + ":*";
        }

        public d(String str, String str2) {
            ic.c cVar = new ic.c();
            this.f35209b = cVar;
            this.f35208a = (short) 4;
            cVar.c(str, null, null, str2);
        }

        public d(d dVar) {
            ic.c cVar = new ic.c();
            this.f35209b = cVar;
            this.f35208a = dVar.f35208a;
            cVar.b(dVar.f35209b);
        }

        public d(short s10) {
            this.f35209b = new ic.c();
            this.f35208a = s10;
        }
    }

    private static class e {

        /* renamed from: b, reason: collision with root package name */
        private static final byte[] f35210b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 4, 1, 5, 1, 1, 4, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SI, 1, Ascii.DLE, 17, Ascii.DC2, 1, 19, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.NAK, 1, Ascii.SYN, 1, Ascii.ETB, 1, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, 1, Ascii.CAN, 1, 1, 1};

        /* renamed from: c, reason: collision with root package name */
        private static final String f35211c = "and".intern();

        /* renamed from: d, reason: collision with root package name */
        private static final String f35212d = "or".intern();

        /* renamed from: e, reason: collision with root package name */
        private static final String f35213e = "mod".intern();

        /* renamed from: f, reason: collision with root package name */
        private static final String f35214f = "div".intern();

        /* renamed from: g, reason: collision with root package name */
        private static final String f35215g = "comment".intern();

        /* renamed from: h, reason: collision with root package name */
        private static final String f35216h = "text".intern();

        /* renamed from: i, reason: collision with root package name */
        private static final String f35217i = "processing-instruction".intern();

        /* renamed from: j, reason: collision with root package name */
        private static final String f35218j = "node".intern();

        /* renamed from: k, reason: collision with root package name */
        private static final String f35219k = "ancestor".intern();

        /* renamed from: l, reason: collision with root package name */
        private static final String f35220l = "ancestor-or-self".intern();

        /* renamed from: m, reason: collision with root package name */
        private static final String f35221m = "attribute".intern();

        /* renamed from: n, reason: collision with root package name */
        private static final String f35222n = "child".intern();

        /* renamed from: o, reason: collision with root package name */
        private static final String f35223o = "descendant".intern();

        /* renamed from: p, reason: collision with root package name */
        private static final String f35224p = "descendant-or-self".intern();

        /* renamed from: q, reason: collision with root package name */
        private static final String f35225q = "following".intern();

        /* renamed from: r, reason: collision with root package name */
        private static final String f35226r = "following-sibling".intern();

        /* renamed from: s, reason: collision with root package name */
        private static final String f35227s = "namespace".intern();

        /* renamed from: t, reason: collision with root package name */
        private static final String f35228t = "parent".intern();

        /* renamed from: u, reason: collision with root package name */
        private static final String f35229u = "preceding".intern();

        /* renamed from: v, reason: collision with root package name */
        private static final String f35230v = "preceding-sibling".intern();

        /* renamed from: w, reason: collision with root package name */
        private static final String f35231w = "self".intern();

        /* renamed from: a, reason: collision with root package name */
        private q f35232a;

        public e(q qVar) {
            this.f35232a = qVar;
        }

        private int d(g gVar, String str, int i10, int i11) {
            char charAt = str.charAt(i11);
            int i12 = 0;
            int i13 = 0;
            while (charAt >= '0' && charAt <= '9') {
                i13 = (i13 * 10) + (charAt - '0');
                i11++;
                if (i11 == i10) {
                    break;
                }
                charAt = str.charAt(i11);
            }
            if (charAt == '.' && (i11 = i11 + 1) < i10) {
                do {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 < '0' || charAt2 > '9') {
                        break;
                    }
                    i12 = (i12 * 10) + (charAt2 - '0');
                    i11++;
                } while (i11 != i10);
                if (i12 != 0) {
                    throw new RuntimeException("find a solution!");
                }
            }
            gVar.a(i13);
            gVar.a(i12);
            return i11;
        }

        protected void a(g gVar, int i10) {
            gVar.a(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:140:0x00fb, code lost:
        
            r6 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x015d, code lost:
        
            if (r6 != vb.a.e.f35219k) goto L122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x015f, code lost:
        
            r6 = 33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:162:0x0161, code lost:
        
            a(r22, r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x01bb, code lost:
        
            if (r16 == false) goto L160;
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x01be, code lost:
        
            a(r22, 8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:165:0x01c3, code lost:
        
            if (r17 != false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x01c5, code lost:
        
            r10 = r10 + 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:168:0x01bd, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:170:0x0167, code lost:
        
            if (r6 != vb.a.e.f35220l) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:171:0x0169, code lost:
        
            r6 = 34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x016e, code lost:
        
            if (r6 != vb.a.e.f35221m) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:174:0x0170, code lost:
        
            r6 = 35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:176:0x0175, code lost:
        
            if (r6 != vb.a.e.f35222n) goto L131;
         */
        /* JADX WARN: Code restructure failed: missing block: B:177:0x0177, code lost:
        
            r6 = 36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:179:0x017c, code lost:
        
            if (r6 != vb.a.e.f35223o) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:180:0x017e, code lost:
        
            r6 = 37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:182:0x0183, code lost:
        
            if (r6 != vb.a.e.f35224p) goto L137;
         */
        /* JADX WARN: Code restructure failed: missing block: B:183:0x0185, code lost:
        
            r6 = 38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:185:0x018a, code lost:
        
            if (r6 != vb.a.e.f35225q) goto L140;
         */
        /* JADX WARN: Code restructure failed: missing block: B:186:0x018c, code lost:
        
            r6 = 39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:188:0x0191, code lost:
        
            if (r6 != vb.a.e.f35226r) goto L143;
         */
        /* JADX WARN: Code restructure failed: missing block: B:189:0x0193, code lost:
        
            a(r22, 40);
         */
        /* JADX WARN: Code restructure failed: missing block: B:191:0x0199, code lost:
        
            if (r6 != vb.a.e.f35227s) goto L146;
         */
        /* JADX WARN: Code restructure failed: missing block: B:192:0x019b, code lost:
        
            r6 = 41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:194:0x01a0, code lost:
        
            if (r6 != vb.a.e.f35228t) goto L149;
         */
        /* JADX WARN: Code restructure failed: missing block: B:195:0x01a2, code lost:
        
            a(r22, 42);
         */
        /* JADX WARN: Code restructure failed: missing block: B:197:0x01a8, code lost:
        
            if (r6 != vb.a.e.f35229u) goto L152;
         */
        /* JADX WARN: Code restructure failed: missing block: B:198:0x01aa, code lost:
        
            r6 = 43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:200:0x01af, code lost:
        
            if (r6 != vb.a.e.f35230v) goto L155;
         */
        /* JADX WARN: Code restructure failed: missing block: B:201:0x01b1, code lost:
        
            r6 = 44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:203:0x01b6, code lost:
        
            if (r6 != vb.a.e.f35231w) goto L322;
         */
        /* JADX WARN: Code restructure failed: missing block: B:204:0x01b8, code lost:
        
            r6 = 45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:206:0x01c9, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x01eb, code lost:
        
            a(r22, r7);
            r6 = r6 + 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x01db, code lost:
        
            a(r22, r8);
            r6 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:356:0x002c, code lost:
        
            return r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0042, code lost:
        
            a(r22, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0045, code lost:
        
            r6 = r6 + 1;
         */
        /* JADX WARN: Removed duplicated region for block: B:130:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:212:0x00d6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:236:0x01ca A[LOOP:3: B:123:0x00c6->B:236:0x01ca, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:237:0x00d4 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b(q qVar, g gVar, String str, int i10, int i11) {
            char c10;
            int i12;
            int c11;
            String a10;
            int i13;
            int i14;
            String str2;
            boolean z10;
            boolean z11;
            int i15;
            int i16;
            int i17;
            boolean z12;
            int i18;
            int i19;
            int i20;
            int i21;
            int i22 = i10;
            while (true) {
                boolean z13 = false;
                while (true) {
                    boolean z14 = true;
                    if (i22 != i11) {
                        char charAt = str.charAt(i22);
                        while (true) {
                            c10 = '\t';
                            if ((charAt == ' ' || charAt == '\n' || charAt == '\t' || charAt == '\r') && (i22 = i22 + 1) != i11) {
                                charAt = str.charAt(i22);
                                z14 = true;
                            }
                        }
                        if (i22 != i11) {
                            switch (charAt >= 128 ? Ascii.EM : f35210b[charAt]) {
                                case 3:
                                    int i23 = i22 + 1;
                                    if (i23 == i11 || str.charAt(i23) != '=') {
                                        return false;
                                    }
                                    i19 = 27;
                                    break;
                                case 4:
                                    int i24 = i22 + 1;
                                    if (i24 == i11) {
                                        return false;
                                    }
                                    char charAt2 = str.charAt(i24);
                                    int i25 = i24;
                                    while (charAt2 != charAt) {
                                        i25++;
                                        if (i25 == i11) {
                                            return false;
                                        }
                                        charAt2 = str.charAt(i25);
                                    }
                                    a(gVar, 46);
                                    gVar.b(qVar.a(str.substring(i24, (i25 - i24) + i24)));
                                    i12 = i25 + 1;
                                    i22 = i12;
                                    z13 = true;
                                case 5:
                                    int i26 = i22 + 1;
                                    if (i26 == i11 || (c11 = c(str, i11, i26)) == i26) {
                                        return false;
                                    }
                                    char charAt3 = c11 < i11 ? str.charAt(c11) : (char) 65535;
                                    String a11 = qVar.a(str.substring(i26, c11));
                                    if (charAt3 != ':') {
                                        i13 = 48;
                                        a10 = a11;
                                        a11 = y.f28836a;
                                        i12 = c11;
                                    } else {
                                        int i27 = c11 + 1;
                                        if (i27 == i11 || (i12 = c(str, i11, i27)) == i27) {
                                            return false;
                                        }
                                        if (i12 < i11) {
                                            str.charAt(i12);
                                        }
                                        a10 = qVar.a(str.substring(i27, i12));
                                        i13 = 48;
                                    }
                                    a(gVar, i13);
                                    gVar.b(a11);
                                    gVar.b(a10);
                                    i22 = i12;
                                    z13 = true;
                                    break;
                                case 6:
                                    a(gVar, 0);
                                    break;
                                case 7:
                                    a(gVar, 1);
                                    i22++;
                                    z13 = true;
                                case 8:
                                    if (z13) {
                                        a(gVar, 20);
                                        z12 = false;
                                    } else {
                                        a(gVar, 9);
                                        z12 = true;
                                    }
                                    i22++;
                                    z13 = z12;
                                case 9:
                                    i18 = 24;
                                    break;
                                case 10:
                                    i18 = 7;
                                    break;
                                case 11:
                                    a(gVar, 25);
                                    break;
                                case 12:
                                    int i28 = i22 + 1;
                                    if (i28 != i11) {
                                        char charAt4 = str.charAt(i28);
                                        if (charAt4 == '.') {
                                            a(gVar, 5);
                                            i28 = i22 + 2;
                                        } else if (charAt4 >= '0' && charAt4 <= '9') {
                                            a(gVar, 47);
                                            i28 = d(gVar, str, i11, i22);
                                        } else if (charAt4 != '/' && charAt4 != '|') {
                                            if (charAt4 != ' ' && charAt4 != '\n' && charAt4 != '\t' && charAt4 != '\r') {
                                                throw new vb.b("c-general-xpath");
                                            }
                                            while (true) {
                                                i22++;
                                                if (i22 != i11) {
                                                    charAt4 = str.charAt(i22);
                                                    if (charAt4 != ' ' && charAt4 != '\n' && charAt4 != '\t') {
                                                        if (charAt4 != '\r') {
                                                        }
                                                    }
                                                }
                                            }
                                            if (i22 != i11 && charAt4 != '|') {
                                                throw new vb.b("c-general-xpath");
                                            }
                                            a(gVar, 4);
                                            z13 = true;
                                        }
                                        i22 = i28;
                                        z13 = true;
                                    }
                                    a(gVar, 4);
                                    i22 = i28;
                                    z13 = true;
                                    break;
                                case 13:
                                    int i29 = i22 + 1;
                                    if (i29 == i11 || str.charAt(i29) != '/') {
                                        a(gVar, 21);
                                        i22 = i29;
                                        break;
                                    } else {
                                        i19 = 22;
                                        break;
                                    }
                                    break;
                                case 14:
                                    a(gVar, 47);
                                    i22 = d(gVar, str, i11, i22);
                                    z13 = true;
                                case 15:
                                    int i30 = i22 + 1;
                                    if (i30 == i11 || str.charAt(i30) != ':') {
                                        return false;
                                    }
                                    i19 = 8;
                                    break;
                                case 16:
                                    i20 = i22 + 1;
                                    i21 = 28;
                                    if (i20 != i11 && str.charAt(i20) == '=') {
                                        i19 = 29;
                                        break;
                                    }
                                    break;
                                case 17:
                                    i18 = 26;
                                    break;
                                case 18:
                                    i20 = i22 + 1;
                                    i21 = 30;
                                    if (i20 != i11 && str.charAt(i20) == '=') {
                                        i19 = 31;
                                        break;
                                    }
                                    break;
                                case 19:
                                    i18 = 6;
                                    break;
                                case 20:
                                case 23:
                                case Place.TYPE_CLOTHING_STORE /* 25 */:
                                    int c12 = c(str, i11, i22);
                                    if (c12 == i22) {
                                        return false;
                                    }
                                    char charAt5 = c12 < i11 ? str.charAt(c12) : (char) 65535;
                                    String a12 = qVar.a(str.substring(i22, c12));
                                    String str3 = y.f28836a;
                                    if (charAt5 == ':') {
                                        int i31 = c12 + 1;
                                        if (i31 == i11) {
                                            return false;
                                        }
                                        char charAt6 = str.charAt(i31);
                                        if (charAt6 == '*') {
                                            int i32 = c12 + 2;
                                            if (i32 < i11) {
                                                charAt6 = str.charAt(i32);
                                            }
                                            charAt5 = charAt6;
                                            i14 = i32;
                                            str2 = str3;
                                            z10 = true;
                                        } else {
                                            if (charAt6 == ':') {
                                                int i33 = c12 + 2;
                                                if (i33 < i11) {
                                                    charAt6 = str.charAt(i33);
                                                }
                                                charAt5 = charAt6;
                                                i14 = i33;
                                                str2 = str3;
                                                z10 = false;
                                                z11 = true;
                                            } else {
                                                int c13 = c(str, i11, i31);
                                                if (c13 == i31) {
                                                    return false;
                                                }
                                                char charAt7 = c13 < i11 ? str.charAt(c13) : (char) 65535;
                                                String a13 = qVar.a(str.substring(i31, c13));
                                                charAt5 = charAt7;
                                                z10 = false;
                                                z11 = false;
                                                str2 = a12;
                                                a12 = a13;
                                                i14 = c13;
                                            }
                                            while (true) {
                                                if (charAt5 != ' ' || charAt5 == '\n' || charAt5 == c10 || charAt5 == '\r') {
                                                    i14++;
                                                    if (i14 == i11) {
                                                        charAt5 = str.charAt(i14);
                                                        c10 = '\t';
                                                    }
                                                }
                                            }
                                            if (!z13) {
                                                if (a12 == f35211c) {
                                                    i15 = 16;
                                                } else if (a12 == f35212d) {
                                                    i15 = 17;
                                                } else if (a12 == f35213e) {
                                                    i15 = 18;
                                                } else {
                                                    if (a12 != f35214f) {
                                                        return false;
                                                    }
                                                    i15 = 19;
                                                }
                                                a(gVar, i15);
                                                if (z10 || z11) {
                                                    return false;
                                                }
                                            } else if (charAt5 == '(' && !z10 && !z11) {
                                                if (a12 != f35215g) {
                                                    if (a12 == f35216h) {
                                                        a(gVar, 13);
                                                    } else if (a12 == f35217i) {
                                                        i17 = 14;
                                                    } else if (a12 == f35218j) {
                                                        i17 = 15;
                                                    } else {
                                                        a(gVar, 32);
                                                        gVar.b(str2);
                                                        gVar.b(a12);
                                                    }
                                                    a(gVar, 0);
                                                    i14++;
                                                    break;
                                                } else {
                                                    i17 = 12;
                                                }
                                                a(gVar, i17);
                                                a(gVar, 0);
                                                i14++;
                                            } else if (!z11 && (charAt5 != ':' || (i16 = i14 + 1) >= i11 || str.charAt(i16) != ':')) {
                                                if (z10) {
                                                    a(gVar, 10);
                                                } else {
                                                    a(gVar, 11);
                                                    gVar.b(str2);
                                                }
                                                gVar.b(a12);
                                                i22 = i14;
                                                z13 = true;
                                            }
                                        }
                                    } else {
                                        i14 = c12;
                                        str2 = str3;
                                        z10 = false;
                                    }
                                    z11 = false;
                                    while (true) {
                                        if (charAt5 != ' ') {
                                        }
                                        i14++;
                                        if (i14 == i11) {
                                        }
                                        charAt5 = str.charAt(i14);
                                        c10 = '\t';
                                    }
                                    if (!z13) {
                                    }
                                    break;
                                case 21:
                                    i18 = 2;
                                    break;
                                case 22:
                                    a(gVar, 3);
                                    i22++;
                                    z13 = true;
                                case 24:
                                    i18 = 23;
                                    break;
                                default:
                                    return false;
                            }
                        }
                    }
                }
            }
        }

        int c(String str, int i10, int i11) {
            char charAt = str.charAt(i11);
            if (charAt < 128) {
                byte b10 = f35210b[charAt];
                if (b10 != 20 && b10 != 23) {
                    return i11;
                }
            } else if (!u.j(charAt)) {
                return i11;
            }
            while (true) {
                i11++;
                if (i11 < i10) {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 < 128) {
                        byte b11 = f35210b[charAt2];
                        if (b11 != 20 && b11 != 14 && b11 != 12 && b11 != 11 && b11 != 23) {
                            break;
                        }
                    } else if (!u.i(charAt2)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            return i11;
        }
    }

    public static class f implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public final b f35233a;

        /* renamed from: b, reason: collision with root package name */
        public final d f35234b;

        public f(b bVar, d dVar) {
            this.f35233a = bVar;
            this.f35234b = dVar;
        }

        public Object clone() {
            return new f(this);
        }

        public String toString() {
            short s10 = this.f35233a.f35206a;
            if (s10 == 3) {
                return ".";
            }
            if (s10 == 2) {
                return "@" + this.f35234b.toString();
            }
            if (s10 == 1) {
                return this.f35234b.toString();
            }
            if (s10 == 4) {
                return "//";
            }
            return "??? (" + ((int) this.f35233a.f35206a) + PolyshapeWriter.KEY_ARG_END;
        }

        protected f(f fVar) {
            this.f35233a = (b) fVar.f35233a.clone();
            this.f35234b = (d) fVar.f35234b.clone();
        }
    }

    private static final class g {

        /* renamed from: g, reason: collision with root package name */
        private static final String[] f35235g = {"EXPRTOKEN_OPEN_PAREN", "EXPRTOKEN_CLOSE_PAREN", "EXPRTOKEN_OPEN_BRACKET", "EXPRTOKEN_CLOSE_BRACKET", "EXPRTOKEN_PERIOD", "EXPRTOKEN_DOUBLE_PERIOD", "EXPRTOKEN_ATSIGN", "EXPRTOKEN_COMMA", "EXPRTOKEN_DOUBLE_COLON", "EXPRTOKEN_NAMETEST_ANY", "EXPRTOKEN_NAMETEST_NAMESPACE", "EXPRTOKEN_NAMETEST_QNAME", "EXPRTOKEN_NODETYPE_COMMENT", "EXPRTOKEN_NODETYPE_TEXT", "EXPRTOKEN_NODETYPE_PI", "EXPRTOKEN_NODETYPE_NODE", "EXPRTOKEN_OPERATOR_AND", "EXPRTOKEN_OPERATOR_OR", "EXPRTOKEN_OPERATOR_MOD", "EXPRTOKEN_OPERATOR_DIV", "EXPRTOKEN_OPERATOR_MULT", "EXPRTOKEN_OPERATOR_SLASH", "EXPRTOKEN_OPERATOR_DOUBLE_SLASH", "EXPRTOKEN_OPERATOR_UNION", "EXPRTOKEN_OPERATOR_PLUS", "EXPRTOKEN_OPERATOR_MINUS", "EXPRTOKEN_OPERATOR_EQUAL", "EXPRTOKEN_OPERATOR_NOT_EQUAL", "EXPRTOKEN_OPERATOR_LESS", "EXPRTOKEN_OPERATOR_LESS_EQUAL", "EXPRTOKEN_OPERATOR_GREATER", "EXPRTOKEN_OPERATOR_GREATER_EQUAL", "EXPRTOKEN_FUNCTION_NAME", "EXPRTOKEN_AXISNAME_ANCESTOR", "EXPRTOKEN_AXISNAME_ANCESTOR_OR_SELF", "EXPRTOKEN_AXISNAME_ATTRIBUTE", "EXPRTOKEN_AXISNAME_CHILD", "EXPRTOKEN_AXISNAME_DESCENDANT", "EXPRTOKEN_AXISNAME_DESCENDANT_OR_SELF", "EXPRTOKEN_AXISNAME_FOLLOWING", "EXPRTOKEN_AXISNAME_FOLLOWING_SIBLING", "EXPRTOKEN_AXISNAME_NAMESPACE", "EXPRTOKEN_AXISNAME_PARENT", "EXPRTOKEN_AXISNAME_PRECEDING", "EXPRTOKEN_AXISNAME_PRECEDING_SIBLING", "EXPRTOKEN_AXISNAME_SELF", "EXPRTOKEN_LITERAL", "EXPRTOKEN_NUMBER", "EXPRTOKEN_VARIABLE_REFERENCE"};

        /* renamed from: c, reason: collision with root package name */
        private q f35238c;

        /* renamed from: f, reason: collision with root package name */
        private int f35241f;

        /* renamed from: a, reason: collision with root package name */
        private int[] f35236a = new int[256];

        /* renamed from: b, reason: collision with root package name */
        private int f35237b = 0;

        /* renamed from: d, reason: collision with root package name */
        private Hashtable f35239d = new Hashtable();

        /* renamed from: e, reason: collision with root package name */
        private Hashtable f35240e = new Hashtable();

        public g(q qVar) {
            this.f35238c = qVar;
            String[] strArr = {"ancestor", "ancestor-or-self", "attribute", "child", "descendant", "descendant-or-self", "following", "following-sibling", "namespace", "parent", "preceding", "preceding-sibling", "self"};
            for (int i10 = 0; i10 < 13; i10++) {
                this.f35239d.put(this.f35238c.a(strArr[i10]), new Integer(i10));
            }
            this.f35240e.put(new Integer(0), "EXPRTOKEN_OPEN_PAREN");
            this.f35240e.put(new Integer(1), "EXPRTOKEN_CLOSE_PAREN");
            this.f35240e.put(new Integer(2), "EXPRTOKEN_OPEN_BRACKET");
            this.f35240e.put(new Integer(3), "EXPRTOKEN_CLOSE_BRACKET");
            this.f35240e.put(new Integer(4), "EXPRTOKEN_PERIOD");
            this.f35240e.put(new Integer(5), "EXPRTOKEN_DOUBLE_PERIOD");
            this.f35240e.put(new Integer(6), "EXPRTOKEN_ATSIGN");
            this.f35240e.put(new Integer(7), "EXPRTOKEN_COMMA");
            this.f35240e.put(new Integer(8), "EXPRTOKEN_DOUBLE_COLON");
            this.f35240e.put(new Integer(9), "EXPRTOKEN_NAMETEST_ANY");
            this.f35240e.put(new Integer(10), "EXPRTOKEN_NAMETEST_NAMESPACE");
            this.f35240e.put(new Integer(11), "EXPRTOKEN_NAMETEST_QNAME");
            this.f35240e.put(new Integer(12), "EXPRTOKEN_NODETYPE_COMMENT");
            this.f35240e.put(new Integer(13), "EXPRTOKEN_NODETYPE_TEXT");
            this.f35240e.put(new Integer(14), "EXPRTOKEN_NODETYPE_PI");
            this.f35240e.put(new Integer(15), "EXPRTOKEN_NODETYPE_NODE");
            this.f35240e.put(new Integer(16), "EXPRTOKEN_OPERATOR_AND");
            this.f35240e.put(new Integer(17), "EXPRTOKEN_OPERATOR_OR");
            this.f35240e.put(new Integer(18), "EXPRTOKEN_OPERATOR_MOD");
            this.f35240e.put(new Integer(19), "EXPRTOKEN_OPERATOR_DIV");
            this.f35240e.put(new Integer(20), "EXPRTOKEN_OPERATOR_MULT");
            this.f35240e.put(new Integer(21), "EXPRTOKEN_OPERATOR_SLASH");
            this.f35240e.put(new Integer(22), "EXPRTOKEN_OPERATOR_DOUBLE_SLASH");
            this.f35240e.put(new Integer(23), "EXPRTOKEN_OPERATOR_UNION");
            this.f35240e.put(new Integer(24), "EXPRTOKEN_OPERATOR_PLUS");
            this.f35240e.put(new Integer(25), "EXPRTOKEN_OPERATOR_MINUS");
            this.f35240e.put(new Integer(26), "EXPRTOKEN_OPERATOR_EQUAL");
            this.f35240e.put(new Integer(27), "EXPRTOKEN_OPERATOR_NOT_EQUAL");
            this.f35240e.put(new Integer(28), "EXPRTOKEN_OPERATOR_LESS");
            this.f35240e.put(new Integer(29), "EXPRTOKEN_OPERATOR_LESS_EQUAL");
            this.f35240e.put(new Integer(30), "EXPRTOKEN_OPERATOR_GREATER");
            this.f35240e.put(new Integer(31), "EXPRTOKEN_OPERATOR_GREATER_EQUAL");
            this.f35240e.put(new Integer(32), "EXPRTOKEN_FUNCTION_NAME");
            this.f35240e.put(new Integer(33), "EXPRTOKEN_AXISNAME_ANCESTOR");
            this.f35240e.put(new Integer(34), "EXPRTOKEN_AXISNAME_ANCESTOR_OR_SELF");
            this.f35240e.put(new Integer(35), "EXPRTOKEN_AXISNAME_ATTRIBUTE");
            this.f35240e.put(new Integer(36), "EXPRTOKEN_AXISNAME_CHILD");
            this.f35240e.put(new Integer(37), "EXPRTOKEN_AXISNAME_DESCENDANT");
            this.f35240e.put(new Integer(38), "EXPRTOKEN_AXISNAME_DESCENDANT_OR_SELF");
            this.f35240e.put(new Integer(39), "EXPRTOKEN_AXISNAME_FOLLOWING");
            this.f35240e.put(new Integer(40), "EXPRTOKEN_AXISNAME_FOLLOWING_SIBLING");
            this.f35240e.put(new Integer(41), "EXPRTOKEN_AXISNAME_NAMESPACE");
            this.f35240e.put(new Integer(42), "EXPRTOKEN_AXISNAME_PARENT");
            this.f35240e.put(new Integer(43), "EXPRTOKEN_AXISNAME_PRECEDING");
            this.f35240e.put(new Integer(44), "EXPRTOKEN_AXISNAME_PRECEDING_SIBLING");
            this.f35240e.put(new Integer(45), "EXPRTOKEN_AXISNAME_SELF");
            this.f35240e.put(new Integer(46), "EXPRTOKEN_LITERAL");
            this.f35240e.put(new Integer(47), "EXPRTOKEN_NUMBER");
            this.f35240e.put(new Integer(48), "EXPRTOKEN_VARIABLE_REFERENCE");
        }

        public void a(int i10) {
            try {
                this.f35236a[this.f35237b] = i10;
            } catch (ArrayIndexOutOfBoundsException unused) {
                int[] iArr = this.f35236a;
                int i11 = this.f35237b;
                int[] iArr2 = new int[i11 << 1];
                this.f35236a = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                this.f35236a[this.f35237b] = i10;
            }
            this.f35237b++;
        }

        public void b(String str) {
            Integer num = (Integer) this.f35240e.get(str);
            if (num == null) {
                num = new Integer(this.f35240e.size());
                this.f35240e.put(num, str);
            }
            a(num.intValue());
        }

        public String c(int i10) {
            return (String) this.f35240e.get(new Integer(i10));
        }

        public boolean d() {
            return this.f35241f < this.f35237b;
        }

        public int e() {
            int i10 = this.f35241f;
            if (i10 == this.f35237b) {
                throw new vb.b("c-general-xpath");
            }
            int[] iArr = this.f35236a;
            this.f35241f = i10 + 1;
            return iArr[i10];
        }

        public String f() {
            String c10 = c(e());
            if (c10 != null) {
                return c10;
            }
            throw new vb.b("c-general-xpath");
        }

        public int g() {
            int i10 = this.f35241f;
            if (i10 != this.f35237b) {
                return this.f35236a[i10];
            }
            throw new vb.b("c-general-xpath");
        }
    }

    public a(String str, q qVar, ic.b bVar) {
        this.f35202a = str;
        this.f35203b = qVar;
        this.f35204c = d(bVar);
    }

    private c a(Vector vector) {
        int size = vector.size();
        b(size != 0);
        f[] fVarArr = new f[size];
        vector.copyInto(fVarArr);
        vector.removeAllElements();
        return new c(fVarArr);
    }

    private static void b(boolean z10) {
        if (!z10) {
            throw new vb.b("c-general-xpath");
        }
    }

    private c[] d(ic.b bVar) {
        f fVar;
        g gVar = new g(this.f35203b);
        if (!new C0309a(this.f35203b).b(this.f35203b, gVar, this.f35202a, 0, this.f35202a.length())) {
            throw new vb.b("c-general-xpath");
        }
        Vector vector = new Vector();
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean z10 = true;
            while (gVar.d()) {
                int e10 = gVar.e();
                boolean z11 = false;
                if (e10 != 4) {
                    if (e10 == 6) {
                        b(z10);
                        fVar = new f(new b((short) 2), e(gVar.e(), gVar, bVar));
                    } else if (e10 == 35) {
                        b(z10);
                        if (gVar.e() != 8) {
                            throw new vb.b("c-general-xpath");
                        }
                        fVar = new f(new b((short) 2), e(gVar.e(), gVar, bVar));
                    } else if (e10 != 36) {
                        switch (e10) {
                            case 8:
                                throw new vb.b("c-general-xpath");
                            case 9:
                            case 10:
                            case 11:
                                b(z10);
                                fVar = new f(new b((short) 1), e(e10, gVar, bVar));
                                break;
                            default:
                                switch (e10) {
                                    case 21:
                                        b(!z10);
                                        break;
                                    case 22:
                                        throw new vb.b("c-general-xpath");
                                    case 23:
                                        b(!z10);
                                        arrayList.add(a(vector));
                                        break;
                                    default:
                                        throw new InternalError();
                                }
                        }
                    } else {
                        b(z10);
                        if (gVar.e() != 8) {
                            throw new vb.b("c-general-xpath");
                        }
                        fVar = new f(new b((short) 1), e(gVar.e(), gVar, bVar));
                    }
                    vector.addElement(fVar);
                } else {
                    b(z10);
                    if (vector.size() == 0) {
                        vector.addElement(new f(new b((short) 3), new d((short) 3)));
                        if (gVar.d() && gVar.g() == 22) {
                            gVar.e();
                            vector.addElement(new f(new b((short) 4), new d((short) 3)));
                            z11 = true;
                        }
                        z10 = z11;
                    }
                }
                z10 = false;
            }
            b(!z10);
            arrayList.add(a(vector));
            return (c[]) arrayList.toArray(new c[arrayList.size()]);
        }
    }

    private d e(int i10, g gVar, ic.b bVar) {
        String str;
        switch (i10) {
            case 9:
                return new d((short) 2);
            case 10:
            case 11:
                String f10 = gVar.f();
                String e10 = (bVar == null || f10 == y.f28836a) ? null : bVar.e(f10);
                String str2 = y.f28836a;
                if (f10 != str2 && bVar != null && e10 == null) {
                    throw new vb.b("c-general-xpath-ns");
                }
                if (i10 == 10) {
                    return new d(f10, e10);
                }
                String f11 = gVar.f();
                if (f10 != str2) {
                    str = this.f35203b.a(f10 + ':' + f11);
                } else {
                    str = f11;
                }
                return new d(new ic.c(f10, f11, str, e10));
            default:
                throw new vb.b("c-general-xpath");
        }
    }

    public c[] c() {
        c[] cVarArr = new c[this.f35204c.length];
        int i10 = 0;
        while (true) {
            c[] cVarArr2 = this.f35204c;
            if (i10 >= cVarArr2.length) {
                return cVarArr;
            }
            cVarArr[i10] = (c) cVarArr2[i10].clone();
            i10++;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f35204c.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append('|');
            }
            stringBuffer.append(this.f35204c[i10].toString());
        }
        return stringBuffer.toString();
    }
}

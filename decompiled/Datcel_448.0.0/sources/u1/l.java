package u1;

import B2.v;
import C0.C0010c;
import a1.B;
import a1.C;
import a1.D;
import a1.G;
import a1.I;
import a1.J;
import a1.u;
import a1.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p1.C1055a;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import z0.C1550a;

/* loaded from: classes.dex */
public final class l implements a1.q, C {

    /* renamed from: A, reason: collision with root package name */
    public k[] f16406A;

    /* renamed from: B, reason: collision with root package name */
    public long[][] f16407B;

    /* renamed from: C, reason: collision with root package name */
    public int f16408C;

    /* renamed from: D, reason: collision with root package name */
    public long f16409D;

    /* renamed from: E, reason: collision with root package name */
    public int f16410E;

    /* renamed from: F, reason: collision with root package name */
    public C1055a f16411F;

    /* renamed from: a, reason: collision with root package name */
    public final x1.j f16412a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16413b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f16414c;

    /* renamed from: d, reason: collision with root package name */
    public final C1521p f16415d;

    /* renamed from: e, reason: collision with root package name */
    public final C1521p f16416e;

    /* renamed from: f, reason: collision with root package name */
    public final C1521p f16417f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f16418g;

    /* renamed from: h, reason: collision with root package name */
    public final n f16419h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f16420i;

    /* renamed from: j, reason: collision with root package name */
    public i0 f16421j;

    /* renamed from: k, reason: collision with root package name */
    public int f16422k;
    public int l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public int f16423n;

    /* renamed from: o, reason: collision with root package name */
    public C1521p f16424o;

    /* renamed from: p, reason: collision with root package name */
    public int f16425p;

    /* renamed from: q, reason: collision with root package name */
    public int f16426q;

    /* renamed from: r, reason: collision with root package name */
    public int f16427r;

    /* renamed from: s, reason: collision with root package name */
    public int f16428s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16429t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16430u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16431v;

    /* renamed from: w, reason: collision with root package name */
    public long f16432w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16433x;

    /* renamed from: y, reason: collision with root package name */
    public long f16434y;

    /* renamed from: z, reason: collision with root package name */
    public a1.s f16435z;

    public l(x1.j jVar, int i9) {
        this.f16412a = jVar;
        this.f16413b = i9;
        C1448I c1448i = AbstractC1451L.f17499b;
        this.f16421j = i0.f17552e;
        this.f16422k = (i9 & 4) != 0 ? 3 : 0;
        this.f16419h = new n();
        this.f16420i = new ArrayList();
        this.f16417f = new C1521p(16);
        this.f16418g = new ArrayDeque();
        this.f16414c = new C1521p(z0.o.f17962a);
        this.f16415d = new C1521p(6);
        this.f16416e = new C1521p();
        this.f16425p = -1;
        this.f16435z = a1.s.f8383k;
        this.f16406A = new k[0];
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f16418g.clear();
        this.f16423n = 0;
        this.f16425p = -1;
        this.f16426q = 0;
        this.f16427r = 0;
        this.f16428s = 0;
        this.f16429t = false;
        if (j9 == 0) {
            if (this.f16422k != 3) {
                this.f16422k = 0;
                this.f16423n = 0;
                return;
            } else {
                n nVar = this.f16419h;
                nVar.f16440a.clear();
                nVar.f16441b = 0;
                this.f16420i.clear();
                return;
            }
        }
        for (k kVar : this.f16406A) {
            s sVar = kVar.f16402b;
            int e9 = AbstractC1527v.e(sVar.f16480f, j10, false);
            while (true) {
                if (e9 < 0) {
                    e9 = -1;
                    break;
                } else if ((sVar.f16481g[e9] & 1) != 0) {
                    break;
                } else {
                    e9--;
                }
            }
            if (e9 == -1) {
                e9 = sVar.a(j10);
            }
            kVar.f16405e = e9;
            J j11 = kVar.f16404d;
            if (j11 != null) {
                j11.f8272b = false;
                j11.f8273c = 0;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x001c, code lost:
    
        if (r11 == r10) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x047d, code lost:
    
        r5 = r4;
        r3 = r43.m - r43.f16423n;
        r6 = r44.C() + r3;
        r9 = r43.f16424o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x048c, code lost:
    
        if (r9 == null) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x048e, code lost:
    
        r44.readFully(r9.f17717a, r43.f16423n, (int) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x049b, code lost:
    
        if (r43.l != 1718909296) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x049d, code lost:
    
        r43.f16430u = true;
        r9.J(8);
        r3 = r9.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x04af, code lost:
    
        if (r3 == 1751476579) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x04b1, code lost:
    
        if (r3 == 1903435808) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x04b3, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x04b8, code lost:
    
        if (r3 == 0) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x04bb, code lost:
    
        r9.K(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x04c3, code lost:
    
        if (r9.a() <= 0) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x04c5, code lost:
    
        r3 = r9.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x04c9, code lost:
    
        if (r3 == 1751476579) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x04cb, code lost:
    
        if (r3 == 1903435808) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x04cd, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x04d2, code lost:
    
        if (r3 == 0) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04cf, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x04d1, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04d5, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04d6, code lost:
    
        r43.f16410E = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0508, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0512, code lost:
    
        m(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0517, code lost:
    
        if (r43.f16431v == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0519, code lost:
    
        r43.f16433x = true;
        r45.f8384a = r43.f16432w;
        r43.f16431v = false;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0524, code lost:
    
        if (r3 == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0529, code lost:
    
        if (r43.f16422k == 2) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x052b, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x052e, code lost:
    
        if (r3 == false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0530, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x052d, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04b5, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04b7, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x04dd, code lost:
    
        if (r12.isEmpty() != false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04df, code lost:
    
        ((z0.c) r12.peek()).f17906d.add(new z0.d(r43.l, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x04f4, code lost:
    
        if (r43.f16430u != false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x04fb, code lost:
    
        if (r43.l != 1835295092) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04fd, code lost:
    
        r43.f16410E = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0502, code lost:
    
        if (r3 >= 262144) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0504, code lost:
    
        r44.p((int) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x050a, code lost:
    
        r45.f8384a = r44.C() + r3;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0020, code lost:
    
        if (r11 == r9) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0022, code lost:
    
        if (r11 != r4) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0024, code lost:
    
        r3 = r43.f16420i;
        r11 = r43.f16419h;
        r12 = r11.f16441b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x002a, code lost:
    
        if (r12 == 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x002c, code lost:
    
        if (r12 == r10) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x002e, code lost:
    
        r15 = r11.f16440a;
        r5 = 2817;
        r25 = 8;
        r8 = 2820;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x003a, code lost:
    
        if (r12 == r9) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x003c, code lost:
    
        if (r12 != r4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x003e, code lost:
    
        r16 = r44.C();
        r11 = (int) ((r44.g() - r44.C()) - r11.f16442c);
        r12 = new y0.C1521p(r11);
        r44.readFully(r12.f17717a, r6, r11);
        r0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0061, code lost:
    
        if (r0 >= r15.size()) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0063, code lost:
    
        r9 = (u1.m) r15.get(r0);
        r18 = r15;
        r12.J((int) (r9.f16436a - r16));
        r12.K(r7);
        r11 = r12.m();
        r14 = java.nio.charset.StandardCharsets.UTF_8;
        r15 = r12.v(r11, r14);
        r30 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0086, code lost:
    
        switch(r15.hashCode()) {
            case -1711564334: goto L39;
            case -1332107749: goto L35;
            case -1251387154: goto L31;
            case -830665521: goto L27;
            case 1760745220: goto L23;
            default: goto L22;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0089, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x00c2, code lost:
    
        switch(r7) {
            case 0: goto L50;
            case 1: goto L49;
            case 2: goto L48;
            case 3: goto L47;
            case 4: goto L46;
            default: goto L401;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00cd, code lost:
    
        r7 = 2817;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00d7, code lost:
    
        r9 = r9.f16437b - (r11 + 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00dc, code lost:
    
        if (r7 == 2192) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00de, code lost:
    
        if (r7 == 2816) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00e0, code lost:
    
        if (r7 == 2817) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00e4, code lost:
    
        if (r7 == 2819) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x00e6, code lost:
    
        if (r7 != 2820) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x00ee, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0163, code lost:
    
        r0 = r0 + 1;
        r15 = r18;
        r7 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x00f2, code lost:
    
        r7 = new java.util.ArrayList();
        r9 = u1.n.f16439e.s(r12.v(r9, r14));
        r11 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0106, code lost:
    
        if (r11 >= r9.size()) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0108, code lost:
    
        r14 = u1.n.f16438d.s((java.lang.CharSequence) r9.get(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0118, code lost:
    
        if (r14.size() != r4) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x011a, code lost:
    
        r7.add(new p1.C1056b(1 << (java.lang.Integer.parseInt((java.lang.String) r14.get(2)) - 1), java.lang.Long.parseLong((java.lang.String) r14.get(r6)), java.lang.Long.parseLong((java.lang.String) r14.get(1))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x014a, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x014d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0153, code lost:
    
        throw v0.C1342E.a(r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0159, code lost:
    
        throw v0.C1342E.a(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x015a, code lost:
    
        r3.add(new p1.C1057c(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x00cf, code lost:
    
        r7 = 2820;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x00d1, code lost:
    
        r7 = 2816;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x00d3, code lost:
    
        r7 = 2819;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x00d6, code lost:
    
        r7 = 2192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x00cc, code lost:
    
        throw v0.C1342E.a(null, "Invalid SEF name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0091, code lost:
    
        if (r15.equals("Super_SlowMotion_BGM") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0094, code lost:
    
        r7 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x009d, code lost:
    
        if (r15.equals("Super_SlowMotion_Deflickering_On") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x00a0, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x00a8, code lost:
    
        if (r15.equals("Super_SlowMotion_Data") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x00ab, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x00b3, code lost:
    
        if (r15.equals("Super_SlowMotion_Edit_Data") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x00b6, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x00be, code lost:
    
        if (r15.equals("SlowMotion_Data") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x00c1, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x016b, code lost:
    
        r45.f8384a = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x016f, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0260, code lost:
    
        if (r45.f8384a != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0262, code lost:
    
        r43.f16422k = 0;
        r43.f16423n = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0267, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:?, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0177, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0178, code lost:
    
        r18 = r15;
        r14 = r44.g();
        r3 = r11.f16442c - 20;
        r7 = new y0.C1521p(r3);
        r44.readFully(r7.f17717a, r6, r3);
        r0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x018f, code lost:
    
        if (r0 >= (r3 / 12)) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0191, code lost:
    
        r7.K(2);
        r12 = r7.f17717a;
        r9 = r7.f17718b;
        r6 = r9 + 1;
        r7.f17718b = r6;
        r4 = r12[r9] & org.apache.tika.fork.ForkServer.ERROR;
        r7.f17718b = r9 + 2;
        r4 = (short) (r4 | ((r12[r6] & org.apache.tika.fork.ForkServer.ERROR) << 8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x01b1, code lost:
    
        if (r4 == 2192) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x01b3, code lost:
    
        if (r4 == 2816) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x01b5, code lost:
    
        if (r4 == r5) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x01b9, code lost:
    
        if (r4 == 2819) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x01bb, code lost:
    
        if (r4 == r8) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x01bd, code lost:
    
        r7.K(r25);
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x01e3, code lost:
    
        r0 = r0 + 1;
        r18 = r4;
        r5 = 2817;
        r8 = 2820;
        r25 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x01c9, code lost:
    
        r4 = r18;
        r4.add(new u1.m(r7.m(), (r14 - r11.f16442c) - r7.m()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x01f0, code lost:
    
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x01f6, code lost:
    
        if (r4.isEmpty() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x01f8, code lost:
    
        r45.f8384a = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x01ff, code lost:
    
        r11.f16441b = 3;
        r45.f8384a = ((u1.m) r4.get(0)).f16436a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x020f, code lost:
    
        r4 = new y0.C1521p(8);
        r44.readFully(r4.f17717a, r6, 8);
        r11.f16442c = r4.m() + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x022a, code lost:
    
        if (r4.k() == 1397048916) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x022c, code lost:
    
        r45.f8384a = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0232, code lost:
    
        r45.f8384a = r44.C() - (r11.f16442c - 12);
        r11.f16441b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0243, code lost:
    
        r3 = r44.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0249, code lost:
    
        if (r3 == (-1)) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x024d, code lost:
    
        if (r3 >= 8) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0250, code lost:
    
        r3 = r3 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0255, code lost:
    
        r45.f8384a = r3;
        r15 = 1;
        r11.f16441b = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0253, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0270, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0271, code lost:
    
        r30 = r7;
        r4 = r44.C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x027a, code lost:
    
        if (r43.f16425p != (-1)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x027c, code lost:
    
        r8 = -1;
        r9 = -1;
        r10 = true;
        r11 = true;
        r12 = 0;
        r13 = Long.MAX_VALUE;
        r16 = Long.MAX_VALUE;
        r32 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0295, code lost:
    
        r6 = r43.f16406A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0298, code lost:
    
        if (r12 >= r6.length) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x029a, code lost:
    
        r6 = r6[r12];
        r7 = r6.f16405e;
        r6 = r6.f16402b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x02a2, code lost:
    
        if (r7 != r6.f16476b) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x02db, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x02a7, code lost:
    
        r37 = r6.f16477c[r7];
        r3 = r43.f16407B;
        r6 = y0.AbstractC1527v.f17731a;
        r6 = r3[r12][r7];
        r37 = r37 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x02b9, code lost:
    
        if (r37 < 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x02bd, code lost:
    
        if (r37 < 262144) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x02c0, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x02c3, code lost:
    
        if (r3 != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x02c5, code lost:
    
        if (r11 != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x02cd, code lost:
    
        r11 = r3;
        r16 = r6;
        r9 = r12;
        r32 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x02d5, code lost:
    
        if (r6 >= r13) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x02d7, code lost:
    
        r10 = r3;
        r13 = r6;
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x02c7, code lost:
    
        if (r3 != r11) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x02cb, code lost:
    
        if (r37 >= r32) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x02c2, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x02e0, code lost:
    
        if (r13 == Long.MAX_VALUE) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x02e2, code lost:
    
        if (r10 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x02ea, code lost:
    
        if (r16 >= (r13 + 10485760)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x02ed, code lost:
    
        r43.f16425p = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x02f0, code lost:
    
        if (r8 != (-1)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x072f, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x02ec, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x02f6, code lost:
    
        r3 = r43.f16406A[r43.f16425p];
        r6 = r3.f16403c;
        r14 = r3.f16405e;
        r7 = r3.f16402b;
        r9 = r7.f16477c[r14] + r43.f16434y;
        r8 = r7.f16478d;
        r11 = r8[r14];
        r4 = (r9 - r4) + r43.f16426q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0317, code lost:
    
        if (r4 < 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x031b, code lost:
    
        if (r4 < 262144) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0321, code lost:
    
        r2 = r3.f16401a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0326, code lost:
    
        if (r2.f16451h != 1) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0328, code lost:
    
        r4 = r4 + 8;
        r11 = r11 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x032c, code lost:
    
        r44.p((int) r4);
        r4 = r2.f16450g;
        r5 = java.util.Objects.equals(r4.f16970n, "video/avc");
        r9 = r4.f16970n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x033c, code lost:
    
        if (r5 == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0340, code lost:
    
        if ((r15 & 32) == 0) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0343, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0353, code lost:
    
        r43.f16429t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0355, code lost:
    
        r2 = r2.f16454k;
        r5 = r3.f16404d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0359, code lost:
    
        if (r2 == 0) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x035b, code lost:
    
        r9 = r43.f16415d;
        r10 = r9.f17717a;
        r10[0] = 0;
        r10[r15] = 0;
        r10[2] = 0;
        r12 = 4 - r2;
        r11 = r11 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x036e, code lost:
    
        if (r43.f16427r >= r11) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0370, code lost:
    
        r13 = r43.f16428s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0372, code lost:
    
        if (r13 != 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0376, code lost:
    
        if (r43.f16429t != false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0378, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0384, code lost:
    
        if ((z0.o.d(r4) + r2) > (r8[r14] - r43.f16426q)) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0386, code lost:
    
        r2 = z0.o.d(r4);
        r13 = r16 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0392, code lost:
    
        r44.readFully(r10, r12, r13);
        r43.f16426q += r13;
        r9.J(0);
        r15 = r9.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x03a2, code lost:
    
        if (r15 < 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03a4, code lost:
    
        r43.f16428s = r15 - r2;
        r15 = r43.f16414c;
        r15.J(0);
        r17 = r8;
        r8 = r30;
        r6.d(r15, r8, 0);
        r43.f16427r += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03b8, code lost:
    
        if (r2 <= 0) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03ba, code lost:
    
        r6.d(r9, r2, 0);
        r43.f16427r += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03c6, code lost:
    
        if (z0.o.c(r10, r2, r4) == false) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03c8, code lost:
    
        r43.f16429t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x03cb, code lost:
    
        r2 = r16;
        r8 = r17;
        r30 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x03d9, code lost:
    
        throw v0.C1342E.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x038f, code lost:
    
        r13 = r16;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x038d, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x03da, code lost:
    
        r16 = r2;
        r17 = r8;
        r8 = r6.a(r44, r13, false);
        r43.f16426q += r8;
        r43.f16427r += r8;
        r43.f16428s -= r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x03f3, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0434, code lost:
    
        r8 = r7.f16480f[r14];
        r0 = r7.f16481g[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x043e, code lost:
    
        if (r43.f16429t != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0440, code lost:
    
        r0 = r0 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0443, code lost:
    
        if (r5 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0445, code lost:
    
        r5.b(r6, r8, r0, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0457, code lost:
    
        if ((r14 + 1) != r7.f16476b) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0459, code lost:
    
        r5.a(r6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0467, code lost:
    
        r3.f16405e++;
        r43.f16425p = -1;
        r43.f16426q = 0;
        r43.f16427r = 0;
        r43.f16428s = 0;
        r43.f16429t = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0479, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x045e, code lost:
    
        r6.b(r8, r0, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x03fb, code lost:
    
        if ("audio/ac4".equals(r9) == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x03ff, code lost:
    
        if (r43.f16427r != 0) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0401, code lost:
    
        a1.AbstractC0350b.i(r11, r14);
        r8 = 7;
        r6.d(r14, 7, 0);
        r43.f16427r += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0412, code lost:
    
        r11 = r11 + r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0419, code lost:
    
        r2 = r43.f16427r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x041b, code lost:
    
        if (r2 >= r11) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x041d, code lost:
    
        r2 = r6.a(r44, r11 - r2, false);
        r43.f16426q += r2;
        r43.f16427r += r2;
        r43.f16428s -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0411, code lost:
    
        r8 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0414, code lost:
    
        if (r5 == null) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0416, code lost:
    
        r5.c(r44);
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0351, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x034b, code lost:
    
        if (java.util.Objects.equals(r9, "video/hevc") == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x034f, code lost:
    
        if ((r15 & 128) == 0) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x047a, code lost:
    
        r45.f8384a = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x047c, code lost:
    
        return 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0730 A[LOOP:1: B:3:0x000b->B:20:0x0730, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x072f A[SYNTHETIC] */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(a1.r rVar, u uVar) {
        int i9;
        z0.c cVar;
        boolean z8;
        int i10;
        boolean z9;
        int i11 = 3;
        while (true) {
            int i12 = 0;
            int i13 = 4;
            int i14 = 2;
            boolean z10 = true;
            while (true) {
                int i15 = this.f16422k;
                ArrayDeque arrayDeque = this.f16418g;
                C1521p c1521p = this.f16416e;
                int i16 = this.f16413b;
                if (i15 != 0) {
                    break;
                }
                int i17 = this.f16423n;
                C1521p c1521p2 = this.f16417f;
                if (i17 != 0) {
                    i14 = 2;
                } else if (rVar.d(c1521p2.f17717a, 0, 8, z10)) {
                    i14 = 2;
                    this.f16423n = 8;
                    c1521p2.J(0);
                    this.m = c1521p2.z();
                    this.l = c1521p2.k();
                } else {
                    i14 = 2;
                    if (this.f16410E == 2 && (i16 & 2) != 0) {
                        I w9 = this.f16435z.w(0, 4);
                        C1055a c1055a = this.f16411F;
                        C1340C c1340c = c1055a == null ? null : new C1340C(c1055a);
                        C1371n c1371n = new C1371n();
                        c1371n.f16930k = c1340c;
                        v.p(c1371n, w9);
                        this.f16435z.j();
                        this.f16435z.h(new a1.v(-9223372036854775807L));
                    }
                    i10 = 0;
                    z8 = true;
                    z9 = false;
                    if (!z9) {
                        return -1;
                    }
                    i12 = i10;
                    z10 = z8;
                    i11 = 3;
                    i13 = 4;
                }
                long j9 = this.m;
                if (j9 == 1) {
                    rVar.readFully(c1521p2.f17717a, 8, 8);
                    this.f16423n += 8;
                    this.m = c1521p2.C();
                } else if (j9 == 0) {
                    long g2 = rVar.g();
                    if (g2 == -1 && (cVar = (z0.c) arrayDeque.peek()) != null) {
                        g2 = cVar.f17905c;
                    }
                    if (g2 != -1) {
                        this.m = (g2 - rVar.C()) + this.f16423n;
                    }
                }
                long j10 = this.m;
                int i18 = this.f16423n;
                if (j10 < i18) {
                    throw C1342E.c("Atom size less than header length (unsupported).");
                }
                int i19 = this.l;
                if (i19 == 1836019574 || i19 == 1953653099 || i19 == 1835297121 || i19 == 1835626086 || i19 == 1937007212 || i19 == 1701082227 || i19 == 1835365473 || i19 == 1635284069) {
                    z8 = true;
                    long C8 = rVar.C();
                    long j11 = this.m;
                    long j12 = this.f16423n;
                    long j13 = (C8 + j11) - j12;
                    if (j11 != j12 && this.l == 1835365473) {
                        c1521p.G(8);
                        rVar.y(c1521p.f17717a, 0, 8);
                        d.a(c1521p);
                        rVar.p(c1521p.f17718b);
                        rVar.o();
                    }
                    arrayDeque.push(new z0.c(this.l, j13));
                    if (this.m == this.f16423n) {
                        m(j13);
                    } else {
                        i10 = 0;
                        this.f16422k = 0;
                        this.f16423n = 0;
                        z9 = z8;
                        if (!z9) {
                        }
                    }
                } else if (i19 == 1835296868 || i19 == 1836476516 || i19 == 1751411826 || i19 == 1937011556 || i19 == 1937011827 || i19 == 1937011571 || i19 == 1668576371 || i19 == 1701606260 || i19 == 1937011555 || i19 == 1937011578 || i19 == 1937013298 || i19 == 1937007471 || i19 == 1668232756 || i19 == 1953196132 || i19 == 1718909296 || i19 == 1969517665 || i19 == 1801812339 || i19 == 1768715124) {
                    AbstractC1506a.i(i18 == 8);
                    AbstractC1506a.i(this.m <= 2147483647L);
                    C1521p c1521p3 = new C1521p((int) this.m);
                    System.arraycopy(c1521p2.f17717a, 0, c1521p3.f17717a, 0, 8);
                    this.f16424o = c1521p3;
                    z8 = true;
                    this.f16422k = 1;
                } else {
                    long C9 = rVar.C();
                    long j14 = this.f16423n;
                    long j15 = C9 - j14;
                    if (this.l == 1836086884) {
                        this.f16411F = new C1055a(0L, j15, -9223372036854775807L, j15 + j14, this.m - j14);
                    }
                    this.f16424o = null;
                    z8 = true;
                    this.f16422k = 1;
                }
                i10 = 0;
                z9 = z8;
                if (!z9) {
                }
            }
            i11 = i9;
        }
    }

    @Override // a1.q
    public final List e() {
        return this.f16421j;
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0 A[EDGE_INSN: B:69:0x00e0->B:70:0x00e0 BREAK  A[LOOP:1: B:28:0x0077->B:58:0x00db], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    @Override // a1.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final B h(long j9) {
        long j10;
        long j11;
        long j12;
        long j13;
        int i9;
        k[] kVarArr;
        int i10;
        int[] iArr;
        s sVar;
        int a2;
        k[] kVarArr2 = this.f16406A;
        int length = kVarArr2.length;
        D d4 = D.f8257c;
        if (length == 0) {
            return new B(d4, d4);
        }
        int i11 = this.f16408C;
        boolean z8 = false;
        int i12 = -1;
        long j14 = -1;
        if (i11 != -1) {
            s sVar2 = kVarArr2[i11].f16402b;
            long[] jArr = sVar2.f16480f;
            int e9 = AbstractC1527v.e(jArr, j9, false);
            while (true) {
                if (e9 < 0) {
                    e9 = -1;
                    break;
                }
                if ((sVar2.f16481g[e9] & 1) != 0) {
                    break;
                }
                e9--;
            }
            if (e9 == -1) {
                e9 = sVar2.a(j9);
            }
            if (e9 == -1) {
                return new B(d4, d4);
            }
            j12 = jArr[e9];
            long[] jArr2 = sVar2.f16477c;
            j11 = jArr2[e9];
            if (j12 < j9) {
                j10 = -9223372036854775807L;
                if (e9 < sVar2.f16476b - 1 && (a2 = sVar2.a(j9)) != -1 && a2 != e9) {
                    j13 = jArr[a2];
                    j14 = jArr2[a2];
                    i9 = 0;
                    long j15 = j11;
                    while (true) {
                        kVarArr = this.f16406A;
                        if (i9 < kVarArr.length) {
                            break;
                        }
                        if (i9 != this.f16408C) {
                            s sVar3 = kVarArr[i9].f16402b;
                            long[] jArr3 = sVar3.f16480f;
                            int e10 = AbstractC1527v.e(jArr3, j12, z8);
                            while (true) {
                                iArr = sVar3.f16481g;
                                if (e10 < 0) {
                                    e10 = i12;
                                    break;
                                }
                                if ((iArr[e10] & 1) != 0) {
                                    break;
                                }
                                e10--;
                            }
                            if (e10 == i12) {
                                e10 = sVar3.a(j12);
                            }
                            long[] jArr4 = sVar3.f16477c;
                            if (e10 == i12) {
                                sVar = sVar3;
                            } else {
                                sVar = sVar3;
                                j15 = Math.min(jArr4[e10], j15);
                            }
                            if (j13 != j10) {
                                int e11 = AbstractC1527v.e(jArr3, j13, false);
                                while (true) {
                                    if (e11 < 0) {
                                        e11 = -1;
                                        break;
                                    }
                                    if ((iArr[e11] & 1) != 0) {
                                        break;
                                    }
                                    e11--;
                                }
                                i10 = -1;
                                if (e11 == -1) {
                                    e11 = sVar.a(j13);
                                }
                                if (e11 != -1) {
                                    j14 = Math.min(jArr4[e11], j14);
                                }
                            } else {
                                i10 = -1;
                            }
                        } else {
                            i10 = i12;
                        }
                        i9++;
                        i12 = i10;
                        z8 = false;
                    }
                    D d7 = new D(j12, j15);
                    return j13 != j10 ? new B(d7, d7) : new B(d7, new D(j13, j14));
                }
            } else {
                j10 = -9223372036854775807L;
            }
        } else {
            j10 = -9223372036854775807L;
            j11 = Long.MAX_VALUE;
            j12 = j9;
        }
        j13 = j10;
        i9 = 0;
        long j152 = j11;
        while (true) {
            kVarArr = this.f16406A;
            if (i9 < kVarArr.length) {
            }
            i9++;
            i12 = i10;
            z8 = false;
        }
        D d72 = new D(j12, j152);
        if (j13 != j10) {
        }
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        i0 i0Var;
        G m = o.m(rVar, false, (this.f16413b & 2) != 0);
        if (m != null) {
            i0Var = AbstractC1451L.H(m);
        } else {
            C1448I c1448i = AbstractC1451L.f17499b;
            i0Var = i0.f17552e;
        }
        this.f16421j = i0Var;
        return m == null;
    }

    @Override // a1.C
    public final long k() {
        return this.f16409D;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        if ((this.f16413b & 16) == 0) {
            sVar = new C0010c(sVar, this.f16412a);
        }
        this.f16435z = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(long j9) {
        boolean z8;
        C1340C c1340c;
        ArrayDeque arrayDeque;
        C1340C c1340c2;
        C1340C c1340c3;
        boolean z9;
        int i9;
        ArrayList arrayList;
        String str;
        long j10;
        C1340C c1340c4;
        C1340C c1340c5;
        int i10;
        int i11;
        C1550a b9;
        int i12;
        ?? r12 = 0;
        int i13 = 1;
        while (true) {
            ArrayDeque arrayDeque2 = this.f16418g;
            if (arrayDeque2.isEmpty() || ((z0.c) arrayDeque2.peek()).f17905c != j9) {
                break;
            }
            z0.c cVar = (z0.c) arrayDeque2.pop();
            if (cVar.f240b == 1836019574) {
                z0.c A8 = cVar.A(1835365473);
                ArrayList arrayList2 = new ArrayList();
                int i14 = this.f16413b;
                if (A8 != null) {
                    c1340c = d.f(A8);
                    if (this.f16433x) {
                        AbstractC1506a.j(c1340c);
                        C1550a b10 = o.b(c1340c, "auxiliary.tracks.interleaved");
                        if (b10 != null && b10.f17901b[r12] == 0) {
                            this.f16434y = this.f16432w + 16;
                        }
                        C1550a b11 = o.b(c1340c, "auxiliary.tracks.map");
                        AbstractC1506a.j(b11);
                        ArrayList d4 = b11.d();
                        ArrayList arrayList3 = new ArrayList(d4.size());
                        for (int i15 = r12; i15 < d4.size(); i15 += i13) {
                            int intValue = ((Integer) d4.get(i15)).intValue();
                            if (intValue == 0) {
                                i12 = i13;
                            } else if (intValue != i13) {
                                i12 = 3;
                                if (intValue != 2) {
                                    i12 = intValue != 3 ? r12 : 4;
                                }
                            } else {
                                i12 = 2;
                            }
                            arrayList3.add(Integer.valueOf(i12));
                        }
                        arrayList2 = arrayList3;
                    } else if (c1340c != null && (i14 & 64) != 0 && (b9 = o.b(c1340c, "auxiliary.tracks.offset")) != null) {
                        long C8 = new C1521p(b9.f17901b).C();
                        if (C8 > 0) {
                            this.f16432w = C8;
                            this.f16431v = i13;
                            z8 = i13;
                            arrayDeque = arrayDeque2;
                            arrayDeque.clear();
                            if (this.f16431v) {
                                this.f16422k = 2;
                            }
                        }
                    }
                } else {
                    c1340c = null;
                }
                ArrayList arrayList4 = new ArrayList();
                boolean z10 = this.f16410E == i13 ? i13 : r12;
                ArrayList arrayList5 = arrayList2;
                y yVar = new y();
                z0.d B8 = cVar.B(1969517665);
                if (B8 != null) {
                    c1340c2 = d.k(B8);
                    yVar.b(c1340c2);
                } else {
                    c1340c2 = null;
                }
                z0.d B9 = cVar.B(1836476516);
                B9.getClass();
                InterfaceC1339B[] interfaceC1339BArr = new InterfaceC1339B[i13];
                interfaceC1339BArr[r12] = d.g(B9.f17908c);
                C1340C c1340c6 = new C1340C(interfaceC1339BArr);
                if ((i14 & 1) != 0) {
                    c1340c3 = c1340c2;
                    z9 = i13;
                } else {
                    c1340c3 = c1340c2;
                    z9 = r12;
                }
                int i16 = i14;
                C1340C c1340c7 = c1340c3;
                C1340C c1340c8 = c1340c6;
                ArrayList j11 = d.j(cVar, yVar, -9223372036854775807L, null, z9, z10, new q2.r(25));
                if (this.f16433x) {
                    boolean z11 = arrayList5.size() == j11.size() ? i13 : false;
                    Locale locale = Locale.US;
                    AbstractC1506a.h(AbstractC1330t.b("The number of auxiliary track types from metadata (", arrayList5.size(), ") is not same as the number of auxiliary tracks (", j11.size(), ")"), z11);
                }
                String c3 = o.c(j11);
                int i17 = i13;
                arrayDeque = arrayDeque2;
                long j12 = -9223372036854775807L;
                int i18 = -1;
                int i19 = 0;
                int i20 = 0;
                while (i19 < j11.size()) {
                    s sVar = (s) j11.get(i19);
                    if (sVar.f16476b == 0) {
                        i9 = i16;
                        j10 = j12;
                        arrayList = j11;
                        str = c3;
                        c1340c4 = c1340c7;
                        c1340c5 = c1340c8;
                    } else {
                        a1.s sVar2 = this.f16435z;
                        int i21 = i20 + 1;
                        i9 = i16;
                        p pVar = sVar.f16475a;
                        arrayList = j11;
                        I w9 = sVar2.w(i20, pVar.f16445b);
                        k kVar = new k(pVar, sVar, w9);
                        str = c3;
                        long j13 = pVar.f16448e;
                        if (j13 == -9223372036854775807L) {
                            j13 = sVar.f16482h;
                        }
                        w9.getClass();
                        long max = Math.max(j12, j13);
                        C1372o c1372o = pVar.f16450g;
                        j10 = max;
                        boolean equals = "audio/true-hd".equals(c1372o.f16970n);
                        int i22 = sVar.f16479e;
                        int i23 = equals ? i22 * 16 : i22 + 30;
                        C1371n a2 = c1372o.a();
                        a2.f16931n = i23;
                        int i24 = pVar.f16445b;
                        if (i24 == 2) {
                            int i25 = i9 & 8;
                            int i26 = c1372o.f16964f;
                            if (i25 != 0) {
                                i26 |= i18 == -1 ? i17 : 2;
                            }
                            if (this.f16433x) {
                                i26 |= 32768;
                                a2.f16926g = ((Integer) arrayList5.get(i19)).intValue();
                            }
                            a2.f16925f = i26;
                        }
                        if (i24 == i17 && (i10 = yVar.f8401a) != -1 && (i11 = yVar.f8402b) != -1) {
                            a2.f16913H = i10;
                            a2.f16914I = i11;
                        }
                        ArrayList arrayList6 = this.f16420i;
                        C1340C c1340c9 = arrayList6.isEmpty() ? null : new C1340C(arrayList6);
                        c1340c4 = c1340c7;
                        c1340c5 = c1340c8;
                        o.l(i24, c1340c, a2, c1372o.l, c1340c9, c1340c4, c1340c5);
                        a2.l = AbstractC1341D.n(str);
                        v.p(a2, w9);
                        if (i24 == 2 && i18 == -1) {
                            i18 = arrayList4.size();
                        }
                        arrayList4.add(kVar);
                        i20 = i21;
                        i17 = 1;
                    }
                    i19++;
                    c1340c7 = c1340c4;
                    c3 = str;
                    c1340c8 = c1340c5;
                    i16 = i9;
                    j11 = arrayList;
                    j12 = j10;
                }
                this.f16408C = i18;
                this.f16409D = j12;
                k[] kVarArr = (k[]) arrayList4.toArray(new k[0]);
                this.f16406A = kVarArr;
                long[][] jArr = new long[kVarArr.length][];
                int[] iArr = new int[kVarArr.length];
                long[] jArr2 = new long[kVarArr.length];
                boolean[] zArr = new boolean[kVarArr.length];
                for (int i27 = 0; i27 < kVarArr.length; i27++) {
                    jArr[i27] = new long[kVarArr[i27].f16402b.f16476b];
                    jArr2[i27] = kVarArr[i27].f16402b.f16480f[0];
                }
                int i28 = 0;
                long j14 = 0;
                while (i28 < kVarArr.length) {
                    long j15 = Long.MAX_VALUE;
                    int i29 = -1;
                    for (int i30 = 0; i30 < kVarArr.length; i30++) {
                        if (!zArr[i30]) {
                            long j16 = jArr2[i30];
                            if (j16 <= j15) {
                                i29 = i30;
                                j15 = j16;
                            }
                        }
                    }
                    int i31 = iArr[i29];
                    long[] jArr3 = jArr[i29];
                    jArr3[i31] = j14;
                    s sVar3 = kVarArr[i29].f16402b;
                    j14 += sVar3.f16478d[i31];
                    int i32 = i31 + 1;
                    iArr[i29] = i32;
                    if (i32 < jArr3.length) {
                        jArr2[i29] = sVar3.f16480f[i32];
                    } else {
                        zArr[i29] = true;
                        i28++;
                    }
                }
                z8 = true;
                this.f16407B = jArr;
                this.f16435z.j();
                this.f16435z.h(this);
                arrayDeque.clear();
                if (this.f16431v) {
                }
            } else {
                z8 = i13;
                if (!arrayDeque2.isEmpty()) {
                    ((z0.c) arrayDeque2.peek()).f17907e.add(cVar);
                }
            }
            i13 = z8;
            r12 = 0;
        }
        if (this.f16422k != 2) {
            this.f16422k = 0;
            this.f16423n = 0;
        }
    }

    @Override // a1.q
    public final void release() {
    }
}

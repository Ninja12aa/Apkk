package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0929q extends X0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Set f7501f;

    /* renamed from: g, reason: collision with root package name */
    public static final I8 f7502g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0911o f7503h;

    /* renamed from: b, reason: collision with root package name */
    public final String f7504b;

    /* renamed from: c, reason: collision with root package name */
    public final Level f7505c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f7506d;

    /* renamed from: e, reason: collision with root package name */
    public final I8 f7507e;

    static {
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(AbstractC0861i8.f7380a, z8.f7704a, A8.f6745a)));
        f7501f = unmodifiableSet;
        I8 i8 = new I8(AbstractC0801c8.a(unmodifiableSet));
        f7502g = i8;
        f7503h = new C0911o(Level.ALL, unmodifiableSet, i8);
    }

    public /* synthetic */ C0929q(String str, Level level, Set set, I8 i8) {
        super(str);
        this.f7504b = AbstractC0842h.c(str);
        this.f7505c = level;
        this.f7506d = set;
        this.f7507e = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01cc, code lost:
    
        if (r9 == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d1, code lost:
    
        r5 = com.google.android.gms.internal.measurement.C8.f6776e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d3, code lost:
    
        r29 = r3;
        r28 = r6;
        r39 = r11;
        r30 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0277, code lost:
    
        r3 = com.google.android.gms.internal.measurement.B8.f6757X[(r1 | ' ') - 97];
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0281, code lost:
    
        if (r28 != 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0283, code lost:
    
        if (r3 == null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0285, code lost:
    
        r6 = r3.f6761U & 128;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x028a, code lost:
    
        if (r6 == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x028e, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0291, code lost:
    
        r6 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0293, code lost:
    
        if (r3 == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0295, code lost:
    
        r5.getClass();
        r1 = r3.f6760T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x029a, code lost:
    
        if (r1 == 1) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x029e, code lost:
    
        if (r1 == r19) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02a2, code lost:
    
        if (r1 == r18) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02a5, code lost:
    
        if (r1 == 4) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a8, code lost:
    
        if (r1 != 5) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02ac, code lost:
    
        throw r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ad, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b4, code lost:
    
        if (r5.b(r3.f6761U, r1) == false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b8, code lost:
    
        if (r8 >= 10) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02ba, code lost:
    
        r1 = com.google.android.gms.internal.measurement.A.f6722d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c0, code lost:
    
        if (r5.a() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02c2, code lost:
    
        r1 = (com.google.android.gms.internal.measurement.A[]) com.google.android.gms.internal.measurement.A.f6722d.get(r3);
        com.google.android.gms.internal.measurement.AbstractC0868j5.b(r1, "default parameter");
        r1 = r1[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0337, code lost:
    
        r3 = r1.f5756a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x033b, code lost:
    
        if (r3 >= 32) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x033d, code lost:
    
        r2.f1793b |= 1 << r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0346, code lost:
    
        r2.f1794c = java.lang.Math.max(r2.f1794c, r3);
        r12.f(r2.f1795d, r7, r15, r10);
        r3 = (java.lang.Object[]) r2.f1797f;
        r5 = r3.length;
        r7 = r1.f5756a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x035a, code lost:
    
        if (r7 >= r5) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x035c, code lost:
    
        r3 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x035e, code lost:
    
        if (r3 == null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0360, code lost:
    
        r1.z(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0364, code lost:
    
        r10.append("null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x036a, code lost:
    
        r10.append("[ERROR: MISSING LOG ARGUMENT]");
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02d2, code lost:
    
        r1 = new com.google.android.gms.internal.measurement.A(r8, r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02de, code lost:
    
        throw F4.f.a(r7, r6, "invalid format specifier", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02aa, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02e5, code lost:
    
        if (r1 == 't') goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02e9, code lost:
    
        if (r1 != 'T') goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ef, code lost:
    
        if (r1 == 'h') goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02f3, code lost:
    
        if (r1 != 'H') goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02fb, code lost:
    
        throw F4.f.a(r7, r6, "invalid format specification", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0300, code lost:
    
        if (r5.b(160, false) == false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0302, code lost:
    
        r1 = new com.google.android.gms.internal.measurement.B(r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x030d, code lost:
    
        throw F4.f.a(r7, r6, "invalid format specification", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0312, code lost:
    
        if (r5.b(160, false) == false) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0314, code lost:
    
        r4 = r4 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x031c, code lost:
    
        if (r4 > r15.length()) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x031e, code lost:
    
        r1 = (com.google.android.gms.internal.measurement.EnumC1000y) com.google.android.gms.internal.measurement.EnumC1000y.f7667T.get(java.lang.Character.valueOf(r15.charAt(r6)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x032e, code lost:
    
        if (r1 == null) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0330, code lost:
    
        r1 = new com.google.android.gms.internal.measurement.C1009z(r5, r8, r1);
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x038f, code lost:
    
        throw F4.f.b(r6, "illegal date/time conversion", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0396, code lost:
    
        throw F4.f.b(r7, "truncated format specifier", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x039b, code lost:
    
        throw F4.f.a(r7, r6, "invalid format specification", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x01ce, code lost:
    
        r13 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x01dd, code lost:
    
        if (r13 == r9) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01df, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01e3, code lost:
    
        if (r5 != r4) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x01ee, code lost:
    
        r13 = r5 + 1;
        r28 = r6;
        r6 = r15.charAt(r5);
        r29 = r3;
        r30 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0200, code lost:
    
        if (r6 < r22) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0204, code lost:
    
        if (r6 <= '0') goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0207, code lost:
    
        r39 = r15;
        r14 = ((int) ((com.google.android.gms.internal.measurement.C8.f6775d >>> ((r6 - ' ') * 3)) & 7)) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0218, code lost:
    
        if (r14 >= 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0234, code lost:
    
        r15 = r39;
        r3 = 1 << r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x023c, code lost:
    
        if ((r9 & r3) != 0) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x023e, code lost:
    
        r9 = r9 | r3;
        r5 = r13;
        r6 = r28;
        r3 = r29;
        r14 = r30;
        r13 = true;
        r22 = ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0250, code lost:
    
        throw F4.f.b(r5, "repeated flag", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x021c, code lost:
    
        if (r6 != '.') goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x021e, code lost:
    
        r15 = r39;
        r5 = new com.google.android.gms.internal.measurement.C8(r9, -1, com.google.android.gms.internal.measurement.C8.e(r13, r15, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x022a, code lost:
    
        r39 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0233, code lost:
    
        throw F4.f.b(r5, "invalid flag", r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0253, code lost:
    
        if (r6 > '9') goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0255, code lost:
    
        r6 = r6 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0257, code lost:
    
        if (r13 != r4) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0260, code lost:
    
        r3 = r13 + 1;
        r14 = r15.charAt(r13);
        r39 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x026c, code lost:
    
        if (r14 != '.') goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x039c, code lost:
    
        r14 = (char) (r14 - '0');
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03a5, code lost:
    
        if (r14 >= '\n') goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03a7, code lost:
    
        r6 = (r6 * 10) + r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03ac, code lost:
    
        if (r6 > 999999) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03ae, code lost:
    
        r11 = r39;
        r13 = r3;
        r18 = 3;
        r19 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03bd, code lost:
    
        throw F4.f.a(r5, r4, "width too large", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03c4, code lost:
    
        throw F4.f.b(r13, "invalid width character", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x026e, code lost:
    
        r5 = new com.google.android.gms.internal.measurement.C8(r9, r6, com.google.android.gms.internal.measurement.C8.e(r3, r15, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0259, code lost:
    
        r5 = new com.google.android.gms.internal.measurement.C8(r9, r6, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03c9, code lost:
    
        throw F4.f.b(r5, "invalid flag", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x01e5, code lost:
    
        r5 = new com.google.android.gms.internal.measurement.C8(r9, -1, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x01e1, code lost:
    
        r9 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x01c7, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03eb, code lost:
    
        throw new F4.f(F4.f.c(r7, -1, "unterminated parameter", r15), 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0169, code lost:
    
        throw new F4.f(F4.f.c(r7, -1, "unterminated parameter", r15), 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0170, code lost:
    
        throw F4.f.a(r7, r4, "index has leading zero", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0177, code lost:
    
        throw F4.f.a(r7, r4, "missing index", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x017a, code lost:
    
        if (r1 != '<') goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x017c, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x017d, code lost:
    
        if (r8 == (-1)) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0183, code lost:
    
        if (r4 == r15.length()) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0185, code lost:
    
        r15.charAt(r4);
        r5 = r4;
        r4 = r39 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0197, code lost:
    
        throw new F4.f(F4.f.c(r7, -1, "unterminated parameter", r15), 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x019e, code lost:
    
        throw F4.f.a(r7, r4, "invalid relative parameter", r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x019f, code lost:
    
        r1 = -1;
        r35 = r20;
        r20 = r20 + 1;
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x013d, code lost:
    
        if (r1 != '$') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0141, code lost:
    
        if ((r39 - r5) == 0) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0147, code lost:
    
        if (r15.charAt(r5) == '0') goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0149, code lost:
    
        r25 = r25 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014f, code lost:
    
        if (r4 == r15.length()) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0151, code lost:
    
        r15.charAt(r4);
        r5 = r4;
        r4 = r39 + 2;
        r1 = -1;
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a8, code lost:
    
        r4 = r4 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ad, code lost:
    
        if (r4 >= r15.length()) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ba, code lost:
    
        if (((char) ((r15.charAt(r4) & 65503) - 65)) >= 26) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x03ca, code lost:
    
        r4 = r4 + 1;
        r11 = r11;
        r18 = 3;
        r19 = 2;
        r23 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01bc, code lost:
    
        r1 = r15.charAt(r4);
        r6 = r1 & ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01c2, code lost:
    
        if (r6 != 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c4, code lost:
    
        r9 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c8, code lost:
    
        r25 = com.google.android.gms.internal.measurement.C8.f6776e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ca, code lost:
    
        if (r5 != r4) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m(com.google.android.gms.internal.measurement.C0831f8 r36, java.lang.String r37, java.util.logging.Level r38, java.util.Set r39, com.google.android.gms.internal.measurement.I8 r40) {
        /*
            Method dump skipped, instructions count: 1265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0929q.m(com.google.android.gms.internal.measurement.f8, java.lang.String, java.util.logging.Level, java.util.Set, com.google.android.gms.internal.measurement.I8):void");
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final boolean e(Level level) {
        int f6 = AbstractC0842h.f(level);
        return Log.isLoggable(this.f7504b, f6) || Log.isLoggable("all", f6);
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void f(C0831f8 c0831f8) {
        m(c0831f8, this.f7504b, this.f7505c, this.f7506d, this.f7507e);
    }
}

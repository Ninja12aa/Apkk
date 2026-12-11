package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum B8 {
    /* JADX INFO: Fake field, exist only in values array */
    STRING('s', 1, "-#", true),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN('b', 2, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR('c', 3, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    DECIMAL('d', 4, "-0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    OCTAL('o', 4, "-#0(", false),
    HEX('x', 4, "-#0(", true),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT('f', 5, "-#0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT('e', 5, "-#0+ (", true),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL('g', 5, "-0+ ,(", true),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT_HEX('a', 5, "-#0+ ", true);


    /* renamed from: X, reason: collision with root package name */
    public static final B8[] f6757X = new B8[26];

    /* renamed from: S, reason: collision with root package name */
    public final char f6759S;

    /* renamed from: T, reason: collision with root package name */
    public final int f6760T;

    /* renamed from: U, reason: collision with root package name */
    public final int f6761U;

    /* renamed from: V, reason: collision with root package name */
    public final String f6762V;

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    static {
        /*
            com.google.android.gms.internal.measurement.B8 r0 = new com.google.android.gms.internal.measurement.B8
            r2 = 0
            java.lang.String r5 = "-#"
            java.lang.String r1 = "STRING"
            r3 = 115(0x73, float:1.61E-43)
            r4 = 1
            r6 = 1
            r0.<init>(r3, r4, r5, r6)
            com.google.android.gms.internal.measurement.B8 r1 = new com.google.android.gms.internal.measurement.B8
            r3 = 1
            java.lang.String r6 = "-"
            java.lang.String r2 = "BOOLEAN"
            r4 = 98
            r5 = 2
            r7 = 1
            r1.<init>(r4, r5, r6, r7)
            com.google.android.gms.internal.measurement.B8 r2 = new com.google.android.gms.internal.measurement.B8
            r4 = 2
            java.lang.String r7 = "-"
            java.lang.String r3 = "CHAR"
            r5 = 99
            r6 = 3
            r8 = 1
            r2.<init>(r5, r6, r7, r8)
            com.google.android.gms.internal.measurement.B8 r3 = new com.google.android.gms.internal.measurement.B8
            r5 = 3
            java.lang.String r8 = "-0+ ,("
            java.lang.String r4 = "DECIMAL"
            r6 = 100
            r13 = 4
            r9 = 0
            r7 = r13
            r3.<init>(r6, r7, r8, r9)
            com.google.android.gms.internal.measurement.B8 r4 = new com.google.android.gms.internal.measurement.B8
            r11 = 4
            java.lang.String r14 = "-#0("
            java.lang.String r10 = "OCTAL"
            r12 = 111(0x6f, float:1.56E-43)
            r15 = 0
            r9 = r4
            r9.<init>(r12, r13, r14, r15)
            com.google.android.gms.internal.measurement.B8 r5 = new com.google.android.gms.internal.measurement.B8
            r11 = 5
            java.lang.String r14 = "-#0("
            java.lang.String r10 = "HEX"
            r12 = 120(0x78, float:1.68E-43)
            r15 = 1
            r9 = r5
            r9.<init>(r12, r13, r14, r15)
            com.google.android.gms.internal.measurement.B8.HEX = r5
            com.google.android.gms.internal.measurement.B8 r6 = new com.google.android.gms.internal.measurement.B8
            r8 = 6
            java.lang.String r11 = "-#0+ ,("
            java.lang.String r7 = "FLOAT"
            r9 = 102(0x66, float:1.43E-43)
            r16 = 5
            r12 = 0
            r10 = r16
            r6.<init>(r9, r10, r11, r12)
            com.google.android.gms.internal.measurement.B8 r7 = new com.google.android.gms.internal.measurement.B8
            r14 = 7
            java.lang.String r17 = "-#0+ ("
            java.lang.String r13 = "EXPONENT"
            r15 = 101(0x65, float:1.42E-43)
            r18 = 1
            r12 = r7
            r12.<init>(r15, r16, r17, r18)
            com.google.android.gms.internal.measurement.B8 r8 = new com.google.android.gms.internal.measurement.B8
            r14 = 8
            java.lang.String r17 = "-0+ ,("
            java.lang.String r13 = "GENERAL"
            r15 = 103(0x67, float:1.44E-43)
            r12 = r8
            r12.<init>(r15, r16, r17, r18)
            com.google.android.gms.internal.measurement.B8 r9 = new com.google.android.gms.internal.measurement.B8
            r14 = 9
            java.lang.String r17 = "-#0+ "
            java.lang.String r13 = "EXPONENT_HEX"
            r15 = 97
            r12 = r9
            r12.<init>(r15, r16, r17, r18)
            com.google.android.gms.internal.measurement.B8[] r0 = new com.google.android.gms.internal.measurement.B8[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.google.android.gms.internal.measurement.B8.f6758Y = r0
            r0 = 26
            com.google.android.gms.internal.measurement.B8[] r0 = new com.google.android.gms.internal.measurement.B8[r0]
            com.google.android.gms.internal.measurement.B8.f6757X = r0
            com.google.android.gms.internal.measurement.B8[] r0 = values()
            int r1 = r0.length
            r2 = 0
        La5:
            if (r2 >= r1) goto Lb6
            r3 = r0[r2]
            char r4 = r3.f6759S
            r4 = r4 | 32
            int r4 = r4 + (-97)
            com.google.android.gms.internal.measurement.B8[] r5 = com.google.android.gms.internal.measurement.B8.f6757X
            r5[r4] = r3
            int r2 = r2 + 1
            goto La5
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B8.<clinit>():void");
    }

    B8(char c6, int i5, String str, boolean z2) {
        this.f6759S = c6;
        this.f6760T = i5;
        C8 c8 = C8.f6776e;
        int i6 = true != z2 ? 0 : 128;
        for (int i7 = 0; i7 < str.length(); i7++) {
            int charAt = ((int) ((C8.f6775d >>> ((str.charAt(i7) - ' ') * 3)) & 7)) - 1;
            if (charAt < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
            i6 |= 1 << charAt;
        }
        this.f6761U = i6;
        StringBuilder sb = new StringBuilder(String.valueOf(c6).length() + 1);
        sb.append("%");
        sb.append(c6);
        this.f6762V = sb.toString();
    }
}

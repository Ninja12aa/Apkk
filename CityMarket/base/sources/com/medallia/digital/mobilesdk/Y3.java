package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
abstract class Y3<T> implements Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24488d = "mdCParamNull";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24489e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24490f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f24491g = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<B> f24492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<B> f24493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Z2> f24494c;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f24496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f24497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f24498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f24499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f24500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ int[] f24501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final /* synthetic */ int[] f24502h;

        static {
            int[] iArr = new int[C2630y0.j.values().length];
            f24502h = iArr;
            try {
                iArr[C2630y0.j.VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24502h[C2630y0.j.TIMESTAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[C2630y0.h.values().length];
            f24501g = iArr2;
            try {
                iArr2[C2630y0.h.TIME_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr3 = new int[C2630y0.i.c.values().length];
            f24500f = iArr3;
            try {
                iArr3[C2630y0.i.c.DXA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24500f[C2630y0.i.c.MXO.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr4 = new int[C2630y0.i.b.values().length];
            f24499e = iArr4;
            try {
                iArr4[C2630y0.i.b.MXO_INTERACTION_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24499e[C2630y0.i.b.MXO_WEB_VIEW_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr5 = new int[C2630y0.k.values().length];
            f24498d = iArr5;
            try {
                iArr5[C2630y0.k.OS.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24498d[C2630y0.k.CUSTOM_PARAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24498d[C2630y0.k.USER_JOURNEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24498d[C2630y0.k.OCQ_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24498d[C2630y0.k.SDKS_BRIDGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr6 = new int[C2630y0.g.values().length];
            f24497c = iArr6;
            try {
                iArr6[C2630y0.g.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f24497c[C2630y0.g.MULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f24497c[C2630y0.g.DIVIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f24497c[C2630y0.g.SUBSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f24497c[C2630y0.g.LOWER_CASE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f24497c[C2630y0.g.UPPER_CASE.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f24497c[C2630y0.g.ABS.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            int[] iArr7 = new int[C2630y0.e.values().length];
            f24496b = iArr7;
            try {
                iArr7[C2630y0.e.MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f24496b[C2630y0.e.EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f24496b[C2630y0.e.DOES_NOT_EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f24496b[C2630y0.e.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f24496b[C2630y0.e.ENDS_WITH.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f24496b[C2630y0.e.HAS_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f24496b[C2630y0.e.STARTS_WITH.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f24496b[C2630y0.e.GREATER_THAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f24496b[C2630y0.e.DOES_NOT_CONTAIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f24496b[C2630y0.e.SMALLER_THAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f24496b[C2630y0.e.DIFF.ordinal()] = 11;
            } catch (NoSuchFieldError unused30) {
            }
            int[] iArr8 = new int[C2630y0.l.values().length];
            f24495a = iArr8;
            try {
                iArr8[C2630y0.l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f24495a[C2630y0.l.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f24495a[C2630y0.l.INTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f24495a[C2630y0.l.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
        }
    }

    private B a(String str) {
        if (this.f24492a != null && str != null) {
            J1.b("TREV2 getEvent uj: " + this.f24492a);
            ArrayList<B> arrayList = this.f24492a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                B b10 = arrayList.get(i10);
                i10++;
                B b11 = b10;
                if (b11.getName().equals(str)) {
                    J1.b("TREV2 getEvent event name, value: " + b11.getName() + " , " + b11.i());
                    return b11;
                }
            }
        }
        return null;
    }

    private String a(B b10, String str) {
        C2630y0.j jVarA;
        if (str == null || b10 == null || (jVarA = C2630y0.j.a(str)) == null) {
            return null;
        }
        int i10 = a.f24502h[jVarA.ordinal()];
        if (i10 == 1) {
            return b10.i().toString();
        }
        if (i10 != 2) {
            return null;
        }
        return String.valueOf(b10.h());
    }

    private String a(C2630y0.g gVar, String str, String str2) {
        if (gVar != null) {
            switch (a.f24497c[gVar.ordinal()]) {
                case 1:
                    if (str != null && str2 != null) {
                        return String.valueOf(Long.parseLong(str2) + Long.parseLong(str));
                    }
                    break;
                case 2:
                    if (str != null && str2 != null) {
                        return String.valueOf(Long.parseLong(str2) * Long.parseLong(str));
                    }
                    break;
                case 3:
                    if (str != null && str2 != null) {
                        return String.valueOf(Long.parseLong(str) / Long.parseLong(str2));
                    }
                    break;
                case 4:
                    if (str != null && str2 != null) {
                        return String.valueOf(Long.parseLong(str) - Long.parseLong(str2));
                    }
                    break;
                case 5:
                    if (str != null) {
                        return str.toLowerCase();
                    }
                    break;
                case 6:
                    if (str != null) {
                        return str.toUpperCase();
                    }
                    break;
                case 7:
                    if (str != null) {
                        return String.valueOf(Math.abs(Long.parseLong(str)));
                    }
                    break;
                default:
                    return null;
            }
        }
        return str;
    }

    private String a(String str, String str2) {
        C2630y0.i.b bVarA;
        try {
            C2630y0.i.c cVarA = C2630y0.i.c.a(str);
            if (cVarA == null) {
                return null;
            }
            int i10 = a.f24500f[cVarA.ordinal()];
            if (i10 != 1) {
                if (i10 != 2 || (bVarA = C2630y0.i.b.a(str2)) == null) {
                    return null;
                }
                int i11 = a.f24499e[bVarA.ordinal()];
                if (i11 == 1) {
                    return C2603s3.f25276a.i();
                }
                if (i11 == 2) {
                    return C2603s3.f25276a.k();
                }
                throw new IncompatibleClassChangeError();
            }
            C2630y0.i.a aVarA = C2630y0.i.a.a(str2);
            if (aVarA != null && aVarA == C2630y0.i.a.DXA_SCREEN_NAME) {
                return C2603s3.f25276a.g();
            }
            return null;
        } catch (Exception e10) {
            J1.f(android.support.v4.media.session.c.i(e10, new StringBuilder("Error getting value from SDKs Bridge: ")));
            return null;
        }
    }

    private String b(String str) {
        ArrayList<Z2> arrayList;
        if (str != null && (arrayList = this.f24494c) != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Z2 z10 = arrayList.get(i10);
                i10++;
                Z2 z11 = z10;
                if (str.equals(z11.f24507a)) {
                    return String.valueOf(z11.f24509c);
                }
            }
        }
        return null;
    }

    private String b(String str, C2630y0.l lVar) {
        if (this.f24493b != null && str != null && lVar != null) {
            Pattern patternCompile = Pattern.compile("Name:\\s(.*)\\sValue:\\s(.*)");
            ArrayList<B> arrayList = this.f24493b;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                B b10 = arrayList.get(i10);
                i10++;
                B b11 = b10;
                if (b11.i() != null && patternCompile.matcher(b11.i().toString()).matches() && b11.i().toString().replaceAll("Name:\\s", "").replaceAll("\\sValue:\\s(.*)", "").equals(str)) {
                    C2630y0.l lVarA = C2630y0.l.a(b11.j());
                    if (lVarA == null) {
                        return f24488d;
                    }
                    C2630y0.l lVar2 = C2630y0.l.STRING;
                    if (lVar == lVar2 && lVarA != lVar2) {
                        return f24488d;
                    }
                    C2630y0.l lVar3 = C2630y0.l.BOOLEAN;
                    if (lVar == lVar3 && lVarA != lVar3) {
                        return f24488d;
                    }
                    C2630y0.l lVar4 = C2630y0.l.DOUBLE;
                    return (lVar != lVar4 || lVarA == lVar4 || lVarA == C2630y0.l.INTEGER) ? b11.i().toString().replaceAll("Name:\\s(.*)\\sValue:\\s", "") : f24488d;
                }
            }
        }
        return f24488d;
    }

    private String c(String str) {
        C2630y0.h hVarA;
        if (str == null || (hVarA = C2630y0.h.a(str)) == null || a.f24501g[hVarA.ordinal()] != 1) {
            return null;
        }
        return String.valueOf(System.currentTimeMillis());
    }

    public <K> K a(Object obj, Class<K> cls) {
        try {
            return cls.cast(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004f A[PHI: r7
      0x004f: PHI (r7v11 ??) = (r7v9 ??), (r7v80 ??), (r7v85 ??), (r7v85 ??), (r7v85 ??), (r7v90 ??), (r7v90 ??), (r7v90 ??) binds: [B:74:0x00c3, B:56:0x0094, B:45:0x0074, B:49:0x007d, B:43:0x0071, B:25:0x003f, B:29:0x0048, B:23:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92 */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public Object a(String str, String str2, C2630y0.l lVar, C2630y0.e eVar) {
        boolean z10;
        ?? ValueOf;
        boolean z11;
        int i10 = a.f24495a[lVar.ordinal()];
        if (i10 == 1) {
            if (str != null && str.equals(f24488d)) {
                ValueOf = 0;
            } else if (str != null) {
                try {
                    if (Boolean.parseBoolean(str)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ValueOf = Boolean.valueOf(z10);
                } catch (Exception e10) {
                    Boolean bool = Boolean.FALSE;
                    J1.f(e10.getMessage());
                    ValueOf = bool;
                }
            } else {
                z10 = false;
                ValueOf = Boolean.valueOf(z10);
            }
            if (str2 != 0 && str2.equals(f24488d)) {
                str2 = 0;
            } else if (str2 != 0) {
                try {
                    if (Boolean.parseBoolean(str2)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    str2 = Boolean.valueOf(z11);
                } catch (Exception e11) {
                    Boolean bool2 = Boolean.FALSE;
                    J1.f(e11.getMessage());
                    str2 = bool2;
                }
            } else {
                z11 = false;
                str2 = Boolean.valueOf(z11);
            }
        } else if (i10 == 2) {
            if (str != null) {
                boolean zEquals = str.equals(f24488d);
                ValueOf = str;
                if (zEquals) {
                    ValueOf = 0;
                }
            }
            if (str2 != 0 && str2.equals(f24488d)) {
                str2 = 0;
            }
        } else if (i10 == 3) {
            if ((str == null || !str.equals(f24488d)) && str != null) {
                try {
                    ValueOf = Long.valueOf(str);
                } catch (Exception e12) {
                    J1.f(e12.getMessage());
                    ValueOf = 0;
                }
            } else {
                ValueOf = 0;
            }
            if ((str2 == 0 || !str2.equals(f24488d)) && str2 != 0) {
                try {
                    str2 = Long.valueOf((String) str2);
                } catch (Exception e13) {
                    J1.f(e13.getMessage());
                    str2 = 0;
                }
            } else {
                str2 = 0;
            }
        } else if (i10 != 4) {
            ValueOf = str;
            ValueOf = 0;
            str2 = 0;
        } else {
            if ((str == null || !str.equals(f24488d)) && str != null) {
                try {
                    ValueOf = Double.valueOf(str);
                } catch (Exception e14) {
                    J1.f(e14.getMessage());
                    ValueOf = 0;
                }
            } else {
                ValueOf = 0;
            }
            if ((str2 == 0 || !str2.equals(f24488d)) && str2 != 0) {
                try {
                    str2 = Double.valueOf((String) str2);
                } catch (Exception e15) {
                    J1.f(e15.getMessage());
                    str2 = 0;
                }
            } else {
                str2 = 0;
            }
        }
        switch (a.f24496b[eVar.ordinal()]) {
            case 1:
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                if (!(ValueOf instanceof String) || !(str2 instanceof String)) {
                    return Boolean.FALSE;
                }
                try {
                    if (Pattern.compile((String) str2).matcher((CharSequence) ValueOf).matches()) {
                        return Boolean.TRUE;
                    }
                    try {
                        return Boolean.valueOf(Pattern.compile((String) ValueOf).matcher((CharSequence) str2).matches());
                    } catch (Exception unused) {
                        return Boolean.FALSE;
                    }
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            case 2:
                return (ValueOf == 0 || str2 == 0) ? Boolean.FALSE : Boolean.valueOf(ValueOf.equals(str2));
            case 3:
                return (ValueOf == 0 || str2 == 0) ? Boolean.FALSE : Boolean.valueOf(!ValueOf.equals(str2));
            case 4:
                if (lVar != C2630y0.l.STRING) {
                    return Boolean.FALSE;
                }
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                return ValueOf instanceof String ? Boolean.valueOf(((String) ValueOf).contains((String) str2)) : Boolean.FALSE;
            case 5:
                if (lVar != C2630y0.l.STRING) {
                    return Boolean.FALSE;
                }
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                return ValueOf instanceof String ? Boolean.valueOf(((String) ValueOf).endsWith((String) str2)) : Boolean.FALSE;
            case 6:
                return Boolean.valueOf(ValueOf != 0);
            case 7:
                if (lVar != C2630y0.l.STRING) {
                    return Boolean.FALSE;
                }
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                return ValueOf instanceof String ? Boolean.valueOf(((String) ValueOf).startsWith((String) str2)) : Boolean.FALSE;
            case 8:
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                if (ValueOf instanceof Long) {
                    return Boolean.valueOf(((Long) ValueOf).longValue() > ((Long) str2).longValue());
                }
                if (ValueOf instanceof Double) {
                    return Boolean.valueOf(((Double) ValueOf).doubleValue() > ((Double) str2).doubleValue());
                }
                return Boolean.FALSE;
            case 9:
                if (lVar != C2630y0.l.STRING) {
                    return Boolean.FALSE;
                }
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                return ValueOf instanceof String ? Boolean.valueOf(!((String) ValueOf).contains((String) str2)) : Boolean.FALSE;
            case 10:
                if (ValueOf == 0 || str2 == 0) {
                    return Boolean.FALSE;
                }
                if (ValueOf instanceof Long) {
                    return Boolean.valueOf(((Long) ValueOf).longValue() < ((Long) str2).longValue());
                }
                if (ValueOf instanceof Double) {
                    return Boolean.valueOf(((Double) ValueOf).doubleValue() < ((Double) str2).doubleValue());
                }
                return Boolean.FALSE;
            case 11:
                if (ValueOf != 0 && str2 != 0) {
                    Long lValueOf = ValueOf instanceof Long ? Long.valueOf(((Long) str2).longValue() - ((Long) ValueOf).longValue()) : null;
                    if (ValueOf instanceof Double) {
                        lValueOf = Long.valueOf(((Double) str2).longValue() - ((Double) ValueOf).longValue());
                    }
                    if (lValueOf != null && lValueOf.longValue() >= 0) {
                        return lValueOf;
                    }
                }
                return null;
            default:
                return Boolean.FALSE;
        }
    }

    public T a(ArrayList<B> arrayList, ArrayList<B> arrayList2, ArrayList<Z2> arrayList3) {
        this.f24492a = arrayList;
        this.f24493b = arrayList2;
        this.f24494c = arrayList3;
        return null;
    }

    public String a(String str, C2630y0.l lVar) {
        String str2;
        C2630y0.k kVarA;
        if (str == null) {
            return null;
        }
        if (!str.startsWith("$")) {
            return str;
        }
        String[] strArrSplit = (str.startsWith("$CUSTOM_PARAM.") || str.startsWith("$OCQ_RULE.")) ? str.replace("$", "").split("\\.", 2) : str.replace("$", "").split("\\.");
        if (strArrSplit.length == 0 || (str2 = strArrSplit[0]) == null || strArrSplit[1] == null || (kVarA = C2630y0.k.a(str2)) == null) {
            return null;
        }
        int i10 = a.f24498d[kVarA.ordinal()];
        if (i10 == 1) {
            return c(strArrSplit[1]);
        }
        if (i10 == 2) {
            return b(strArrSplit[1], lVar);
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return b(strArrSplit[1]);
            }
            if (i10 == 5 && strArrSplit.length == 3) {
                return a(strArrSplit[1], strArrSplit[2]);
            }
            return null;
        }
        if (strArrSplit.length != 3) {
            return null;
        }
        String str3 = strArrSplit[1];
        String str4 = strArrSplit[2];
        B bA = a(str3);
        J1.b("TREV2 getValueFrom: " + a(bA, str4));
        return a(bA, str4);
    }

    public String a(ArrayList<C2544i3> arrayList, String str, C2630y0.l lVar) {
        if (arrayList != null && str != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C2544i3 c2544i3 = arrayList.get(i10);
                i10++;
                C2544i3 c2544i4 = c2544i3;
                str = a(c2544i4.a(), str, a(c2544i4.b(), lVar));
            }
        }
        return str;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        return null;
    }
}

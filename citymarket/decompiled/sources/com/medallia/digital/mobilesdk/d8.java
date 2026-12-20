package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
abstract class d8<T> implements x0 {

    /* renamed from: d, reason: collision with root package name */
    private static final String f23261d = "mdCParamNull";

    /* renamed from: e, reason: collision with root package name */
    private static final int f23262e = 3;

    /* renamed from: f, reason: collision with root package name */
    private static final int f23263f = 2;

    /* renamed from: g, reason: collision with root package name */
    private static final int f23264g = 1;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<b0> f23265a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<b0> f23266b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<f6> f23267c;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23268a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23269b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f23270c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f23271d;

        /* renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f23272e;

        /* renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f23273f;

        static {
            int[] iArr = new int[s1.i.values().length];
            f23273f = iArr;
            try {
                iArr[s1.i.VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23273f[s1.i.TIMESTAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[s1.h.values().length];
            f23272e = iArr2;
            try {
                iArr2[s1.h.TIME_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr3 = new int[s1.j.values().length];
            f23271d = iArr3;
            try {
                iArr3[s1.j.OS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23271d[s1.j.CUSTOM_PARAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23271d[s1.j.USER_JOURNEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23271d[s1.j.OCQ_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr4 = new int[s1.g.values().length];
            f23270c = iArr4;
            try {
                iArr4[s1.g.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23270c[s1.g.MULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23270c[s1.g.DIVIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23270c[s1.g.SUBSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23270c[s1.g.LOWER_CASE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23270c[s1.g.UPPER_CASE.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23270c[s1.g.ABS.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr5 = new int[s1.e.values().length];
            f23269b = iArr5;
            try {
                iArr5[s1.e.MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23269b[s1.e.EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23269b[s1.e.DOES_NOT_EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f23269b[s1.e.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f23269b[s1.e.ENDS_WITH.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f23269b[s1.e.HAS_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f23269b[s1.e.STARTS_WITH.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f23269b[s1.e.GREATER_THAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f23269b[s1.e.DOES_NOT_CONTAIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f23269b[s1.e.SMALLER_THAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f23269b[s1.e.DIFF.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            int[] iArr6 = new int[s1.k.values().length];
            f23268a = iArr6;
            try {
                iArr6[s1.k.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f23268a[s1.k.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f23268a[s1.k.INTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f23268a[s1.k.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    d8() {
    }

    private b0 a(String str) {
        if (this.f23265a != null && str != null) {
            z3.b("TREV2 getEvent uj: " + this.f23265a);
            Iterator<b0> it = this.f23265a.iterator();
            while (it.hasNext()) {
                b0 next = it.next();
                if (next.getName().equals(str)) {
                    z3.b("TREV2 getEvent event name, value: " + next.getName() + " , " + next.i());
                    return next;
                }
            }
        }
        return null;
    }

    private String b(String str) {
        ArrayList<f6> arrayList;
        if (str != null && (arrayList = this.f23267c) != null) {
            Iterator<f6> it = arrayList.iterator();
            while (it.hasNext()) {
                f6 next = it.next();
                if (str.equals(next.f23428a)) {
                    return String.valueOf(next.f23430c);
                }
            }
        }
        return null;
    }

    private String c(String str) {
        s1.h a10;
        if (str == null || (a10 = s1.h.a(str)) == null || a.f23272e[a10.ordinal()] != 1) {
            return null;
        }
        return String.valueOf(System.currentTimeMillis());
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        return null;
    }

    private String b(String str, s1.k kVar) {
        if (this.f23266b != null && str != null && kVar != null) {
            Pattern compile = Pattern.compile("Name:\\s(.*)\\sValue:\\s(.*)");
            Iterator<b0> it = this.f23266b.iterator();
            while (it.hasNext()) {
                b0 next = it.next();
                if (next.i() != null && compile.matcher(next.i().toString()).matches() && next.i().toString().replaceAll("Name:\\s", "").replaceAll("\\sValue:\\s(.*)", "").equals(str)) {
                    s1.k a10 = s1.k.a(next.j());
                    if (a10 == null) {
                        return f23261d;
                    }
                    s1.k kVar2 = s1.k.STRING;
                    if (kVar == kVar2 && a10 != kVar2) {
                        return f23261d;
                    }
                    s1.k kVar3 = s1.k.BOOLEAN;
                    if (kVar == kVar3 && a10 != kVar3) {
                        return f23261d;
                    }
                    s1.k kVar4 = s1.k.DOUBLE;
                    return (kVar != kVar4 || a10 == kVar4 || a10 == s1.k.INTEGER) ? next.i().toString().replaceAll("Name:\\s(.*)\\sValue:\\s", "") : f23261d;
                }
            }
        }
        return f23261d;
    }

    protected <K> K a(Object obj, Class<K> cls) {
        try {
            return cls.cast(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x008a, code lost:
    
        if (r8.equals(com.medallia.digital.mobilesdk.d8.f23261d) != false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e9  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object a(String str, String str2, s1.k kVar, s1.e eVar) {
        boolean z10;
        boolean z11;
        boolean equals;
        boolean equals2;
        int i10 = a.f23268a[kVar.ordinal()];
        if (i10 != 1) {
            str = str;
            if (i10 != 2) {
                try {
                } catch (Exception e10) {
                    z3.f(e10.getMessage());
                }
                if (i10 == 3) {
                    if ((str == 0 || !str.equals(f23261d)) && str != 0) {
                        try {
                            str = Long.valueOf((String) str);
                        } catch (Exception e11) {
                            z3.f(e11.getMessage());
                        }
                        if ((str2 != 0 || !str2.equals(f23261d)) && str2 != 0) {
                            str = str;
                            str2 = Long.valueOf((String) str2);
                        }
                        str2 = 0;
                        switch (a.f23269b[eVar.ordinal()]) {
                        }
                    }
                    str = 0;
                    if (str2 != 0) {
                    }
                    str = str;
                    str2 = Long.valueOf((String) str2);
                } else {
                    if (i10 != 4) {
                        str = 0;
                        str2 = 0;
                        switch (a.f23269b[eVar.ordinal()]) {
                            case 1:
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (!(str instanceof String) || !(str2 instanceof String)) {
                                    return Boolean.FALSE;
                                }
                                try {
                                    if (Pattern.compile(str2).matcher(str).matches()) {
                                        return Boolean.TRUE;
                                    }
                                    try {
                                        return Boolean.valueOf(Pattern.compile((String) str).matcher((CharSequence) str2).matches());
                                    } catch (Exception unused) {
                                        return Boolean.FALSE;
                                    }
                                } catch (Exception unused2) {
                                    return Boolean.FALSE;
                                }
                            case 2:
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                equals = str.equals(str2);
                                return Boolean.valueOf(equals);
                            case 3:
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                equals2 = str.equals(str2);
                                equals = !equals2;
                                return Boolean.valueOf(equals);
                            case 4:
                                if (kVar != s1.k.STRING) {
                                    return Boolean.FALSE;
                                }
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (!(str instanceof String)) {
                                    return Boolean.FALSE;
                                }
                                equals = ((String) str).contains((String) str2);
                                return Boolean.valueOf(equals);
                            case 5:
                                if (kVar != s1.k.STRING) {
                                    return Boolean.FALSE;
                                }
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (!(str instanceof String)) {
                                    return Boolean.FALSE;
                                }
                                equals = ((String) str).endsWith((String) str2);
                                return Boolean.valueOf(equals);
                            case 6:
                                return Boolean.valueOf(str != 0);
                            case 7:
                                if (kVar != s1.k.STRING) {
                                    return Boolean.FALSE;
                                }
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (!(str instanceof String)) {
                                    return Boolean.FALSE;
                                }
                                equals = ((String) str).startsWith((String) str2);
                                return Boolean.valueOf(equals);
                            case 8:
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (str instanceof Long) {
                                    return Boolean.valueOf(((Long) str).longValue() > ((Long) str2).longValue());
                                }
                                if (str instanceof Double) {
                                    return Boolean.valueOf(((Double) str).doubleValue() > ((Double) str2).doubleValue());
                                }
                                return Boolean.FALSE;
                            case 9:
                                if (kVar != s1.k.STRING) {
                                    return Boolean.FALSE;
                                }
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (!(str instanceof String)) {
                                    return Boolean.FALSE;
                                }
                                equals2 = ((String) str).contains((String) str2);
                                equals = !equals2;
                                return Boolean.valueOf(equals);
                            case 10:
                                if (str == 0 || str2 == 0) {
                                    return Boolean.FALSE;
                                }
                                if (str instanceof Long) {
                                    return Boolean.valueOf(((Long) str).longValue() < ((Long) str2).longValue());
                                }
                                if (str instanceof Double) {
                                    return Boolean.valueOf(((Double) str).doubleValue() < ((Double) str2).doubleValue());
                                }
                                return Boolean.FALSE;
                            case 11:
                                if (str != 0 && str2 != 0) {
                                    Long valueOf = str instanceof Long ? Long.valueOf(str2.longValue() - str.longValue()) : null;
                                    if (str instanceof Double) {
                                        valueOf = Long.valueOf(((Double) str2).longValue() - ((Double) str).longValue());
                                    }
                                    if (valueOf != null && valueOf.longValue() >= 0) {
                                        return valueOf;
                                    }
                                }
                                return null;
                            default:
                                return Boolean.FALSE;
                        }
                    }
                    if ((str == 0 || !str.equals(f23261d)) && str != 0) {
                        try {
                            str = Double.valueOf((String) str);
                        } catch (Exception e12) {
                            z3.f(e12.getMessage());
                        }
                        if ((str2 != 0 || !str2.equals(f23261d)) && str2 != 0) {
                            str = str;
                            str2 = Double.valueOf((String) str2);
                        }
                        str2 = 0;
                        switch (a.f23269b[eVar.ordinal()]) {
                        }
                    }
                    str = 0;
                    if (str2 != 0) {
                    }
                    str = str;
                    str2 = Double.valueOf((String) str2);
                }
                switch (a.f23269b[eVar.ordinal()]) {
                }
            } else {
                if (str != 0) {
                    boolean equals3 = str.equals(f23261d);
                    str = str;
                    if (equals3) {
                        str = 0;
                    }
                }
                if (str2 != 0) {
                }
                switch (a.f23269b[eVar.ordinal()]) {
                }
            }
        } else {
            if (str == 0 || !str.equals(f23261d)) {
                if (str != 0) {
                    try {
                        if (Boolean.parseBoolean(str)) {
                            z10 = true;
                            str = Boolean.valueOf(z10);
                        }
                    } catch (Exception e13) {
                        Boolean bool = Boolean.FALSE;
                        z3.f(e13.getMessage());
                        str = bool;
                    }
                }
                z10 = false;
                str = Boolean.valueOf(z10);
            } else {
                str = 0;
            }
            if (str2 == 0 || !str2.equals(f23261d)) {
                if (str2 != 0) {
                    try {
                    } catch (Exception e14) {
                        Boolean bool2 = Boolean.FALSE;
                        z3.f(e14.getMessage());
                        str2 = bool2;
                    }
                    if (Boolean.parseBoolean(str2)) {
                        z11 = true;
                        str2 = Boolean.valueOf(z11);
                        switch (a.f23269b[eVar.ordinal()]) {
                        }
                    }
                }
                z11 = false;
                str2 = Boolean.valueOf(z11);
                switch (a.f23269b[eVar.ordinal()]) {
                }
            }
            str2 = 0;
            switch (a.f23269b[eVar.ordinal()]) {
            }
        }
    }

    protected T a(ArrayList<b0> arrayList, ArrayList<b0> arrayList2, ArrayList<f6> arrayList3) {
        this.f23265a = arrayList;
        this.f23266b = arrayList2;
        this.f23267c = arrayList3;
        return null;
    }

    private String a(b0 b0Var, String str) {
        s1.i a10;
        if (str == null || b0Var == null || (a10 = s1.i.a(str)) == null) {
            return null;
        }
        int i10 = a.f23273f[a10.ordinal()];
        if (i10 == 1) {
            return b0Var.i().toString();
        }
        if (i10 != 2) {
            return null;
        }
        return String.valueOf(b0Var.h());
    }

    private String a(s1.g gVar, String str, String str2) {
        long parseLong;
        if (gVar == null) {
            return str;
        }
        switch (a.f23270c[gVar.ordinal()]) {
            case 1:
                if (str != null && str2 != null) {
                    parseLong = Long.parseLong(str) + Long.parseLong(str2);
                    break;
                } else {
                    return str;
                }
            case 2:
                if (str != null && str2 != null) {
                    parseLong = Long.parseLong(str) * Long.parseLong(str2);
                    break;
                } else {
                    return str;
                }
            case 3:
                if (str != null && str2 != null) {
                    parseLong = Long.parseLong(str) / Long.parseLong(str2);
                    break;
                } else {
                    return str;
                }
            case 4:
                if (str != null && str2 != null) {
                    parseLong = Long.parseLong(str) - Long.parseLong(str2);
                    break;
                } else {
                    return str;
                }
            case 5:
                return str == null ? str : str.toLowerCase();
            case 6:
                return str == null ? str : str.toUpperCase();
            case 7:
                if (str != null) {
                    parseLong = Math.abs(Long.parseLong(str));
                    break;
                } else {
                    return str;
                }
            default:
                return null;
        }
        return String.valueOf(parseLong);
    }

    protected String a(String str, s1.k kVar) {
        String str2;
        s1.j a10;
        if (str == null) {
            return null;
        }
        if (!str.startsWith("$")) {
            return str;
        }
        String[] split = (str.startsWith("$CUSTOM_PARAM.") || str.startsWith("$OCQ_RULE.")) ? str.replace("$", "").split("\\.", 2) : str.replace("$", "").split("\\.");
        if (split.length == 0 || (str2 = split[0]) == null || split[1] == null || (a10 = s1.j.a(str2)) == null) {
            return null;
        }
        int i10 = a.f23271d[a10.ordinal()];
        if (i10 == 1) {
            return c(split[1]);
        }
        if (i10 == 2) {
            return b(split[1], kVar);
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return null;
            }
            return b(split[1]);
        }
        if (split.length != 3) {
            return null;
        }
        String str3 = split[1];
        String str4 = split[2];
        b0 a11 = a(str3);
        z3.b("TREV2 getValueFrom: " + a(a11, str4));
        return a(a11, str4);
    }

    protected String a(ArrayList<o6> arrayList, String str, s1.k kVar) {
        if (arrayList != null && str != null) {
            Iterator<o6> it = arrayList.iterator();
            while (it.hasNext()) {
                o6 next = it.next();
                str = a(next.a(), str, a(next.b(), kVar));
            }
        }
        return str;
    }
}

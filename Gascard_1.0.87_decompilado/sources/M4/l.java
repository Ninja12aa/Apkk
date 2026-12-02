package M4;

import B.AbstractC0025m0;
import O3.y;
import android.database.Cursor;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2157H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ MethodCall f2158L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f2159M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ e f2160Q;

    public /* synthetic */ l(e eVar, MethodCall methodCall, io.flutter.plugin.common.a aVar) {
        this.f2157H = 6;
        this.f2160Q = eVar;
        this.f2158L = methodCall;
        this.f2159M = aVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0056. Please report as an issue. */
    @Override // java.lang.Runnable
    public final void run() {
        int i6 = this.f2157H;
        final int i7 = 3;
        final int i8 = 2;
        final int i9 = 1;
        final int i10 = 0;
        io.flutter.plugin.common.a aVar = this.f2159M;
        MethodCall methodCall = this.f2158L;
        final e eVar = this.f2160Q;
        switch (i6) {
            case 0:
                HashMap hashMap = p.f2176M;
                final N4.c cVar = new N4.c(methodCall, aVar);
                eVar.l(cVar, new Runnable() { // from class: M4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool;
                        boolean z3;
                        switch (i10) {
                            case 0:
                                e eVar2 = eVar;
                                HashMap hashMap2 = eVar2.f2130g;
                                N4.c cVar2 = cVar;
                                MethodCall methodCall2 = cVar2.f2256M;
                                Integer num = (Integer) methodCall2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.a("cancel"));
                                if (a.a(eVar2.f2127d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    if (equals) {
                                        str = " cancel";
                                    } else {
                                        str = " next";
                                    }
                                    sb.append(str);
                                    Log.d("Sqflite", sb.toString());
                                }
                                k kVar = null;
                                if (equals) {
                                    k kVar2 = (k) hashMap2.get(num);
                                    if (kVar2 != null) {
                                        eVar2.b(kVar2);
                                    }
                                    cVar2.a(null);
                                    return;
                                }
                                k kVar3 = (k) hashMap2.get(num);
                                boolean z4 = false;
                                try {
                                    try {
                                        if (kVar3 != null) {
                                            Cursor cursor = kVar3.f2156c;
                                            HashMap c6 = e.c(cursor, Integer.valueOf(kVar3.f2155b));
                                            if (!cursor.isLast() && !cursor.isAfterLast()) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                c6.put("cursorId", num);
                                            }
                                            cVar2.a(c6);
                                            if (!z4) {
                                                eVar2.b(kVar3);
                                                return;
                                            }
                                            return;
                                        }
                                        throw new IllegalStateException("Cursor " + intValue + " not found");
                                    } catch (Exception e5) {
                                        eVar2.i(e5, cVar2);
                                        if (kVar3 != null) {
                                            eVar2.b(kVar3);
                                        } else {
                                            kVar = kVar3;
                                        }
                                        if (0 == 0 && kVar != null) {
                                            eVar2.b(kVar);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && kVar3 != null) {
                                        eVar2.b(kVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                eVar.e(cVar);
                                return;
                            case 2:
                                eVar.f(cVar);
                                return;
                            case 3:
                                eVar.d(cVar);
                                return;
                            default:
                                N4.c cVar3 = cVar;
                                Object b6 = cVar3.b("inTransaction");
                                if (b6 instanceof Boolean) {
                                    bool = (Boolean) b6;
                                } else {
                                    bool = null;
                                }
                                if (Boolean.TRUE.equals(bool) && cVar3.g() && ((Integer) cVar3.b("transactionId")) == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                e eVar3 = eVar;
                                if (z3) {
                                    int i11 = eVar3.f2133k + 1;
                                    eVar3.f2133k = i11;
                                    eVar3.f2134l = Integer.valueOf(i11);
                                }
                                if (!eVar3.g(cVar3)) {
                                    if (z3) {
                                        eVar3.f2134l = null;
                                        return;
                                    }
                                    return;
                                } else if (z3) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", eVar3.f2134l);
                                    cVar3.a(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.f2134l = null;
                                    }
                                    cVar3.a(null);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                HashMap hashMap2 = p.f2176M;
                final N4.c cVar2 = new N4.c(methodCall, aVar);
                eVar.l(cVar2, new Runnable() { // from class: M4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool;
                        boolean z3;
                        switch (i7) {
                            case 0:
                                e eVar2 = eVar;
                                HashMap hashMap22 = eVar2.f2130g;
                                N4.c cVar22 = cVar2;
                                MethodCall methodCall2 = cVar22.f2256M;
                                Integer num = (Integer) methodCall2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.a("cancel"));
                                if (a.a(eVar2.f2127d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    if (equals) {
                                        str = " cancel";
                                    } else {
                                        str = " next";
                                    }
                                    sb.append(str);
                                    Log.d("Sqflite", sb.toString());
                                }
                                k kVar = null;
                                if (equals) {
                                    k kVar2 = (k) hashMap22.get(num);
                                    if (kVar2 != null) {
                                        eVar2.b(kVar2);
                                    }
                                    cVar22.a(null);
                                    return;
                                }
                                k kVar3 = (k) hashMap22.get(num);
                                boolean z4 = false;
                                try {
                                    try {
                                        if (kVar3 != null) {
                                            Cursor cursor = kVar3.f2156c;
                                            HashMap c6 = e.c(cursor, Integer.valueOf(kVar3.f2155b));
                                            if (!cursor.isLast() && !cursor.isAfterLast()) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                c6.put("cursorId", num);
                                            }
                                            cVar22.a(c6);
                                            if (!z4) {
                                                eVar2.b(kVar3);
                                                return;
                                            }
                                            return;
                                        }
                                        throw new IllegalStateException("Cursor " + intValue + " not found");
                                    } catch (Exception e5) {
                                        eVar2.i(e5, cVar22);
                                        if (kVar3 != null) {
                                            eVar2.b(kVar3);
                                        } else {
                                            kVar = kVar3;
                                        }
                                        if (0 == 0 && kVar != null) {
                                            eVar2.b(kVar);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && kVar3 != null) {
                                        eVar2.b(kVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                eVar.e(cVar2);
                                return;
                            case 2:
                                eVar.f(cVar2);
                                return;
                            case 3:
                                eVar.d(cVar2);
                                return;
                            default:
                                N4.c cVar3 = cVar2;
                                Object b6 = cVar3.b("inTransaction");
                                if (b6 instanceof Boolean) {
                                    bool = (Boolean) b6;
                                } else {
                                    bool = null;
                                }
                                if (Boolean.TRUE.equals(bool) && cVar3.g() && ((Integer) cVar3.b("transactionId")) == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                e eVar3 = eVar;
                                if (z3) {
                                    int i11 = eVar3.f2133k + 1;
                                    eVar3.f2133k = i11;
                                    eVar3.f2134l = Integer.valueOf(i11);
                                }
                                if (!eVar3.g(cVar3)) {
                                    if (z3) {
                                        eVar3.f2134l = null;
                                        return;
                                    }
                                    return;
                                } else if (z3) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", eVar3.f2134l);
                                    cVar3.a(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.f2134l = null;
                                    }
                                    cVar3.a(null);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 2:
                HashMap hashMap3 = p.f2176M;
                final N4.c cVar3 = new N4.c(methodCall, aVar);
                eVar.l(cVar3, new Runnable() { // from class: M4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool;
                        boolean z3;
                        switch (i9) {
                            case 0:
                                e eVar2 = eVar;
                                HashMap hashMap22 = eVar2.f2130g;
                                N4.c cVar22 = cVar3;
                                MethodCall methodCall2 = cVar22.f2256M;
                                Integer num = (Integer) methodCall2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.a("cancel"));
                                if (a.a(eVar2.f2127d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    if (equals) {
                                        str = " cancel";
                                    } else {
                                        str = " next";
                                    }
                                    sb.append(str);
                                    Log.d("Sqflite", sb.toString());
                                }
                                k kVar = null;
                                if (equals) {
                                    k kVar2 = (k) hashMap22.get(num);
                                    if (kVar2 != null) {
                                        eVar2.b(kVar2);
                                    }
                                    cVar22.a(null);
                                    return;
                                }
                                k kVar3 = (k) hashMap22.get(num);
                                boolean z4 = false;
                                try {
                                    try {
                                        if (kVar3 != null) {
                                            Cursor cursor = kVar3.f2156c;
                                            HashMap c6 = e.c(cursor, Integer.valueOf(kVar3.f2155b));
                                            if (!cursor.isLast() && !cursor.isAfterLast()) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                c6.put("cursorId", num);
                                            }
                                            cVar22.a(c6);
                                            if (!z4) {
                                                eVar2.b(kVar3);
                                                return;
                                            }
                                            return;
                                        }
                                        throw new IllegalStateException("Cursor " + intValue + " not found");
                                    } catch (Exception e5) {
                                        eVar2.i(e5, cVar22);
                                        if (kVar3 != null) {
                                            eVar2.b(kVar3);
                                        } else {
                                            kVar = kVar3;
                                        }
                                        if (0 == 0 && kVar != null) {
                                            eVar2.b(kVar);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && kVar3 != null) {
                                        eVar2.b(kVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                eVar.e(cVar3);
                                return;
                            case 2:
                                eVar.f(cVar3);
                                return;
                            case 3:
                                eVar.d(cVar3);
                                return;
                            default:
                                N4.c cVar32 = cVar3;
                                Object b6 = cVar32.b("inTransaction");
                                if (b6 instanceof Boolean) {
                                    bool = (Boolean) b6;
                                } else {
                                    bool = null;
                                }
                                if (Boolean.TRUE.equals(bool) && cVar32.g() && ((Integer) cVar32.b("transactionId")) == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                e eVar3 = eVar;
                                if (z3) {
                                    int i11 = eVar3.f2133k + 1;
                                    eVar3.f2133k = i11;
                                    eVar3.f2134l = Integer.valueOf(i11);
                                }
                                if (!eVar3.g(cVar32)) {
                                    if (z3) {
                                        eVar3.f2134l = null;
                                        return;
                                    }
                                    return;
                                } else if (z3) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.f2134l);
                                    cVar32.a(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.f2134l = null;
                                    }
                                    cVar32.a(null);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 3:
                HashMap hashMap4 = p.f2176M;
                try {
                    eVar.f2132i.setLocale(Locale.forLanguageTag((String) methodCall.a("locale")));
                    aVar.a(null);
                    return;
                } catch (Exception e5) {
                    aVar.c("sqlite_error", "Error calling setLocale: " + e5.getMessage(), null);
                    return;
                }
            case 4:
                HashMap hashMap5 = p.f2176M;
                final N4.c cVar4 = new N4.c(methodCall, aVar);
                final int i11 = 4;
                eVar.l(cVar4, new Runnable() { // from class: M4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool;
                        boolean z3;
                        switch (i11) {
                            case 0:
                                e eVar2 = eVar;
                                HashMap hashMap22 = eVar2.f2130g;
                                N4.c cVar22 = cVar4;
                                MethodCall methodCall2 = cVar22.f2256M;
                                Integer num = (Integer) methodCall2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.a("cancel"));
                                if (a.a(eVar2.f2127d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    if (equals) {
                                        str = " cancel";
                                    } else {
                                        str = " next";
                                    }
                                    sb.append(str);
                                    Log.d("Sqflite", sb.toString());
                                }
                                k kVar = null;
                                if (equals) {
                                    k kVar2 = (k) hashMap22.get(num);
                                    if (kVar2 != null) {
                                        eVar2.b(kVar2);
                                    }
                                    cVar22.a(null);
                                    return;
                                }
                                k kVar3 = (k) hashMap22.get(num);
                                boolean z4 = false;
                                try {
                                    try {
                                        if (kVar3 != null) {
                                            Cursor cursor = kVar3.f2156c;
                                            HashMap c6 = e.c(cursor, Integer.valueOf(kVar3.f2155b));
                                            if (!cursor.isLast() && !cursor.isAfterLast()) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                c6.put("cursorId", num);
                                            }
                                            cVar22.a(c6);
                                            if (!z4) {
                                                eVar2.b(kVar3);
                                                return;
                                            }
                                            return;
                                        }
                                        throw new IllegalStateException("Cursor " + intValue + " not found");
                                    } catch (Exception e52) {
                                        eVar2.i(e52, cVar22);
                                        if (kVar3 != null) {
                                            eVar2.b(kVar3);
                                        } else {
                                            kVar = kVar3;
                                        }
                                        if (0 == 0 && kVar != null) {
                                            eVar2.b(kVar);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && kVar3 != null) {
                                        eVar2.b(kVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                eVar.e(cVar4);
                                return;
                            case 2:
                                eVar.f(cVar4);
                                return;
                            case 3:
                                eVar.d(cVar4);
                                return;
                            default:
                                N4.c cVar32 = cVar4;
                                Object b6 = cVar32.b("inTransaction");
                                if (b6 instanceof Boolean) {
                                    bool = (Boolean) b6;
                                } else {
                                    bool = null;
                                }
                                if (Boolean.TRUE.equals(bool) && cVar32.g() && ((Integer) cVar32.b("transactionId")) == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                e eVar3 = eVar;
                                if (z3) {
                                    int i112 = eVar3.f2133k + 1;
                                    eVar3.f2133k = i112;
                                    eVar3.f2134l = Integer.valueOf(i112);
                                }
                                if (!eVar3.g(cVar32)) {
                                    if (z3) {
                                        eVar3.f2134l = null;
                                        return;
                                    }
                                    return;
                                } else if (z3) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.f2134l);
                                    cVar32.a(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.f2134l = null;
                                    }
                                    cVar32.a(null);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 5:
                HashMap hashMap6 = p.f2176M;
                final N4.c cVar5 = new N4.c(methodCall, aVar);
                eVar.l(cVar5, new Runnable() { // from class: M4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool;
                        boolean z3;
                        switch (i8) {
                            case 0:
                                e eVar2 = eVar;
                                HashMap hashMap22 = eVar2.f2130g;
                                N4.c cVar22 = cVar5;
                                MethodCall methodCall2 = cVar22.f2256M;
                                Integer num = (Integer) methodCall2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.a("cancel"));
                                if (a.a(eVar2.f2127d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    if (equals) {
                                        str = " cancel";
                                    } else {
                                        str = " next";
                                    }
                                    sb.append(str);
                                    Log.d("Sqflite", sb.toString());
                                }
                                k kVar = null;
                                if (equals) {
                                    k kVar2 = (k) hashMap22.get(num);
                                    if (kVar2 != null) {
                                        eVar2.b(kVar2);
                                    }
                                    cVar22.a(null);
                                    return;
                                }
                                k kVar3 = (k) hashMap22.get(num);
                                boolean z4 = false;
                                try {
                                    try {
                                        if (kVar3 != null) {
                                            Cursor cursor = kVar3.f2156c;
                                            HashMap c6 = e.c(cursor, Integer.valueOf(kVar3.f2155b));
                                            if (!cursor.isLast() && !cursor.isAfterLast()) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                c6.put("cursorId", num);
                                            }
                                            cVar22.a(c6);
                                            if (!z4) {
                                                eVar2.b(kVar3);
                                                return;
                                            }
                                            return;
                                        }
                                        throw new IllegalStateException("Cursor " + intValue + " not found");
                                    } catch (Exception e52) {
                                        eVar2.i(e52, cVar22);
                                        if (kVar3 != null) {
                                            eVar2.b(kVar3);
                                        } else {
                                            kVar = kVar3;
                                        }
                                        if (0 == 0 && kVar != null) {
                                            eVar2.b(kVar);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && kVar3 != null) {
                                        eVar2.b(kVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                eVar.e(cVar5);
                                return;
                            case 2:
                                eVar.f(cVar5);
                                return;
                            case 3:
                                eVar.d(cVar5);
                                return;
                            default:
                                N4.c cVar32 = cVar5;
                                Object b6 = cVar32.b("inTransaction");
                                if (b6 instanceof Boolean) {
                                    bool = (Boolean) b6;
                                } else {
                                    bool = null;
                                }
                                if (Boolean.TRUE.equals(bool) && cVar32.g() && ((Integer) cVar32.b("transactionId")) == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                e eVar3 = eVar;
                                if (z3) {
                                    int i112 = eVar3.f2133k + 1;
                                    eVar3.f2133k = i112;
                                    eVar3.f2134l = Integer.valueOf(i112);
                                }
                                if (!eVar3.g(cVar32)) {
                                    if (z3) {
                                        eVar3.f2134l = null;
                                        return;
                                    }
                                    return;
                                } else if (z3) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.f2134l);
                                    cVar32.a(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.f2134l = null;
                                    }
                                    cVar32.a(null);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                HashMap hashMap7 = p.f2176M;
                Boolean bool = Boolean.TRUE;
                boolean equals = bool.equals(methodCall.a("noResult"));
                boolean equals2 = bool.equals(methodCall.a("continueOnError"));
                List list = (List) methodCall.a("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    N4.a aVar2 = new N4.a((Map) it.next(), equals);
                    String d6 = aVar2.d();
                    d6.getClass();
                    char c6 = 65535;
                    switch (d6.hashCode()) {
                        case -1319569547:
                            if (d6.equals("execute")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case -1183792455:
                            if (d6.equals("insert")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case -838846263:
                            if (d6.equals("update")) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case 107944136:
                            if (d6.equals("query")) {
                                c6 = 3;
                                break;
                            }
                            break;
                    }
                    y yVar = aVar2.f2252M;
                    switch (c6) {
                        case 0:
                            if (!eVar.g(aVar2)) {
                                if (equals2) {
                                    aVar2.h(arrayList);
                                    break;
                                } else {
                                    aVar.c((String) yVar.f3284H, (String) yVar.f3286M, yVar.f3287Q);
                                    return;
                                }
                            } else {
                                aVar2.a(null);
                                aVar2.i(arrayList);
                                break;
                            }
                        case 1:
                            if (eVar.d(aVar2)) {
                                aVar2.i(arrayList);
                                break;
                            } else if (equals2) {
                                aVar2.h(arrayList);
                                break;
                            } else {
                                aVar.c((String) yVar.f3284H, (String) yVar.f3286M, yVar.f3287Q);
                                return;
                            }
                        case 2:
                            if (eVar.f(aVar2)) {
                                aVar2.i(arrayList);
                                break;
                            } else if (equals2) {
                                aVar2.h(arrayList);
                                break;
                            } else {
                                aVar.c((String) yVar.f3284H, (String) yVar.f3286M, yVar.f3287Q);
                                return;
                            }
                        case 3:
                            if (eVar.e(aVar2)) {
                                aVar2.i(arrayList);
                                break;
                            } else if (equals2) {
                                aVar2.h(arrayList);
                                break;
                            } else {
                                aVar.c((String) yVar.f3284H, (String) yVar.f3286M, yVar.f3287Q);
                                return;
                            }
                        default:
                            aVar.c("bad_param", AbstractC0025m0.D("Batch method '", d6, "' not supported"), null);
                            return;
                    }
                }
                if (equals) {
                    aVar.a(null);
                    return;
                } else {
                    aVar.a(arrayList);
                    return;
                }
        }
    }

    public /* synthetic */ l(MethodCall methodCall, e eVar, io.flutter.plugin.common.a aVar) {
        this.f2157H = 3;
        this.f2158L = methodCall;
        this.f2160Q = eVar;
        this.f2159M = aVar;
    }

    public /* synthetic */ l(MethodCall methodCall, io.flutter.plugin.common.a aVar, e eVar, int i6) {
        this.f2157H = i6;
        this.f2158L = methodCall;
        this.f2159M = aVar;
        this.f2160Q = eVar;
    }
}

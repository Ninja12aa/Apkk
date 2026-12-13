package D6;

import B2.v;
import J5.B;
import android.database.Cursor;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z6.o f1564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y6.i f1565c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f1566d;

    public /* synthetic */ k(e eVar, Z6.o oVar, Y6.i iVar) {
        this.f1563a = 6;
        this.f1566d = eVar;
        this.f1564b = oVar;
        this.f1565c = iVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        char c3;
        final int i9 = 3;
        final int i10 = 2;
        final int i11 = 1;
        final int i12 = 0;
        Y6.i iVar = this.f1565c;
        Z6.o oVar = this.f1564b;
        final e eVar = this.f1566d;
        switch (this.f1563a) {
            case 0:
                HashMap hashMap = o.f1584c;
                final E6.c cVar = new E6.c(oVar, iVar);
                eVar.l(cVar, new Runnable() { // from class: D6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                e eVar2 = eVar;
                                E6.c cVar2 = cVar;
                                Z6.o oVar2 = cVar2.f2087u;
                                Integer num = (Integer) oVar2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(oVar2.a("cancel"));
                                if (a.a(eVar2.f1537d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap2 = eVar2.f1540g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap2.get(num);
                                    if (jVar2 != null) {
                                        eVar2.b(jVar2);
                                    }
                                    cVar2.b(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap2.get(num);
                                boolean z8 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f1562c;
                                        HashMap c9 = e.c(cursor, Integer.valueOf(jVar3.f1561b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            c9.put("cursorId", num);
                                        }
                                        cVar2.b(c9);
                                        if (z8) {
                                            return;
                                        }
                                        eVar2.b(jVar3);
                                        return;
                                    } catch (Exception e9) {
                                        eVar2.i(e9, cVar2);
                                        if (jVar3 != null) {
                                            eVar2.b(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        eVar2.b(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        eVar2.b(jVar3);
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
                                e eVar3 = eVar;
                                s8.k kVar = cVar;
                                Object i13 = kVar.i("inTransaction");
                                Boolean bool = i13 instanceof Boolean ? (Boolean) i13 : null;
                                boolean z9 = Boolean.TRUE.equals(bool) && kVar.o() && ((Integer) kVar.i("transactionId")) == null;
                                if (z9) {
                                    int i14 = eVar3.f1544k + 1;
                                    eVar3.f1544k = i14;
                                    eVar3.l = Integer.valueOf(i14);
                                }
                                if (!eVar3.g(kVar)) {
                                    if (z9) {
                                        eVar3.l = null;
                                        return;
                                    }
                                    return;
                                } else if (z9) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", eVar3.l);
                                    kVar.b(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.l = null;
                                    }
                                    kVar.b(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                HashMap hashMap2 = o.f1584c;
                final E6.c cVar2 = new E6.c(oVar, iVar);
                eVar.l(cVar2, new Runnable() { // from class: D6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                e eVar2 = eVar;
                                E6.c cVar22 = cVar2;
                                Z6.o oVar2 = cVar22.f2087u;
                                Integer num = (Integer) oVar2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(oVar2.a("cancel"));
                                if (a.a(eVar2.f1537d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = eVar2.f1540g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        eVar2.b(jVar2);
                                    }
                                    cVar22.b(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z8 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f1562c;
                                        HashMap c9 = e.c(cursor, Integer.valueOf(jVar3.f1561b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            c9.put("cursorId", num);
                                        }
                                        cVar22.b(c9);
                                        if (z8) {
                                            return;
                                        }
                                        eVar2.b(jVar3);
                                        return;
                                    } catch (Exception e9) {
                                        eVar2.i(e9, cVar22);
                                        if (jVar3 != null) {
                                            eVar2.b(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        eVar2.b(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        eVar2.b(jVar3);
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
                                e eVar3 = eVar;
                                s8.k kVar = cVar2;
                                Object i13 = kVar.i("inTransaction");
                                Boolean bool = i13 instanceof Boolean ? (Boolean) i13 : null;
                                boolean z9 = Boolean.TRUE.equals(bool) && kVar.o() && ((Integer) kVar.i("transactionId")) == null;
                                if (z9) {
                                    int i14 = eVar3.f1544k + 1;
                                    eVar3.f1544k = i14;
                                    eVar3.l = Integer.valueOf(i14);
                                }
                                if (!eVar3.g(kVar)) {
                                    if (z9) {
                                        eVar3.l = null;
                                        return;
                                    }
                                    return;
                                } else if (z9) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", eVar3.l);
                                    kVar.b(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.l = null;
                                    }
                                    kVar.b(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 2:
                HashMap hashMap3 = o.f1584c;
                final E6.c cVar3 = new E6.c(oVar, iVar);
                eVar.l(cVar3, new Runnable() { // from class: D6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                e eVar2 = eVar;
                                E6.c cVar22 = cVar3;
                                Z6.o oVar2 = cVar22.f2087u;
                                Integer num = (Integer) oVar2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(oVar2.a("cancel"));
                                if (a.a(eVar2.f1537d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = eVar2.f1540g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        eVar2.b(jVar2);
                                    }
                                    cVar22.b(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z8 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f1562c;
                                        HashMap c9 = e.c(cursor, Integer.valueOf(jVar3.f1561b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            c9.put("cursorId", num);
                                        }
                                        cVar22.b(c9);
                                        if (z8) {
                                            return;
                                        }
                                        eVar2.b(jVar3);
                                        return;
                                    } catch (Exception e9) {
                                        eVar2.i(e9, cVar22);
                                        if (jVar3 != null) {
                                            eVar2.b(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        eVar2.b(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        eVar2.b(jVar3);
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
                                e eVar3 = eVar;
                                s8.k kVar = cVar3;
                                Object i13 = kVar.i("inTransaction");
                                Boolean bool = i13 instanceof Boolean ? (Boolean) i13 : null;
                                boolean z9 = Boolean.TRUE.equals(bool) && kVar.o() && ((Integer) kVar.i("transactionId")) == null;
                                if (z9) {
                                    int i14 = eVar3.f1544k + 1;
                                    eVar3.f1544k = i14;
                                    eVar3.l = Integer.valueOf(i14);
                                }
                                if (!eVar3.g(kVar)) {
                                    if (z9) {
                                        eVar3.l = null;
                                        return;
                                    }
                                    return;
                                } else if (z9) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.l);
                                    kVar.b(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.l = null;
                                    }
                                    kVar.b(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 3:
                HashMap hashMap4 = o.f1584c;
                try {
                    eVar.f1542i.setLocale(Locale.forLanguageTag((String) oVar.a("locale")));
                    iVar.c(null);
                    break;
                } catch (Exception e9) {
                    iVar.a(null, "sqlite_error", "Error calling setLocale: " + e9.getMessage());
                    return;
                }
            case 4:
                HashMap hashMap5 = o.f1584c;
                final E6.c cVar4 = new E6.c(oVar, iVar);
                final int i13 = 4;
                eVar.l(cVar4, new Runnable() { // from class: D6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i13) {
                            case 0:
                                e eVar2 = eVar;
                                E6.c cVar22 = cVar4;
                                Z6.o oVar2 = cVar22.f2087u;
                                Integer num = (Integer) oVar2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(oVar2.a("cancel"));
                                if (a.a(eVar2.f1537d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = eVar2.f1540g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        eVar2.b(jVar2);
                                    }
                                    cVar22.b(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z8 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f1562c;
                                        HashMap c9 = e.c(cursor, Integer.valueOf(jVar3.f1561b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            c9.put("cursorId", num);
                                        }
                                        cVar22.b(c9);
                                        if (z8) {
                                            return;
                                        }
                                        eVar2.b(jVar3);
                                        return;
                                    } catch (Exception e92) {
                                        eVar2.i(e92, cVar22);
                                        if (jVar3 != null) {
                                            eVar2.b(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        eVar2.b(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        eVar2.b(jVar3);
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
                                e eVar3 = eVar;
                                s8.k kVar = cVar4;
                                Object i132 = kVar.i("inTransaction");
                                Boolean bool = i132 instanceof Boolean ? (Boolean) i132 : null;
                                boolean z9 = Boolean.TRUE.equals(bool) && kVar.o() && ((Integer) kVar.i("transactionId")) == null;
                                if (z9) {
                                    int i14 = eVar3.f1544k + 1;
                                    eVar3.f1544k = i14;
                                    eVar3.l = Integer.valueOf(i14);
                                }
                                if (!eVar3.g(kVar)) {
                                    if (z9) {
                                        eVar3.l = null;
                                        return;
                                    }
                                    return;
                                } else if (z9) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.l);
                                    kVar.b(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.l = null;
                                    }
                                    kVar.b(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 5:
                HashMap hashMap6 = o.f1584c;
                final E6.c cVar5 = new E6.c(oVar, iVar);
                eVar.l(cVar5, new Runnable() { // from class: D6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                e eVar2 = eVar;
                                E6.c cVar22 = cVar5;
                                Z6.o oVar2 = cVar22.f2087u;
                                Integer num = (Integer) oVar2.a("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(oVar2.a("cancel"));
                                if (a.a(eVar2.f1537d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar2.h());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = eVar2.f1540g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        eVar2.b(jVar2);
                                    }
                                    cVar22.b(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z8 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f1562c;
                                        HashMap c9 = e.c(cursor, Integer.valueOf(jVar3.f1561b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            c9.put("cursorId", num);
                                        }
                                        cVar22.b(c9);
                                        if (z8) {
                                            return;
                                        }
                                        eVar2.b(jVar3);
                                        return;
                                    } catch (Exception e92) {
                                        eVar2.i(e92, cVar22);
                                        if (jVar3 != null) {
                                            eVar2.b(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        eVar2.b(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        eVar2.b(jVar3);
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
                                e eVar3 = eVar;
                                s8.k kVar = cVar5;
                                Object i132 = kVar.i("inTransaction");
                                Boolean bool = i132 instanceof Boolean ? (Boolean) i132 : null;
                                boolean z9 = Boolean.TRUE.equals(bool) && kVar.o() && ((Integer) kVar.i("transactionId")) == null;
                                if (z9) {
                                    int i14 = eVar3.f1544k + 1;
                                    eVar3.f1544k = i14;
                                    eVar3.l = Integer.valueOf(i14);
                                }
                                if (!eVar3.g(kVar)) {
                                    if (z9) {
                                        eVar3.l = null;
                                        return;
                                    }
                                    return;
                                } else if (z9) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", eVar3.l);
                                    kVar.b(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar3.l = null;
                                    }
                                    kVar.b(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                HashMap hashMap7 = o.f1584c;
                Boolean bool = Boolean.TRUE;
                boolean equals = bool.equals(oVar.a("noResult"));
                boolean equals2 = bool.equals(oVar.a("continueOnError"));
                List list = (List) oVar.a("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    E6.a aVar = new E6.a((Map) it.next(), equals);
                    String k2 = aVar.k();
                    k2.getClass();
                    B b9 = aVar.f2083u;
                    switch (k2.hashCode()) {
                        case -1319569547:
                            if (k2.equals("execute")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1183792455:
                            if (k2.equals("insert")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -838846263:
                            if (k2.equals("update")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 107944136:
                            if (k2.equals("query")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            if (!eVar.g(aVar)) {
                                if (!equals2) {
                                    iVar.a((HashMap) b9.f3833e, (String) b9.f3830b, (String) b9.f3832d);
                                    break;
                                } else {
                                    aVar.B(arrayList);
                                    break;
                                }
                            } else {
                                aVar.b(null);
                                aVar.C(arrayList);
                                break;
                            }
                        case 1:
                            if (!eVar.d(aVar)) {
                                if (!equals2) {
                                    iVar.a((HashMap) b9.f3833e, (String) b9.f3830b, (String) b9.f3832d);
                                    break;
                                } else {
                                    aVar.B(arrayList);
                                    break;
                                }
                            } else {
                                aVar.C(arrayList);
                                break;
                            }
                        case 2:
                            if (!eVar.f(aVar)) {
                                if (!equals2) {
                                    iVar.a((HashMap) b9.f3833e, (String) b9.f3830b, (String) b9.f3832d);
                                    break;
                                } else {
                                    aVar.B(arrayList);
                                    break;
                                }
                            } else {
                                aVar.C(arrayList);
                                break;
                            }
                        case 3:
                            if (!eVar.e(aVar)) {
                                if (!equals2) {
                                    iVar.a((HashMap) b9.f3833e, (String) b9.f3830b, (String) b9.f3832d);
                                    break;
                                } else {
                                    aVar.B(arrayList);
                                    break;
                                }
                            } else {
                                aVar.C(arrayList);
                                break;
                            }
                        default:
                            iVar.a(null, "bad_param", v.k("Batch method '", k2, "' not supported"));
                            break;
                    }
                }
                if (!equals) {
                    iVar.c(arrayList);
                    break;
                } else {
                    iVar.c(null);
                    break;
                }
        }
    }

    public /* synthetic */ k(Z6.o oVar, e eVar, Y6.i iVar) {
        this.f1563a = 3;
        this.f1564b = oVar;
        this.f1566d = eVar;
        this.f1565c = iVar;
    }

    public /* synthetic */ k(Z6.o oVar, Y6.i iVar, e eVar, int i9) {
        this.f1563a = i9;
        this.f1564b = oVar;
        this.f1565c = iVar;
        this.f1566d = eVar;
    }
}

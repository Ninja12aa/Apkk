package j4;

import B.AbstractC0020i;
import C0.C0058o;
import X2.AbstractC0358y4;
import android.database.Cursor;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k4.C1505a;
import k4.C1507c;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10322S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ MethodCall f10323T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10324U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1478e f10325V;

    public /* synthetic */ k(MethodCall methodCall, MethodChannel.Result result, C1478e c1478e, int i5) {
        this.f10322S = i5;
        this.f10323T = methodCall;
        this.f10324U = result;
        this.f10325V = c1478e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        char c6;
        final int i5 = 3;
        final int i6 = 2;
        final int i7 = 1;
        final int i8 = 0;
        MethodChannel.Result result = this.f10324U;
        MethodCall methodCall = this.f10323T;
        final C1478e c1478e = this.f10325V;
        switch (this.f10322S) {
            case 0:
                HashMap hashMap = o.f10341U;
                final C1507c c1507c = new C1507c(methodCall, result);
                c1478e.m(c1507c, new Runnable() { // from class: j4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                C1478e c1478e2 = c1478e;
                                C1507c c1507c2 = c1507c;
                                MethodCall methodCall2 = c1507c2.f10525U;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (AbstractC1474a.a(c1478e2.f10295d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e2.i());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap2 = c1478e2.f10298g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap2.get(num);
                                    if (jVar2 != null) {
                                        c1478e2.c(jVar2);
                                    }
                                    c1507c2.e(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap2.get(num);
                                boolean z2 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f10321c;
                                        HashMap d4 = C1478e.d(cursor, Integer.valueOf(jVar3.f10320b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            d4.put("cursorId", num);
                                        }
                                        c1507c2.e(d4);
                                        if (z2) {
                                            return;
                                        }
                                        c1478e2.c(jVar3);
                                        return;
                                    } catch (Exception e6) {
                                        c1478e2.j(e6, c1507c2);
                                        if (jVar3 != null) {
                                            c1478e2.c(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        c1478e2.c(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        c1478e2.c(jVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                c1478e.f(c1507c);
                                return;
                            case 2:
                                c1478e.g(c1507c);
                                return;
                            case 3:
                                c1478e.e(c1507c);
                                return;
                            default:
                                C1478e c1478e3 = c1478e;
                                AbstractC0358y4 abstractC0358y4 = c1507c;
                                Object a3 = abstractC0358y4.a("inTransaction");
                                Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
                                boolean z6 = Boolean.TRUE.equals(bool) && abstractC0358y4.g() && ((Integer) abstractC0358y4.a("transactionId")) == null;
                                if (z6) {
                                    int i9 = c1478e3.f10301k + 1;
                                    c1478e3.f10301k = i9;
                                    c1478e3.f10302l = Integer.valueOf(i9);
                                }
                                if (!c1478e3.h(abstractC0358y4)) {
                                    if (z6) {
                                        c1478e3.f10302l = null;
                                        return;
                                    }
                                    return;
                                } else if (z6) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", c1478e3.f10302l);
                                    abstractC0358y4.e(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        c1478e3.f10302l = null;
                                    }
                                    abstractC0358y4.e(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                HashMap hashMap2 = o.f10341U;
                final C1507c c1507c2 = new C1507c(methodCall, result);
                c1478e.m(c1507c2, new Runnable() { // from class: j4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                C1478e c1478e2 = c1478e;
                                C1507c c1507c22 = c1507c2;
                                MethodCall methodCall2 = c1507c22.f10525U;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (AbstractC1474a.a(c1478e2.f10295d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e2.i());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = c1478e2.f10298g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        c1478e2.c(jVar2);
                                    }
                                    c1507c22.e(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z2 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f10321c;
                                        HashMap d4 = C1478e.d(cursor, Integer.valueOf(jVar3.f10320b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            d4.put("cursorId", num);
                                        }
                                        c1507c22.e(d4);
                                        if (z2) {
                                            return;
                                        }
                                        c1478e2.c(jVar3);
                                        return;
                                    } catch (Exception e6) {
                                        c1478e2.j(e6, c1507c22);
                                        if (jVar3 != null) {
                                            c1478e2.c(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        c1478e2.c(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        c1478e2.c(jVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                c1478e.f(c1507c2);
                                return;
                            case 2:
                                c1478e.g(c1507c2);
                                return;
                            case 3:
                                c1478e.e(c1507c2);
                                return;
                            default:
                                C1478e c1478e3 = c1478e;
                                AbstractC0358y4 abstractC0358y4 = c1507c2;
                                Object a3 = abstractC0358y4.a("inTransaction");
                                Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
                                boolean z6 = Boolean.TRUE.equals(bool) && abstractC0358y4.g() && ((Integer) abstractC0358y4.a("transactionId")) == null;
                                if (z6) {
                                    int i9 = c1478e3.f10301k + 1;
                                    c1478e3.f10301k = i9;
                                    c1478e3.f10302l = Integer.valueOf(i9);
                                }
                                if (!c1478e3.h(abstractC0358y4)) {
                                    if (z6) {
                                        c1478e3.f10302l = null;
                                        return;
                                    }
                                    return;
                                } else if (z6) {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("transactionId", c1478e3.f10302l);
                                    abstractC0358y4.e(hashMap3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        c1478e3.f10302l = null;
                                    }
                                    abstractC0358y4.e(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 2:
                HashMap hashMap3 = o.f10341U;
                final C1507c c1507c3 = new C1507c(methodCall, result);
                c1478e.m(c1507c3, new Runnable() { // from class: j4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                C1478e c1478e2 = c1478e;
                                C1507c c1507c22 = c1507c3;
                                MethodCall methodCall2 = c1507c22.f10525U;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (AbstractC1474a.a(c1478e2.f10295d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e2.i());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = c1478e2.f10298g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        c1478e2.c(jVar2);
                                    }
                                    c1507c22.e(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z2 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f10321c;
                                        HashMap d4 = C1478e.d(cursor, Integer.valueOf(jVar3.f10320b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            d4.put("cursorId", num);
                                        }
                                        c1507c22.e(d4);
                                        if (z2) {
                                            return;
                                        }
                                        c1478e2.c(jVar3);
                                        return;
                                    } catch (Exception e6) {
                                        c1478e2.j(e6, c1507c22);
                                        if (jVar3 != null) {
                                            c1478e2.c(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        c1478e2.c(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        c1478e2.c(jVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                c1478e.f(c1507c3);
                                return;
                            case 2:
                                c1478e.g(c1507c3);
                                return;
                            case 3:
                                c1478e.e(c1507c3);
                                return;
                            default:
                                C1478e c1478e3 = c1478e;
                                AbstractC0358y4 abstractC0358y4 = c1507c3;
                                Object a3 = abstractC0358y4.a("inTransaction");
                                Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
                                boolean z6 = Boolean.TRUE.equals(bool) && abstractC0358y4.g() && ((Integer) abstractC0358y4.a("transactionId")) == null;
                                if (z6) {
                                    int i9 = c1478e3.f10301k + 1;
                                    c1478e3.f10301k = i9;
                                    c1478e3.f10302l = Integer.valueOf(i9);
                                }
                                if (!c1478e3.h(abstractC0358y4)) {
                                    if (z6) {
                                        c1478e3.f10302l = null;
                                        return;
                                    }
                                    return;
                                } else if (z6) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", c1478e3.f10302l);
                                    abstractC0358y4.e(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        c1478e3.f10302l = null;
                                    }
                                    abstractC0358y4.e(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 3:
                HashMap hashMap4 = o.f10341U;
                try {
                    c1478e.f10300i.setLocale(Locale.forLanguageTag((String) methodCall.argument("locale")));
                    result.success(null);
                    break;
                } catch (Exception e6) {
                    result.error("sqlite_error", "Error calling setLocale: " + e6.getMessage(), null);
                    return;
                }
            case 4:
                HashMap hashMap5 = o.f10341U;
                final C1507c c1507c4 = new C1507c(methodCall, result);
                final int i9 = 4;
                c1478e.m(c1507c4, new Runnable() { // from class: j4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                C1478e c1478e2 = c1478e;
                                C1507c c1507c22 = c1507c4;
                                MethodCall methodCall2 = c1507c22.f10525U;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (AbstractC1474a.a(c1478e2.f10295d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e2.i());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = c1478e2.f10298g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        c1478e2.c(jVar2);
                                    }
                                    c1507c22.e(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z2 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f10321c;
                                        HashMap d4 = C1478e.d(cursor, Integer.valueOf(jVar3.f10320b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            d4.put("cursorId", num);
                                        }
                                        c1507c22.e(d4);
                                        if (z2) {
                                            return;
                                        }
                                        c1478e2.c(jVar3);
                                        return;
                                    } catch (Exception e62) {
                                        c1478e2.j(e62, c1507c22);
                                        if (jVar3 != null) {
                                            c1478e2.c(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        c1478e2.c(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        c1478e2.c(jVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                c1478e.f(c1507c4);
                                return;
                            case 2:
                                c1478e.g(c1507c4);
                                return;
                            case 3:
                                c1478e.e(c1507c4);
                                return;
                            default:
                                C1478e c1478e3 = c1478e;
                                AbstractC0358y4 abstractC0358y4 = c1507c4;
                                Object a3 = abstractC0358y4.a("inTransaction");
                                Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
                                boolean z6 = Boolean.TRUE.equals(bool) && abstractC0358y4.g() && ((Integer) abstractC0358y4.a("transactionId")) == null;
                                if (z6) {
                                    int i92 = c1478e3.f10301k + 1;
                                    c1478e3.f10301k = i92;
                                    c1478e3.f10302l = Integer.valueOf(i92);
                                }
                                if (!c1478e3.h(abstractC0358y4)) {
                                    if (z6) {
                                        c1478e3.f10302l = null;
                                        return;
                                    }
                                    return;
                                } else if (z6) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", c1478e3.f10302l);
                                    abstractC0358y4.e(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        c1478e3.f10302l = null;
                                    }
                                    abstractC0358y4.e(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 5:
                HashMap hashMap6 = o.f10341U;
                final C1507c c1507c5 = new C1507c(methodCall, result);
                c1478e.m(c1507c5, new Runnable() { // from class: j4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                C1478e c1478e2 = c1478e;
                                C1507c c1507c22 = c1507c5;
                                MethodCall methodCall2 = c1507c22.f10525U;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int intValue = num.intValue();
                                boolean equals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (AbstractC1474a.a(c1478e2.f10295d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e2.i());
                                    sb.append("cursor ");
                                    sb.append(intValue);
                                    sb.append(equals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap hashMap22 = c1478e2.f10298g;
                                j jVar = null;
                                if (equals) {
                                    j jVar2 = (j) hashMap22.get(num);
                                    if (jVar2 != null) {
                                        c1478e2.c(jVar2);
                                    }
                                    c1507c22.e(null);
                                    return;
                                }
                                j jVar3 = (j) hashMap22.get(num);
                                boolean z2 = false;
                                try {
                                    try {
                                        if (jVar3 == null) {
                                            throw new IllegalStateException("Cursor " + intValue + " not found");
                                        }
                                        Cursor cursor = jVar3.f10321c;
                                        HashMap d4 = C1478e.d(cursor, Integer.valueOf(jVar3.f10320b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            d4.put("cursorId", num);
                                        }
                                        c1507c22.e(d4);
                                        if (z2) {
                                            return;
                                        }
                                        c1478e2.c(jVar3);
                                        return;
                                    } catch (Exception e62) {
                                        c1478e2.j(e62, c1507c22);
                                        if (jVar3 != null) {
                                            c1478e2.c(jVar3);
                                        } else {
                                            jVar = jVar3;
                                        }
                                        if (0 != 0 || jVar == null) {
                                            return;
                                        }
                                        c1478e2.c(jVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && jVar3 != null) {
                                        c1478e2.c(jVar3);
                                    }
                                    throw th;
                                }
                            case 1:
                                c1478e.f(c1507c5);
                                return;
                            case 2:
                                c1478e.g(c1507c5);
                                return;
                            case 3:
                                c1478e.e(c1507c5);
                                return;
                            default:
                                C1478e c1478e3 = c1478e;
                                AbstractC0358y4 abstractC0358y4 = c1507c5;
                                Object a3 = abstractC0358y4.a("inTransaction");
                                Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
                                boolean z6 = Boolean.TRUE.equals(bool) && abstractC0358y4.g() && ((Integer) abstractC0358y4.a("transactionId")) == null;
                                if (z6) {
                                    int i92 = c1478e3.f10301k + 1;
                                    c1478e3.f10301k = i92;
                                    c1478e3.f10302l = Integer.valueOf(i92);
                                }
                                if (!c1478e3.h(abstractC0358y4)) {
                                    if (z6) {
                                        c1478e3.f10302l = null;
                                        return;
                                    }
                                    return;
                                } else if (z6) {
                                    HashMap hashMap32 = new HashMap();
                                    hashMap32.put("transactionId", c1478e3.f10302l);
                                    abstractC0358y4.e(hashMap32);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        c1478e3.f10302l = null;
                                    }
                                    abstractC0358y4.e(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                HashMap hashMap7 = o.f10341U;
                Boolean bool = Boolean.TRUE;
                boolean equals = bool.equals(methodCall.argument("noResult"));
                boolean equals2 = bool.equals(methodCall.argument("continueOnError"));
                List list = (List) methodCall.argument("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C1505a c1505a = new C1505a((Map) it.next(), equals);
                    String b2 = c1505a.b();
                    b2.getClass();
                    C0058o c0058o = c1505a.f10521U;
                    switch (b2.hashCode()) {
                        case -1319569547:
                            if (b2.equals("execute")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1183792455:
                            if (b2.equals("insert")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -838846263:
                            if (b2.equals("update")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 107944136:
                            if (b2.equals("query")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            if (!c1478e.h(c1505a)) {
                                if (!equals2) {
                                    result.error((String) c0058o.f701T, (String) c0058o.f702U, (HashMap) c0058o.f703V);
                                    break;
                                } else {
                                    c1505a.h(arrayList);
                                    break;
                                }
                            } else {
                                c1505a.e(null);
                                c1505a.j(arrayList);
                                break;
                            }
                        case 1:
                            if (!c1478e.e(c1505a)) {
                                if (!equals2) {
                                    result.error((String) c0058o.f701T, (String) c0058o.f702U, (HashMap) c0058o.f703V);
                                    break;
                                } else {
                                    c1505a.h(arrayList);
                                    break;
                                }
                            } else {
                                c1505a.j(arrayList);
                                break;
                            }
                        case 2:
                            if (!c1478e.g(c1505a)) {
                                if (!equals2) {
                                    result.error((String) c0058o.f701T, (String) c0058o.f702U, (HashMap) c0058o.f703V);
                                    break;
                                } else {
                                    c1505a.h(arrayList);
                                    break;
                                }
                            } else {
                                c1505a.j(arrayList);
                                break;
                            }
                        case 3:
                            if (!c1478e.f(c1505a)) {
                                if (!equals2) {
                                    result.error((String) c0058o.f701T, (String) c0058o.f702U, (HashMap) c0058o.f703V);
                                    break;
                                } else {
                                    c1505a.h(arrayList);
                                    break;
                                }
                            } else {
                                c1505a.j(arrayList);
                                break;
                            }
                        default:
                            result.error("bad_param", AbstractC0020i.j("Batch method '", b2, "' not supported"), null);
                            break;
                    }
                }
                if (!equals) {
                    result.success(arrayList);
                    break;
                } else {
                    result.success(null);
                    break;
                }
        }
    }

    public /* synthetic */ k(MethodCall methodCall, C1478e c1478e, MethodChannel.Result result) {
        this.f10322S = 3;
        this.f10323T = methodCall;
        this.f10325V = c1478e;
        this.f10324U = result;
    }

    public /* synthetic */ k(C1478e c1478e, MethodCall methodCall, MethodChannel.Result result) {
        this.f10322S = 6;
        this.f10325V = c1478e;
        this.f10323T = methodCall;
        this.f10324U = result;
    }
}

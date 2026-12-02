package O2;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t5.AbstractC1728g;
import u1.C1790y;
import u1.RunnableC1789x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.g8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0223g8 {
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        if (r9 == null) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(HashMap hashMap) {
        String[] strArr;
        List list;
        int i6;
        boolean z3;
        ConcurrentHashMap concurrentHashMap = C1790y.f13479e;
        C1790y c1790y = C1790y.f13475a;
        if (!R1.a.b(C1790y.class)) {
            try {
                if (!C1790y.f13477c.get()) {
                    c1790y.b();
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    int length = str2.length() - 1;
                    int i7 = 0;
                    boolean z4 = false;
                    while (i7 <= length) {
                        if (!z4) {
                            i6 = i7;
                        } else {
                            i6 = length;
                        }
                        if (G5.i.g(str2.charAt(i6), 32) <= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z4) {
                            if (!z3) {
                                z4 = true;
                            } else {
                                i7++;
                            }
                        } else if (!z3) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    String J6 = M1.T.J(c1790y.c(str, str2.subSequence(i7, length + 1).toString()));
                    if (concurrentHashMap.containsKey(str)) {
                        String str3 = (String) concurrentHashMap.get(str);
                        if (str3 != null) {
                            Pattern compile = Pattern.compile(",");
                            G5.i.e("compile(...)", compile);
                            O5.h.p(0);
                            Matcher matcher = compile.matcher(str3);
                            if (!matcher.find()) {
                                list = U7.a(str3.toString());
                            } else {
                                ArrayList arrayList = new ArrayList(10);
                                int i8 = 0;
                                do {
                                    arrayList.add(str3.subSequence(i8, matcher.start()).toString());
                                    i8 = matcher.end();
                                } while (matcher.find());
                                arrayList.add(str3.subSequence(i8, str3.length()).toString());
                                list = arrayList;
                            }
                            strArr = (String[]) list.toArray(new String[0]);
                        }
                        strArr = new String[0];
                        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
                        G5.i.f("elements", copyOf);
                        LinkedHashSet linkedHashSet = new LinkedHashSet(t5.s.c(copyOf.length));
                        AbstractC1728g.i(copyOf, linkedHashSet);
                        if (!linkedHashSet.contains(J6)) {
                            StringBuilder sb = new StringBuilder();
                            if (strArr.length == 0) {
                                sb.append(J6);
                            } else if (strArr.length < 5) {
                                sb.append(str3);
                                sb.append(",");
                                sb.append(J6);
                            } else {
                                for (int i9 = 1; i9 < 5; i9++) {
                                    sb.append(strArr[i9]);
                                    sb.append(",");
                                }
                                sb.append(J6);
                                linkedHashSet.remove(strArr[0]);
                            }
                            concurrentHashMap.put(str, sb.toString());
                        } else {
                            return;
                        }
                    } else {
                        concurrentHashMap.put(str, J6);
                    }
                }
                String C6 = M1.T.C(concurrentHashMap);
                if (!R1.a.b(c1790y)) {
                    try {
                        t1.s.c().execute(new RunnableC1789x(C6, 0));
                    } catch (Throwable th) {
                        R1.a.a(th, c1790y);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, C1790y.class);
            }
        }
    }
}

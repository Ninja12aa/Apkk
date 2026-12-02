package io.sentry.android.core.internal.threaddump;

import B.AbstractC0025m0;
import O2.V6;
import io.flutter.plugins.googlemaps.r;
import io.sentry.C1174q;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.f1;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.c;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f9194h = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f9195i = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");
    public static final Pattern j = Pattern.compile("----- pid (\\d+) at .*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f9196k = Pattern.compile("\\s*\\|\\s*sysTid=(\\d+).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f9197l = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f9198m = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f9199n = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f9200o = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f9201p = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f9202q = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f9203r = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f9204s = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f9205t = Pattern.compile(" *- waiting to lock an unknown object");

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f9206u = Pattern.compile("\\s+");

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f9207a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9208b;

    /* renamed from: c, reason: collision with root package name */
    public Long f9209c;

    /* renamed from: d, reason: collision with root package name */
    public final C1174q f9210d;

    /* renamed from: g, reason: collision with root package name */
    public final r f9213g = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f9211e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f9212f = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v0, types: [io.flutter.plugins.googlemaps.r, java.lang.Object] */
    public b(SentryOptions sentryOptions, boolean z3) {
        this.f9207a = sentryOptions;
        this.f9208b = z3;
        this.f9210d = new C1174q(sentryOptions);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [io.sentry.f1, java.lang.Object] */
    public static void a(u uVar, f1 f1Var) {
        Map map = uVar.f10222c0;
        if (map == null) {
            map = new HashMap();
        }
        f1 f1Var2 = (f1) map.get(f1Var.f9887L);
        if (f1Var2 != null) {
            f1Var2.f9886H = Math.max(f1Var2.f9886H, f1Var.f9886H);
        } else {
            String str = f1Var.f9887L;
            ?? obj = new Object();
            obj.f9886H = f1Var.f9886H;
            obj.f9887L = str;
            obj.f9888M = f1Var.f9888M;
            obj.f9889Q = f1Var.f9889Q;
            obj.f9890X = f1Var.f9890X;
            obj.f9891Y = io.sentry.util.a.p(f1Var.f9891Y);
            map.put(str, obj);
        }
        uVar.f10222c0 = map;
    }

    public static Long b(Matcher matcher, int i6) {
        String group = matcher.group(i6);
        if (group != null && group.length() != 0) {
            return Long.valueOf(Long.parseLong(group));
        }
        return null;
    }

    public static boolean c(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0351, code lost:
    
        if (r1 >= 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02db, code lost:
    
        r34 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02db A[EDGE_INSN: B:194:0x02db->B:193:0x02db BREAK  A[LOOP:1: B:91:0x02c5->B:106:0x056d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x059c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c9  */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v7, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v24, types: [io.sentry.protocol.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22, types: [io.sentry.protocol.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [io.sentry.protocol.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [io.sentry.protocol.u, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(K4.b bVar) {
        Pattern pattern;
        int i6;
        String str;
        Matcher matcher;
        Pattern pattern2;
        ArrayList arrayList;
        Matcher matcher2;
        Matcher matcher3;
        Object obj;
        ArrayList arrayList2;
        Matcher matcher4;
        Matcher matcher5;
        Matcher matcher6;
        Matcher matcher7;
        Matcher matcher8;
        io.sentry.protocol.r rVar;
        Matcher matcher9;
        Matcher matcher10;
        String str2;
        Matcher matcher11;
        Matcher matcher12;
        Matcher matcher13;
        Integer num;
        String a6;
        Integer num2;
        io.sentry.protocol.r rVar2;
        K4.b bVar2 = bVar;
        int i7 = bVar2.f1685L;
        Pattern pattern3 = f9194h;
        String str3 = "";
        Matcher matcher14 = pattern3.matcher("");
        Pattern pattern4 = f9195i;
        Matcher matcher15 = pattern4.matcher("");
        Matcher matcher16 = j.matcher("");
        while (true) {
            int i8 = bVar2.f1686M;
            ArrayList arrayList3 = this.f9212f;
            if (i8 < i7) {
                a d6 = bVar2.d();
                String str4 = "Internal error while parsing thread dump.";
                SentryOptions sentryOptions = this.f9207a;
                if (d6 == null) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                    return;
                }
                String str5 = d6.f9193a;
                Long l4 = null;
                if (!c(matcher14, str5) && !c(matcher15, str5)) {
                    if (c(matcher16, str5)) {
                        this.f9209c = b(matcher16, 1);
                    } else {
                        boolean startsWith = str5.startsWith("Free memory until OOME ");
                        r rVar3 = this.f9213g;
                        if (startsWith) {
                            rVar3.D().f10071b0 = r.L(str5.substring(23));
                        } else if (str5.startsWith("Free memory until GC ")) {
                            rVar3.D().f10070a0 = r.L(str5.substring(21));
                        } else if (str5.startsWith("Free memory ")) {
                            rVar3.D().f10069Z = r.L(str5.substring(12));
                        } else if (str5.startsWith("Total memory ")) {
                            rVar3.D().f10072c0 = r.L(str5.substring(13));
                        } else if (str5.startsWith("Max memory ")) {
                            rVar3.D().f10073d0 = r.L(str5.substring(11));
                        } else if (str5.startsWith("Total time waiting for GC to complete: ")) {
                            rVar3.D().f10068Y = r.M(str5.substring(39));
                        } else if (str5.startsWith("Total GC time: ")) {
                            rVar3.D().f10064L = r.M(str5.substring(15));
                        } else if (str5.startsWith("Total GC count: ")) {
                            c D4 = rVar3.D();
                            try {
                                l4 = Long.valueOf(Long.parseLong(str5.substring(16).trim()));
                            } catch (NumberFormatException unused) {
                            }
                            D4.f10063H = l4;
                        } else if (str5.startsWith("Total blocking GC time: ")) {
                            rVar3.D().f10066Q = r.M(str5.substring(24));
                        } else if (str5.startsWith("Total blocking GC count: ")) {
                            c D5 = rVar3.D();
                            try {
                                l4 = Long.valueOf(Long.parseLong(str5.substring(25).trim()));
                            } catch (NumberFormatException unused2) {
                            }
                            D5.f10065M = l4;
                        } else if (str5.startsWith("Total pre-OOME GC count: ")) {
                            c D6 = rVar3.D();
                            try {
                                l4 = Long.valueOf(Long.parseLong(str5.substring(25).trim()));
                            } catch (NumberFormatException unused3) {
                            }
                            D6.f10067X = l4;
                        }
                    }
                    i6 = i7;
                    pattern = pattern3;
                    str = str3;
                    matcher = matcher14;
                    pattern2 = pattern4;
                    matcher3 = matcher15;
                    matcher2 = matcher16;
                } else {
                    bVar2.f1686M--;
                    ?? obj2 = new Object();
                    Matcher matcher17 = pattern3.matcher(str3);
                    Matcher matcher18 = pattern4.matcher(str3);
                    pattern = pattern3;
                    if (bVar2.f1686M < i7) {
                        a d7 = bVar2.d();
                        if (d7 == null) {
                            sentryOptions.getLogger().r(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                        } else {
                            String str6 = d7.f9193a;
                            matcher = matcher14;
                            pattern2 = pattern4;
                            if (c(matcher17, str6)) {
                                Long b6 = b(matcher17, 4);
                                if (b6 == null) {
                                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                                    i6 = i7;
                                    str = str3;
                                    matcher3 = matcher15;
                                    matcher2 = matcher16;
                                    arrayList = arrayList3;
                                    obj = null;
                                    if (obj == null) {
                                        arrayList.add(obj);
                                    }
                                } else {
                                    obj2.f10213H = b6;
                                    String group = matcher17.group(1);
                                    obj2.f10215M = group;
                                    if ("main".equals(group)) {
                                        obj2.f10220a0 = Boolean.TRUE;
                                    }
                                    String group2 = matcher17.group(5);
                                    if (group2 != null) {
                                        if (group2.contains(" ")) {
                                            obj2.f10216Q = group2.substring(0, group2.indexOf(32));
                                        } else {
                                            obj2.f10216Q = group2;
                                        }
                                    }
                                    SentryOptions sentryOptions2 = (SentryOptions) this.f9210d.f10241H;
                                    arrayList2 = new ArrayList();
                                    Matcher matcher19 = f9197l.matcher(str3);
                                    matcher4 = f9198m.matcher(str3);
                                    Matcher matcher20 = f9199n.matcher(str3);
                                    Matcher matcher21 = f9200o.matcher(str3);
                                    Matcher matcher22 = f9202q.matcher(str3);
                                    matcher3 = matcher15;
                                    Matcher matcher23 = f9201p.matcher(str3);
                                    matcher2 = matcher16;
                                    Matcher matcher24 = f9204s.matcher(str3);
                                    Matcher matcher25 = f9203r.matcher(str3);
                                    arrayList = arrayList3;
                                    matcher5 = f9205t.matcher(str3);
                                    matcher6 = f9206u.matcher(str3);
                                    matcher7 = f9196k.matcher(str3);
                                    str = str3;
                                    matcher8 = matcher25;
                                    rVar = null;
                                    while (true) {
                                        if (bVar2.f1686M >= i7) {
                                            break;
                                        }
                                        a d8 = bVar2.d();
                                        if (d8 == null) {
                                            sentryOptions.getLogger().r(SentryLevel.WARNING, str4, new Object[0]);
                                            break;
                                        }
                                        String str7 = d8.f9193a;
                                        if (c(matcher7, str7)) {
                                            Long b7 = b(matcher7, 1);
                                            if (b7 != null && b7.equals(this.f9209c)) {
                                                obj2.f10220a0 = Boolean.TRUE;
                                            }
                                            i6 = i7;
                                            matcher9 = matcher7;
                                            rVar2 = rVar;
                                        } else {
                                            i6 = i7;
                                            if (c(matcher4, str7)) {
                                                ?? obj3 = new Object();
                                                matcher9 = matcher7;
                                                String group3 = matcher4.group(1);
                                                String group4 = matcher4.group(2);
                                                if (group3 != null && !group3.isEmpty()) {
                                                    group4 = AbstractC0025m0.m(group3, ".", group4);
                                                }
                                                obj3.f10192Y = group4;
                                                obj3.f10191X = matcher4.group(3);
                                                obj3.f10190Q = matcher4.group(4);
                                                String group5 = matcher4.group(5);
                                                if (group5 != null && group5.length() != 0) {
                                                    int parseInt = Integer.parseInt(group5);
                                                    num2 = Integer.valueOf(parseInt);
                                                }
                                                num2 = null;
                                                obj3.f10193Z = num2;
                                                obj3.f10197d0 = C1174q.R(group4, sentryOptions2.getInAppIncludes(), sentryOptions2.getInAppExcludes());
                                                arrayList2.add(obj3);
                                                rVar2 = obj3;
                                            } else {
                                                matcher9 = matcher7;
                                                if (c(matcher19, str7)) {
                                                    ?? obj4 = new Object();
                                                    obj4.f10198e0 = matcher19.group(3);
                                                    obj4.f10191X = matcher19.group(6);
                                                    String group6 = matcher19.group(7);
                                                    if (group6 != null && group6.length() != 0) {
                                                        num = Integer.valueOf(Integer.parseInt(group6));
                                                    } else {
                                                        num = null;
                                                    }
                                                    obj4.f10193Z = num;
                                                    obj4.f10202j0 = "0x" + matcher19.group(2);
                                                    obj4.f10200g0 = "native";
                                                    String group7 = matcher19.group(8);
                                                    if (group7 == null) {
                                                        a6 = null;
                                                    } else {
                                                        a6 = V6.a(group7);
                                                    }
                                                    if (a6 != null) {
                                                        HashMap hashMap = this.f9211e;
                                                        if (!hashMap.containsKey(a6)) {
                                                            DebugImage debugImage = new DebugImage();
                                                            debugImage.setDebugId(a6);
                                                            matcher10 = matcher4;
                                                            debugImage.setType("elf");
                                                            str2 = str4;
                                                            debugImage.setCodeFile(matcher19.group(4));
                                                            debugImage.setCodeId(group7);
                                                            hashMap.put(a6, debugImage);
                                                        } else {
                                                            matcher10 = matcher4;
                                                            str2 = str4;
                                                        }
                                                        obj4.f10203k0 = "rel:".concat(a6);
                                                    } else {
                                                        matcher10 = matcher4;
                                                        str2 = str4;
                                                    }
                                                    arrayList2.add(obj4);
                                                    rVar = null;
                                                } else {
                                                    matcher10 = matcher4;
                                                    str2 = str4;
                                                    if (c(matcher20, str7)) {
                                                        ?? obj5 = new Object();
                                                        String group8 = matcher20.group(1);
                                                        String group9 = matcher20.group(2);
                                                        if (group8 != null && !group8.isEmpty()) {
                                                            group9 = AbstractC0025m0.m(group8, ".", group9);
                                                        }
                                                        obj5.f10192Y = group9;
                                                        obj5.f10191X = matcher20.group(3);
                                                        obj5.f10197d0 = C1174q.R(group9, sentryOptions2.getInAppIncludes(), sentryOptions2.getInAppExcludes());
                                                        obj5.f10199f0 = Boolean.TRUE;
                                                        arrayList2.add(obj5);
                                                        rVar = obj5;
                                                    } else {
                                                        rVar = rVar;
                                                        if (c(matcher21, str7)) {
                                                            if (rVar != null) {
                                                                ?? obj6 = new Object();
                                                                obj6.f9886H = 1;
                                                                obj6.f9887L = matcher21.group(1);
                                                                obj6.f9888M = matcher21.group(2);
                                                                obj6.f9889Q = matcher21.group(3);
                                                                rVar.f10207o0 = obj6;
                                                                a(obj2, obj6);
                                                                rVar = rVar;
                                                            }
                                                        } else {
                                                            rVar = rVar;
                                                            if (c(matcher22, str7)) {
                                                                if (rVar != null) {
                                                                    ?? obj7 = new Object();
                                                                    obj7.f9886H = 2;
                                                                    obj7.f9887L = matcher22.group(1);
                                                                    obj7.f9888M = matcher22.group(2);
                                                                    obj7.f9889Q = matcher22.group(3);
                                                                    rVar.f10207o0 = obj7;
                                                                    a(obj2, obj7);
                                                                    rVar = rVar;
                                                                }
                                                            } else {
                                                                rVar = rVar;
                                                                if (c(matcher23, str7)) {
                                                                    if (rVar != null) {
                                                                        ?? obj8 = new Object();
                                                                        obj8.f9886H = 4;
                                                                        obj8.f9887L = matcher23.group(1);
                                                                        obj8.f9888M = matcher23.group(2);
                                                                        obj8.f9889Q = matcher23.group(3);
                                                                        rVar.f10207o0 = obj8;
                                                                        a(obj2, obj8);
                                                                        rVar = rVar;
                                                                    }
                                                                } else {
                                                                    if (c(matcher24, str7)) {
                                                                        if (rVar != null) {
                                                                            ?? obj9 = new Object();
                                                                            obj9.f9886H = 8;
                                                                            obj9.f9887L = matcher24.group(1);
                                                                            obj9.f9888M = matcher24.group(2);
                                                                            obj9.f9889Q = matcher24.group(3);
                                                                            obj9.f9890X = b(matcher24, 4);
                                                                            rVar.f10207o0 = obj9;
                                                                            a(obj2, obj9);
                                                                        }
                                                                        matcher12 = matcher5;
                                                                        matcher13 = matcher6;
                                                                        matcher11 = matcher8;
                                                                    } else {
                                                                        matcher11 = matcher8;
                                                                        if (c(matcher11, str7)) {
                                                                            if (rVar != null) {
                                                                                ?? obj10 = new Object();
                                                                                obj10.f9886H = 8;
                                                                                obj10.f9887L = matcher11.group(1);
                                                                                obj10.f9888M = matcher11.group(2);
                                                                                obj10.f9889Q = matcher11.group(3);
                                                                                rVar.f10207o0 = obj10;
                                                                                a(obj2, obj10);
                                                                            }
                                                                            matcher12 = matcher5;
                                                                        } else {
                                                                            matcher12 = matcher5;
                                                                            if (c(matcher12, str7)) {
                                                                                if (rVar != null) {
                                                                                    ?? obj11 = new Object();
                                                                                    obj11.f9886H = 8;
                                                                                    rVar.f10207o0 = obj11;
                                                                                    a(obj2, obj11);
                                                                                }
                                                                            } else {
                                                                                if (str7.length() == 0) {
                                                                                    break;
                                                                                }
                                                                                matcher13 = matcher6;
                                                                                if (c(matcher13, str7)) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                        matcher13 = matcher6;
                                                                    }
                                                                    matcher8 = matcher11;
                                                                    matcher6 = matcher13;
                                                                    matcher5 = matcher12;
                                                                    matcher4 = matcher10;
                                                                    matcher7 = matcher9;
                                                                    i7 = i6;
                                                                    str4 = str2;
                                                                    bVar2 = bVar;
                                                                    rVar = rVar;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                matcher12 = matcher5;
                                                matcher13 = matcher6;
                                                matcher11 = matcher8;
                                                matcher8 = matcher11;
                                                matcher6 = matcher13;
                                                matcher5 = matcher12;
                                                matcher4 = matcher10;
                                                matcher7 = matcher9;
                                                i7 = i6;
                                                str4 = str2;
                                                bVar2 = bVar;
                                                rVar = rVar;
                                            }
                                        }
                                        matcher10 = matcher4;
                                        str2 = str4;
                                        rVar = rVar2;
                                        matcher12 = matcher5;
                                        matcher13 = matcher6;
                                        matcher11 = matcher8;
                                        matcher8 = matcher11;
                                        matcher6 = matcher13;
                                        matcher5 = matcher12;
                                        matcher4 = matcher10;
                                        matcher7 = matcher9;
                                        i7 = i6;
                                        str4 = str2;
                                        bVar2 = bVar;
                                        rVar = rVar;
                                    }
                                    Collections.reverse(arrayList2);
                                    t tVar = new t(arrayList2);
                                    tVar.f10210M = Boolean.TRUE;
                                    if (!arrayList2.isEmpty()) {
                                        obj2.f10221b0 = tVar;
                                        obj = obj2;
                                        if (obj == null) {
                                        }
                                    }
                                    obj = null;
                                    if (obj == null) {
                                    }
                                }
                            } else {
                                if (c(matcher18, str6)) {
                                    Long b8 = b(matcher18, 3);
                                    if (b8 == null) {
                                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                                        i6 = i7;
                                        str = str3;
                                        matcher3 = matcher15;
                                        matcher2 = matcher16;
                                        arrayList = arrayList3;
                                        obj = null;
                                        if (obj == null) {
                                        }
                                    } else {
                                        obj2.f10213H = b8;
                                        obj2.f10215M = matcher18.group(1);
                                        if (b8.equals(this.f9209c)) {
                                            obj2.f10220a0 = Boolean.TRUE;
                                        }
                                    }
                                }
                                SentryOptions sentryOptions22 = (SentryOptions) this.f9210d.f10241H;
                                arrayList2 = new ArrayList();
                                Matcher matcher192 = f9197l.matcher(str3);
                                matcher4 = f9198m.matcher(str3);
                                Matcher matcher202 = f9199n.matcher(str3);
                                Matcher matcher212 = f9200o.matcher(str3);
                                Matcher matcher222 = f9202q.matcher(str3);
                                matcher3 = matcher15;
                                Matcher matcher232 = f9201p.matcher(str3);
                                matcher2 = matcher16;
                                Matcher matcher242 = f9204s.matcher(str3);
                                Matcher matcher252 = f9203r.matcher(str3);
                                arrayList = arrayList3;
                                matcher5 = f9205t.matcher(str3);
                                matcher6 = f9206u.matcher(str3);
                                matcher7 = f9196k.matcher(str3);
                                str = str3;
                                matcher8 = matcher252;
                                rVar = null;
                                while (true) {
                                    if (bVar2.f1686M >= i7) {
                                    }
                                    matcher8 = matcher11;
                                    matcher6 = matcher13;
                                    matcher5 = matcher12;
                                    matcher4 = matcher10;
                                    matcher7 = matcher9;
                                    i7 = i6;
                                    str4 = str2;
                                    bVar2 = bVar;
                                    rVar = rVar;
                                }
                                Collections.reverse(arrayList2);
                                t tVar2 = new t(arrayList2);
                                tVar2.f10210M = Boolean.TRUE;
                                if (!arrayList2.isEmpty()) {
                                }
                                obj = null;
                                if (obj == null) {
                                }
                            }
                        }
                    }
                    i6 = i7;
                    str = str3;
                    matcher = matcher14;
                    pattern2 = pattern4;
                    matcher3 = matcher15;
                    matcher2 = matcher16;
                    arrayList = arrayList3;
                    obj = null;
                    if (obj == null) {
                    }
                }
                bVar2 = bVar;
                pattern3 = pattern;
                matcher14 = matcher;
                pattern4 = pattern2;
                matcher15 = matcher3;
                matcher16 = matcher2;
                str3 = str;
                i7 = i6;
            } else {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    u uVar = (u) it.next();
                    Boolean bool = Boolean.TRUE;
                    if (bool.equals(uVar.f10220a0)) {
                        uVar.f10215M = "main";
                        uVar.f10217X = bool;
                        uVar.f10218Y = Boolean.valueOf(!this.f9208b);
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        uVar.f10217X = bool2;
                        uVar.f10218Y = bool2;
                        uVar.f10220a0 = bool2;
                    }
                }
                return;
            }
        }
    }
}

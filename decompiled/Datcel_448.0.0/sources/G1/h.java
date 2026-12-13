package G1;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f2422a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f2423b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Map f2424c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f2425d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f2424c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f2425d = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static void a(String str, e eVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c3;
        ?? r42;
        int i9;
        int i10;
        int i11 = eVar.f2406b;
        int length = spannableStringBuilder.length();
        String str2 = eVar.f2405a;
        str2.getClass();
        int i12 = -1;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals(StringUtils.EMPTY)) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 98:
                if (str2.equals("b")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 99:
                if (str2.equals("c")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 105:
                if (str2.equals("i")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 117:
                if (str2.equals("u")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 118:
                if (str2.equals("v")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c3 = 7;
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
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i11, length, 33);
                break;
            case 2:
                for (String str3 : eVar.f2408d) {
                    Map map = f2424c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i11, length, 33);
                    } else {
                        Map map2 = f2425d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i11, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
                break;
            case 5:
                spannableStringBuilder.setSpan(new x0.h(eVar.f2407c), i11, length, 33);
                break;
            case 7:
                int c9 = c(list2, str, eVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, d.f2402c);
                int i13 = eVar.f2406b;
                int i14 = 0;
                int i15 = 0;
                while (i14 < arrayList.size()) {
                    if ("rt".equals(((d) arrayList.get(i14)).f2403a.f2405a)) {
                        d dVar = (d) arrayList.get(i14);
                        int c10 = c(list2, str, dVar.f2403a);
                        if (c10 == i12) {
                            c10 = c9 != i12 ? c9 : 1;
                        }
                        int i16 = dVar.f2403a.f2406b - i15;
                        int i17 = dVar.f2404b - i15;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i16, i17);
                        spannableStringBuilder.delete(i16, i17);
                        spannableStringBuilder.setSpan(new x0.f(subSequence.toString(), c10), i13, i16, 33);
                        i15 = subSequence.length() + i15;
                        i13 = i16;
                    }
                    i14++;
                    i12 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList b9 = b(list2, str, eVar);
        for (int i18 = 0; i18 < b9.size(); i18++) {
            b bVar = ((f) b9.get(i18)).f2410b;
            int i19 = bVar.l;
            if (i19 == -1 && bVar.m == -1) {
                r42 = -1;
            } else {
                r42 = (bVar.m == 1 ? 2 : false) | (i19 == 1);
            }
            if (r42 != -1) {
                int i20 = bVar.l;
                if (i20 == -1 && bVar.m == -1) {
                    i10 = -1;
                    i9 = 1;
                } else {
                    i9 = 1;
                    i10 = (i20 == 1 ? 1 : 0) | (bVar.m == 1 ? 2 : 0);
                }
                P7.i.a(spannableStringBuilder, new StyleSpan(i10), i11, length);
            } else {
                i9 = 1;
            }
            if (bVar.f2393j == i9) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i11, length, 33);
            }
            if (bVar.f2394k == i9) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
            }
            if (bVar.f2390g) {
                if (!bVar.f2390g) {
                    throw new IllegalStateException("Font color not defined");
                }
                P7.i.a(spannableStringBuilder, new ForegroundColorSpan(bVar.f2389f), i11, length);
            }
            if (bVar.f2392i) {
                if (!bVar.f2392i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                P7.i.a(spannableStringBuilder, new BackgroundColorSpan(bVar.f2391h), i11, length);
            }
            if (bVar.f2388e != null) {
                P7.i.a(spannableStringBuilder, new TypefaceSpan(bVar.f2388e), i11, length);
            }
            int i21 = bVar.f2395n;
            if (i21 == 1) {
                P7.i.a(spannableStringBuilder, new AbsoluteSizeSpan((int) bVar.f2396o, true), i11, length);
            } else if (i21 == 2) {
                P7.i.a(spannableStringBuilder, new RelativeSizeSpan(bVar.f2396o), i11, length);
            } else if (i21 == 3) {
                P7.i.a(spannableStringBuilder, new RelativeSizeSpan(bVar.f2396o / 100.0f), i11, length);
            }
            if (bVar.f2398q) {
                spannableStringBuilder.setSpan(new x0.e(), i11, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(List list, String str, e eVar) {
        int i9;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = (b) list.get(i10);
            String str2 = eVar.f2405a;
            if (bVar.f2384a.isEmpty() && bVar.f2385b.isEmpty() && bVar.f2386c.isEmpty() && bVar.f2387d.isEmpty()) {
                i9 = TextUtils.isEmpty(str2);
            } else {
                int a2 = b.a(bVar.f2387d, b.a(bVar.f2385b, b.a(bVar.f2384a, 0, 1073741824, str), 2, str2), 4, eVar.f2407c);
                if (a2 != -1) {
                    if (eVar.f2408d.containsAll(bVar.f2386c)) {
                        i9 = a2 + (bVar.f2386c.size() * 4);
                    }
                }
                i9 = 0;
            }
            if (i9 > 0) {
                arrayList.add(new f(i9, bVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, e eVar) {
        ArrayList b9 = b(list, str, eVar);
        for (int i9 = 0; i9 < b9.size(); i9++) {
            int i10 = ((f) b9.get(i9)).f2410b.f2397p;
            if (i10 != -1) {
                return i10;
            }
        }
        return -1;
    }

    public static c d(String str, Matcher matcher, C1521p c1521p, ArrayList arrayList) {
        g gVar = new g();
        try {
            String group = matcher.group(1);
            group.getClass();
            gVar.f2411a = i.c(group);
            String group2 = matcher.group(2);
            group2.getClass();
            gVar.f2412b = i.c(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            e(group3, gVar);
            StringBuilder sb = new StringBuilder();
            c1521p.getClass();
            String l = c1521p.l(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(l)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(l.trim());
                l = c1521p.l(StandardCharsets.UTF_8);
            }
            gVar.f2413c = f(str, arrayList, sb.toString());
            return new c(gVar.a().a(), gVar.f2411a, gVar.f2412b);
        } catch (IllegalArgumentException unused) {
            AbstractC1506a.A("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, g gVar) {
        int i9;
        char c3;
        int i10;
        int i11;
        Matcher matcher = f2423b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    g(group2, gVar);
                } else if ("align".equals(group)) {
                    switch (group2) {
                        case "center":
                        case "middle":
                            i9 = 2;
                            break;
                        case "end":
                            i9 = 3;
                            break;
                        case "left":
                            i9 = 4;
                            break;
                        case "right":
                            i9 = 5;
                            break;
                        case "start":
                            i9 = 1;
                            break;
                        default:
                            AbstractC1506a.A("WebvttCueParser", "Invalid alignment value: ".concat(group2));
                            i9 = 2;
                            break;
                    }
                    gVar.f2414d = i9;
                } else if ("position".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        substring.getClass();
                        switch (substring.hashCode()) {
                            case -1842484672:
                                if (substring.equals("line-left")) {
                                    c3 = 0;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1364013995:
                                if (substring.equals("center")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1276788989:
                                if (substring.equals("line-right")) {
                                    c3 = 2;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1074341483:
                                if (substring.equals("middle")) {
                                    c3 = 3;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 100571:
                                if (substring.equals("end")) {
                                    c3 = 4;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    c3 = 5;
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
                            case 5:
                                i10 = 0;
                                break;
                            case 1:
                            case 3:
                                i10 = 1;
                                break;
                            case 2:
                            case 4:
                                i10 = 2;
                                break;
                            default:
                                AbstractC1506a.A("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                                i10 = Integer.MIN_VALUE;
                                break;
                        }
                        gVar.f2419i = i10;
                        group2 = group2.substring(0, indexOf);
                    }
                    gVar.f2418h = i.b(group2);
                } else if ("size".equals(group)) {
                    gVar.f2420j = i.b(group2);
                } else if ("vertical".equals(group)) {
                    if (group2.equals("lr")) {
                        i11 = 2;
                    } else if (group2.equals("rl")) {
                        i11 = 1;
                    } else {
                        AbstractC1506a.A("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                        i11 = Integer.MIN_VALUE;
                    }
                    gVar.f2421k = i11;
                } else {
                    AbstractC1506a.A("WebvttCueParser", "Unknown cue setting " + group + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + group2);
                }
            } catch (NumberFormatException unused) {
                AbstractC1506a.A("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0105. Please report as an issue. */
    public static SpannedString f(String str, List list, String str2) {
        char c3;
        int i9;
        char c9;
        int i10 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            int length = str2.length();
            String str3 = StringUtils.EMPTY;
            if (i11 >= length) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (e) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new e(StringUtils.EMPTY, 0, StringUtils.EMPTY, Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char charAt = str2.charAt(i11);
            if (charAt == '&') {
                i11++;
                int indexOf = str2.indexOf(59, i11);
                int indexOf2 = str2.indexOf(32, i11);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    String substring = str2.substring(i11, indexOf);
                    substring.getClass();
                    switch (substring.hashCode()) {
                        case 3309:
                            if (substring.equals("gt")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3464:
                            if (substring.equals("lt")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 96708:
                            if (substring.equals("amp")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3374865:
                            if (substring.equals("nbsp")) {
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
                            spannableStringBuilder.append('>');
                            break;
                        case 1:
                            spannableStringBuilder.append('<');
                            break;
                        case 2:
                            spannableStringBuilder.append('&');
                            break;
                        case 3:
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            AbstractC1506a.A("WebvttCueParser", "ignoring unsupported entity: '&" + substring + ";'");
                            break;
                    }
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) StringUtils.SPACE);
                    }
                    i11 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i11++;
            } else {
                int i12 = i11 + 1;
                if (i12 < str2.length()) {
                    boolean z8 = str2.charAt(i12) == '/';
                    int indexOf3 = str2.indexOf(62, i12);
                    i12 = indexOf3 == -1 ? str2.length() : indexOf3 + 1;
                    int i13 = i12 - 2;
                    boolean z9 = str2.charAt(i13) == '/';
                    int i14 = i11 + (z8 ? i10 : 1);
                    if (!z9) {
                        i13 = i12 - 1;
                    }
                    String substring2 = str2.substring(i14, i13);
                    if (!substring2.trim().isEmpty()) {
                        String trim = substring2.trim();
                        AbstractC1506a.c(!trim.isEmpty());
                        String str4 = AbstractC1527v.f17731a;
                        String str5 = trim.split("[ \\.]", i10)[0];
                        str5.getClass();
                        switch (str5.hashCode()) {
                            case 98:
                                if (str5.equals("b")) {
                                    i9 = 0;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 99:
                                if (str5.equals("c")) {
                                    i9 = 1;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 105:
                                if (str5.equals("i")) {
                                    i9 = i10;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 117:
                                if (str5.equals("u")) {
                                    i9 = 3;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 118:
                                if (str5.equals("v")) {
                                    i9 = 4;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 3650:
                                if (str5.equals("rt")) {
                                    i9 = 5;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 3314158:
                                if (str5.equals("lang")) {
                                    i9 = 6;
                                    break;
                                }
                                i9 = -1;
                                break;
                            case 3511770:
                                if (str5.equals("ruby")) {
                                    i9 = 7;
                                    break;
                                }
                                i9 = -1;
                                break;
                            default:
                                i9 = -1;
                                break;
                        }
                        switch (i9) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (z8) {
                                    while (!arrayDeque.isEmpty()) {
                                        e eVar = (e) arrayDeque.pop();
                                        a(str, eVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new d(eVar, spannableStringBuilder.length()));
                                        }
                                        if (eVar.f2405a.equals(str5)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else if (!z9) {
                                    int length2 = spannableStringBuilder.length();
                                    String trim2 = substring2.trim();
                                    AbstractC1506a.c(!trim2.isEmpty());
                                    int indexOf4 = trim2.indexOf(StringUtils.SPACE);
                                    if (indexOf4 == -1) {
                                        c9 = 0;
                                    } else {
                                        str3 = trim2.substring(indexOf4).trim();
                                        c9 = 0;
                                        trim2 = trim2.substring(0, indexOf4);
                                    }
                                    String[] split = trim2.split("\\.", -1);
                                    String str6 = split[c9];
                                    HashSet hashSet = new HashSet();
                                    for (int i15 = 1; i15 < split.length; i15++) {
                                        hashSet.add(split[i15]);
                                    }
                                    arrayDeque.push(new e(str6, length2, str3, hashSet));
                                    break;
                                }
                                break;
                        }
                    }
                    i11 = i12;
                }
                i11 = i12;
            }
            i10 = 2;
        }
    }

    public static void g(String str, g gVar) {
        String substring;
        int i9 = 2;
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            substring = str.substring(indexOf + 1);
            substring.getClass();
            switch (substring) {
                case "center":
                case "middle":
                    i9 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i9 = 0;
                    break;
                default:
                    AbstractC1506a.A("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                    i9 = Integer.MIN_VALUE;
                    break;
            }
            gVar.f2417g = i9;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            gVar.f2415e = i.b(str);
            gVar.f2416f = 0;
        } else {
            gVar.f2415e = Integer.parseInt(str);
            gVar.f2416f = 1;
        }
    }
}

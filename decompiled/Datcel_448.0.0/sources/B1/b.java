package B1;

import B2.v;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import x0.C1435b;
import x1.C1436a;
import x1.k;
import x1.l;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class b implements l {

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f278t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final boolean f279a;

    /* renamed from: b, reason: collision with root package name */
    public final a f280b;

    /* renamed from: d, reason: collision with root package name */
    public LinkedHashMap f282d;

    /* renamed from: e, reason: collision with root package name */
    public float f283e = -3.4028235E38f;

    /* renamed from: f, reason: collision with root package name */
    public float f284f = -3.4028235E38f;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f281c = new C1521p();

    public b(List list) {
        if (list == null || list.isEmpty()) {
            this.f279a = false;
            this.f280b = null;
            return;
        }
        this.f279a = true;
        String o8 = AbstractC1527v.o((byte[]) list.get(0));
        AbstractC1506a.c(o8.startsWith("Format:"));
        a a2 = a.a(o8);
        a2.getClass();
        this.f280b = a2;
        c(new C1521p((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int b(long j9, ArrayList arrayList, ArrayList arrayList2) {
        int i9;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i9 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j9) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j9) {
                i9 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i9, Long.valueOf(j9));
        arrayList2.add(i9, i9 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i9 - 1)));
        return i9;
    }

    public static long d(String str) {
        Matcher matcher = f278t.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = AbstractC1527v.f17731a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    @Override // x1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(byte[] bArr, int i9, int i10, k kVar, InterfaceC1511f interfaceC1511f) {
        Charset charset;
        a aVar;
        C1521p c1521p;
        long j9;
        int parseInt;
        long d4;
        float f9;
        int i11;
        float f10;
        int i12;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i13;
        int i14;
        int i15;
        float f11;
        float f12;
        float f13;
        float f14;
        int i16;
        int i17;
        float f15;
        int i18;
        Integer num;
        int i19;
        int i20;
        b bVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C1521p c1521p2 = bVar.f281c;
        c1521p2.H(bArr, i9 + i10);
        c1521p2.J(i9);
        Charset F5 = c1521p2.F();
        if (F5 == null) {
            F5 = StandardCharsets.UTF_8;
        }
        boolean z8 = bVar.f279a;
        if (!z8) {
            bVar.c(c1521p2, F5);
        }
        a aVar2 = z8 ? bVar.f280b : null;
        while (true) {
            String l = c1521p2.l(F5);
            if (l == null) {
                long j10 = kVar.f17464a;
                ArrayList arrayList3 = (j10 == -9223372036854775807L || !kVar.f17465b) ? null : new ArrayList();
                for (int i21 = 0; i21 < arrayList.size(); i21++) {
                    List list = (List) arrayList.get(i21);
                    if (!list.isEmpty() || i21 == 0) {
                        if (i21 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long longValue = ((Long) arrayList2.get(i21)).longValue();
                        long longValue2 = ((Long) arrayList2.get(i21 + 1)).longValue();
                        C1436a c1436a = new C1436a(longValue, longValue2 - longValue, list);
                        if (j10 == -9223372036854775807L || longValue2 >= j10) {
                            interfaceC1511f.accept(c1436a);
                        } else if (arrayList3 != null) {
                            arrayList3.add(c1436a);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        interfaceC1511f.accept((C1436a) it.next());
                    }
                    return;
                }
                return;
            }
            if (l.startsWith("Format:")) {
                aVar2 = a.a(l);
            } else {
                if (l.startsWith("Dialogue:")) {
                    if (aVar2 == null) {
                        AbstractC1506a.A("SsaParser", "Skipping dialogue line before complete format: ".concat(l));
                    } else {
                        AbstractC1506a.c(l.startsWith("Dialogue:"));
                        String substring = l.substring(9);
                        int i22 = aVar2.f277f;
                        String[] split = substring.split(",", i22);
                        if (split.length != i22) {
                            AbstractC1506a.A("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(l));
                        } else {
                            int i23 = aVar2.f272a;
                            if (i23 != -1) {
                                try {
                                    parseInt = Integer.parseInt(split[i23].trim());
                                    j9 = -9223372036854775807L;
                                } catch (RuntimeException unused) {
                                    j9 = -9223372036854775807L;
                                    AbstractC1506a.A("SsaParser", "Fail to parse layer: " + split[i23]);
                                }
                                d4 = d(split[aVar2.f273b]);
                                if (d4 != j9) {
                                    AbstractC1506a.A("SsaParser", "Skipping invalid timing: ".concat(l));
                                } else {
                                    long d7 = d(split[aVar2.f274c]);
                                    if (d7 == j9 || d7 <= d4) {
                                        charset = F5;
                                        aVar = aVar2;
                                        c1521p = c1521p2;
                                        AbstractC1506a.A("SsaParser", "Skipping invalid timing: ".concat(l));
                                    } else {
                                        LinkedHashMap linkedHashMap = bVar.f282d;
                                        e eVar = (linkedHashMap == null || (i20 = aVar2.f275d) == -1) ? null : (e) linkedHashMap.get(split[i20].trim());
                                        String str = split[aVar2.f276e];
                                        Matcher matcher = d.f296a.matcher(str);
                                        int i24 = -1;
                                        PointF pointF = null;
                                        while (matcher.find()) {
                                            Charset charset2 = F5;
                                            a aVar3 = aVar2;
                                            String group = matcher.group(1);
                                            group.getClass();
                                            try {
                                                PointF a2 = d.a(group);
                                                if (a2 != null) {
                                                    pointF = a2;
                                                }
                                            } catch (RuntimeException unused2) {
                                            }
                                            try {
                                                Matcher matcher2 = d.f299d.matcher(group);
                                                if (matcher2.find()) {
                                                    String group2 = matcher2.group(1);
                                                    group2.getClass();
                                                    i19 = e.a(group2);
                                                } else {
                                                    i19 = -1;
                                                }
                                                if (i19 != -1) {
                                                    i24 = i19;
                                                }
                                            } catch (RuntimeException unused3) {
                                            }
                                            F5 = charset2;
                                            aVar2 = aVar3;
                                        }
                                        charset = F5;
                                        aVar = aVar2;
                                        String replace = d.f296a.matcher(str).replaceAll(StringUtils.EMPTY).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f16 = bVar.f283e;
                                        float f17 = bVar.f284f;
                                        SpannableString spannableString = new SpannableString(replace);
                                        if (eVar != null) {
                                            Integer num2 = eVar.f302c;
                                            if (num2 != null) {
                                                f9 = f16;
                                                c1521p = c1521p2;
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            } else {
                                                f9 = f16;
                                                c1521p = c1521p2;
                                            }
                                            if (eVar.f309j == 3 && (num = eVar.f303d) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f18 = eVar.f304e;
                                            if (f18 == -3.4028235E38f || f17 == -3.4028235E38f) {
                                                f14 = -3.4028235E38f;
                                                i16 = Integer.MIN_VALUE;
                                            } else {
                                                f14 = f18 / f17;
                                                i16 = 1;
                                            }
                                            boolean z9 = eVar.f306g;
                                            boolean z10 = eVar.f305f;
                                            if (z10 && z9) {
                                                i17 = i16;
                                                f15 = f14;
                                                i11 = 0;
                                                i18 = 33;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                i17 = i16;
                                                f15 = f14;
                                                i11 = 0;
                                                i18 = 33;
                                                if (z10) {
                                                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                } else if (z9) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                            if (eVar.f307h) {
                                                spannableString.setSpan(new UnderlineSpan(), i11, spannableString.length(), i18);
                                            }
                                            if (eVar.f308i) {
                                                spannableString.setSpan(new StrikethroughSpan(), i11, spannableString.length(), i18);
                                            }
                                            f10 = f15;
                                            i12 = i17;
                                        } else {
                                            f9 = f16;
                                            c1521p = c1521p2;
                                            i11 = 0;
                                            f10 = -3.4028235E38f;
                                            i12 = Integer.MIN_VALUE;
                                        }
                                        if (i24 == -1) {
                                            i24 = eVar != null ? eVar.f301b : -1;
                                        }
                                        switch (i24) {
                                            case 0:
                                            default:
                                                AbstractC1330t.i("Unknown alignment: ", i24, "SsaParser");
                                            case -1:
                                                alignment2 = null;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                alignment2 = alignment;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                alignment2 = alignment;
                                                break;
                                            case 3:
                                            case 6:
                                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                alignment2 = alignment;
                                                break;
                                        }
                                        int i25 = Integer.MIN_VALUE;
                                        switch (i24) {
                                            case 0:
                                            default:
                                                AbstractC1330t.i("Unknown alignment: ", i24, "SsaParser");
                                            case -1:
                                                i13 = Integer.MIN_VALUE;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i13 = i11;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i13 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                i13 = 2;
                                                break;
                                        }
                                        switch (i24) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                AbstractC1330t.i("Unknown alignment: ", i24, "SsaParser");
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                i25 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                i25 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                i25 = i11;
                                                break;
                                        }
                                        if (pointF == null || f17 == -3.4028235E38f || f9 == -3.4028235E38f) {
                                            if (i13 != 0) {
                                                i14 = 1;
                                                if (i13 != 1) {
                                                    i15 = 2;
                                                    f11 = i13 != 2 ? -3.4028235E38f : 0.95f;
                                                } else {
                                                    i15 = 2;
                                                    f11 = 0.5f;
                                                }
                                            } else {
                                                i14 = 1;
                                                i15 = 2;
                                                f11 = 0.05f;
                                            }
                                            f12 = i25 != 0 ? i25 != i14 ? i25 != i15 ? -3.4028235E38f : 0.95f : 0.5f : 0.05f;
                                            f13 = f11;
                                        } else {
                                            f13 = pointF.x / f9;
                                            f12 = pointF.y / f17;
                                        }
                                        C1435b c1435b = new C1435b(spannableString, alignment2, null, null, f12, i11, i25, f13, i13, i12, f10, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, parseInt);
                                        int b9 = b(d7, arrayList2, arrayList);
                                        for (int b10 = b(d4, arrayList2, arrayList); b10 < b9; b10++) {
                                            ((List) arrayList.get(b10)).add(c1435b);
                                        }
                                    }
                                    bVar = this;
                                    F5 = charset;
                                    aVar2 = aVar;
                                    c1521p2 = c1521p;
                                }
                            } else {
                                j9 = -9223372036854775807L;
                            }
                            parseInt = 0;
                            d4 = d(split[aVar2.f273b]);
                            if (d4 != j9) {
                            }
                        }
                    }
                }
                charset = F5;
                aVar = aVar2;
                c1521p = c1521p2;
                bVar = this;
                F5 = charset;
                aVar2 = aVar;
                c1521p2 = c1521p;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02b8, code lost:
    
        if (r7 != 3) goto L165;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p, Charset charset) {
        int i9;
        int i10;
        float f9;
        int i11;
        e eVar;
        String trim;
        int i12;
        float f10;
        int i13 = 6;
        int i14 = 7;
        int i15 = 2;
        char c3 = 0;
        int i16 = 8;
        while (true) {
            String l = c1521p.l(charset);
            if (l == null) {
                return;
            }
            i9 = 91;
            if ("[Script Info]".equalsIgnoreCase(l)) {
                while (true) {
                    String l8 = c1521p.l(charset);
                    if (l8 == null) {
                        break;
                    }
                    if (c1521p.a() != 0) {
                        if ((c1521p.g(charset) != 0 ? D3.c.l(r10 >>> i16) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] split = l8.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                    if (split.length == i15) {
                        String v9 = s8.k.v(split[c3].trim());
                        v9.getClass();
                        if (v9.equals("playresx")) {
                            this.f283e = Float.parseFloat(split[1].trim());
                        } else if (v9.equals("playresy")) {
                            try {
                                this.f284f = Float.parseFloat(split[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if ("[V4+ Styles]".equalsIgnoreCase(l)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c cVar = null;
                    while (true) {
                        String l9 = c1521p.l(charset);
                        if (l9 != null) {
                            if (c1521p.a() != 0) {
                                if ((c1521p.g(charset) != 0 ? D3.c.l(r0 >>> i16) : 1114112) == i9) {
                                }
                            }
                            if (l9.startsWith("Format:")) {
                                String[] split2 = TextUtils.split(l9.substring(i14), ",");
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                int i20 = -1;
                                int i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                int i24 = -1;
                                int i25 = -1;
                                int i26 = -1;
                                for (int i27 = 0; i27 < split2.length; i27++) {
                                    String v10 = s8.k.v(split2[i27].trim());
                                    v10.getClass();
                                    switch (v10.hashCode()) {
                                        case -1178781136:
                                            if (v10.equals("italic")) {
                                                i10 = 0;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case -1026963764:
                                            if (v10.equals("underline")) {
                                                i10 = 1;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case -192095652:
                                            if (v10.equals("strikeout")) {
                                                i10 = 2;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case -70925746:
                                            if (v10.equals("primarycolour")) {
                                                i10 = 3;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 3029637:
                                            if (v10.equals("bold")) {
                                                i10 = 4;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 3373707:
                                            if (v10.equals("name")) {
                                                i10 = 5;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 366554320:
                                            if (v10.equals("fontsize")) {
                                                i10 = i13;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 767321349:
                                            if (v10.equals("borderstyle")) {
                                                i10 = i14;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 1767875043:
                                            if (v10.equals("alignment")) {
                                                i10 = 8;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        case 1988365454:
                                            if (v10.equals("outlinecolour")) {
                                                i10 = 9;
                                                break;
                                            }
                                            i10 = -1;
                                            break;
                                        default:
                                            i10 = -1;
                                            break;
                                    }
                                    switch (i10) {
                                        case 0:
                                            i23 = i27;
                                            break;
                                        case 1:
                                            i24 = i27;
                                            break;
                                        case 2:
                                            i25 = i27;
                                            break;
                                        case 3:
                                            i19 = i27;
                                            break;
                                        case 4:
                                            i22 = i27;
                                            break;
                                        case 5:
                                            i17 = i27;
                                            break;
                                        case 6:
                                            i21 = i27;
                                            break;
                                        case 7:
                                            i26 = i27;
                                            break;
                                        case 8:
                                            i18 = i27;
                                            break;
                                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                            i20 = i27;
                                            break;
                                    }
                                }
                                cVar = i17 != -1 ? new c(i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, split2.length) : null;
                                i16 = 8;
                            } else {
                                if (l9.startsWith("Style:")) {
                                    if (cVar == null) {
                                        AbstractC1506a.A("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(l9));
                                    } else {
                                        AbstractC1506a.c(l9.startsWith("Style:"));
                                        String[] split3 = TextUtils.split(l9.substring(i13), ",");
                                        int length = split3.length;
                                        int i28 = cVar.f295k;
                                        if (length != i28) {
                                            int length2 = split3.length;
                                            String str = AbstractC1527v.f17731a;
                                            Locale locale = Locale.US;
                                            StringBuilder o8 = v.o("Skipping malformed 'Style:' line (expected ", i28, " values, found ", length2, "): '");
                                            o8.append(l9);
                                            o8.append("'");
                                            AbstractC1506a.A("SsaStyle", o8.toString());
                                        } else {
                                            try {
                                                String trim2 = split3[cVar.f285a].trim();
                                                int i29 = cVar.f286b;
                                                int a2 = i29 != -1 ? e.a(split3[i29].trim()) : -1;
                                                int i30 = cVar.f287c;
                                                Integer c9 = i30 != -1 ? e.c(split3[i30].trim()) : null;
                                                int i31 = cVar.f288d;
                                                Integer c10 = i31 != -1 ? e.c(split3[i31].trim()) : null;
                                                int i32 = cVar.f289e;
                                                if (i32 != -1) {
                                                    String trim3 = split3[i32].trim();
                                                    try {
                                                        f10 = Float.parseFloat(trim3);
                                                    } catch (NumberFormatException e9) {
                                                        AbstractC1506a.B("SsaStyle", "Failed to parse font size: '" + trim3 + "'", e9);
                                                        f10 = -3.4028235E38f;
                                                    }
                                                    f9 = f10;
                                                } else {
                                                    f9 = -3.4028235E38f;
                                                }
                                                int i33 = cVar.f290f;
                                                boolean z8 = i33 != -1 && e.b(split3[i33].trim());
                                                int i34 = cVar.f291g;
                                                boolean z9 = i34 != -1 && e.b(split3[i34].trim());
                                                int i35 = cVar.f292h;
                                                boolean z10 = i35 != -1 && e.b(split3[i35].trim());
                                                int i36 = cVar.f293i;
                                                boolean z11 = i36 != -1 && e.b(split3[i36].trim());
                                                int i37 = cVar.f294j;
                                                if (i37 != -1) {
                                                    trim = split3[i37].trim();
                                                    try {
                                                        i12 = Integer.parseInt(trim.trim());
                                                        if (i12 != 1) {
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i11 = i12;
                                                } else {
                                                    i11 = -1;
                                                }
                                                eVar = new e(trim2, a2, c9, c10, f9, z8, z9, z10, z11, i11);
                                            } catch (RuntimeException e10) {
                                                AbstractC1506a.B("SsaStyle", "Skipping malformed 'Style:' line: '" + l9 + "'", e10);
                                            }
                                            if (eVar != null) {
                                                linkedHashMap.put(eVar.f300a, eVar);
                                            }
                                        }
                                        eVar = null;
                                        if (eVar != null) {
                                        }
                                    }
                                }
                                i13 = 6;
                                i14 = 7;
                                i16 = 8;
                                i9 = 91;
                            }
                        }
                    }
                    this.f282d = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(l)) {
                    AbstractC1506a.r("SsaParser", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(l)) {
                    return;
                }
                i13 = 6;
                i14 = 7;
                i15 = 2;
                c3 = 0;
                i16 = 8;
            }
        }
        AbstractC1506a.A("SsaStyle", "Ignoring unknown BorderStyle: " + trim);
        i12 = -1;
        i11 = i12;
        eVar = new e(trim2, a2, c9, c10, f9, z8, z9, z10, z11, i11);
        if (eVar != null) {
        }
        i13 = 6;
        i14 = 7;
        i16 = 8;
        i9 = 91;
    }

    @Override // x1.l
    public final int y() {
        return 1;
    }
}

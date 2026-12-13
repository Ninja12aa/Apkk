package D1;

import B2.v;
import D0.j;
import a.AbstractC0345a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import s8.k;
import u7.AbstractC1330t;
import x1.l;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class e implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f1340b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f1341c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f1342d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f1343e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f1344f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f1345t = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f1346u = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: v, reason: collision with root package name */
    public static final d f1347v = new d(30.0f, 1, 1);

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f1348a;

    public e() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f1348a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e9) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e9);
        }
    }

    public static g b(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean c(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals(ExternalParsersConfigReaderMetKeys.METADATA_TAG) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int d(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f1346u.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC1506a.A("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z8 = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt == 0 || parseInt2 == 0) {
                z8 = false;
            }
            AbstractC1506a.b("Invalid cell resolution " + parseInt + StringUtils.SPACE + parseInt2, z8);
            return parseInt2;
        } catch (NumberFormatException unused) {
            AbstractC1506a.A("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void e(String str, g gVar) {
        Matcher matcher;
        String group;
        String str2 = AbstractC1527v.f17731a;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = f1342d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new x1.f(v.m(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
            }
            matcher = pattern.matcher(split[1]);
            AbstractC1506a.A("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new x1.f(v.k("Invalid expression for fontSize: '", str, "'."));
        }
        group = matcher.group(3);
        group.getClass();
        switch (group) {
            case "%":
                gVar.f1368j = 3;
                break;
            case "em":
                gVar.f1368j = 2;
                break;
            case "px":
                gVar.f1368j = 1;
                break;
            default:
                throw new x1.f(v.k("Invalid unit for fontSize: '", group, "'."));
        }
        String group2 = matcher.group(1);
        group2.getClass();
        gVar.f1369k = Float.parseFloat(group2);
    }

    public static d f(XmlPullParser xmlPullParser) {
        float f9;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = AbstractC1527v.f17731a;
            AbstractC1506a.b("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(StringUtils.SPACE, -1).length == 2);
            f9 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f9 = 1.0f;
        }
        d dVar = f1347v;
        int i9 = dVar.f1338b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i9 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new d(parseInt * f9, i9, attributeValue4 != null ? Integer.parseInt(attributeValue4) : dVar.f1339c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0268 A[LOOP:0: B:2:0x000a->B:22:0x0268, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(XmlPullParser xmlPullParser, HashMap hashMap, int i9, j jVar, HashMap hashMap2, HashMap hashMap3) {
        String p9;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i10;
        String p10;
        int i11;
        f fVar;
        char c3;
        float parseFloat;
        float parseFloat2;
        String p11;
        g gVar;
        String p12;
        g gVar2;
        String[] split;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "style")) {
                String p13 = AbstractC1506a.p(xmlPullParser, "style");
                g i14 = i(xmlPullParser, new g());
                if (p13 != null) {
                    String trim = p13.trim();
                    if (trim.isEmpty()) {
                        split = new String[i13];
                    } else {
                        String str = AbstractC1527v.f17731a;
                        split = trim.split("\\s+", i12);
                    }
                    int length = split.length;
                    for (int i15 = i13; i15 < length; i15++) {
                        i14.a((g) hashMap.get(split[i15]));
                    }
                }
                String str2 = i14.l;
                if (str2 != null) {
                    hashMap.put(str2, i14);
                }
            } else {
                if (AbstractC1506a.u(xmlPullParser, "region")) {
                    String p14 = AbstractC1506a.p(xmlPullParser, "id");
                    if (p14 != null) {
                        String p15 = AbstractC1506a.p(xmlPullParser, "origin");
                        if (p15 == null && (p12 = AbstractC1506a.p(xmlPullParser, "style")) != null && (gVar2 = (g) hashMap.get(p12)) != null) {
                            p15 = gVar2.f1376t;
                        }
                        Pattern pattern = f1345t;
                        Pattern pattern2 = f1344f;
                        if (p15 != null) {
                            Matcher matcher = pattern2.matcher(p15);
                            Matcher matcher2 = pattern.matcher(p15);
                            if (matcher.matches()) {
                                try {
                                    String group = matcher.group(1);
                                    group.getClass();
                                    f11 = Float.parseFloat(group) / 100.0f;
                                    String group2 = matcher.group(2);
                                    group2.getClass();
                                    f10 = Float.parseFloat(group2) / 100.0f;
                                    f9 = 100.0f;
                                } catch (NumberFormatException unused) {
                                    AbstractC1506a.A("TtmlParser", "Ignoring region with malformed origin: ".concat(p15));
                                }
                            } else if (!matcher2.matches()) {
                                AbstractC1506a.A("TtmlParser", "Ignoring region with unsupported origin: ".concat(p15));
                            } else if (jVar == null) {
                                AbstractC1506a.A("TtmlParser", "Ignoring region with missing tts:extent: ".concat(p15));
                            } else {
                                try {
                                    String group3 = matcher2.group(1);
                                    group3.getClass();
                                    int parseInt = Integer.parseInt(group3);
                                    String group4 = matcher2.group(2);
                                    group4.getClass();
                                    f9 = 100.0f;
                                    float f15 = parseInt / jVar.f1282b;
                                    float parseInt2 = Integer.parseInt(group4) / jVar.f1283c;
                                    f11 = f15;
                                    f10 = parseInt2;
                                } catch (NumberFormatException unused2) {
                                    AbstractC1506a.A("TtmlParser", "Ignoring region with malformed origin: ".concat(p15));
                                }
                            }
                        } else {
                            f9 = 100.0f;
                            f10 = 0.0f;
                            f11 = 0.0f;
                        }
                        String p16 = AbstractC1506a.p(xmlPullParser, "extent");
                        if (p16 == null && (p11 = AbstractC1506a.p(xmlPullParser, "style")) != null && (gVar = (g) hashMap.get(p11)) != null) {
                            p16 = gVar.f1377u;
                        }
                        if (p16 != null) {
                            Matcher matcher3 = pattern2.matcher(p16);
                            Matcher matcher4 = pattern.matcher(p16);
                            if (matcher3.matches()) {
                                try {
                                    String group5 = matcher3.group(1);
                                    group5.getClass();
                                    parseFloat = Float.parseFloat(group5) / f9;
                                    String group6 = matcher3.group(2);
                                    group6.getClass();
                                    parseFloat2 = Float.parseFloat(group6) / f9;
                                } catch (NumberFormatException unused3) {
                                    AbstractC1330t.j("Ignoring region with malformed extent: ", p15, "TtmlParser");
                                }
                            } else if (!matcher4.matches()) {
                                AbstractC1330t.j("Ignoring region with unsupported extent: ", p15, "TtmlParser");
                            } else if (jVar == null) {
                                AbstractC1330t.j("Ignoring region with missing tts:extent: ", p15, "TtmlParser");
                            } else {
                                String group7 = matcher4.group(1);
                                group7.getClass();
                                int parseInt3 = Integer.parseInt(group7);
                                String group8 = matcher4.group(2);
                                group8.getClass();
                                float f16 = parseInt3 / jVar.f1282b;
                                parseFloat2 = Integer.parseInt(group8) / jVar.f1283c;
                                parseFloat = f16;
                            }
                            f12 = parseFloat;
                            f13 = parseFloat2;
                        } else {
                            f12 = 1.0f;
                            f13 = 1.0f;
                        }
                        String p17 = AbstractC1506a.p(xmlPullParser, "displayAlign");
                        if (p17 != null) {
                            String v9 = k.v(p17);
                            v9.getClass();
                            if (v9.equals("center")) {
                                f14 = f10 + (f13 / 2.0f);
                                i10 = 1;
                            } else if (v9.equals("after")) {
                                i10 = 2;
                                f14 = f10 + f13;
                            }
                            float f17 = 1.0f / i9;
                            p10 = AbstractC1506a.p(xmlPullParser, "writingMode");
                            if (p10 != null) {
                                String v10 = k.v(p10);
                                v10.getClass();
                                switch (v10.hashCode()) {
                                    case 3694:
                                        if (v10.equals("tb")) {
                                            c3 = 0;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case 3553396:
                                        if (v10.equals("tblr")) {
                                            c3 = 1;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case 3553576:
                                        if (v10.equals("tbrl")) {
                                            c3 = 2;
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
                                    case 1:
                                        i11 = 2;
                                        break;
                                    case 2:
                                        i11 = 1;
                                        break;
                                }
                                fVar = new f(p14, f11, f14, 0, i10, f12, f13, 1, f17, i11);
                                if (fVar != null) {
                                    hashMap2.put(fVar.f1349a, fVar);
                                }
                            }
                            i11 = Integer.MIN_VALUE;
                            fVar = new f(p14, f11, f14, 0, i10, f12, f13, 1, f17, i11);
                            if (fVar != null) {
                            }
                        }
                        f14 = f10;
                        i10 = 0;
                        float f172 = 1.0f / i9;
                        p10 = AbstractC1506a.p(xmlPullParser, "writingMode");
                        if (p10 != null) {
                        }
                        i11 = Integer.MIN_VALUE;
                        fVar = new f(p14, f11, f14, 0, i10, f12, f13, 1, f172, i11);
                        if (fVar != null) {
                        }
                    }
                    fVar = null;
                    if (fVar != null) {
                    }
                } else if (AbstractC1506a.u(xmlPullParser, ExternalParsersConfigReaderMetKeys.METADATA_TAG)) {
                    do {
                        xmlPullParser.next();
                        if (AbstractC1506a.u(xmlPullParser, "image") && (p9 = AbstractC1506a.p(xmlPullParser, "id")) != null) {
                            hashMap3.put(p9, xmlPullParser.nextText());
                        }
                    } while (!AbstractC1506a.s(xmlPullParser, ExternalParsersConfigReaderMetKeys.METADATA_TAG));
                    if (AbstractC1506a.s(xmlPullParser, "head")) {
                        return;
                    }
                    i12 = -1;
                    i13 = 0;
                }
                if (AbstractC1506a.s(xmlPullParser, "head")) {
                }
            }
            if (AbstractC1506a.s(xmlPullParser, "head")) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static c h(XmlPullParser xmlPullParser, c cVar, HashMap hashMap, d dVar) {
        char c3;
        char c9;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String str = null;
        g i9 = i(xmlPullParser, null);
        long j9 = -9223372036854775807L;
        long j10 = -9223372036854775807L;
        long j11 = -9223372036854775807L;
        long j12 = -9223372036854775807L;
        String[] strArr = null;
        String str2 = StringUtils.EMPTY;
        int i10 = 0;
        while (i10 < attributeCount) {
            long j13 = j9;
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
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
                    if (!hashMap.containsKey(attributeValue)) {
                        break;
                    } else {
                        str2 = attributeValue;
                        break;
                    }
                case 1:
                    j12 = j(attributeValue, dVar);
                    break;
                case 2:
                    j11 = j(attributeValue, dVar);
                    break;
                case 3:
                    j10 = j(attributeValue, dVar);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                        c9 = 65535;
                    } else {
                        String str3 = AbstractC1527v.f17731a;
                        c9 = 65535;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length <= 0) {
                        break;
                    } else {
                        strArr = split;
                        break;
                    }
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
            }
            i10++;
            j9 = j13;
        }
        long j14 = j9;
        if (cVar != null) {
            long j15 = cVar.f1329d;
            if (j15 != j14) {
                if (j10 != j14) {
                    j10 += j15;
                }
                if (j11 != j14) {
                    j11 += j15;
                }
            }
        }
        long j16 = j10;
        if (j11 == j14) {
            if (j12 != j14) {
                j11 = j16 + j12;
            } else if (cVar != null) {
                long j17 = cVar.f1330e;
                if (j17 != j14) {
                    j11 = j17;
                }
            }
        }
        return new c(xmlPullParser.getName(), null, j16, j11, i9, strArr, str2, str, cVar);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:202)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static D1.g i(org.xmlpull.v1.XmlPullParser r21, D1.g r22) {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.e.i(org.xmlpull.v1.XmlPullParser, D1.g):D1.g");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long j(String str, d dVar) {
        double d4;
        double d7;
        char c3 = 4;
        Matcher matcher = f1340b.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            double parseLong = Long.parseLong(group) * 3600;
            matcher.group(2).getClass();
            double parseLong2 = parseLong + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double parseLong3 = parseLong2 + Long.parseLong(r13);
            String group2 = matcher.group(4);
            return (long) ((parseLong3 + (group2 != null ? Double.parseDouble(group2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / dVar.f1337a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / dVar.f1338b) / dVar.f1337a : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f1341c.matcher(str);
        if (!matcher2.matches()) {
            throw new x1.f(U4.e.h("Malformed time expression: ", str));
        }
        String group3 = matcher2.group(1);
        group3.getClass();
        double parseDouble = Double.parseDouble(group3);
        String group4 = matcher2.group(2);
        group4.getClass();
        switch (group4.hashCode()) {
            case 102:
                if (group4.equals("f")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 104:
                if (group4.equals("h")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 109:
                if (group4.equals("m")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 116:
                if (group4.equals("t")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 3494:
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                d4 = dVar.f1337a;
                parseDouble /= d4;
                break;
            case 1:
                d7 = 3600.0d;
                break;
            case 2:
                d7 = 60.0d;
                break;
            case 3:
                d4 = dVar.f1339c;
                parseDouble /= d4;
                break;
            case 4:
                d4 = 1000.0d;
                parseDouble /= d4;
                break;
        }
        parseDouble *= d7;
        return (long) (parseDouble * 1000000.0d);
    }

    public static j k(XmlPullParser xmlPullParser) {
        String p9 = AbstractC1506a.p(xmlPullParser, "extent");
        if (p9 == null) {
            return null;
        }
        Matcher matcher = f1345t.matcher(p9);
        if (!matcher.matches()) {
            AbstractC1506a.A("TtmlParser", "Ignoring non-pixel tts extent: ".concat(p9));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new j(parseInt, Integer.parseInt(group2), 1);
        } catch (NumberFormatException unused) {
            AbstractC1506a.A("TtmlParser", "Ignoring malformed tts extent: ".concat(p9));
            return null;
        }
    }

    @Override // x1.l
    public final void C(byte[] bArr, int i9, int i10, x1.k kVar, InterfaceC1511f interfaceC1511f) {
        AbstractC0345a.t(l(bArr, i9, i10), kVar, interfaceC1511f);
    }

    @Override // x1.l
    public final x1.d l(byte[] bArr, int i9, int i10) {
        try {
            XmlPullParser newPullParser = this.f1348a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put(StringUtils.EMPTY, new f(StringUtils.EMPTY, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            j jVar = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i9, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            d dVar = f1347v;
            int i11 = 0;
            int i12 = 15;
            C4.k kVar = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i11 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            dVar = f(newPullParser);
                            i12 = d(newPullParser);
                            jVar = k(newPullParser);
                        }
                        d dVar2 = dVar;
                        j jVar2 = jVar;
                        int i13 = i12;
                        if (c(name)) {
                            if ("head".equals(name)) {
                                g(newPullParser, hashMap, i13, jVar2, hashMap2, hashMap3);
                            } else {
                                try {
                                    c h9 = h(newPullParser, cVar, hashMap2, dVar2);
                                    arrayDeque.push(h9);
                                    if (cVar != null) {
                                        if (cVar.m == null) {
                                            cVar.m = new ArrayList();
                                        }
                                        cVar.m.add(h9);
                                    }
                                } catch (x1.f e9) {
                                    AbstractC1506a.B("TtmlParser", "Suppressing parser error", e9);
                                }
                            }
                            i12 = i13;
                            jVar = jVar2;
                            dVar = dVar2;
                        } else {
                            AbstractC1506a.r("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                        }
                        i11++;
                        i12 = i13;
                        jVar = jVar2;
                        dVar = dVar2;
                    } else if (eventType == 4) {
                        cVar.getClass();
                        c a2 = c.a(newPullParser.getText());
                        if (cVar.m == null) {
                            cVar.m = new ArrayList();
                        }
                        cVar.m.add(a2);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            c cVar2 = (c) arrayDeque.peek();
                            cVar2.getClass();
                            kVar = new C4.k(cVar2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                newPullParser.next();
            }
            kVar.getClass();
            return kVar;
        } catch (IOException e10) {
            throw new IllegalStateException("Unexpected error when reading input.", e10);
        } catch (XmlPullParserException e11) {
            throw new IllegalStateException("Unable to decode source", e11);
        }
    }

    @Override // x1.l
    public final int y() {
        return 1;
    }
}

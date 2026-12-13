package G0;

import a7.C0363a;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l1.C0968a;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import u1.C1279b;
import v0.AbstractC1341D;
import v0.AbstractC1363f;
import v0.C1342E;
import v0.C1368k;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import v0.C1373p;
import w4.C1419b;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class e extends DefaultHandler implements W0.p {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f2322b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f2323c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f2324d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f2325e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f2326f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f2327a;

    public e() {
        try {
            this.f2327a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e9) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e9);
        }
    }

    public static long a(ArrayList arrayList, long j9, long j10, int i9, long j11) {
        int i10;
        if (i9 >= 0) {
            i10 = i9 + 1;
        } else {
            String str = AbstractC1527v.f17731a;
            i10 = (int) ((((j11 - j9) + j10) - 1) / j10);
        }
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(new q(j9, j10));
            j9 += j10;
        }
        return j9;
    }

    public static void b(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() == 2) {
            int i9 = 1;
            while (i9 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i9++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i9--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x008f, code lost:
    
        if (r14 == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
    
        r6 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cc, code lost:
    
        if (r14.equals("fa01") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019a, code lost:
    
        if (r14 == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ad, code lost:
    
        if (r14 < 33) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(XmlPullParser xmlPullParser, String str) {
        char c3;
        int parseInt;
        int i9 = 5;
        char c9 = 4;
        int i10 = 0;
        int i11 = -1;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        switch (attributeValue.hashCode()) {
            case -2128649360:
                if (attributeValue.equals("urn:dts:dash:audio_channel_configuration:2012")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -2060825028:
                if (attributeValue.equals("tag:dolby.com,2015:dash:audio_channel_configuration:2015")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1352850286:
                if (attributeValue.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -1138141449:
                if (attributeValue.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -986633423:
                if (attributeValue.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case -79006963:
                if (attributeValue.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 312179081:
                if (attributeValue.equals("tag:dts.com,2018:uhd:audio_channel_configuration")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 2036691300:
                if (attributeValue.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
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
            case 5:
                String attributeValue2 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                parseInt = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (parseInt > 0) {
                    break;
                }
                break;
            case 1:
                String attributeValue3 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int parseInt2 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & parseInt2) == 0) {
                        parseInt = 0;
                        while (true) {
                            int[] iArr = f2325e;
                            if (i10 >= iArr.length) {
                                break;
                            } else {
                                parseInt += ((parseInt2 >> i10) & 1) * iArr[i10];
                                i10++;
                            }
                        }
                    } else {
                        String[] W7 = AbstractC1527v.W(str);
                        if (W7.length != 0) {
                            List s5 = new D0.k(new C1279b(new C1419b('.'))).s(s8.k.v(W7[0].trim()));
                            if (s5.size() == 4 && ((String) s5.get(0)).equals("ac-4")) {
                                String str2 = (String) s5.get(3);
                                str2.getClass();
                                if (!str2.equals("03")) {
                                    if (str2.equals("04")) {
                                        i11 = 21;
                                        break;
                                    }
                                } else {
                                    i11 = 18;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                String attributeValue4 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                if (attributeValue4 != null) {
                    i11 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case 3:
            case 7:
                String attributeValue5 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                if (attributeValue5 != null) {
                    String v9 = s8.k.v(attributeValue5);
                    v9.getClass();
                    switch (v9.hashCode()) {
                        case 1596796:
                            if (v9.equals("4000")) {
                                c9 = 0;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 2937391:
                            if (v9.equals("a000")) {
                                c9 = 1;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3094034:
                            if (v9.equals("f800")) {
                                c9 = 2;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3094035:
                            if (v9.equals("f801")) {
                                c9 = 3;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3133436:
                            break;
                        default:
                            c9 = 65535;
                            break;
                    }
                    switch (c9) {
                        case 0:
                            i9 = 1;
                            break;
                        case 1:
                            i9 = 2;
                            break;
                        case 3:
                            i9 = 6;
                            break;
                        case 4:
                            i9 = 8;
                            break;
                    }
                    i11 = i9;
                    break;
                }
                i9 = -1;
                i11 = i9;
            case 4:
                String attributeValue6 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                int parseInt3 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (parseInt3 >= 0) {
                    int[] iArr2 = f2326f;
                    if (parseInt3 < iArr2.length) {
                        i11 = iArr2[parseInt3];
                        break;
                    }
                }
                break;
            case 6:
                String attributeValue7 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                if (attributeValue7 != null) {
                    parseInt = Integer.bitCount(Integer.parseInt(attributeValue7, 16));
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!AbstractC1506a.s(xmlPullParser, "AudioChannelConfiguration"));
        return i11;
    }

    public static long d(XmlPullParser xmlPullParser, long j9) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j9;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : z8 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int parseInt2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String str = StringUtils.EMPTY;
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC1506a.s(xmlPullParser, "BaseURL"));
        if (str != null && AbstractC1506a.q(str)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = str;
            }
            return AbstractC1484t.n(new b(str, parseInt, parseInt2, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            b bVar = (b) arrayList.get(i9);
            String x8 = AbstractC1506a.x(bVar.f2299a, str);
            String str2 = attributeValue3 == null ? x8 : attributeValue3;
            if (z8) {
                parseInt = bVar.f2301c;
                parseInt2 = bVar.f2302d;
                str2 = bVar.f2300b;
            }
            arrayList2.add(new b(x8, parseInt, parseInt2, str2));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016c  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4, types: [byte[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair f(XmlPullParser xmlPullParser) {
        String str;
        ?? r82;
        String str2;
        String str3;
        ?? r9;
        char c3;
        String str4;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String v9 = s8.k.v(attributeValue);
            v9.getClass();
            switch (v9.hashCode()) {
                case -1980789791:
                    if (v9.equals("urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 489446379:
                    if (v9.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 755418770:
                    if (v9.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1812765994:
                    if (v9.equals("urn:mpeg:dash:mp4protection:2011")) {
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
                    r82 = AbstractC1363f.f16881c;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 1:
                    r82 = AbstractC1363f.f16883e;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 2:
                    r82 = AbstractC1363f.f16882d;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 3:
                    str = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= attributeCount) {
                            str4 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i9);
                            int indexOf = attributeName.indexOf(58);
                            if (indexOf != -1) {
                                attributeName = attributeName.substring(indexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                str4 = xmlPullParser.getAttributeValue(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str4) && !"00000000-0000-0000-0000-000000000000".equals(str4)) {
                        String[] split = str4.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i10 = 0; i10 < split.length; i10++) {
                            uuidArr[i10] = UUID.fromString(split[i10]);
                        }
                        r82 = AbstractC1363f.f16880b;
                        str3 = null;
                        r9 = u1.o.a(r82, uuidArr, null);
                        break;
                    } else {
                        AbstractC1506a.A("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        r82 = null;
                        str2 = r82;
                        str3 = str2;
                        r9 = str2;
                        break;
                    }
                    break;
            }
            do {
                xmlPullParser.next();
                if ((!AbstractC1506a.u(xmlPullParser, "clearkey:Laurl") || AbstractC1506a.u(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                    str3 = xmlPullParser.getText();
                    r9 = r9;
                } else if (AbstractC1506a.u(xmlPullParser, "ms:laurl")) {
                    str3 = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    r9 = r9;
                } else {
                    if (r9 == 0 && xmlPullParser.getEventType() == 2) {
                        String name = xmlPullParser.getName();
                        int indexOf2 = name.indexOf(58);
                        if (indexOf2 != -1) {
                            name = name.substring(indexOf2 + 1);
                        }
                        if (name.equals("pssh") && xmlPullParser.next() == 4) {
                            byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                            C0363a j9 = u1.o.j(decode);
                            UUID uuid = j9 == null ? null : (UUID) j9.f8461b;
                            if (uuid == null) {
                                AbstractC1506a.A("MpdParser", "Skipping malformed cenc:pssh data");
                                r82 = uuid;
                                r9 = 0;
                            } else {
                                UUID uuid2 = uuid;
                                r9 = decode;
                                r82 = uuid2;
                            }
                        }
                    }
                    if (r9 == 0) {
                        ?? r11 = AbstractC1363f.f16883e;
                        if (r11.equals(r82) && AbstractC1506a.u(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            r9 = u1.o.a(r11, null, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    b(xmlPullParser);
                    r9 = r9;
                }
            } while (!AbstractC1506a.s(xmlPullParser, "ContentProtection"));
            return Pair.create(str, r82 != null ? new C1368k(r82, str3, "video/mp4", r9) : null);
        }
        str = null;
        r82 = null;
        str2 = r82;
        str3 = str2;
        r9 = str2;
        do {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "clearkey:Laurl")) {
            }
            str3 = xmlPullParser.getText();
            r9 = r9;
        } while (!AbstractC1506a.s(xmlPullParser, "ContentProtection"));
        return Pair.create(str, r82 != null ? new C1368k(r82, str3, "video/mp4", r9) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static f h(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = StringUtils.EMPTY;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!AbstractC1506a.s(xmlPullParser, str));
        return new f(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j9) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j9;
        }
        Matcher matcher = AbstractC1527v.f17735e.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean isEmpty = TextUtils.isEmpty(matcher.group(1));
        String group = matcher.group(3);
        double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
        String group2 = matcher.group(5);
        double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
        String group3 = matcher.group(7);
        double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
        String group4 = matcher.group(10);
        double parseDouble4 = parseDouble3 + (group4 != null ? Double.parseDouble(group4) * 3600.0d : 0.0d);
        String group5 = matcher.group(12);
        double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
        String group6 = matcher.group(14);
        long parseDouble6 = (long) ((parseDouble5 + (group6 != null ? Double.parseDouble(group6) : 0.0d)) * 1000.0d);
        return !isEmpty ? -parseDouble6 : parseDouble6;
    }

    public static float j(XmlPullParser xmlPullParser, float f9) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f2322b.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                return !TextUtils.isEmpty(matcher.group(2)) ? parseInt / Integer.parseInt(r2) : parseInt;
            }
        }
        return f9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0990, code lost:
    
        if ("audio/eac3-joc".equals(r4) != false) goto L343;
     */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0ca6 A[LOOP:11: B:346:0x06bd->B:354:0x0ca6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x13de A[LOOP:1: B:34:0x00d5->B:42:0x13de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x13ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0b57  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0c3b  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0c77  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0c5e  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0b60  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0b23 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0998  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c k(XmlPullParser xmlPullParser, Uri uri) {
        boolean z8;
        ArrayList arrayList;
        boolean z9;
        ArrayList arrayList2;
        boolean z10;
        long j9;
        ArrayList arrayList3;
        long j10;
        boolean z11;
        Uri uri2;
        t tVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str;
        String str2;
        ArrayList arrayList6;
        String str3;
        String str4;
        long j11;
        long j12;
        long j13;
        ArrayList arrayList7;
        long j14;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        String str7;
        String str8;
        long j15;
        ByteArrayOutputStream byteArrayOutputStream2;
        ArrayList arrayList8;
        long j16;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        long j17;
        long j18;
        String str9;
        ArrayList arrayList13;
        ArrayList arrayList14;
        float f9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        long j19;
        long j20;
        int i9;
        String str20;
        ArrayList arrayList17;
        long j21;
        String str21;
        ArrayList arrayList18;
        String str22;
        int parseInt;
        String str23;
        int parseInt2;
        float f10;
        String str24;
        String str25;
        String str26;
        long j22;
        int i10;
        String str27;
        long j23;
        long j24;
        ArrayList arrayList19;
        ArrayList arrayList20;
        String str28;
        int i11;
        String str29;
        String str30;
        ArrayList arrayList21;
        String str31;
        String str32;
        String str33;
        long j25;
        String str34;
        ArrayList arrayList22;
        int i12;
        ArrayList arrayList23;
        long j26;
        ArrayList arrayList24;
        ArrayList arrayList25;
        String str35;
        long j27;
        s sVar;
        int i13;
        String str36;
        String str37;
        String str38;
        String d4;
        ArrayList arrayList26;
        String str39;
        String str40;
        int i14;
        ArrayList arrayList27;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList28;
        Pair pair;
        int i18;
        String str41;
        int parseInt3;
        int i19;
        String str42;
        int i20;
        String str43;
        ArrayList arrayList29;
        int i21;
        int i22;
        String str44;
        long j28;
        int i23;
        ArrayList arrayList30;
        m kVar;
        String str45;
        ArrayList arrayList31;
        String str46;
        long j29;
        long j30;
        long j31;
        boolean z12 = true;
        boolean z13 = false;
        String[] strArr = new String[0];
        String str47 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArr = attributeValue.split(",");
        }
        int length = strArr.length;
        int i24 = 0;
        while (true) {
            if (i24 >= length) {
                z8 = false;
                break;
            }
            if (strArr[i24].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z8 = true;
                break;
            }
            i24++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long P = attributeValue2 == null ? -9223372036854775807L : AbstractC1527v.P(attributeValue2);
        long i25 = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long i26 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long i27 = equals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long i28 = equals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long i29 = equals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long P5 = attributeValue3 == null ? -9223372036854775807L : AbstractC1527v.P(attributeValue3);
        long j32 = equals ? 0L : -9223372036854775807L;
        ArrayList n2 = AbstractC1484t.n(new b(uri.toString(), z8 ? 1 : Integer.MIN_VALUE, 1, uri.toString()));
        ArrayList arrayList32 = new ArrayList();
        ArrayList arrayList33 = new ArrayList();
        long j33 = -9223372036854775807L;
        long j34 = equals ? -9223372036854775807L : 0L;
        boolean z14 = false;
        boolean z15 = false;
        i iVar = null;
        u uVar = null;
        Uri uri3 = null;
        t tVar2 = null;
        while (true) {
            xmlPullParser.next();
            String str48 = "BaseURL";
            if (AbstractC1506a.u(xmlPullParser, "BaseURL")) {
                if (!z14) {
                    j32 = d(xmlPullParser, j32);
                    z14 = z12;
                }
                arrayList33.addAll(e(xmlPullParser, n2, z8));
                z9 = z13;
                z10 = z8;
                arrayList2 = arrayList33;
                z11 = z12;
                arrayList = n2;
                arrayList3 = arrayList32;
                j10 = j33;
                uri2 = uri3;
                tVar = tVar2;
            } else {
                String str49 = "lang";
                if (AbstractC1506a.u(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str47, "moreInformationURL");
                    String str50 = attributeValue4 == null ? str47 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str47, "lang");
                    String str51 = attributeValue5 == null ? str47 : attributeValue5;
                    String str52 = str47;
                    String str53 = str52;
                    String str54 = str53;
                    while (true) {
                        xmlPullParser.next();
                        if (AbstractC1506a.u(xmlPullParser, "Title")) {
                            str52 = xmlPullParser.nextText();
                        } else if (AbstractC1506a.u(xmlPullParser, "Source")) {
                            str53 = xmlPullParser.nextText();
                        } else if (AbstractC1506a.u(xmlPullParser, "Copyright")) {
                            str54 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str55 = str52;
                        String str56 = str53;
                        String str57 = str54;
                        if (AbstractC1506a.s(xmlPullParser, "ProgramInformation")) {
                            z10 = z8;
                            arrayList2 = arrayList33;
                            j9 = i28;
                            arrayList3 = arrayList32;
                            iVar = new i(str55, str56, str57, str50, str51);
                            z9 = false;
                            z11 = true;
                            arrayList = n2;
                            j10 = j33;
                            uri2 = uri3;
                            tVar = tVar2;
                        } else {
                            str52 = str55;
                            str53 = str56;
                            str54 = str57;
                        }
                    }
                } else {
                    boolean u6 = AbstractC1506a.u(xmlPullParser, "UTCTiming");
                    String str58 = MimeTypesReaderMetKeys.MATCH_VALUE_ATTR;
                    arrayList = n2;
                    if (u6) {
                        z10 = z8;
                        arrayList2 = arrayList33;
                        uVar = new u(xmlPullParser.getAttributeValue(str47, "schemeIdUri"), 0, xmlPullParser.getAttributeValue(str47, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
                        z9 = false;
                        arrayList3 = arrayList32;
                        j10 = j33;
                        uri2 = uri3;
                        tVar = tVar2;
                        z11 = true;
                    } else {
                        z9 = false;
                        if (AbstractC1506a.u(xmlPullParser, HttpHeaders.LOCATION)) {
                            z10 = z8;
                            arrayList2 = arrayList33;
                            j9 = i28;
                            arrayList3 = arrayList32;
                            j10 = j33;
                            uri2 = AbstractC1506a.y(uri.toString(), xmlPullParser.nextText());
                            tVar = tVar2;
                            z11 = true;
                        } else if (AbstractC1506a.u(xmlPullParser, "ServiceDescription")) {
                            long j35 = j33;
                            long j36 = j35;
                            long j37 = j36;
                            float f11 = -3.4028235E38f;
                            float f12 = -3.4028235E38f;
                            while (true) {
                                xmlPullParser.next();
                                arrayList2 = arrayList33;
                                if (AbstractC1506a.u(xmlPullParser, "Latency")) {
                                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                    long parseLong = attributeValue6 == null ? j33 : Long.parseLong(attributeValue6);
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                    long parseLong2 = attributeValue7 == null ? j33 : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                    j29 = j32;
                                    j35 = parseLong;
                                    j31 = attributeValue8 == null ? j33 : Long.parseLong(attributeValue8);
                                    j30 = parseLong2;
                                } else {
                                    j29 = j32;
                                    if (AbstractC1506a.u(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                        f11 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                        f12 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                    }
                                    j30 = j36;
                                    j31 = j37;
                                }
                                if (AbstractC1506a.s(xmlPullParser, "ServiceDescription")) {
                                    t tVar3 = new t();
                                    tVar3.f2372a = j35;
                                    tVar3.f2373b = j30;
                                    tVar3.f2374c = j31;
                                    tVar3.f2375d = f11;
                                    tVar3.f2376e = f12;
                                    z10 = z8;
                                    j9 = i28;
                                    arrayList3 = arrayList32;
                                    j10 = j33;
                                    uri2 = uri3;
                                    j32 = j29;
                                    z11 = true;
                                    tVar = tVar3;
                                } else {
                                    j36 = j30;
                                    j37 = j31;
                                    arrayList33 = arrayList2;
                                    j32 = j29;
                                }
                            }
                        } else {
                            arrayList2 = arrayList33;
                            long j38 = j32;
                            String str59 = "Period";
                            if (!AbstractC1506a.u(xmlPullParser, "Period") || z15) {
                                z10 = z8;
                                j9 = i28;
                                arrayList3 = arrayList32;
                                j10 = j33;
                                z11 = true;
                                b(xmlPullParser);
                                uri2 = uri3;
                                tVar = tVar2;
                                j32 = j38;
                                j34 = j34;
                            } else {
                                ArrayList arrayList34 = !arrayList2.isEmpty() ? arrayList2 : arrayList;
                                String str60 = "id";
                                String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                                long i30 = i(xmlPullParser, "start", j34);
                                long j39 = P != j33 ? P + i30 : j33;
                                ArrayList arrayList35 = arrayList32;
                                long j40 = j34;
                                long j41 = j33;
                                long i31 = i(xmlPullParser, "duration", j41);
                                String str61 = "duration";
                                ArrayList arrayList36 = new ArrayList();
                                String str62 = "schemeIdUri";
                                ArrayList arrayList37 = new ArrayList();
                                ArrayList arrayList38 = new ArrayList();
                                long j42 = j41;
                                boolean z16 = false;
                                long j43 = j38;
                                s sVar2 = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (AbstractC1506a.u(xmlPullParser, str48)) {
                                        if (!z16) {
                                            j43 = d(xmlPullParser, j43);
                                            z16 = true;
                                        }
                                        arrayList38.addAll(e(xmlPullParser, arrayList34, z8));
                                        z10 = z8;
                                        arrayList5 = arrayList34;
                                        str4 = str60;
                                        j12 = j39;
                                        str = str48;
                                        str2 = str58;
                                        arrayList4 = arrayList38;
                                        arrayList7 = arrayList36;
                                        str3 = str49;
                                        arrayList6 = arrayList37;
                                        str59 = str59;
                                        j10 = -9223372036854775807L;
                                        z11 = true;
                                        j11 = j43;
                                        j9 = i28;
                                        j13 = i31;
                                    } else {
                                        String str63 = str59;
                                        arrayList4 = arrayList38;
                                        ArrayList arrayList39 = arrayList36;
                                        String str64 = str58;
                                        if (AbstractC1506a.u(xmlPullParser, "AdaptationSet")) {
                                            String str65 = "SegmentTemplate";
                                            ArrayList arrayList40 = !arrayList4.isEmpty() ? arrayList4 : arrayList34;
                                            String str66 = "AdaptationSet";
                                            String attributeValue12 = xmlPullParser.getAttributeValue(null, str60);
                                            long parseLong3 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                            int g2 = g(xmlPullParser);
                                            arrayList5 = arrayList34;
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            long j44 = j43;
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                            long j45 = j39;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                            xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                            long j46 = i28;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, "width");
                                            int parseInt4 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "height");
                                            int parseInt5 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                            float j47 = j(xmlPullParser, -1.0f);
                                            String str67 = "SegmentList";
                                            String str68 = "SegmentBase";
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int parseInt6 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, str49);
                                            String str69 = "audioSamplingRate";
                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList41 = new ArrayList();
                                            String str70 = attributeValue20;
                                            ArrayList arrayList42 = new ArrayList();
                                            ArrayList arrayList43 = arrayList41;
                                            ArrayList arrayList44 = new ArrayList();
                                            ArrayList arrayList45 = new ArrayList();
                                            float f13 = j47;
                                            ArrayList arrayList46 = new ArrayList();
                                            String str71 = "height";
                                            ArrayList arrayList47 = new ArrayList();
                                            String str72 = "width";
                                            ArrayList arrayList48 = new ArrayList();
                                            String str73 = "scte214:supplementalProfiles";
                                            ArrayList arrayList49 = new ArrayList();
                                            ArrayList arrayList50 = new ArrayList();
                                            String str74 = "mimeType";
                                            String str75 = str60;
                                            String str76 = "codecs";
                                            String str77 = "scte214:supplementalCodecs";
                                            s sVar3 = sVar2;
                                            long j48 = j42;
                                            int i32 = g2;
                                            long j49 = j44;
                                            String str78 = attributeValue19;
                                            String str79 = null;
                                            int i33 = -1;
                                            boolean z17 = false;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (AbstractC1506a.u(xmlPullParser, str48)) {
                                                    if (!z17) {
                                                        j49 = d(xmlPullParser, j49);
                                                        z17 = true;
                                                    }
                                                    long j50 = j49;
                                                    arrayList50.addAll(e(xmlPullParser, arrayList40, z8));
                                                    arrayList10 = arrayList46;
                                                    arrayList11 = arrayList50;
                                                    str = str48;
                                                    arrayList12 = arrayList45;
                                                    arrayList9 = arrayList42;
                                                    str22 = str66;
                                                    str2 = str64;
                                                    j18 = j44;
                                                    j19 = j45;
                                                    str18 = str68;
                                                    str9 = str69;
                                                    arrayList18 = arrayList43;
                                                    arrayList17 = arrayList44;
                                                    f9 = f13;
                                                    str10 = str71;
                                                    str11 = str73;
                                                    str12 = str77;
                                                    str13 = str76;
                                                    str4 = str75;
                                                    str14 = str74;
                                                    j16 = j50;
                                                    str16 = attributeValue14;
                                                    arrayList15 = arrayList48;
                                                    arrayList16 = arrayList47;
                                                    arrayList8 = arrayList40;
                                                    str21 = str49;
                                                    str20 = str65;
                                                    str17 = str67;
                                                    z10 = z8;
                                                    str19 = str78;
                                                    j20 = i31;
                                                } else {
                                                    arrayList8 = arrayList40;
                                                    if (AbstractC1506a.u(xmlPullParser, "ContentProtection")) {
                                                        Pair f14 = f(xmlPullParser);
                                                        j16 = j49;
                                                        Object obj = f14.first;
                                                        if (obj != null) {
                                                            str79 = (String) obj;
                                                        }
                                                        Object obj2 = f14.second;
                                                        if (obj2 != null) {
                                                            arrayList42.add((C1368k) obj2);
                                                        }
                                                    } else {
                                                        j16 = j49;
                                                        if (AbstractC1506a.u(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue21 = xmlPullParser.getAttributeValue(null, str49);
                                                            if (str78 == null) {
                                                                str78 = attributeValue21;
                                                            } else if (attributeValue21 != null) {
                                                                AbstractC1506a.i(str78.equals(attributeValue21));
                                                            }
                                                            int g9 = g(xmlPullParser);
                                                            if (i32 == -1) {
                                                                i32 = g9;
                                                            } else if (g9 != -1) {
                                                                AbstractC1506a.i(i32 == g9);
                                                            }
                                                        } else {
                                                            if (AbstractC1506a.u(xmlPullParser, "Role")) {
                                                                arrayList46.add(h(xmlPullParser, "Role"));
                                                            } else {
                                                                String str80 = "AudioChannelConfiguration";
                                                                if (AbstractC1506a.u(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    i33 = c(xmlPullParser, attributeValue14);
                                                                } else if (AbstractC1506a.u(xmlPullParser, "Accessibility")) {
                                                                    arrayList45.add(h(xmlPullParser, "Accessibility"));
                                                                } else if (AbstractC1506a.u(xmlPullParser, "EssentialProperty")) {
                                                                    arrayList47.add(h(xmlPullParser, "EssentialProperty"));
                                                                } else {
                                                                    arrayList9 = arrayList42;
                                                                    if (AbstractC1506a.u(xmlPullParser, "SupplementalProperty")) {
                                                                        arrayList48.add(h(xmlPullParser, "SupplementalProperty"));
                                                                        arrayList10 = arrayList46;
                                                                        i9 = i32;
                                                                        arrayList11 = arrayList50;
                                                                        str = str48;
                                                                        arrayList12 = arrayList45;
                                                                        str2 = str64;
                                                                        j18 = j44;
                                                                        j19 = j45;
                                                                        str17 = str67;
                                                                        str18 = str68;
                                                                        str9 = str69;
                                                                        arrayList18 = arrayList43;
                                                                        arrayList17 = arrayList44;
                                                                        f9 = f13;
                                                                        str10 = str71;
                                                                        str11 = str73;
                                                                        str12 = str77;
                                                                        str13 = str76;
                                                                        str4 = str75;
                                                                        str14 = str74;
                                                                        z10 = z8;
                                                                        arrayList15 = arrayList48;
                                                                        arrayList16 = arrayList47;
                                                                        str21 = str49;
                                                                        str15 = str66;
                                                                        str20 = str65;
                                                                        str19 = str78;
                                                                        str16 = attributeValue14;
                                                                        j20 = i31;
                                                                        j21 = j48;
                                                                        j48 = j21;
                                                                        str22 = str15;
                                                                        i32 = i9;
                                                                    } else {
                                                                        String str81 = str49;
                                                                        String str82 = "Representation";
                                                                        if (AbstractC1506a.u(xmlPullParser, "Representation")) {
                                                                            String str83 = "EssentialProperty";
                                                                            String str84 = str75;
                                                                            String str85 = "SupplementalProperty";
                                                                            ArrayList arrayList51 = !arrayList50.isEmpty() ? arrayList50 : arrayList8;
                                                                            ArrayList arrayList52 = arrayList46;
                                                                            String str86 = "InbandEventStream";
                                                                            String attributeValue22 = xmlPullParser.getAttributeValue(null, str84);
                                                                            str4 = str84;
                                                                            String attributeValue23 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                            if (attributeValue23 == null) {
                                                                                str23 = str74;
                                                                                parseInt = -1;
                                                                            } else {
                                                                                String str87 = str74;
                                                                                parseInt = Integer.parseInt(attributeValue23);
                                                                                str23 = str87;
                                                                            }
                                                                            String attributeValue24 = xmlPullParser.getAttributeValue(null, str23);
                                                                            String str88 = str76;
                                                                            str14 = str23;
                                                                            String str89 = attributeValue24 == null ? attributeValue13 : attributeValue24;
                                                                            String attributeValue25 = xmlPullParser.getAttributeValue(null, str88);
                                                                            String str90 = str77;
                                                                            str13 = str88;
                                                                            String str91 = attributeValue25 == null ? attributeValue14 : attributeValue25;
                                                                            String attributeValue26 = xmlPullParser.getAttributeValue(null, str90);
                                                                            String str92 = str73;
                                                                            str12 = str90;
                                                                            String str93 = attributeValue26 == null ? attributeValue15 : attributeValue26;
                                                                            xmlPullParser.getAttributeValue(null, str92);
                                                                            str11 = str92;
                                                                            String str94 = str72;
                                                                            String attributeValue27 = xmlPullParser.getAttributeValue(null, str94);
                                                                            int parseInt7 = attributeValue27 == null ? parseInt4 : Integer.parseInt(attributeValue27);
                                                                            str72 = str94;
                                                                            String str95 = str71;
                                                                            String attributeValue28 = xmlPullParser.getAttributeValue(null, str95);
                                                                            if (attributeValue28 == null) {
                                                                                parseInt2 = parseInt5;
                                                                                str24 = "ContentProtection";
                                                                                f10 = f13;
                                                                            } else {
                                                                                parseInt2 = Integer.parseInt(attributeValue28);
                                                                                f10 = f13;
                                                                                str24 = "ContentProtection";
                                                                            }
                                                                            float j51 = j(xmlPullParser, f10);
                                                                            String str96 = str69;
                                                                            f9 = f10;
                                                                            String attributeValue29 = xmlPullParser.getAttributeValue(null, str96);
                                                                            int parseInt8 = attributeValue29 == null ? parseInt6 : Integer.parseInt(attributeValue29);
                                                                            str9 = str96;
                                                                            ArrayList arrayList53 = new ArrayList();
                                                                            ArrayList arrayList54 = new ArrayList();
                                                                            ArrayList arrayList55 = new ArrayList(arrayList47);
                                                                            ArrayList arrayList56 = new ArrayList(arrayList48);
                                                                            ArrayList arrayList57 = new ArrayList();
                                                                            String str97 = null;
                                                                            String str98 = attributeValue14;
                                                                            int i34 = i32;
                                                                            boolean z18 = false;
                                                                            s sVar4 = sVar3;
                                                                            long j52 = j48;
                                                                            int i35 = i33;
                                                                            long j53 = j16;
                                                                            while (true) {
                                                                                xmlPullParser.next();
                                                                                if (AbstractC1506a.u(xmlPullParser, str48)) {
                                                                                    if (!z18) {
                                                                                        j53 = d(xmlPullParser, j53);
                                                                                        z18 = true;
                                                                                    }
                                                                                    arrayList57.addAll(e(xmlPullParser, arrayList51, z8));
                                                                                } else if (AbstractC1506a.u(xmlPullParser, str80)) {
                                                                                    i35 = c(xmlPullParser, str91);
                                                                                } else {
                                                                                    String str99 = str68;
                                                                                    if (AbstractC1506a.u(xmlPullParser, str99)) {
                                                                                        str68 = str99;
                                                                                        sVar4 = o(xmlPullParser, (r) sVar4);
                                                                                    } else {
                                                                                        String str100 = str67;
                                                                                        if (AbstractC1506a.u(xmlPullParser, str100)) {
                                                                                            str25 = str100;
                                                                                            z10 = z8;
                                                                                            long j54 = j52;
                                                                                            arrayList11 = arrayList50;
                                                                                            str = str48;
                                                                                            long d7 = d(xmlPullParser, j54);
                                                                                            j18 = j44;
                                                                                            str10 = str95;
                                                                                            arrayList15 = arrayList48;
                                                                                            long j55 = j46;
                                                                                            str26 = str80;
                                                                                            long j56 = j45;
                                                                                            i10 = i34;
                                                                                            arrayList16 = arrayList47;
                                                                                            str27 = str66;
                                                                                            str16 = str98;
                                                                                            String str101 = str91;
                                                                                            String str102 = str78;
                                                                                            long j57 = i31;
                                                                                            arrayList19 = arrayList57;
                                                                                            arrayList20 = arrayList51;
                                                                                            str28 = str83;
                                                                                            i11 = parseInt;
                                                                                            str29 = str101;
                                                                                            s p9 = p(xmlPullParser, (o) sVar4, j56, j57, j53, d7, j55);
                                                                                            j23 = j53;
                                                                                            j24 = j57;
                                                                                            j22 = j56;
                                                                                            arrayList21 = arrayList45;
                                                                                            str2 = str64;
                                                                                            str30 = str65;
                                                                                            str32 = str99;
                                                                                            arrayList13 = arrayList43;
                                                                                            arrayList14 = arrayList44;
                                                                                            str33 = str24;
                                                                                            arrayList24 = arrayList55;
                                                                                            arrayList25 = arrayList56;
                                                                                            i12 = 1;
                                                                                            j26 = d7;
                                                                                            j25 = j55;
                                                                                            str31 = str102;
                                                                                            str34 = str86;
                                                                                            sVar = p9;
                                                                                            arrayList22 = arrayList53;
                                                                                            arrayList23 = arrayList54;
                                                                                        } else {
                                                                                            str25 = str100;
                                                                                            z10 = z8;
                                                                                            j18 = j44;
                                                                                            long j58 = j52;
                                                                                            str10 = str95;
                                                                                            arrayList11 = arrayList50;
                                                                                            str = str48;
                                                                                            arrayList15 = arrayList48;
                                                                                            long j59 = j46;
                                                                                            str26 = str80;
                                                                                            j22 = j45;
                                                                                            i10 = i34;
                                                                                            arrayList16 = arrayList47;
                                                                                            str27 = str66;
                                                                                            str16 = str98;
                                                                                            j23 = j53;
                                                                                            String str103 = str65;
                                                                                            String str104 = str91;
                                                                                            String str105 = str78;
                                                                                            j24 = i31;
                                                                                            arrayList19 = arrayList57;
                                                                                            arrayList20 = arrayList51;
                                                                                            str28 = str83;
                                                                                            i11 = parseInt;
                                                                                            str29 = str104;
                                                                                            if (AbstractC1506a.u(xmlPullParser, str103)) {
                                                                                                j25 = j59;
                                                                                                long d9 = d(xmlPullParser, j58);
                                                                                                str30 = str103;
                                                                                                arrayList21 = arrayList45;
                                                                                                str31 = str105;
                                                                                                str2 = str64;
                                                                                                str32 = str99;
                                                                                                arrayList13 = arrayList43;
                                                                                                arrayList14 = arrayList44;
                                                                                                j26 = d9;
                                                                                                i12 = 1;
                                                                                                str33 = str24;
                                                                                                str34 = str86;
                                                                                                sVar = q(xmlPullParser, (p) sVar4, arrayList15, j22, j24, j23, d9, j25);
                                                                                                arrayList22 = arrayList53;
                                                                                            } else {
                                                                                                str30 = str103;
                                                                                                arrayList21 = arrayList45;
                                                                                                str31 = str105;
                                                                                                str2 = str64;
                                                                                                str32 = str99;
                                                                                                arrayList13 = arrayList43;
                                                                                                arrayList14 = arrayList44;
                                                                                                str33 = str24;
                                                                                                j25 = j59;
                                                                                                if (AbstractC1506a.u(xmlPullParser, str33)) {
                                                                                                    Pair f15 = f(xmlPullParser);
                                                                                                    Object obj3 = f15.first;
                                                                                                    if (obj3 != null) {
                                                                                                        str97 = (String) obj3;
                                                                                                    }
                                                                                                    Object obj4 = f15.second;
                                                                                                    if (obj4 != null) {
                                                                                                        arrayList22 = arrayList53;
                                                                                                        arrayList22.add((C1368k) obj4);
                                                                                                    } else {
                                                                                                        arrayList22 = arrayList53;
                                                                                                    }
                                                                                                    j26 = j58;
                                                                                                    i12 = 1;
                                                                                                    str34 = str86;
                                                                                                    sVar = sVar4;
                                                                                                } else {
                                                                                                    str34 = str86;
                                                                                                    arrayList22 = arrayList53;
                                                                                                    if (AbstractC1506a.u(xmlPullParser, str34)) {
                                                                                                        i12 = 1;
                                                                                                        arrayList23 = arrayList54;
                                                                                                        arrayList23.add(h(xmlPullParser, str34));
                                                                                                        j26 = j58;
                                                                                                        arrayList24 = arrayList55;
                                                                                                    } else {
                                                                                                        i12 = 1;
                                                                                                        arrayList23 = arrayList54;
                                                                                                        if (AbstractC1506a.u(xmlPullParser, str28)) {
                                                                                                            j26 = j58;
                                                                                                            arrayList24 = arrayList55;
                                                                                                            arrayList24.add(h(xmlPullParser, str28));
                                                                                                        } else {
                                                                                                            j26 = j58;
                                                                                                            String str106 = str85;
                                                                                                            arrayList24 = arrayList55;
                                                                                                            if (AbstractC1506a.u(xmlPullParser, str106)) {
                                                                                                                f h9 = h(xmlPullParser, str106);
                                                                                                                str85 = str106;
                                                                                                                arrayList25 = arrayList56;
                                                                                                                arrayList25.add(h9);
                                                                                                            } else {
                                                                                                                str85 = str106;
                                                                                                                arrayList25 = arrayList56;
                                                                                                                b(xmlPullParser);
                                                                                                            }
                                                                                                            str35 = str82;
                                                                                                            j27 = j22;
                                                                                                            sVar = sVar4;
                                                                                                            i13 = i35;
                                                                                                            str36 = str97;
                                                                                                            if (AbstractC1506a.s(xmlPullParser, str35)) {
                                                                                                                arrayList55 = arrayList24;
                                                                                                                arrayList56 = arrayList25;
                                                                                                                long j60 = j24;
                                                                                                                arrayList53 = arrayList22;
                                                                                                                i35 = i13;
                                                                                                                str24 = str33;
                                                                                                                parseInt = i11;
                                                                                                                arrayList54 = arrayList23;
                                                                                                                arrayList57 = arrayList19;
                                                                                                                str91 = str29;
                                                                                                                str78 = str31;
                                                                                                                str80 = str26;
                                                                                                                z8 = z10;
                                                                                                                j53 = j23;
                                                                                                                str97 = str36;
                                                                                                                str48 = str;
                                                                                                                str67 = str25;
                                                                                                                str64 = str2;
                                                                                                                str65 = str30;
                                                                                                                str68 = str32;
                                                                                                                sVar4 = sVar;
                                                                                                                str83 = str28;
                                                                                                                arrayList51 = arrayList20;
                                                                                                                str98 = str16;
                                                                                                                arrayList48 = arrayList15;
                                                                                                                str66 = str27;
                                                                                                                i34 = i10;
                                                                                                                i31 = j60;
                                                                                                                j46 = j25;
                                                                                                                arrayList45 = arrayList21;
                                                                                                                arrayList47 = arrayList16;
                                                                                                                j45 = j27;
                                                                                                                str82 = str35;
                                                                                                                str86 = str34;
                                                                                                                str95 = str10;
                                                                                                                arrayList50 = arrayList11;
                                                                                                                j44 = j18;
                                                                                                                j52 = j26;
                                                                                                                arrayList43 = arrayList13;
                                                                                                                arrayList44 = arrayList14;
                                                                                                            } else {
                                                                                                                if (AbstractC1341D.i(str89)) {
                                                                                                                    if (str29 != null) {
                                                                                                                        for (String str107 : AbstractC1527v.W(str29)) {
                                                                                                                            d4 = AbstractC1341D.d(str107);
                                                                                                                            if (d4 != null && AbstractC1341D.i(d4)) {
                                                                                                                                str37 = d4;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    str37 = null;
                                                                                                                } else if (AbstractC1341D.m(str89)) {
                                                                                                                    if (str29 != null) {
                                                                                                                        for (String str108 : AbstractC1527v.W(str29)) {
                                                                                                                            d4 = AbstractC1341D.d(str108);
                                                                                                                            if (d4 != null && AbstractC1341D.m(d4)) {
                                                                                                                                str37 = d4;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    str37 = null;
                                                                                                                } else {
                                                                                                                    if (AbstractC1341D.l(str89) || AbstractC1341D.k(str89)) {
                                                                                                                        str37 = str89;
                                                                                                                        str38 = str37;
                                                                                                                    } else {
                                                                                                                        str38 = str89;
                                                                                                                        if ("application/mp4".equals(str38)) {
                                                                                                                            str37 = AbstractC1341D.d(str29);
                                                                                                                            if ("text/vtt".equals(str37)) {
                                                                                                                                str37 = "application/x-mp4-vtt";
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            str37 = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if ("audio/eac3".equals(str37)) {
                                                                                                                        arrayList26 = arrayList25;
                                                                                                                        j17 = j24;
                                                                                                                    } else {
                                                                                                                        int i36 = 0;
                                                                                                                        while (true) {
                                                                                                                            j17 = j24;
                                                                                                                            str39 = "ec+3";
                                                                                                                            if (i36 < arrayList25.size()) {
                                                                                                                                f fVar = (f) arrayList25.get(i36);
                                                                                                                                arrayList26 = arrayList25;
                                                                                                                                String str109 = fVar.f2328a;
                                                                                                                                int i37 = i36;
                                                                                                                                boolean equals2 = "tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str109);
                                                                                                                                String str110 = fVar.f2329b;
                                                                                                                                if ((!equals2 || !"JOC".equals(str110)) && (!"tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str109) || !"ec+3".equals(str110))) {
                                                                                                                                    i36 = i37 + 1;
                                                                                                                                    arrayList25 = arrayList26;
                                                                                                                                    j24 = j17;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                arrayList26 = arrayList25;
                                                                                                                                str37 = "audio/eac3";
                                                                                                                            }
                                                                                                                        }
                                                                                                                        str37 = "audio/eac3-joc";
                                                                                                                    }
                                                                                                                    str39 = str29;
                                                                                                                    str40 = str93;
                                                                                                                    if (AbstractC1341D.j(str39, str40)) {
                                                                                                                        str37 = "video/dolby-vision";
                                                                                                                        str39 = str40 != null ? str40 : str39;
                                                                                                                    }
                                                                                                                    i14 = 0;
                                                                                                                    int i38 = 0;
                                                                                                                    while (i14 < arrayList52.size()) {
                                                                                                                        ArrayList arrayList58 = arrayList52;
                                                                                                                        int i39 = i14;
                                                                                                                        f fVar2 = (f) arrayList58.get(i14);
                                                                                                                        String str111 = str38;
                                                                                                                        if (s8.k.g("urn:mpeg:dash:role:2011", fVar2.f2328a)) {
                                                                                                                            String str112 = fVar2.f2329b;
                                                                                                                            i38 = ((str112 != null && (str112.equals("forced_subtitle") || str112.equals("forced-subtitle"))) ? 2 : 0) | i38;
                                                                                                                        }
                                                                                                                        i14 = i39 + 1;
                                                                                                                        arrayList52 = arrayList58;
                                                                                                                        str38 = str111;
                                                                                                                    }
                                                                                                                    String str113 = str38;
                                                                                                                    arrayList27 = arrayList52;
                                                                                                                    i15 = 0;
                                                                                                                    int i40 = 0;
                                                                                                                    while (i15 < arrayList27.size()) {
                                                                                                                        f fVar3 = (f) arrayList27.get(i15);
                                                                                                                        int i41 = i15;
                                                                                                                        if (s8.k.g("urn:mpeg:dash:role:2011", fVar3.f2328a)) {
                                                                                                                            i40 |= m(fVar3.f2329b);
                                                                                                                        }
                                                                                                                        i15 = i41 + 1;
                                                                                                                    }
                                                                                                                    i16 = 0;
                                                                                                                    int i42 = 0;
                                                                                                                    while (i16 < arrayList21.size()) {
                                                                                                                        ArrayList arrayList59 = arrayList21;
                                                                                                                        int i43 = i16;
                                                                                                                        f fVar4 = (f) arrayList59.get(i16);
                                                                                                                        ArrayList arrayList60 = arrayList27;
                                                                                                                        boolean g10 = s8.k.g("urn:mpeg:dash:role:2011", fVar4.f2328a);
                                                                                                                        String str114 = fVar4.f2329b;
                                                                                                                        if (g10) {
                                                                                                                            i42 |= m(str114);
                                                                                                                            arrayList29 = arrayList22;
                                                                                                                        } else {
                                                                                                                            arrayList29 = arrayList22;
                                                                                                                            if (s8.k.g("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar4.f2328a)) {
                                                                                                                                if (str114 != null) {
                                                                                                                                    switch (str114.hashCode()) {
                                                                                                                                        case 49:
                                                                                                                                            if (str114.equals("1")) {
                                                                                                                                                i21 = 0;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                        case 50:
                                                                                                                                            if (str114.equals("2")) {
                                                                                                                                                i21 = i12;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                        case 51:
                                                                                                                                            if (str114.equals("3")) {
                                                                                                                                                i21 = 2;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                        case 52:
                                                                                                                                            if (str114.equals("4")) {
                                                                                                                                                i21 = 3;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                        case 53:
                                                                                                                                        default:
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                        case 54:
                                                                                                                                            if (str114.equals("6")) {
                                                                                                                                                i21 = 4;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i21 = -1;
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    switch (i21) {
                                                                                                                                        case 0:
                                                                                                                                            i22 = 512;
                                                                                                                                            break;
                                                                                                                                        case 1:
                                                                                                                                            i22 = 2048;
                                                                                                                                            break;
                                                                                                                                        case 2:
                                                                                                                                            i22 = 4;
                                                                                                                                            break;
                                                                                                                                        case 3:
                                                                                                                                            i22 = 8;
                                                                                                                                            break;
                                                                                                                                        case 4:
                                                                                                                                            i22 = i12;
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    i42 |= i22;
                                                                                                                                }
                                                                                                                                i22 = 0;
                                                                                                                                i42 |= i22;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        i16 = i43 + 1;
                                                                                                                        arrayList21 = arrayList59;
                                                                                                                        arrayList27 = arrayList60;
                                                                                                                        arrayList22 = arrayList29;
                                                                                                                    }
                                                                                                                    arrayList10 = arrayList27;
                                                                                                                    ArrayList arrayList61 = arrayList22;
                                                                                                                    ArrayList arrayList62 = arrayList21;
                                                                                                                    int n5 = i40 | i42 | n(arrayList24) | n(arrayList26);
                                                                                                                    i17 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i17 >= arrayList24.size()) {
                                                                                                                            f fVar5 = (f) arrayList24.get(i17);
                                                                                                                            arrayList28 = arrayList24;
                                                                                                                            if ((s8.k.g("http://dashif.org/thumbnail_tile", fVar5.f2328a) || s8.k.g("http://dashif.org/guidelines/thumbnail_tile", fVar5.f2328a)) && (str43 = fVar5.f2329b) != null) {
                                                                                                                                String str115 = AbstractC1527v.f17731a;
                                                                                                                                String[] split = str43.split("x", -1);
                                                                                                                                if (split.length != 2) {
                                                                                                                                    continue;
                                                                                                                                } else {
                                                                                                                                    try {
                                                                                                                                        pair = Pair.create(Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[i12])));
                                                                                                                                    } catch (NumberFormatException unused) {
                                                                                                                                        continue;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i17++;
                                                                                                                            arrayList24 = arrayList28;
                                                                                                                        } else {
                                                                                                                            arrayList28 = arrayList24;
                                                                                                                            pair = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    C1371n c1371n = new C1371n();
                                                                                                                    c1371n.f16920a = attributeValue22;
                                                                                                                    c1371n.l = AbstractC1341D.n(str113);
                                                                                                                    c1371n.m = AbstractC1341D.n(str37);
                                                                                                                    c1371n.f16929j = str39;
                                                                                                                    c1371n.f16928i = i11;
                                                                                                                    c1371n.f16924e = i38;
                                                                                                                    c1371n.f16925f = n5;
                                                                                                                    String str116 = str31;
                                                                                                                    c1371n.f16923d = str116;
                                                                                                                    c1371n.f16917L = pair == null ? ((Integer) pair.first).intValue() : -1;
                                                                                                                    c1371n.f16918M = pair == null ? ((Integer) pair.second).intValue() : -1;
                                                                                                                    if (AbstractC1341D.m(str37)) {
                                                                                                                        int i44 = parseInt7;
                                                                                                                        int i45 = parseInt2;
                                                                                                                        if (AbstractC1341D.i(str37)) {
                                                                                                                            c1371n.f16910E = i13;
                                                                                                                            c1371n.f16911F = parseInt8;
                                                                                                                        } else if (AbstractC1341D.l(str37)) {
                                                                                                                            if ("application/cea-608".equals(str37)) {
                                                                                                                                int i46 = 0;
                                                                                                                                while (i46 < arrayList62.size()) {
                                                                                                                                    f fVar6 = (f) arrayList62.get(i46);
                                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(fVar6.f2328a) || (str42 = fVar6.f2329b) == null) {
                                                                                                                                        i19 = i12;
                                                                                                                                    } else {
                                                                                                                                        Matcher matcher = f2323c.matcher(str42);
                                                                                                                                        if (matcher.matches()) {
                                                                                                                                            parseInt3 = Integer.parseInt(matcher.group(i12));
                                                                                                                                            c1371n.f16915J = parseInt3;
                                                                                                                                        } else {
                                                                                                                                            i19 = i12;
                                                                                                                                            AbstractC1506a.A("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str42));
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    i46 += i19;
                                                                                                                                    i12 = i19;
                                                                                                                                }
                                                                                                                                parseInt3 = -1;
                                                                                                                                c1371n.f16915J = parseInt3;
                                                                                                                            } else {
                                                                                                                                if ("application/cea-708".equals(str37)) {
                                                                                                                                    int i47 = 0;
                                                                                                                                    while (i47 < arrayList62.size()) {
                                                                                                                                        f fVar7 = (f) arrayList62.get(i47);
                                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(fVar7.f2328a) || (str41 = fVar7.f2329b) == null) {
                                                                                                                                            i18 = 1;
                                                                                                                                        } else {
                                                                                                                                            Matcher matcher2 = f2324d.matcher(str41);
                                                                                                                                            if (matcher2.matches()) {
                                                                                                                                                parseInt3 = Integer.parseInt(matcher2.group(1));
                                                                                                                                                c1371n.f16915J = parseInt3;
                                                                                                                                            } else {
                                                                                                                                                i18 = 1;
                                                                                                                                                AbstractC1506a.A("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str41));
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        i47 += i18;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                parseInt3 = -1;
                                                                                                                                c1371n.f16915J = parseInt3;
                                                                                                                            }
                                                                                                                        } else if (AbstractC1341D.k(str37)) {
                                                                                                                            c1371n.f16937t = i44;
                                                                                                                            c1371n.f16938u = i45;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        c1371n.f16937t = parseInt7;
                                                                                                                        c1371n.f16938u = parseInt2;
                                                                                                                        c1371n.f16941x = j51;
                                                                                                                    }
                                                                                                                    C1372o c1372o = new C1372o(c1371n);
                                                                                                                    d dVar = new d(c1372o, arrayList19.isEmpty() ? arrayList19 : arrayList20, sVar == null ? sVar : new r(null, 1L, 0L, 0L, 0L), str36, arrayList61, arrayList23, arrayList28, arrayList26);
                                                                                                                    int h10 = AbstractC1341D.h(c1372o.f16970n);
                                                                                                                    i20 = i10;
                                                                                                                    if (i20 != -1) {
                                                                                                                        i20 = h10;
                                                                                                                    } else if (h10 != -1) {
                                                                                                                        AbstractC1506a.i(i20 == h10);
                                                                                                                    }
                                                                                                                    ArrayList arrayList63 = arrayList49;
                                                                                                                    arrayList63.add(dVar);
                                                                                                                    arrayList49 = arrayList63;
                                                                                                                    str19 = str116;
                                                                                                                    arrayList12 = arrayList62;
                                                                                                                    j46 = j25;
                                                                                                                    i32 = i20;
                                                                                                                    str22 = str27;
                                                                                                                    str21 = str81;
                                                                                                                    j19 = j27;
                                                                                                                    str17 = str25;
                                                                                                                    str20 = str30;
                                                                                                                    str18 = str32;
                                                                                                                }
                                                                                                                str38 = str89;
                                                                                                                if ("audio/eac3".equals(str37)) {
                                                                                                                }
                                                                                                                str39 = str29;
                                                                                                                str40 = str93;
                                                                                                                if (AbstractC1341D.j(str39, str40)) {
                                                                                                                }
                                                                                                                i14 = 0;
                                                                                                                int i382 = 0;
                                                                                                                while (i14 < arrayList52.size()) {
                                                                                                                }
                                                                                                                String str1132 = str38;
                                                                                                                arrayList27 = arrayList52;
                                                                                                                i15 = 0;
                                                                                                                int i402 = 0;
                                                                                                                while (i15 < arrayList27.size()) {
                                                                                                                }
                                                                                                                i16 = 0;
                                                                                                                int i422 = 0;
                                                                                                                while (i16 < arrayList21.size()) {
                                                                                                                }
                                                                                                                arrayList10 = arrayList27;
                                                                                                                ArrayList arrayList612 = arrayList22;
                                                                                                                ArrayList arrayList622 = arrayList21;
                                                                                                                int n52 = i402 | i422 | n(arrayList24) | n(arrayList26);
                                                                                                                i17 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i17 >= arrayList24.size()) {
                                                                                                                    }
                                                                                                                    i17++;
                                                                                                                    arrayList24 = arrayList28;
                                                                                                                }
                                                                                                                C1371n c1371n2 = new C1371n();
                                                                                                                c1371n2.f16920a = attributeValue22;
                                                                                                                c1371n2.l = AbstractC1341D.n(str1132);
                                                                                                                c1371n2.m = AbstractC1341D.n(str37);
                                                                                                                c1371n2.f16929j = str39;
                                                                                                                c1371n2.f16928i = i11;
                                                                                                                c1371n2.f16924e = i382;
                                                                                                                c1371n2.f16925f = n52;
                                                                                                                String str1162 = str31;
                                                                                                                c1371n2.f16923d = str1162;
                                                                                                                c1371n2.f16917L = pair == null ? ((Integer) pair.first).intValue() : -1;
                                                                                                                c1371n2.f16918M = pair == null ? ((Integer) pair.second).intValue() : -1;
                                                                                                                if (AbstractC1341D.m(str37)) {
                                                                                                                }
                                                                                                                C1372o c1372o2 = new C1372o(c1371n2);
                                                                                                                if (sVar == null) {
                                                                                                                }
                                                                                                                d dVar2 = new d(c1372o2, arrayList19.isEmpty() ? arrayList19 : arrayList20, sVar == null ? sVar : new r(null, 1L, 0L, 0L, 0L), str36, arrayList612, arrayList23, arrayList28, arrayList26);
                                                                                                                int h102 = AbstractC1341D.h(c1372o2.f16970n);
                                                                                                                i20 = i10;
                                                                                                                if (i20 != -1) {
                                                                                                                }
                                                                                                                ArrayList arrayList632 = arrayList49;
                                                                                                                arrayList632.add(dVar2);
                                                                                                                arrayList49 = arrayList632;
                                                                                                                str19 = str1162;
                                                                                                                arrayList12 = arrayList622;
                                                                                                                j46 = j25;
                                                                                                                i32 = i20;
                                                                                                                str22 = str27;
                                                                                                                str21 = str81;
                                                                                                                j19 = j27;
                                                                                                                str17 = str25;
                                                                                                                str20 = str30;
                                                                                                                str18 = str32;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    arrayList25 = arrayList56;
                                                                                                    str35 = str82;
                                                                                                    j27 = j22;
                                                                                                    sVar = sVar4;
                                                                                                    i13 = i35;
                                                                                                    str36 = str97;
                                                                                                    if (AbstractC1506a.s(xmlPullParser, str35)) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            arrayList23 = arrayList54;
                                                                                            arrayList24 = arrayList55;
                                                                                            arrayList25 = arrayList56;
                                                                                        }
                                                                                        str36 = str97;
                                                                                        str35 = str82;
                                                                                        j27 = j22;
                                                                                        i13 = i35;
                                                                                        if (AbstractC1506a.s(xmlPullParser, str35)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                arrayList21 = arrayList45;
                                                                                str2 = str64;
                                                                                str30 = str65;
                                                                                j18 = j44;
                                                                                str25 = str67;
                                                                                str32 = str68;
                                                                                arrayList13 = arrayList43;
                                                                                arrayList14 = arrayList44;
                                                                                arrayList24 = arrayList55;
                                                                                j26 = j52;
                                                                                i12 = 1;
                                                                                z10 = z8;
                                                                                str10 = str95;
                                                                                str31 = str78;
                                                                                arrayList11 = arrayList50;
                                                                                str = str48;
                                                                                arrayList15 = arrayList48;
                                                                                str35 = str82;
                                                                                str34 = str86;
                                                                                sVar = sVar4;
                                                                                arrayList22 = arrayList53;
                                                                                arrayList25 = arrayList56;
                                                                                j27 = j45;
                                                                                str36 = str97;
                                                                                arrayList16 = arrayList47;
                                                                                str27 = str66;
                                                                                j25 = j46;
                                                                                str16 = str98;
                                                                                i10 = i34;
                                                                                str26 = str80;
                                                                                j23 = j53;
                                                                                j24 = i31;
                                                                                str33 = str24;
                                                                                i13 = i35;
                                                                                arrayList19 = arrayList57;
                                                                                arrayList20 = arrayList51;
                                                                                str28 = str83;
                                                                                i11 = parseInt;
                                                                                str29 = str91;
                                                                                arrayList23 = arrayList54;
                                                                                if (AbstractC1506a.s(xmlPullParser, str35)) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            arrayList10 = arrayList46;
                                                                            arrayList11 = arrayList50;
                                                                            str = str48;
                                                                            arrayList12 = arrayList45;
                                                                            j17 = i31;
                                                                            str2 = str64;
                                                                            String str117 = str65;
                                                                            j18 = j44;
                                                                            long j61 = j45;
                                                                            String str118 = str67;
                                                                            String str119 = str68;
                                                                            str9 = str69;
                                                                            arrayList13 = arrayList43;
                                                                            arrayList14 = arrayList44;
                                                                            f9 = f13;
                                                                            str10 = str71;
                                                                            str11 = str73;
                                                                            str12 = str77;
                                                                            str13 = str76;
                                                                            str4 = str75;
                                                                            str14 = str74;
                                                                            z10 = z8;
                                                                            int i48 = i32;
                                                                            arrayList15 = arrayList48;
                                                                            arrayList16 = arrayList47;
                                                                            str15 = str66;
                                                                            long j62 = j46;
                                                                            str16 = attributeValue14;
                                                                            if (AbstractC1506a.u(xmlPullParser, str119)) {
                                                                                sVar3 = o(xmlPullParser, (r) sVar3);
                                                                                str18 = str119;
                                                                                str19 = str78;
                                                                                j46 = j62;
                                                                                i32 = i48;
                                                                                str22 = str15;
                                                                                str21 = str81;
                                                                                j19 = j61;
                                                                                str17 = str118;
                                                                                str20 = str117;
                                                                            } else {
                                                                                str17 = str118;
                                                                                if (AbstractC1506a.u(xmlPullParser, str17)) {
                                                                                    long d10 = d(xmlPullParser, j48);
                                                                                    str18 = str119;
                                                                                    str19 = str78;
                                                                                    sVar3 = p(xmlPullParser, (o) sVar3, j61, j17, j16, d10, j62);
                                                                                    j20 = j17;
                                                                                    j19 = j61;
                                                                                    j48 = d10;
                                                                                    j46 = j62;
                                                                                    i32 = i48;
                                                                                    str22 = str15;
                                                                                    str21 = str81;
                                                                                    str20 = str117;
                                                                                } else {
                                                                                    str18 = str119;
                                                                                    str19 = str78;
                                                                                    long j63 = j48;
                                                                                    j19 = j61;
                                                                                    j20 = j17;
                                                                                    if (AbstractC1506a.u(xmlPullParser, str117)) {
                                                                                        long d11 = d(xmlPullParser, j63);
                                                                                        str20 = str117;
                                                                                        sVar3 = q(xmlPullParser, (p) sVar3, arrayList15, j19, j20, j16, d11, j62);
                                                                                        j48 = d11;
                                                                                        j46 = j62;
                                                                                        str22 = str15;
                                                                                        str21 = str81;
                                                                                        i32 = i48;
                                                                                    } else {
                                                                                        i9 = i48;
                                                                                        str20 = str117;
                                                                                        if (AbstractC1506a.u(xmlPullParser, "InbandEventStream")) {
                                                                                            arrayList17 = arrayList14;
                                                                                            arrayList17.add(h(xmlPullParser, "InbandEventStream"));
                                                                                            j21 = j63;
                                                                                            j46 = j62;
                                                                                            str21 = str81;
                                                                                            arrayList18 = arrayList13;
                                                                                        } else {
                                                                                            arrayList17 = arrayList14;
                                                                                            if (AbstractC1506a.u(xmlPullParser, "Label")) {
                                                                                                j21 = j63;
                                                                                                str21 = str81;
                                                                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str21);
                                                                                                String str120 = StringUtils.EMPTY;
                                                                                                while (true) {
                                                                                                    xmlPullParser.next();
                                                                                                    j46 = j62;
                                                                                                    if (xmlPullParser.getEventType() == 4) {
                                                                                                        str120 = xmlPullParser.getText();
                                                                                                    } else {
                                                                                                        b(xmlPullParser);
                                                                                                    }
                                                                                                    if (AbstractC1506a.s(xmlPullParser, "Label")) {
                                                                                                        arrayList18 = arrayList13;
                                                                                                        arrayList18.add(new C1373p(attributeValue30, str120));
                                                                                                    } else {
                                                                                                        j62 = j46;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                j21 = j63;
                                                                                                j46 = j62;
                                                                                                str21 = str81;
                                                                                                arrayList18 = arrayList13;
                                                                                                if (xmlPullParser.getEventType() == 2) {
                                                                                                    b(xmlPullParser);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j48 = j21;
                                                                                        str22 = str15;
                                                                                        i32 = i9;
                                                                                    }
                                                                                }
                                                                                arrayList18 = arrayList13;
                                                                                arrayList17 = arrayList14;
                                                                            }
                                                                        }
                                                                        arrayList18 = arrayList13;
                                                                        arrayList17 = arrayList14;
                                                                        j20 = j17;
                                                                    }
                                                                }
                                                            }
                                                            arrayList10 = arrayList46;
                                                            i9 = i32;
                                                            arrayList11 = arrayList50;
                                                            str = str48;
                                                            arrayList12 = arrayList45;
                                                            arrayList9 = arrayList42;
                                                            str2 = str64;
                                                            j18 = j44;
                                                            j19 = j45;
                                                            str17 = str67;
                                                            str18 = str68;
                                                            str9 = str69;
                                                            arrayList18 = arrayList43;
                                                            arrayList17 = arrayList44;
                                                            f9 = f13;
                                                            str10 = str71;
                                                            str11 = str73;
                                                            str12 = str77;
                                                            str13 = str76;
                                                            str4 = str75;
                                                            str14 = str74;
                                                            z10 = z8;
                                                            arrayList15 = arrayList48;
                                                            arrayList16 = arrayList47;
                                                            str21 = str49;
                                                            str15 = str66;
                                                            str20 = str65;
                                                            str19 = str78;
                                                            str16 = attributeValue14;
                                                            j20 = i31;
                                                            j21 = j48;
                                                            j48 = j21;
                                                            str22 = str15;
                                                            i32 = i9;
                                                        }
                                                    }
                                                    arrayList10 = arrayList46;
                                                    arrayList11 = arrayList50;
                                                    str = str48;
                                                    arrayList12 = arrayList45;
                                                    arrayList9 = arrayList42;
                                                    str22 = str66;
                                                    str2 = str64;
                                                    j18 = j44;
                                                    j19 = j45;
                                                    str17 = str67;
                                                    str18 = str68;
                                                    str9 = str69;
                                                    arrayList18 = arrayList43;
                                                    arrayList17 = arrayList44;
                                                    f9 = f13;
                                                    str10 = str71;
                                                    str11 = str73;
                                                    str12 = str77;
                                                    str13 = str76;
                                                    str4 = str75;
                                                    str14 = str74;
                                                    z10 = z8;
                                                    str16 = attributeValue14;
                                                    arrayList15 = arrayList48;
                                                    arrayList16 = arrayList47;
                                                    str21 = str49;
                                                    str20 = str65;
                                                    str19 = str78;
                                                    j20 = i31;
                                                }
                                                if (AbstractC1506a.s(xmlPullParser, str22)) {
                                                    ArrayList arrayList64 = new ArrayList(arrayList49.size());
                                                    int i49 = 0;
                                                    while (i49 < arrayList49.size()) {
                                                        ArrayList arrayList65 = arrayList49;
                                                        d dVar3 = (d) arrayList65.get(i49);
                                                        C1371n a2 = dVar3.f2314a.a();
                                                        if (str70 == null || !arrayList18.isEmpty()) {
                                                            str44 = str70;
                                                            a2.f16922c = AbstractC1451L.D(arrayList18);
                                                        } else {
                                                            str44 = str70;
                                                            a2.f16921b = str44;
                                                        }
                                                        String str121 = dVar3.f2317d;
                                                        if (str121 == null) {
                                                            str121 = str79;
                                                        }
                                                        str70 = str44;
                                                        ArrayList arrayList66 = dVar3.f2318e;
                                                        long j64 = j19;
                                                        arrayList66.addAll(arrayList9);
                                                        if (arrayList66.isEmpty()) {
                                                            j28 = j20;
                                                            i23 = i32;
                                                            arrayList30 = arrayList18;
                                                        } else {
                                                            int i50 = 0;
                                                            while (true) {
                                                                if (i50 < arrayList66.size()) {
                                                                    C1368k c1368k = (C1368k) arrayList66.get(i50);
                                                                    j28 = j20;
                                                                    if (!AbstractC1363f.f16881c.equals(c1368k.f16897b) || (str46 = c1368k.f16898c) == null) {
                                                                        i50++;
                                                                        j20 = j28;
                                                                    } else {
                                                                        arrayList66.remove(i50);
                                                                        str45 = str46;
                                                                    }
                                                                } else {
                                                                    j28 = j20;
                                                                    str45 = null;
                                                                }
                                                            }
                                                            if (str45 != null) {
                                                                int i51 = 0;
                                                                while (i51 < arrayList66.size()) {
                                                                    C1368k c1368k2 = (C1368k) arrayList66.get(i51);
                                                                    int i52 = i32;
                                                                    if (AbstractC1363f.f16880b.equals(c1368k2.f16897b) && c1368k2.f16898c == null) {
                                                                        arrayList31 = arrayList18;
                                                                        arrayList66.set(i51, new C1368k(AbstractC1363f.f16881c, str45, c1368k2.f16899d, c1368k2.f16900e));
                                                                    } else {
                                                                        arrayList31 = arrayList18;
                                                                    }
                                                                    i51++;
                                                                    i32 = i52;
                                                                    arrayList18 = arrayList31;
                                                                }
                                                            }
                                                            i23 = i32;
                                                            arrayList30 = arrayList18;
                                                            for (int size = arrayList66.size() - 1; size >= 0; size--) {
                                                                C1368k c1368k3 = (C1368k) arrayList66.get(size);
                                                                if (c1368k3.f16900e == null) {
                                                                    int i53 = 0;
                                                                    while (true) {
                                                                        if (i53 < arrayList66.size()) {
                                                                            C1368k c1368k4 = (C1368k) arrayList66.get(i53);
                                                                            if (c1368k4.f16900e != null && c1368k3.f16900e == null) {
                                                                                UUID uuid = c1368k3.f16897b;
                                                                                c1368k4.getClass();
                                                                                UUID uuid2 = AbstractC1363f.f16879a;
                                                                                UUID uuid3 = c1368k4.f16897b;
                                                                                if (uuid2.equals(uuid3) || uuid.equals(uuid3)) {
                                                                                    arrayList66.remove(size);
                                                                                }
                                                                            }
                                                                            i53++;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            a2.f16934q = new C1369l(str121, arrayList66);
                                                        }
                                                        ArrayList arrayList67 = dVar3.f2319f;
                                                        arrayList67.addAll(arrayList17);
                                                        C1372o c1372o3 = new C1372o(a2);
                                                        s sVar5 = dVar3.f2316c;
                                                        boolean z19 = sVar5 instanceof r;
                                                        ArrayList arrayList68 = dVar3.f2320g;
                                                        ArrayList arrayList69 = dVar3.f2321h;
                                                        AbstractC1451L abstractC1451L = dVar3.f2315b;
                                                        if (z19) {
                                                            kVar = new l(c1372o3, abstractC1451L, (r) sVar5, arrayList67, arrayList68, arrayList69);
                                                        } else {
                                                            if (!(sVar5 instanceof n)) {
                                                                throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                            }
                                                            kVar = new k(c1372o3, abstractC1451L, (n) sVar5, arrayList67, arrayList68, arrayList69);
                                                        }
                                                        arrayList64.add(kVar);
                                                        i49++;
                                                        arrayList49 = arrayList65;
                                                        i32 = i23;
                                                        arrayList18 = arrayList30;
                                                        j19 = j64;
                                                        j20 = j28;
                                                    }
                                                    arrayList39.add(new a(parseLong3, i32, arrayList64, arrayList12, arrayList16, arrayList15));
                                                    str3 = str21;
                                                    arrayList7 = arrayList39;
                                                    arrayList6 = arrayList37;
                                                    j11 = j18;
                                                    j9 = j46;
                                                    j12 = j19;
                                                    j13 = j20;
                                                    j10 = -9223372036854775807L;
                                                    z11 = true;
                                                } else {
                                                    arrayList44 = arrayList17;
                                                    arrayList43 = arrayList18;
                                                    str68 = str18;
                                                    arrayList45 = arrayList12;
                                                    str71 = str10;
                                                    arrayList47 = arrayList16;
                                                    z8 = z10;
                                                    str74 = str14;
                                                    arrayList42 = arrayList9;
                                                    str75 = str4;
                                                    f13 = f9;
                                                    str69 = str9;
                                                    str48 = str;
                                                    arrayList50 = arrayList11;
                                                    str64 = str2;
                                                    j45 = j19;
                                                    i31 = j20;
                                                    str67 = str17;
                                                    attributeValue14 = str16;
                                                    str78 = str19;
                                                    str76 = str13;
                                                    arrayList40 = arrayList8;
                                                    j49 = j16;
                                                    str66 = str22;
                                                    str65 = str20;
                                                    str77 = str12;
                                                    arrayList46 = arrayList10;
                                                    str73 = str11;
                                                    str49 = str21;
                                                    arrayList48 = arrayList15;
                                                    j44 = j18;
                                                }
                                            }
                                        } else {
                                            z10 = z8;
                                            arrayList5 = arrayList34;
                                            String str122 = str60;
                                            long j65 = j43;
                                            long j66 = j39;
                                            str = str48;
                                            long j67 = i28;
                                            String str123 = str49;
                                            long j68 = i31;
                                            str2 = str64;
                                            if (AbstractC1506a.u(xmlPullParser, "EventStream")) {
                                                String str124 = str62;
                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, str124);
                                                String str125 = attributeValue31 == null ? StringUtils.EMPTY : attributeValue31;
                                                String str126 = str2;
                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, str126);
                                                String str127 = attributeValue32 == null ? StringUtils.EMPTY : attributeValue32;
                                                String attributeValue33 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long parseLong4 = attributeValue33 == null ? 1L : Long.parseLong(attributeValue33);
                                                String attributeValue34 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long parseLong5 = attributeValue34 == null ? 0L : Long.parseLong(attributeValue34);
                                                ArrayList arrayList70 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (AbstractC1506a.u(xmlPullParser, "Event")) {
                                                        str8 = str122;
                                                        String attributeValue35 = xmlPullParser.getAttributeValue(null, str8);
                                                        long parseLong6 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                        str5 = str61;
                                                        String attributeValue36 = xmlPullParser.getAttributeValue(null, str5);
                                                        long parseLong7 = attributeValue36 == null ? -9223372036854775807L : Long.parseLong(attributeValue36);
                                                        String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long parseLong8 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                        String str128 = AbstractC1527v.f17731a;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long U8 = AbstractC1527v.U(parseLong7, 1000L, parseLong4, roundingMode);
                                                        long U9 = AbstractC1527v.U(parseLong8 - parseLong5, 1000000L, parseLong4, roundingMode);
                                                        str62 = str124;
                                                        String attributeValue38 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue38 == null) {
                                                            attributeValue38 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer newSerializer = Xml.newSerializer();
                                                        str2 = str126;
                                                        newSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                        xmlPullParser.nextToken();
                                                        while (!AbstractC1506a.s(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    j15 = parseLong5;
                                                                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i54 = 0;
                                                                    while (i54 < xmlPullParser.getAttributeCount()) {
                                                                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i54), xmlPullParser.getAttributeName(i54), xmlPullParser.getAttributeValue(i54));
                                                                        i54++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                    }
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    j15 = parseLong5;
                                                                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    newSerializer.text(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    newSerializer.cdsect(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    newSerializer.entityRef(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    newSerializer.processingInstruction(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                                    newSerializer.comment(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    newSerializer.docdecl(xmlPullParser.getText());
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    j15 = parseLong5;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            parseLong5 = j15;
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                        }
                                                        j14 = parseLong5;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        newSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long valueOf = Long.valueOf(U9);
                                                        if (attributeValue38 != null) {
                                                            byteArray = attributeValue38.getBytes(StandardCharsets.UTF_8);
                                                        }
                                                        str6 = str125;
                                                        str7 = str127;
                                                        arrayList70.add(Pair.create(valueOf, new C0968a(str125, str127, U8, parseLong6, byteArray)));
                                                    } else {
                                                        str62 = str124;
                                                        str2 = str126;
                                                        j14 = parseLong5;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        str5 = str61;
                                                        str6 = str125;
                                                        str7 = str127;
                                                        str8 = str122;
                                                        b(xmlPullParser);
                                                    }
                                                    if (AbstractC1506a.s(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList70.size()];
                                                        C0968a[] c0968aArr = new C0968a[arrayList70.size()];
                                                        for (int i55 = 0; i55 < arrayList70.size(); i55++) {
                                                            Pair pair2 = (Pair) arrayList70.get(i55);
                                                            jArr[i55] = ((Long) pair2.first).longValue();
                                                            c0968aArr[i55] = (C0968a) pair2.second;
                                                        }
                                                        z11 = true;
                                                        g gVar = new g(str6, str7, jArr, c0968aArr);
                                                        ArrayList arrayList71 = arrayList37;
                                                        arrayList71.add(gVar);
                                                        arrayList6 = arrayList71;
                                                        str3 = str123;
                                                        str4 = str8;
                                                        arrayList7 = arrayList39;
                                                        str61 = str5;
                                                        j11 = j65;
                                                        j9 = j67;
                                                        j12 = j66;
                                                        j13 = j68;
                                                        j10 = -9223372036854775807L;
                                                    } else {
                                                        str125 = str6;
                                                        str127 = str7;
                                                        str122 = str8;
                                                        str61 = str5;
                                                        parseLong5 = j14;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        str124 = str62;
                                                        str126 = str2;
                                                    }
                                                }
                                            } else {
                                                ArrayList arrayList72 = arrayList37;
                                                z11 = true;
                                                if (AbstractC1506a.u(xmlPullParser, "SegmentBase")) {
                                                    sVar2 = o(xmlPullParser, null);
                                                    arrayList6 = arrayList72;
                                                    str3 = str123;
                                                    str4 = str122;
                                                    arrayList7 = arrayList39;
                                                    j11 = j65;
                                                    str59 = str63;
                                                    j9 = j67;
                                                    j12 = j66;
                                                    j13 = j68;
                                                    j10 = -9223372036854775807L;
                                                } else if (AbstractC1506a.u(xmlPullParser, "SegmentList")) {
                                                    j10 = -9223372036854775807L;
                                                    long d12 = d(xmlPullParser, -9223372036854775807L);
                                                    arrayList6 = arrayList72;
                                                    str3 = str123;
                                                    str4 = str122;
                                                    j11 = j65;
                                                    j13 = j68;
                                                    j12 = j66;
                                                    sVar2 = p(xmlPullParser, null, j66, j68, j65, d12, j67);
                                                    arrayList7 = arrayList39;
                                                    j42 = d12;
                                                    str59 = str63;
                                                    j9 = j67;
                                                } else {
                                                    arrayList6 = arrayList72;
                                                    str3 = str123;
                                                    str4 = str122;
                                                    j11 = j65;
                                                    j12 = j66;
                                                    j13 = j68;
                                                    j10 = -9223372036854775807L;
                                                    if (AbstractC1506a.u(xmlPullParser, "SegmentTemplate")) {
                                                        long d13 = d(xmlPullParser, -9223372036854775807L);
                                                        C1448I c1448i = AbstractC1451L.f17499b;
                                                        arrayList7 = arrayList39;
                                                        j9 = j67;
                                                        sVar2 = q(xmlPullParser, null, i0.f17552e, j12, j13, j11, d13, j9);
                                                        j42 = d13;
                                                    } else {
                                                        arrayList7 = arrayList39;
                                                        j9 = j67;
                                                        if (AbstractC1506a.u(xmlPullParser, "AssetIdentifier")) {
                                                            h(xmlPullParser, "AssetIdentifier");
                                                        } else {
                                                            b(xmlPullParser);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        str59 = str63;
                                    }
                                    if (AbstractC1506a.s(xmlPullParser, str59)) {
                                        Pair create = Pair.create(new h(attributeValue11, i30, arrayList7, arrayList6), Long.valueOf(j13));
                                        h hVar = (h) create.first;
                                        if (hVar.f2336b != j10) {
                                            long longValue = ((Long) create.second).longValue();
                                            j34 = longValue == j10 ? j10 : hVar.f2336b + longValue;
                                            arrayList3 = arrayList35;
                                            arrayList3.add(hVar);
                                        } else {
                                            if (!equals) {
                                                throw C1342E.b("Unable to determine start of period " + arrayList35.size(), null);
                                            }
                                            arrayList3 = arrayList35;
                                            j34 = j40;
                                            z15 = z11;
                                        }
                                        uri2 = uri3;
                                        tVar = tVar2;
                                        j32 = j38;
                                    } else {
                                        i31 = j13;
                                        j43 = j11;
                                        i28 = j9;
                                        arrayList37 = arrayList6;
                                        arrayList38 = arrayList4;
                                        arrayList36 = arrayList7;
                                        z8 = z10;
                                        str49 = str3;
                                        str48 = str;
                                        str58 = str2;
                                        j39 = j12;
                                        arrayList34 = arrayList5;
                                        str60 = str4;
                                    }
                                }
                            }
                        }
                    }
                }
                if (!AbstractC1506a.s(xmlPullParser, "MPD")) {
                    if (i25 == j10) {
                        if (j34 != j10) {
                            i25 = j34;
                        } else if (!equals) {
                            throw C1342E.b("Unable to determine duration of static manifest.", null);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        throw C1342E.b("No periods found.", null);
                    }
                    return new c(P, i25, i26, equals, i27, j9, i29, P5, iVar, uVar, tVar, uri2, arrayList3);
                }
                i28 = j9;
                tVar2 = tVar;
                uri3 = uri2;
                z13 = z9;
                arrayList33 = arrayList2;
                z12 = z11;
                z8 = z10;
                str47 = null;
                j33 = j10;
                n2 = arrayList;
                arrayList32 = arrayList3;
            }
            j9 = i28;
            if (!AbstractC1506a.s(xmlPullParser, "MPD")) {
            }
        }
    }

    public static j l(XmlPullParser xmlPullParser, String str, String str2) {
        long j9;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j10 = -1;
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j9 = Long.parseLong(split[0]);
            if (split.length == 2) {
                j10 = (Long.parseLong(split[1]) - j9) + 1;
            }
        } else {
            j9 = 0;
        }
        return new j(j9, j10, attributeValue);
    }

    public static int m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (s8.k.g("http://dashif.org/guidelines/trickmode", ((f) arrayList.get(i10)).f2328a)) {
                i9 = 16384;
            }
        }
        return i9;
    }

    public static r o(XmlPullParser xmlPullParser, r rVar) {
        long j9 = rVar != null ? rVar.f2370b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j9 = Long.parseLong(attributeValue);
        }
        long j10 = j9;
        long j11 = rVar != null ? rVar.f2371c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j11 = Long.parseLong(attributeValue2);
        }
        long j12 = j11;
        long j13 = rVar != null ? rVar.f2367d : 0L;
        long j14 = rVar != null ? rVar.f2368e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] split = attributeValue3.split("-");
            j13 = Long.parseLong(split[0]);
            j14 = (Long.parseLong(split[1]) - j13) + 1;
        }
        long j15 = j14;
        long j16 = j13;
        j jVar = rVar != null ? rVar.f2369a : null;
        while (true) {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "Initialization")) {
                jVar = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            j jVar2 = jVar;
            if (AbstractC1506a.s(xmlPullParser, "SegmentBase")) {
                return new r(jVar2, j10, j12, j16, j15);
            }
            jVar = jVar2;
        }
    }

    public static o p(XmlPullParser xmlPullParser, o oVar, long j9, long j10, long j11, long j12, long j13) {
        long j14 = oVar != null ? oVar.f2370b : 1L;
        List list = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j14 = Long.parseLong(attributeValue);
        }
        long j15 = j14;
        long j16 = oVar != null ? oVar.f2371c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j16 = Long.parseLong(attributeValue2);
        }
        long j17 = j16;
        long j18 = oVar != null ? oVar.f2357e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j18 = Long.parseLong(attributeValue3);
        }
        long j19 = j18;
        long j20 = oVar != null ? oVar.f2356d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j20 = Long.parseLong(attributeValue4);
        }
        long j21 = j20;
        long j22 = j12 == -9223372036854775807L ? j11 : j12;
        long j23 = j22 == Long.MAX_VALUE ? -9223372036854775807L : j22;
        j jVar = null;
        List list2 = null;
        do {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "Initialization")) {
                jVar = l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC1506a.u(xmlPullParser, "SegmentTimeline")) {
                list2 = r(xmlPullParser, j15, j10);
            } else if (AbstractC1506a.u(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC1506a.s(xmlPullParser, "SegmentList"));
        if (oVar != null) {
            if (jVar == null) {
                jVar = oVar.f2369a;
            }
            if (list2 == null) {
                list2 = oVar.f2358f;
            }
            if (list == null) {
                list = oVar.f2362j;
            }
        }
        return new o(jVar, j15, j17, j21, j19, list2, j23, list, AbstractC1527v.M(j13), AbstractC1527v.M(j9));
    }

    public static p q(XmlPullParser xmlPullParser, p pVar, List list, long j9, long j10, long j11, long j12, long j13) {
        long j14;
        long j15 = pVar != null ? pVar.f2370b : 1L;
        j jVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j15 = Long.parseLong(attributeValue);
        }
        long j16 = j15;
        long j17 = pVar != null ? pVar.f2371c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j17 = Long.parseLong(attributeValue2);
        }
        long j18 = j17;
        long j19 = pVar != null ? pVar.f2357e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j19 = Long.parseLong(attributeValue3);
        }
        long j20 = j19;
        long j21 = pVar != null ? pVar.f2356d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j21 = Long.parseLong(attributeValue4);
        }
        long j22 = j21;
        int i9 = 0;
        while (true) {
            if (i9 >= list.size()) {
                j14 = -1;
                break;
            }
            f fVar = (f) list.get(i9);
            if (s8.k.g("http://dashif.org/guidelines/last-segment-number", fVar.f2328a)) {
                j14 = Long.parseLong(fVar.f2329b);
                break;
            }
            i9++;
        }
        long j23 = j14;
        long j24 = j12 == -9223372036854775807L ? j11 : j12;
        long j25 = j24 == Long.MAX_VALUE ? -9223372036854775807L : j24;
        s3.k s5 = s(xmlPullParser, "media", pVar != null ? pVar.f2364k : null);
        s3.k s9 = s(xmlPullParser, "initialization", pVar != null ? pVar.f2363j : null);
        List list2 = null;
        do {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "Initialization")) {
                jVar = l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC1506a.u(xmlPullParser, "SegmentTimeline")) {
                list2 = r(xmlPullParser, j16, j10);
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC1506a.s(xmlPullParser, "SegmentTemplate"));
        if (pVar != null) {
            if (jVar == null) {
                jVar = pVar.f2369a;
            }
            if (list2 == null) {
                list2 = pVar.f2358f;
            }
        }
        return new p(jVar, j16, j18, j22, j23, j20, list2, j25, s9, s5, AbstractC1527v.M(j13), AbstractC1527v.M(j9));
    }

    public static ArrayList r(XmlPullParser xmlPullParser, long j9, long j10) {
        long j11;
        ArrayList arrayList = new ArrayList();
        long j12 = 0;
        long j13 = -9223372036854775807L;
        boolean z8 = false;
        int i9 = 0;
        do {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long parseLong = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z8) {
                    int i10 = i9;
                    j11 = parseLong;
                    j12 = a(arrayList, j12, j13, i10, j11);
                } else {
                    j11 = parseLong;
                }
                if (j11 != -9223372036854775807L) {
                    j12 = j11;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j13 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i9 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z8 = true;
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC1506a.s(xmlPullParser, "SegmentTimeline"));
        if (z8) {
            String str = AbstractC1527v.f17731a;
            a(arrayList, j12, j13, i9, AbstractC1527v.U(j10, j9, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static s3.k s(XmlPullParser xmlPullParser, String str, s3.k kVar) {
        String str2;
        boolean z8;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return kVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add(StringUtils.EMPTY);
        int i9 = 0;
        while (i9 < attributeValue.length()) {
            int indexOf = attributeValue.indexOf("$", i9);
            if (indexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i9));
                i9 = attributeValue.length();
            } else if (indexOf != i9) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i9, indexOf));
                i9 = indexOf;
            } else if (attributeValue.startsWith("$$", i9)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                i9 += 2;
            } else {
                arrayList3.add(StringUtils.EMPTY);
                int i10 = i9 + 1;
                int indexOf2 = attributeValue.indexOf("$", i10);
                String substring = attributeValue.substring(i10, indexOf2);
                if (substring.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                            str2 = str2.concat("d");
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    substring.getClass();
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                z8 = false;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                z8 = true;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                z8 = 2;
                                break;
                            }
                            break;
                    }
                    z8 = -1;
                    switch (z8) {
                        case false:
                            arrayList2.add(2);
                            break;
                        case true:
                            arrayList2.add(4);
                            break;
                        case true:
                            arrayList2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                    }
                    arrayList3.set(arrayList2.size() - 1, str2);
                }
                arrayList.add(StringUtils.EMPTY);
                i9 = indexOf2 + 1;
            }
        }
        return new s3.k(arrayList, arrayList2, arrayList3, 6);
    }

    @Override // W0.p
    public final Object D(Uri uri, A0.j jVar) {
        try {
            XmlPullParser newPullParser = this.f2327a.newPullParser();
            newPullParser.setInput(jVar, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return k(newPullParser, uri);
            }
            throw C1342E.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e9) {
            throw C1342E.b(null, e9);
        }
    }
}

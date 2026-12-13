package i1;

import F0.l;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import v0.C1342E;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;

/* renamed from: i1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0808d {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f12454a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f12455b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f12456c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r9 == (-1)) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l a(String str) {
        long j9;
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!AbstractC1506a.u(newPullParser, "x:xmpmeta")) {
            throw C1342E.a(null, "Couldn't find xmp metadata");
        }
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        long j10 = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (AbstractC1506a.u(newPullParser, "rdf:Description")) {
                String[] strArr = f12454a;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        break loop0;
                    }
                    String p9 = AbstractC1506a.p(newPullParser, strArr[i10]);
                    if (p9 == null) {
                        i10++;
                    } else {
                        if (Integer.parseInt(p9) != 1) {
                            break;
                        }
                        String[] strArr2 = f12455b;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= 4) {
                                break;
                            }
                            String p10 = AbstractC1506a.p(newPullParser, strArr2[i11]);
                            if (p10 != null) {
                                j9 = Long.parseLong(p10);
                            } else {
                                i11++;
                            }
                        }
                        j9 = -9223372036854775807L;
                        String[] strArr3 = f12456c;
                        while (true) {
                            if (i9 >= 2) {
                                C1448I c1448i2 = AbstractC1451L.f17499b;
                                i0Var = i0.f17552e;
                                break;
                            }
                            String p11 = AbstractC1506a.p(newPullParser, strArr3[i9]);
                            if (p11 != null) {
                                i0Var = AbstractC1451L.I(new C0806b(0L, 0L, "image/jpeg"), new C0806b(Long.parseLong(p11), 0L, "video/mp4"));
                                break;
                            }
                            i9++;
                        }
                        j10 = j9;
                    }
                }
            } else if (AbstractC1506a.u(newPullParser, "Container:Directory")) {
                i0Var = b(newPullParser, "Container", "Item");
            } else if (AbstractC1506a.u(newPullParser, "GContainer:Directory")) {
                i0Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (AbstractC1506a.s(newPullParser, "x:xmpmeta")) {
                if (!i0Var.isEmpty()) {
                    return new l(j10, i0Var, 4);
                }
            }
        }
    }

    public static i0 b(XmlPullParser xmlPullParser, String str, String str2) {
        C1447H C8 = AbstractC1451L.C();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (AbstractC1506a.u(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String p9 = AbstractC1506a.p(xmlPullParser, concat3);
                String p10 = AbstractC1506a.p(xmlPullParser, concat4);
                String p11 = AbstractC1506a.p(xmlPullParser, concat5);
                String p12 = AbstractC1506a.p(xmlPullParser, concat6);
                if (p9 == null || p10 == null) {
                    return i0.f17552e;
                }
                C8.a(new C0806b(p11 != null ? Long.parseLong(p11) : 0L, p12 != null ? Long.parseLong(p12) : 0L, p9));
            }
        } while (!AbstractC1506a.s(xmlPullParser, concat2));
        return C8.f();
    }
}

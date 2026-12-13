package R0;

import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import v0.C1342E;
import v0.C1372o;

/* loaded from: classes.dex */
public final class i extends d {

    /* renamed from: e, reason: collision with root package name */
    public final String f5699e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f5700f;

    /* renamed from: g, reason: collision with root package name */
    public int f5701g;

    /* renamed from: h, reason: collision with root package name */
    public String f5702h;

    /* renamed from: i, reason: collision with root package name */
    public long f5703i;

    /* renamed from: j, reason: collision with root package name */
    public String f5704j;

    /* renamed from: k, reason: collision with root package name */
    public String f5705k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f5706n;

    /* renamed from: o, reason: collision with root package name */
    public int f5707o;

    /* renamed from: p, reason: collision with root package name */
    public String f5708p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f5709q;

    /* renamed from: r, reason: collision with root package name */
    public long f5710r;

    public i(d dVar, String str) {
        super(dVar, str, "StreamIndex");
        this.f5699e = str;
        this.f5700f = new LinkedList();
    }

    @Override // R0.d
    public final void a(Object obj) {
        if (obj instanceof C1372o) {
            this.f5700f.add((C1372o) obj);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 R0.b, still in use, count: 2, list:
          (r3v0 R0.b) from 0x0082: MOVE (r26v0 R0.b) = (r3v0 R0.b) (LINE:131)
          (r3v0 R0.b) from 0x004e: MOVE (r26v4 R0.b) = (r3v0 R0.b) (LINE:79)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // R0.d
    public final java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R0.i.b():java.lang.Object");
    }

    @Override // R0.d
    public final boolean d(String str) {
        return "c".equals(str);
    }

    @Override // R0.d
    public final void j(XmlPullParser xmlPullParser) {
        int i9 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new e("Type", 0);
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    i9 = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw C1342E.b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i9 = 3;
                }
            }
            this.f5701g = i9;
            l(Integer.valueOf(i9), "Type");
            if (this.f5701g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new e("Subtype", 0);
                }
                this.f5702h = attributeValue2;
            } else {
                this.f5702h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            l(this.f5702h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f5704j = attributeValue3;
            l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new e("Url", 0);
            }
            this.f5705k = attributeValue4;
            this.l = d.g(xmlPullParser, "MaxWidth");
            this.m = d.g(xmlPullParser, "MaxHeight");
            this.f5706n = d.g(xmlPullParser, "DisplayWidth");
            this.f5707o = d.g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.f5708p = attributeValue5;
            l(attributeValue5, "Language");
            long g2 = d.g(xmlPullParser, "TimeScale");
            this.f5703i = g2;
            if (g2 == -1) {
                this.f5703i = ((Long) c("TimeScale")).longValue();
            }
            this.f5709q = new ArrayList();
            return;
        }
        int size = this.f5709q.size();
        long h9 = d.h(xmlPullParser, "t", -9223372036854775807L);
        if (h9 == -9223372036854775807L) {
            if (size == 0) {
                h9 = 0;
            } else {
                if (this.f5710r == -1) {
                    throw C1342E.b("Unable to infer start time", null);
                }
                h9 = this.f5710r + ((Long) this.f5709q.get(size - 1)).longValue();
            }
        }
        this.f5709q.add(Long.valueOf(h9));
        this.f5710r = d.h(xmlPullParser, "d", -9223372036854775807L);
        long h10 = d.h(xmlPullParser, "r", 1L);
        if (h10 > 1 && this.f5710r == -9223372036854775807L) {
            throw C1342E.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j9 = i9;
            if (j9 >= h10) {
                return;
            }
            this.f5709q.add(Long.valueOf((this.f5710r * j9) + h9));
            i9++;
        }
    }
}

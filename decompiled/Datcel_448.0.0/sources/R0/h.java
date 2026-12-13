package R0;

import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import v0.C1342E;
import v0.C1368k;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class h extends d {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f5692e;

    /* renamed from: f, reason: collision with root package name */
    public int f5693f;

    /* renamed from: g, reason: collision with root package name */
    public int f5694g;

    /* renamed from: h, reason: collision with root package name */
    public long f5695h;

    /* renamed from: i, reason: collision with root package name */
    public long f5696i;

    /* renamed from: j, reason: collision with root package name */
    public long f5697j;

    /* renamed from: k, reason: collision with root package name */
    public int f5698k;
    public boolean l;
    public a m;

    public h(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f5698k = -1;
        this.m = null;
        this.f5692e = new LinkedList();
    }

    @Override // R0.d
    public final void a(Object obj) {
        if (obj instanceof b) {
            this.f5692e.add((b) obj);
        } else if (obj instanceof a) {
            AbstractC1506a.i(this.m == null);
            this.m = (a) obj;
        }
    }

    @Override // R0.d
    public final Object b() {
        a aVar;
        long U8;
        LinkedList linkedList = this.f5692e;
        int size = linkedList.size();
        b[] bVarArr = new b[size];
        linkedList.toArray(bVarArr);
        a aVar2 = this.m;
        if (aVar2 != null) {
            C1369l c1369l = new C1369l(new C1368k(aVar2.f5659a, null, "video/mp4", aVar2.f5660b));
            for (int i9 = 0; i9 < size; i9++) {
                b bVar = bVarArr[i9];
                int i10 = bVar.f5662a;
                if (i10 == 2 || i10 == 1) {
                    int i11 = 0;
                    while (true) {
                        C1372o[] c1372oArr = bVar.f5671j;
                        if (i11 < c1372oArr.length) {
                            C1371n a2 = c1372oArr[i11].a();
                            a2.f16934q = c1369l;
                            c1372oArr[i11] = new C1372o(a2);
                            i11++;
                        }
                    }
                }
            }
        }
        int i12 = this.f5693f;
        int i13 = this.f5694g;
        long j9 = this.f5695h;
        long j10 = this.f5696i;
        long j11 = this.f5697j;
        int i14 = this.f5698k;
        boolean z8 = this.l;
        a aVar3 = this.m;
        long j12 = -9223372036854775807L;
        if (j10 == 0) {
            aVar = aVar3;
            U8 = -9223372036854775807L;
        } else {
            String str = AbstractC1527v.f17731a;
            aVar = aVar3;
            U8 = AbstractC1527v.U(j10, 1000000L, j9, RoundingMode.DOWN);
        }
        if (j11 != 0) {
            String str2 = AbstractC1527v.f17731a;
            j12 = AbstractC1527v.U(j11, 1000000L, j9, RoundingMode.DOWN);
        }
        return new c(i12, i13, U8, j12, i14, z8, aVar, bVarArr);
    }

    @Override // R0.d
    public final void j(XmlPullParser xmlPullParser) {
        this.f5693f = d.i(xmlPullParser, "MajorVersion");
        this.f5694g = d.i(xmlPullParser, "MinorVersion");
        this.f5695h = d.h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new e("Duration", 0);
        }
        try {
            this.f5696i = Long.parseLong(attributeValue);
            this.f5697j = d.h(xmlPullParser, "DVRWindowLength", 0L);
            this.f5698k = d.g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            l(Long.valueOf(this.f5695h), "TimeScale");
        } catch (NumberFormatException e9) {
            throw C1342E.b(null, e9);
        }
    }
}

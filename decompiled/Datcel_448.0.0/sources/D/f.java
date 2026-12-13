package D;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d, reason: collision with root package name */
    public final m f1216d;

    /* renamed from: f, reason: collision with root package name */
    public int f1218f;

    /* renamed from: g, reason: collision with root package name */
    public int f1219g;

    /* renamed from: a, reason: collision with root package name */
    public m f1213a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1214b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1215c = false;

    /* renamed from: e, reason: collision with root package name */
    public int f1217e = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f1220h = 1;

    /* renamed from: i, reason: collision with root package name */
    public g f1221i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1222j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f1223k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public f(m mVar) {
        this.f1216d = mVar;
    }

    @Override // D.d
    public final void a(d dVar) {
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f1222j) {
                return;
            }
        }
        this.f1215c = true;
        m mVar = this.f1213a;
        if (mVar != null) {
            mVar.a(this);
        }
        if (this.f1214b) {
            this.f1216d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        f fVar = null;
        int i9 = 0;
        while (it2.hasNext()) {
            f fVar2 = (f) it2.next();
            if (!(fVar2 instanceof g)) {
                i9++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i9 == 1 && fVar.f1222j) {
            g gVar = this.f1221i;
            if (gVar != null) {
                if (!gVar.f1222j) {
                    return;
                } else {
                    this.f1218f = this.f1220h * gVar.f1219g;
                }
            }
            d(fVar.f1219g + this.f1218f);
        }
        m mVar2 = this.f1213a;
        if (mVar2 != null) {
            mVar2.a(this);
        }
    }

    public final void b(m mVar) {
        this.f1223k.add(mVar);
        if (this.f1222j) {
            mVar.a(mVar);
        }
    }

    public final void c() {
        this.l.clear();
        this.f1223k.clear();
        this.f1222j = false;
        this.f1219g = 0;
        this.f1215c = false;
        this.f1214b = false;
    }

    public void d(int i9) {
        if (this.f1222j) {
            return;
        }
        this.f1222j = true;
        this.f1219g = i9;
        Iterator it = this.f1223k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.a(dVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1216d.f1229b.f507W);
        sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
        switch (this.f1217e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f1222j ? Integer.valueOf(this.f1219g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.f1223k.size());
        sb.append(">");
        return sb.toString();
    }
}

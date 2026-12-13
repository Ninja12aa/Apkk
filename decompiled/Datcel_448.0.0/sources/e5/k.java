package e5;

import java.util.List;
import java.util.Map;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f11599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f11600b;

    public k(s sVar, p pVar) {
        this.f11600b = sVar;
        this.f11599a = pVar;
    }

    @Override // e5.l
    public final void a(Map map) {
        String str = (String) map.get("s");
        boolean equals = str.equals("ok");
        s sVar = this.f11600b;
        p pVar = this.f11599a;
        if (equals) {
            Map map2 = (Map) map.get("d");
            if (map2.containsKey(OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX)) {
                List list = (List) map2.get(OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX);
                r rVar = pVar.f11615b;
                sVar.getClass();
                if (list.contains("no_index")) {
                    StringBuilder l = h.e.l("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '", "\".indexOn\": \"" + rVar.f11623b.get("i") + '\"', "' at ");
                    l.append(AbstractC1195i.o(rVar.f11622a));
                    l.append(" to your security and Firebase Database rules for better performance");
                    sVar.f11654y.X(l.toString());
                }
            }
        }
        if (((p) sVar.f11645p.get(pVar.f11615b)) == pVar) {
            boolean equals2 = str.equals("ok");
            b5.m mVar = pVar.f11614a;
            if (equals2) {
                mVar.g(null, null);
            } else {
                sVar.f(pVar.f11615b);
                mVar.g(str, (String) map.get("d"));
            }
        }
    }
}

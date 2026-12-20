package D4;

import Z2.c;
import com.emarsys.core.storage.f;

/* JADX INFO: compiled from: VisitorIdResponseHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H2.b f1140b;

    public a(f fVar, H2.b bVar) {
        p051d3.b.b(fVar, "KeyValueStore must not be null!");
        p051d3.b.b(bVar, "PredictServiceEndpointProvider must not be null!");
        this.f1139a = fVar;
        this.f1140b = bVar;
    }

    @Override // Z2.a
    public final void a(c cVar) {
        this.f1139a.putString("predict_visitor_id", cVar.f10166d.get("cdv").getValue());
    }

    @Override // Z2.a
    public final boolean b(c cVar) {
        return cVar.f10169g.f8818g.toString().startsWith(this.f1140b.a()) && (cVar.f10166d.get("cdv") != null);
    }
}

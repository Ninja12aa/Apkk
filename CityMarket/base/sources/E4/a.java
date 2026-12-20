package E4;

import C4.d;
import W2.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.c;

/* JADX INFO: compiled from: PredictShardListMerger.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c<List<p019b3.a>, b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4.c f1660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1661b;

    public a(C4.c cVar, B4.a aVar) {
        p051d3.b.b(cVar, "PredictRequestContext must not be null!");
        p051d3.b.b(aVar, "PredictRequestModelBuilderProvider must not be null!");
        this.f1660a = cVar;
        this.f1661b = new d(aVar.f359a, aVar.f360b, aVar.f361c);
    }

    @Override // p224o2.c
    public final b a(List<p019b3.a> list) {
        List<p019b3.a> list2 = list;
        p051d3.b.b(list2, "Shards must not be null!");
        p051d3.b.a("Shards must not be empty!", list2);
        Iterator<p019b3.a> it = list2.iterator();
        while (it.hasNext()) {
            p051d3.b.b(it.next(), "Shard elements must not be null!");
        }
        LinkedHashMap shardData = new LinkedHashMap();
        shardData.put("cp", 1);
        String strA = this.f1660a.f971e.a("predict_visitor_id");
        if (strA != null) {
            shardData.put("vi", strA);
        }
        Iterator<p019b3.a> it2 = list2.iterator();
        while (it2.hasNext()) {
            shardData.putAll(it2.next().f16221c);
        }
        d dVar = this.f1661b;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(shardData, "shardData");
        dVar.f975d = shardData;
        return dVar.a();
    }
}

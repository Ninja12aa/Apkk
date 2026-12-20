package B4;

import C4.c;
import H2.b;

/* JADX INFO: compiled from: PredictRequestModelBuilderProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4.a f360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f361c;

    public a(c cVar, C4.a aVar, b bVar) {
        p051d3.b.b(cVar, "RequestContext must not be null!");
        p051d3.b.b(aVar, "HeaderFactory must not be null!");
        p051d3.b.b(bVar, "PredictServiceProvider must not be null!");
        this.f359a = cVar;
        this.f360b = aVar;
        this.f361c = bVar;
    }
}

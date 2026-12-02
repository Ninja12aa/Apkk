package m5;

import O2.AbstractC0252j7;
import O2.AbstractC0291n6;
import O2.AbstractC0339s5;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1406d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11763H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Map f11764L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ b3.j f11765M;

    public /* synthetic */ RunnableC1406d(Map map, b3.j jVar, int i6) {
        this.f11763H = i6;
        this.f11764L = map;
        this.f11765M = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11763H) {
            case 0:
                Map map = this.f11764L;
                b3.j jVar = this.f11765M;
                try {
                    FirebaseMessaging c6 = FirebaseMessaging.c();
                    Object obj = map.get("topic");
                    Objects.requireNonNull(obj);
                    AbstractC0291n6.a(c6.f7096h.m(new O3.n((String) obj, 1)));
                    jVar.b(null);
                    return;
                } catch (Exception e5) {
                    jVar.a(e5);
                    return;
                }
            case 1:
                Map map2 = this.f11764L;
                b3.j jVar2 = this.f11765M;
                try {
                    FirebaseMessaging c7 = FirebaseMessaging.c();
                    Object obj2 = map2.get("enabled");
                    Objects.requireNonNull(obj2);
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    c7.getClass();
                    t3.f d6 = t3.f.d();
                    d6.a();
                    d6.f13051a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
                    AbstractC0339s5.b(c7.f7090b, c7.f7091c, c7.j());
                    jVar2.b(null);
                    return;
                } catch (Exception e6) {
                    jVar2.a(e6);
                    return;
                }
            case 2:
                Map map3 = this.f11764L;
                b3.j jVar3 = this.f11765M;
                try {
                    FirebaseMessaging c8 = FirebaseMessaging.c();
                    Object obj3 = map3.get("enabled");
                    Objects.requireNonNull(obj3);
                    c8.i(((Boolean) obj3).booleanValue());
                    HashMap hashMap = new HashMap();
                    hashMap.put("isAutoInitEnabled", Boolean.valueOf(c8.f7093e.e()));
                    jVar3.b(hashMap);
                    return;
                } catch (Exception e7) {
                    jVar3.a(e7);
                    return;
                }
            case 3:
                Map map4 = this.f11764L;
                b3.j jVar4 = this.f11765M;
                try {
                    FirebaseMessaging c9 = FirebaseMessaging.c();
                    Object obj4 = map4.get("topic");
                    Objects.requireNonNull(obj4);
                    AbstractC0291n6.a(c9.f7096h.m(new O3.n((String) obj4, 0)));
                    jVar4.b(null);
                    return;
                } catch (Exception e8) {
                    jVar4.a(e8);
                    return;
                }
            default:
                Map map5 = this.f11764L;
                b3.j jVar5 = this.f11765M;
                try {
                    FirebaseMessaging.c().h(AbstractC0252j7.a(map5));
                    jVar5.b(null);
                    return;
                } catch (Exception e9) {
                    jVar5.a(e9);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC1406d(f fVar, Map map, b3.j jVar) {
        this.f11763H = 2;
        this.f11764L = map;
        this.f11765M = jVar;
    }
}

package h7;

import C5.d;
import C5.e;
import Z6.j;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Map;
import java.util.Objects;

/* renamed from: h7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0787a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f12392b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f12393c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f12394d;

    public /* synthetic */ RunnableC0787a(b bVar, TaskCompletionSource taskCompletionSource, Map map) {
        this.f12391a = 0;
        this.f12392b = bVar;
        this.f12394d = taskCompletionSource;
        this.f12393c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12391a) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.f12394d;
                Map map = this.f12393c;
                this.f12392b.getClass();
                try {
                    taskCompletionSource.setResult((String) Tasks.await(b.a(map).c()));
                    break;
                } catch (Exception e9) {
                    taskCompletionSource.setException(e9);
                    return;
                }
            case 1:
                Map map2 = this.f12393c;
                TaskCompletionSource taskCompletionSource2 = this.f12394d;
                this.f12392b.getClass();
                try {
                    e a2 = b.a(map2);
                    Object obj = map2.get("forceRefresh");
                    Objects.requireNonNull(obj);
                    taskCompletionSource2.setResult(((C5.a) Tasks.await(a2.e(((Boolean) obj).booleanValue()))).f1115a);
                    break;
                } catch (Exception e10) {
                    taskCompletionSource2.setException(e10);
                    return;
                }
            case 2:
                Map map3 = this.f12393c;
                TaskCompletionSource taskCompletionSource3 = this.f12394d;
                b bVar = this.f12392b;
                bVar.getClass();
                try {
                    Object obj2 = map3.get("appName");
                    Objects.requireNonNull(obj2);
                    com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b.a(map3), 3);
                    String concat = "plugins.flutter.io/firebase_app_installations/token/".concat((String) obj2);
                    j jVar = new j(bVar.f12397c, concat);
                    jVar.a(aVar);
                    bVar.f12396b.put(jVar, aVar);
                    taskCompletionSource3.setResult(concat);
                    break;
                } catch (Exception e11) {
                    taskCompletionSource3.setException(e11);
                    return;
                }
            default:
                Map map4 = this.f12393c;
                TaskCompletionSource taskCompletionSource4 = this.f12394d;
                this.f12392b.getClass();
                try {
                    e a4 = b.a(map4);
                    a4.getClass();
                    Tasks.await(Tasks.call(a4.f1132h, new d(a4, 0)));
                    taskCompletionSource4.setResult(null);
                    break;
                } catch (Exception e12) {
                    taskCompletionSource4.setException(e12);
                }
        }
    }

    public /* synthetic */ RunnableC0787a(b bVar, Map map, TaskCompletionSource taskCompletionSource, int i9) {
        this.f12391a = i9;
        this.f12392b = bVar;
        this.f12393c = map;
        this.f12394d = taskCompletionSource;
    }
}

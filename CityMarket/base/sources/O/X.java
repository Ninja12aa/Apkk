package O;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5314b;

    public /* synthetic */ X(Object obj, int i10) {
        this.f5313a = i10;
        this.f5314b = obj;
    }

    @Override // androidx.lifecycle.A
    public final void a(Object obj) {
        HashMap map;
        switch (this.f5313a) {
            case 0:
                Y y10 = (Y) this.f5314b;
                Y.a aVar = (Y.a) obj;
                synchronized (y10.f5316b) {
                    map = new HashMap(y10.f5316b);
                    break;
                }
                for (Map.Entry entry : map.entrySet()) {
                    ((Executor) entry.getValue()).execute(new A3.d(13, entry, aVar));
                }
                return;
            default:
                ((D7.a) this.f5314b).invoke(obj);
                return;
        }
    }
}

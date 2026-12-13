package s8;

import java.util.concurrent.ConcurrentHashMap;
import q.C1124m;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16054a;

    /* renamed from: b, reason: collision with root package name */
    public final q8.a f16055b;

    public e(int i9) {
        this.f16054a = i9;
        switch (i9) {
            case 1:
                this.f16055b = new i();
                new ConcurrentHashMap();
                new ThreadLocal();
                new b();
                break;
            default:
                this.f16055b = new C1124m();
                new ConcurrentHashMap();
                break;
        }
    }
}

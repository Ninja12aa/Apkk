package O1;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f2806a;

    public b(int i5) {
        switch (i5) {
            case 1:
                this.f2806a = new ConcurrentHashMap(16);
                break;
            default:
                this.f2806a = new ConcurrentHashMap();
                break;
        }
    }
}

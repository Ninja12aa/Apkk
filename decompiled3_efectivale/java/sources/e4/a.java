package e4;

import com.google.firebase.installations.time.Clock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements Clock {

    /* renamed from: a, reason: collision with root package name */
    private static a f11725a;

    private a() {
    }

    public static a b() {
        if (f11725a == null) {
            f11725a = new a();
        }
        return f11725a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long a() {
        return System.currentTimeMillis();
    }
}

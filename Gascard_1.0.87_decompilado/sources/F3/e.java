package F3;

import O2.AbstractC0291n6;
import android.content.Context;
import android.os.UserManager;
import b3.o;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements g, i {

    /* renamed from: a, reason: collision with root package name */
    public final c f988a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f989b;

    /* renamed from: c, reason: collision with root package name */
    public final H3.a f990c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f991d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f992e;

    public e(Context context, String str, Set set, H3.a aVar, Executor executor) {
        this.f988a = new c(context, 0, str);
        this.f991d = set;
        this.f992e = executor;
        this.f990c = aVar;
        this.f989b = context;
    }

    public final o a() {
        if (!((UserManager) this.f989b.getSystemService(UserManager.class)).isUserUnlocked()) {
            return AbstractC0291n6.e("");
        }
        return AbstractC0291n6.c(this.f992e, new d(this, 1));
    }

    public final void b() {
        if (this.f991d.size() <= 0) {
            AbstractC0291n6.e(null);
        } else if (!((UserManager) this.f989b.getSystemService(UserManager.class)).isUserUnlocked()) {
            AbstractC0291n6.e(null);
        } else {
            AbstractC0291n6.c(this.f992e, new d(this, 0));
        }
    }
}

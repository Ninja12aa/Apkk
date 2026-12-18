package t1;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f14676a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14677b;

    public g(Context context) {
        e.m(context);
        Resources resources = context.getResources();
        this.f14676a = resources;
        this.f14677b = resources.getResourcePackageName(p1.e.f14328a);
    }

    public String a(String str) {
        int identifier = this.f14676a.getIdentifier(str, "string", this.f14677b);
        if (identifier == 0) {
            return null;
        }
        return this.f14676a.getString(identifier);
    }
}

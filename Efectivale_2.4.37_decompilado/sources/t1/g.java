package t1;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f14678a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14679b;

    public g(Context context) {
        e.m(context);
        Resources resources = context.getResources();
        this.f14678a = resources;
        this.f14679b = resources.getResourcePackageName(p1.e.f14331a);
    }

    public String a(String str) {
        int identifier = this.f14678a.getIdentifier(str, "string", this.f14679b);
        if (identifier == 0) {
            return null;
        }
        return this.f14678a.getString(identifier);
    }
}

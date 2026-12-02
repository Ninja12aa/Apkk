package c2;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import k2.InterfaceC1369a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774e {

    /* renamed from: a, reason: collision with root package name */
    public final V0.a f6426a;

    /* renamed from: b, reason: collision with root package name */
    public final C1567k f6427b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6428c;

    public C0774e(Context context, C1567k c1567k) {
        V0.a aVar = new V0.a(context, 5);
        this.f6428c = new HashMap();
        this.f6426a = aVar;
        this.f6427b = c1567k;
    }

    public final synchronized InterfaceC0775f a(String str) {
        if (this.f6428c.containsKey(str)) {
            return (InterfaceC0775f) this.f6428c.get(str);
        }
        CctBackendFactory R3 = this.f6426a.R(str);
        if (R3 == null) {
            return null;
        }
        C1567k c1567k = this.f6427b;
        InterfaceC0775f create = R3.create(new C0771b((Context) c1567k.f12438L, (InterfaceC1369a) c1567k.f12439M, (InterfaceC1369a) c1567k.f12440Q, str));
        this.f6428c.put(str, create);
        return create;
    }
}

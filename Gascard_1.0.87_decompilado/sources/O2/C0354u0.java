package O2;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0354u0 implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3077a;

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        switch (this.f3077a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                A3.e eVar = (A3.e) obj2;
                eVar.a(C0364v0.f3085g, entry.getKey());
                eVar.a(C0364v0.f3086h, entry.getValue());
                return;
            default:
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}

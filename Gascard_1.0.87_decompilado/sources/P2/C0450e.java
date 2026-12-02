package P2;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0450e implements A3.d {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C0450e f3537b = new C0450e(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C0450e f3538c = new C0450e(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3539a;

    public /* synthetic */ C0450e(int i6) {
        this.f3539a = i6;
    }

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        switch (this.f3539a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                A3.e eVar = (A3.e) obj2;
                eVar.a(C0456f.f3544g, entry.getKey());
                eVar.a(C0456f.f3545h, entry.getValue());
                return;
            default:
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}

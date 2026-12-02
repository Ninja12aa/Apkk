package C3;

import D3.h;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f698a;

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        switch (this.f698a) {
            case 0:
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                A3.e eVar = (A3.e) obj2;
                eVar.a(h.f753g, entry.getKey());
                eVar.a(h.f754h, entry.getValue());
                return;
            default:
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}

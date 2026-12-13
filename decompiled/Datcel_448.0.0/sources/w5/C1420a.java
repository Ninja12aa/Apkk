package w5;

import java.util.Map;
import u5.C1290b;
import u5.InterfaceC1292d;
import x5.f;

/* renamed from: w5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1420a implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17310a;

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        switch (this.f17310a) {
            case 0:
                throw new C1290b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                u5.e eVar = (u5.e) obj2;
                eVar.a(f.f17629g, entry.getKey());
                eVar.a(f.f17630h, entry.getValue());
                return;
            default:
                throw new C1290b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}

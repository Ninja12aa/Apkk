package f5;

import android.location.Location;
import java.util.HashMap;
import m1.EnumC1396b;
import m1.InterfaceC1395a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements InterfaceC1395a, n1.q, b3.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7573H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f7574L;

    public /* synthetic */ w(io.flutter.plugin.common.a aVar, int i6) {
        this.f7573H = i6;
        this.f7574L = aVar;
    }

    @Override // n1.q
    public void a(Location location) {
        this.f7574L.a(H.O.n(location));
    }

    @Override // m1.InterfaceC1395a
    public void b(EnumC1396b enumC1396b) {
        switch (this.f7573H) {
            case 2:
                this.f7574L.c(enumC1396b.toString(), enumC1396b.a(), null);
                return;
            default:
                this.f7574L.c(enumC1396b.toString(), enumC1396b.a(), null);
                return;
        }
    }

    public void c(int i6) {
        this.f7574L.a(Integer.valueOf(i6));
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        String str;
        boolean g6 = iVar.g();
        io.flutter.plugin.common.a aVar = this.f7574L;
        if (g6) {
            aVar.a(iVar.d());
            return;
        }
        Exception c6 = iVar.c();
        if (c6 != null) {
            str = c6.getMessage();
        } else {
            str = null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("code", "unknown");
        if (c6 != null) {
            hashMap.put("message", c6.getMessage());
        } else {
            hashMap.put("message", "An unknown error has occurred.");
        }
        aVar.c("firebase_messaging", str, hashMap);
    }

    public /* synthetic */ w(m5.f fVar, io.flutter.plugin.common.a aVar) {
        this.f7573H = 5;
        this.f7574L = aVar;
    }
}

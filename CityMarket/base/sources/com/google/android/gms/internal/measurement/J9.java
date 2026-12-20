package com.google.android.gms.internal.measurement;

import S5.C1106i3;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J9 extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ia f17505c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J9(C1679ha c1679ha, String str, Ia ia2) {
        super("getValue");
        this.f17505c = ia2;
        Objects.requireNonNull(c1679ha);
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        C1828q7.a("getValue", 2, list);
        InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0));
        InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) list.get(1));
        String strZzc = interfaceC1858s4B.zzc();
        C1106i3 c1106i3 = (C1106i3) this.f17505c;
        Map map = (Map) c1106i3.f7381b.f7465d.get(c1106i3.f7380a);
        String str = (map == null || !map.containsKey(strZzc)) ? null : (String) map.get(strZzc);
        return str != null ? new C1926w4(str) : interfaceC1858s4B2;
    }
}

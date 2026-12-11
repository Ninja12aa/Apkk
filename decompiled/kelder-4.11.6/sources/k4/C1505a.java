package k4;

import C0.C0058o;
import X2.AbstractC0358y4;
import com.google.firebase.messaging.Constants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1505a extends AbstractC0358y4 {

    /* renamed from: T, reason: collision with root package name */
    public final Map f10520T;

    /* renamed from: U, reason: collision with root package name */
    public final C0058o f10521U = new C0058o();

    /* renamed from: V, reason: collision with root package name */
    public final boolean f10522V;

    public C1505a(Map map, boolean z2) {
        this.f10520T = map;
        this.f10522V = z2;
    }

    @Override // X2.AbstractC0358y4
    public final Object a(String str) {
        return this.f10520T.get(str);
    }

    @Override // X2.AbstractC0358y4
    public final String b() {
        return (String) this.f10520T.get("method");
    }

    @Override // X2.AbstractC0358y4
    public final boolean c() {
        return this.f10522V;
    }

    @Override // X2.AbstractC0358y4
    public final InterfaceC1508d d() {
        return this.f10521U;
    }

    @Override // X2.AbstractC0358y4
    public final boolean g() {
        return this.f10520T.containsKey("transactionId");
    }

    public final void h(ArrayList arrayList) {
        if (this.f10522V) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        C0058o c0058o = this.f10521U;
        hashMap2.put("code", (String) c0058o.f701T);
        hashMap2.put(Constants.MESSAGE, (String) c0058o.f702U);
        hashMap2.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, (HashMap) c0058o.f703V);
        hashMap.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, hashMap2);
        arrayList.add(hashMap);
    }

    public final void j(ArrayList arrayList) {
        if (this.f10522V) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("result", (Serializable) this.f10521U.f700S);
        arrayList.add(hashMap);
    }
}

package J5;

import J2.InterfaceC0089p;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: J5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0137o implements SuccessContinuation, InterfaceC0089p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3934a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3935b;

    public /* synthetic */ C0137o(String str, int i9) {
        this.f3934a = i9;
        this.f3935b = str;
    }

    @Override // J2.InterfaceC0089p
    public void c(boolean z8) {
        String str = this.f3935b;
        if (z8) {
            try {
                P2.a aVar = new P2.a(str);
                if ((aVar.f5303b == null || aVar.f5304c == null) ? false : true) {
                    E2.e.P(aVar.f5302a, aVar.toString());
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        String str = this.f3935b;
        J j9 = (J) obj;
        switch (this.f3934a) {
            case 0:
                D d4 = FirebaseMessaging.l;
                j9.getClass();
                Task d7 = j9.d(new G("S", str));
                j9.f();
                return d7;
            default:
                D d9 = FirebaseMessaging.l;
                j9.getClass();
                Task d10 = j9.d(new G("U", str));
                j9.f();
                return d10;
        }
    }
}

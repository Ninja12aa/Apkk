package O3;

import O2.AbstractC0329r5;
import com.google.firebase.messaging.FirebaseMessaging;
import r2.C1634a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0425m implements b3.f {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3241H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f3242L;

    public /* synthetic */ C0425m(FirebaseMessaging firebaseMessaging, int i6) {
        this.f3241H = i6;
        this.f3242L = firebaseMessaging;
    }

    @Override // b3.f
    public final void c(Object obj) {
        int i6 = this.f3241H;
        FirebaseMessaging firebaseMessaging = this.f3242L;
        switch (i6) {
            case 0:
                G g6 = (G) obj;
                if (firebaseMessaging.f7093e.e()) {
                    g6.f();
                    return;
                }
                return;
            default:
                C1634a c1634a = (C1634a) obj;
                A a6 = FirebaseMessaging.f7086l;
                firebaseMessaging.getClass();
                if (c1634a != null) {
                    AbstractC0329r5.b(c1634a.f12490H);
                    firebaseMessaging.g();
                    return;
                }
                return;
        }
    }
}

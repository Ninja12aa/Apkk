package J5;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import o4.AbstractC1032b;
import t3.C1268a;

/* renamed from: J5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0136n implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f3933b;

    public /* synthetic */ C0136n(FirebaseMessaging firebaseMessaging, int i9) {
        this.f3932a = i9;
        this.f3933b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        FirebaseMessaging firebaseMessaging = this.f3933b;
        switch (this.f3932a) {
            case 0:
                J j9 = (J) obj;
                if (firebaseMessaging.f10964e.b()) {
                    j9.f();
                    break;
                }
                break;
            default:
                C1268a c1268a = (C1268a) obj;
                D d4 = FirebaseMessaging.l;
                firebaseMessaging.getClass();
                if (c1268a != null) {
                    AbstractC1032b.E(c1268a.f16255a);
                    firebaseMessaging.g();
                    break;
                }
                break;
        }
    }
}

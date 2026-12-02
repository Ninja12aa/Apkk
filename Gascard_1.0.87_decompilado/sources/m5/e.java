package m5;

import O2.AbstractC0252j7;
import O3.w;
import androidx.lifecycle.E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11766a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11767b;

    public /* synthetic */ e(int i6, Object obj) {
        this.f11766a = i6;
        this.f11767b = obj;
    }

    @Override // androidx.lifecycle.E
    public final void a(Object obj) {
        switch (this.f11766a) {
            case 0:
                f fVar = (f) this.f11767b;
                fVar.f11769L.a("Messaging#onMessage", AbstractC0252j7.b((w) obj), null);
                return;
            case 1:
                ((f) this.f11767b).f11769L.a("Messaging#onTokenRefresh", (String) obj, null);
                return;
            default:
                ((I.g) this.f11767b).invoke(obj);
                return;
        }
    }
}

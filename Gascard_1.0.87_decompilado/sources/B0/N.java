package B0;

import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class N implements M0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f425b;

    public /* synthetic */ N(int i6, Object obj) {
        this.f424a = i6;
        this.f425b = obj;
    }

    @Override // M0.d
    public final Bundle a() {
        switch (this.f424a) {
            case 0:
                return ((Y) this.f425b).W();
            default:
                return androidx.lifecycle.M.a((androidx.lifecycle.M) this.f425b);
        }
    }
}

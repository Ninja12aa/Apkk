package androidx.lifecycle;

import android.os.Bundle;
import l0.C0930M;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements O1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9061b;

    public /* synthetic */ L(Object obj, int i9) {
        this.f9060a = i9;
        this.f9061b = obj;
    }

    @Override // O1.d
    public final Bundle a() {
        switch (this.f9060a) {
            case 0:
                return M.a((M) this.f9061b);
            default:
                return ((C0930M) this.f9061b).X();
        }
    }
}

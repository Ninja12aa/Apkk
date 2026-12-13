package Y0;

import C0.C0023p;
import android.os.Handler;
import android.os.Message;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class k implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f7690a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f7691b;

    public k(l lVar, L0.l lVar2) {
        this.f7691b = lVar;
        Handler n2 = AbstractC1527v.n(this);
        this.f7690a = n2;
        lVar2.o(this, n2);
    }

    public final void a(long j9) {
        l lVar = this.f7691b;
        if (this != lVar.f7697C1 || lVar.f4242Y == null) {
            return;
        }
        if (j9 == Long.MAX_VALUE) {
            lVar.f4217H0 = true;
            return;
        }
        try {
            lVar.V0(j9);
        } catch (C0023p e9) {
            lVar.f4219I0 = e9;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i9 = message.arg1;
        int i10 = message.arg2;
        String str = AbstractC1527v.f17731a;
        a(((i9 & 4294967295L) << 32) | (4294967295L & i10));
        return true;
    }
}

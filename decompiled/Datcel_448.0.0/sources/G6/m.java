package G6;

import Z6.q;
import Z6.t;
import android.content.Intent;
import n7.C1012c;

/* loaded from: classes.dex */
public final class m implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2474a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2475b;

    public /* synthetic */ m(Object obj, int i9) {
        this.f2474a = i9;
        this.f2475b = obj;
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        byte[] byteArrayExtra;
        switch (this.f2474a) {
            case 0:
                byte[] bArr = new byte[0];
                if (i10 != -1) {
                    if (i10 != 0) {
                        String stringExtra = intent != null ? intent.getStringExtra("error_code") : null;
                        j q4 = k.q();
                        i iVar = i.Error;
                        q4.c();
                        k.m((k) q4.f11399b, iVar);
                        e eVar = e.unknown;
                        q4.c();
                        k.o((k) q4.f11399b, eVar);
                        q4.c();
                        k.n((k) q4.f11399b, stringExtra);
                        bArr = ((k) q4.a()).b();
                    } else {
                        j q5 = k.q();
                        i iVar2 = i.Cancelled;
                        q5.c();
                        k.m((k) q5.f11399b, iVar2);
                        bArr = ((k) q5.a()).b();
                    }
                } else if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("scan_result")) != null) {
                    bArr = byteArrayExtra;
                }
                ((q) this.f2475b).c(bArr);
                return true;
            default:
                if (i9 == 221 && ((C1012c) this.f2475b).f14398c.compareAndSet(true, false)) {
                    throw null;
                }
                return false;
        }
    }
}

package g3;

import Y2.P7;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class K1 implements S1, Z {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ N1 f9195S;

    public K1(N1 n12, int i5) {
        switch (i5) {
            case 1:
                this.f9195S = n12;
                break;
            default:
                Objects.requireNonNull(n12);
                this.f9195S = n12;
                break;
        }
    }

    @Override // g3.Z
    public /* synthetic */ void a(String str, int i5, IOException iOException, byte[] bArr, Map map) {
        this.f9195S.B(str, i5, iOException, bArr, map);
    }

    @Override // g3.S1
    public void zza(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        N1 n12 = this.f9195S;
        if (!isEmpty) {
            n12.k().L(new P7(this, str, str2, bundle));
            return;
        }
        C1396q0 c1396q0 = n12.f9229d0;
        if (c1396q0 != null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(str2, "AppId not known when logging event");
        }
    }
}

package G8;

import S8.b;
import T8.d;
import T8.f;
import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.medallia.digital.mobilesdk.W0;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U8.a f2425a = new U8.a();

    public static d a(Context context) {
        try {
            return new d(new f(context.getAssets().open(GrsApp.getInstance().getBrand(W0.f24417c) + "grs_sp.bks"), ""), b.a());
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }
}

package q2;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import t2.q;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1559c implements Runnable {

    /* renamed from: M, reason: collision with root package name */
    public static final s4.f f12416M = new s4.f("RevokeAccessOperation", new String[0]);

    /* renamed from: H, reason: collision with root package name */
    public final String f12417H;

    /* renamed from: L, reason: collision with root package name */
    public final q f12418L;

    public RunnableC1559c(String str) {
        v.d(str);
        this.f12417H = str;
        this.f12418L = new q(null, 1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        s4.f fVar = f12416M;
        Status status = Status.f6533Z;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f12417H).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f6531X;
            } else {
                Log.e(fVar.f12829a, fVar.b("Unable to revoke access!", new Object[0]));
            }
            fVar.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e5) {
            Log.e(fVar.f12829a, fVar.b("IOException when revoking access: ".concat(String.valueOf(e5.toString())), new Object[0]));
        } catch (Exception e6) {
            Log.e(fVar.f12829a, fVar.b("Exception when revoking access: ".concat(String.valueOf(e6.toString())), new Object[0]));
        }
        this.f12418L.f(status);
    }
}

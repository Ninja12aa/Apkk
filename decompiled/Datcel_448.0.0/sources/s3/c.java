package s3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0561u;
import com.google.android.gms.common.internal.D;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.tika.metadata.HttpHeaders;
import x3.C1439a;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static final C1439a f15998c = new C1439a("RevokeAccessOperation", new String[0]);

    /* renamed from: a, reason: collision with root package name */
    public final String f15999a;

    /* renamed from: b, reason: collision with root package name */
    public final C0561u f16000b;

    public c(String str) {
        D.d(str);
        this.f15999a = str;
        this.f16000b = new C0561u(null, 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1439a c1439a = f15998c;
        Status status = Status.f9976t;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f15999a).openConnection();
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f9974e;
            } else {
                c1439a.c("Unable to revoke access!", new Object[0]);
            }
            c1439a.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e9) {
            c1439a.c("IOException when revoking access: ".concat(String.valueOf(e9.toString())), new Object[0]);
        } catch (Exception e10) {
            c1439a.c("Exception when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        }
        this.f16000b.setResult(status);
    }
}

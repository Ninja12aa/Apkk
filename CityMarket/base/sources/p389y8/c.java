package p389y8;

import A8.b;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f37870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p405z8.c f37871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.a f37872c;

    public c(d.a aVar, b bVar, p405z8.c cVar) {
        this.f37872c = aVar;
        this.f37870a = bVar;
        this.f37871b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String packageName = this.f37872c.f37883a.getPackageName();
        p405z8.c cVar = this.f37871b;
        b bVar = this.f37870a;
        bVar.getClass();
        try {
            cVar.c(packageName + "#localConfig", bVar.f176a.d().toString());
        } catch (JSONException unused) {
            str = "save local config encounter JSONException.";
            Logger.w("LocalManagerProxy", str);
        } catch (Throwable th) {
            str = "save local config encounter Throwable:" + StringUtils.anonymizeMessage(th.getMessage());
            Logger.w("LocalManagerProxy", str);
        }
    }
}

package B1;

import G5.i;
import G5.j;
import N2.s;
import io.sentry.android.replay.RootViewsSpy;
import io.sentry.android.replay.q;
import io.sentry.util.AutoClosableReentrantLock;
import java.net.URLEncoder;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f652H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f653L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i6, Object obj) {
        super(1);
        this.f652H = i6;
        this.f653L = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f652H) {
            case 0:
                String str = (String) obj;
                Object opt = ((JSONObject) this.f653L).opt(str);
                if (opt != null) {
                    try {
                        return URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(opt.toString(), "UTF-8");
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return null;
            default:
                ArrayList arrayList = (ArrayList) obj;
                i.f("mViews", arrayList);
                RootViewsSpy rootViewsSpy = (RootViewsSpy) this.f653L;
                AutoClosableReentrantLock autoClosableReentrantLock = rootViewsSpy.f9508L;
                autoClosableReentrantLock.a();
                try {
                    q qVar = rootViewsSpy.f9510Q;
                    qVar.addAll(arrayList);
                    s.a(autoClosableReentrantLock, null);
                    return qVar;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s.a(autoClosableReentrantLock, th);
                        throw th2;
                    }
                }
        }
    }
}

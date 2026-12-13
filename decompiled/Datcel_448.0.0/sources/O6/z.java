package O6;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import android.view.KeyEvent;
import io.flutter.view.FlutterCallbackInformation;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5183b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5184c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5186e;

    public /* synthetic */ z(A a2, G g2, long j9, KeyEvent keyEvent, int i9) {
        this.f5182a = i9;
        this.f5183b = a2;
        this.f5184c = g2;
        this.f5185d = j9;
        this.f5186e = keyEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5182a) {
            case 0:
                A a2 = (A) this.f5183b;
                a2.getClass();
                a2.b(false, Long.valueOf(((G) this.f5184c).f5051b), Long.valueOf(this.f5185d), ((KeyEvent) this.f5186e).getEventTime());
                break;
            case 1:
                A a4 = (A) this.f5183b;
                a4.getClass();
                a4.b(false, Long.valueOf(((G) this.f5184c).f5051b), Long.valueOf(this.f5185d), ((KeyEvent) this.f5186e).getEventTime());
                break;
            default:
                p2.b bVar = (p2.b) this.f5183b;
                bVar.getClass();
                String str = (String) ((T6.e) this.f5184c).f6539d.f3946c;
                AssetManager assets = E2.e.f2049a.getAssets();
                if (!((AtomicBoolean) bVar.f14912b).get()) {
                    D0.n nVar = (D0.n) this.f5186e;
                    if (nVar != null) {
                        StringBuilder sb = new StringBuilder("Creating background FlutterEngine instance, with args: ");
                        HashSet hashSet = (HashSet) nVar.f1314b;
                        sb.append(Arrays.toString((String[]) hashSet.toArray(new String[hashSet.size()])));
                        Log.i("FLTFireBGExecutor", sb.toString());
                        Context context = E2.e.f2049a;
                        HashSet hashSet2 = (HashSet) nVar.f1314b;
                        bVar.f14914d = new P6.b(context, (String[]) hashSet2.toArray(new String[hashSet2.size()]));
                    } else {
                        Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance.");
                        bVar.f14914d = new P6.b(E2.e.f2049a, null);
                    }
                    FlutterCallbackInformation lookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f5185d);
                    if (lookupCallbackInformation != null) {
                        Q6.b bVar2 = ((P6.b) bVar.f14914d).f5321c;
                        Z6.r rVar = new Z6.r(bVar2, "plugins.flutter.io/firebase_messaging_background");
                        bVar.f14913c = rVar;
                        rVar.b(bVar);
                        bVar2.c(new s3.k(assets, str, lookupCallbackInformation, 15));
                        break;
                    } else {
                        Log.e("FLTFireBGExecutor", "Failed to find registered callback");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z(p2.b bVar, T6.e eVar, D0.n nVar, long j9) {
        this.f5182a = 2;
        this.f5183b = bVar;
        this.f5184c = eVar;
        this.f5186e = nVar;
        this.f5185d = j9;
    }
}

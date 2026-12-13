package T6;

import O6.z;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6526a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f6527b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f6528c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f6529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f6530e;

    public /* synthetic */ b(e eVar, Context context, Handler handler, z zVar, int i9) {
        this.f6526a = i9;
        this.f6527b = eVar;
        this.f6528c = context;
        this.f6529d = handler;
        this.f6530e = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6526a) {
            case 0:
                e eVar = this.f6527b;
                try {
                    Looper mainLooper = Looper.getMainLooper();
                    (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper)).post(new b(eVar, this.f6528c, this.f6529d, this.f6530e, 1));
                    return;
                } catch (Exception e9) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e9);
                    throw new RuntimeException(e9);
                }
            default:
                this.f6527b.a(this.f6528c.getApplicationContext(), null);
                this.f6529d.post(this.f6530e);
                return;
        }
    }
}

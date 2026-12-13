package t3;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.UUID;
import v6.C1396b;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16272b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f16271a = i9;
        this.f16272b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f16272b;
        switch (this.f16271a) {
            case 0:
                if (((TaskCompletionSource) obj).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    break;
                }
                break;
            case 1:
                UUID uuid = v6.c.f17143B;
                AbstractC1422b.b("c", 5, "断开连接");
                ((v6.c) ((C1396b) obj).f17142c).f17150u.t();
                break;
            case 2:
                ((v6.i) ((C1396b) obj).f17142c).f17182u.t();
                break;
            default:
                AbstractC1422b.b("m", 5, "断开连接");
                ((v6.m) ((C1396b) obj).f17142c).f17209y.t();
                break;
        }
    }
}

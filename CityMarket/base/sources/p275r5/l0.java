package p275r5;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.android.SystemUtils;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f35612a;

    public /* synthetic */ l0(m0 m0Var, byte[] bArr) {
        Objects.requireNonNull(m0Var);
        this.f35612a = m0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            m0 m0Var = this.f35612a;
            synchronized (m0Var.f35616d) {
                try {
                    j0 j0Var = (j0) message.obj;
                    k0 k0Var = (k0) m0Var.f35616d.get(j0Var);
                    if (k0Var != null && k0Var.f35605a.isEmpty()) {
                        if (k0Var.f35607c) {
                            j0 j0Var2 = k0Var.f35609e;
                            m0 m0Var2 = k0Var.f35611g;
                            m0Var2.f35618f.removeMessages(1, j0Var2);
                            m0Var2.f35619g.c(m0Var2.f35617e, k0Var);
                            k0Var.f35607c = false;
                            k0Var.f35606b = 2;
                        }
                        m0Var.f35616d.remove(j0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        m0 m0Var3 = this.f35612a;
        synchronized (m0Var3.f35616d) {
            try {
                j0 j0Var3 = (j0) message.obj;
                k0 k0Var2 = (k0) m0Var3.f35616d.get(j0Var3);
                if (k0Var2 != null && k0Var2.f35606b == 3) {
                    String strValueOf = String.valueOf(j0Var3);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentName = k0Var2.f35610f;
                    if (componentName == null) {
                        componentName = j0Var3.f35602c;
                    }
                    if (componentName == null) {
                        String str = j0Var3.f35601b;
                        C3247p.h(str);
                        componentName = new ComponentName(str, SystemUtils.UNKNOWN);
                    }
                    k0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}

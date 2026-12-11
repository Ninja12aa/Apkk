package H1;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class G extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final H f1846a;

    /* renamed from: b, reason: collision with root package name */
    public Exception f1847b;

    public G(H requests) {
        kotlin.jvm.internal.l.f(requests, "requests");
        this.f1846a = requests;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (!S1.a.b(this)) {
            try {
                if (!S1.a.b(this)) {
                    try {
                        Void[] params = (Void[]) objArr;
                        if (!S1.a.b(this)) {
                            try {
                                if (!S1.a.b(this)) {
                                    try {
                                        kotlin.jvm.internal.l.f(params, "params");
                                        try {
                                            H h6 = this.f1846a;
                                            h6.getClass();
                                            String str = F.j;
                                            return W2.u.g(h6);
                                        } catch (Exception e6) {
                                            this.f1847b = e6;
                                        }
                                    } catch (Throwable th) {
                                        S1.a.a(this, th);
                                    }
                                }
                            } catch (Throwable th2) {
                                S1.a.a(this, th2);
                            }
                        }
                    } catch (Throwable th3) {
                        S1.a.a(this, th3);
                    }
                }
            } catch (Throwable th4) {
                S1.a.a(this, th4);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                List result = (List) obj;
                if (S1.a.b(this)) {
                    return;
                }
                try {
                    if (!S1.a.b(this)) {
                        try {
                            kotlin.jvm.internal.l.f(result, "result");
                            super.onPostExecute(result);
                            Exception exc = this.f1847b;
                            if (exc != null) {
                                String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                                w wVar = w.f1987a;
                            }
                        } catch (Throwable th) {
                            S1.a.a(this, th);
                        }
                    }
                } catch (Throwable th2) {
                    S1.a.a(this, th2);
                }
            } catch (Throwable th3) {
                S1.a.a(this, th3);
            }
        } catch (Throwable th4) {
            S1.a.a(this, th4);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        H h6 = this.f1846a;
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                super.onPreExecute();
                w wVar = w.f1987a;
                if (h6.f1849S == null) {
                    h6.f1849S = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }

    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.f1846a + "}";
        kotlin.jvm.internal.l.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}

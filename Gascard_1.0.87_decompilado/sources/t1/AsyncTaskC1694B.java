package t1;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;
import o4.C1501b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AsyncTaskC1694B extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final C f12885a;

    /* renamed from: b, reason: collision with root package name */
    public Exception f12886b;

    public AsyncTaskC1694B(C c6) {
        this.f12885a = c6;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (!R1.a.b(this)) {
            try {
                Void[] voidArr = (Void[]) objArr;
                if (!R1.a.b(this)) {
                    try {
                        G5.i.f("params", voidArr);
                        try {
                            C c6 = this.f12885a;
                            c6.getClass();
                            String str = C1693A.j;
                            return C1501b.h(c6);
                        } catch (Exception e5) {
                            this.f12886b = e5;
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (!R1.a.b(this)) {
            try {
                List list = (List) obj;
                if (!R1.a.b(this)) {
                    try {
                        G5.i.f("result", list);
                        super.onPostExecute(list);
                        Exception exc = this.f12886b;
                        if (exc != null) {
                            String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                            s sVar = s.f12996a;
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        Handler handler;
        C c6 = this.f12885a;
        if (!R1.a.b(this)) {
            try {
                super.onPreExecute();
                s sVar = s.f12996a;
                if (c6.f12888H == null) {
                    if (Thread.currentThread() instanceof HandlerThread) {
                        handler = new Handler();
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    c6.f12888H = handler;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.f12885a + "}";
        G5.i.e("StringBuilder()\n        …(\"}\")\n        .toString()", str);
        return str;
    }
}

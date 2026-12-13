package q2;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;
import p7.C1073K;

/* renamed from: q2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AsyncTaskC1155A extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final B f15435a;

    /* renamed from: b, reason: collision with root package name */
    public Exception f15436b;

    public AsyncTaskC1155A(B requests) {
        kotlin.jvm.internal.k.f(requests, "requests");
        this.f15435a = requests;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (!O2.a.b(this)) {
            try {
                Void[] params = (Void[]) objArr;
                if (!O2.a.b(this)) {
                    try {
                        kotlin.jvm.internal.k.f(params, "params");
                        try {
                            B b9 = this.f15435a;
                            b9.getClass();
                            String str = z.f15587j;
                            return C1073K.m(b9);
                        } catch (Exception e9) {
                            this.f15436b = e9;
                        }
                    } catch (Throwable th) {
                        O2.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, this);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            List result = (List) obj;
            if (O2.a.b(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.k.f(result, "result");
                super.onPostExecute(result);
                Exception exc = this.f15436b;
                if (exc != null) {
                    String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    s sVar = s.f15565a;
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        B b9 = this.f15435a;
        if (O2.a.b(this)) {
            return;
        }
        try {
            super.onPreExecute();
            s sVar = s.f15565a;
            if (b9.f15438a == null) {
                b9.f15438a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.f15435a + "}";
        kotlin.jvm.internal.k.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}

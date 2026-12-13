package J2;

import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.AsyncTaskC1155A;
import q2.C1156a;

/* loaded from: classes.dex */
public final class V extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f3522a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f3523b;

    /* renamed from: c, reason: collision with root package name */
    public Exception[] f3524c = new Exception[0];

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f3525d;

    public V(Y y8, String str, Bundle bundle) {
        this.f3525d = y8;
        this.f3522a = str;
        this.f3523b = bundle;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [J2.U] */
    public final String[] a(Void... p02) {
        if (!O2.a.b(this)) {
            try {
                kotlin.jvm.internal.k.f(p02, "p0");
                String[] stringArray = this.f3523b.getStringArray("media");
                if (stringArray != null) {
                    final String[] strArr = new String[stringArray.length];
                    this.f3524c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    Date date = C1156a.f15477y;
                    C1156a o8 = E2.e.o();
                    try {
                        int length = stringArray.length;
                        for (final int i9 = 0; i9 < length; i9++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((AsyncTaskC1155A) it.next()).cancel(true);
                                }
                            } else {
                                Uri uri = Uri.parse(stringArray[i9]);
                                if (N.D(uri)) {
                                    strArr[i9] = uri.toString();
                                    countDownLatch.countDown();
                                } else {
                                    ?? r9 = new q2.w() { // from class: J2.U
                                        @Override // q2.w
                                        public final void a(q2.C c3) {
                                            q2.p pVar;
                                            String str;
                                            int i10 = i9;
                                            String[] strArr2 = strArr;
                                            V this$0 = this;
                                            kotlin.jvm.internal.k.f(this$0, "this$0");
                                            CountDownLatch countDownLatch2 = countDownLatch;
                                            try {
                                                pVar = c3.f15445c;
                                                str = "Error staging photo.";
                                            } catch (Exception e9) {
                                                this$0.f3524c[i10] = e9;
                                            }
                                            if (pVar != null) {
                                                String a2 = pVar.a();
                                                if (a2 != null) {
                                                    str = a2;
                                                }
                                                throw new q2.n(c3, str);
                                            }
                                            JSONObject jSONObject = c3.f15444b;
                                            if (jSONObject == null) {
                                                throw new q2.m("Error staging photo.");
                                            }
                                            String optString = jSONObject.optString("uri");
                                            if (optString == null) {
                                                throw new q2.m("Error staging photo.");
                                            }
                                            strArr2[i10] = optString;
                                            countDownLatch2.countDown();
                                        }
                                    };
                                    kotlin.jvm.internal.k.e(uri, "uri");
                                    concurrentLinkedQueue.add(D2.e.s(o8, uri, r9).d());
                                }
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((AsyncTaskC1155A) it2.next()).cancel(true);
                        }
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.f3523b;
        Y y8 = this.f3525d;
        if (O2.a.b(this)) {
            return;
        }
        try {
            ProgressDialog progressDialog = y8.f3532e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            for (Exception exc : this.f3524c) {
                if (exc != null) {
                    y8.e(exc);
                    return;
                }
            }
            if (strArr == null) {
                y8.e(new q2.m("Failed to stage photos for web dialog"));
                return;
            }
            List y9 = y7.f.y(strArr);
            if (y9.contains(null)) {
                y8.e(new q2.m("Failed to stage photos for web dialog"));
                return;
            }
            N.I(bundle, new JSONArray((Collection) y9));
            y8.f3528a = N.a(N.p(), q2.s.d() + "/dialog/" + this.f3522a, bundle).toString();
            ImageView imageView = y8.f3533f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            y8.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            return a((Void[]) objArr);
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            b((String[]) obj);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}

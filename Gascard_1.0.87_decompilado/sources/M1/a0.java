package M1;

import O2.K7;
import O2.O5;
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
import t1.AsyncTaskC1694B;
import t1.C1696b;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a0 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f2042a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f2043b;

    /* renamed from: c, reason: collision with root package name */
    public Exception[] f2044c = new Exception[0];

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f2045d;

    public a0(d0 d0Var, String str, Bundle bundle) {
        this.f2045d = d0Var;
        this.f2042a = str;
        this.f2043b = bundle;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [M1.Z] */
    public final String[] a(Void... voidArr) {
        if (!R1.a.b(this)) {
            try {
                G5.i.f("p0", voidArr);
                String[] stringArray = this.f2043b.getStringArray("media");
                if (stringArray != null) {
                    final String[] strArr = new String[stringArray.length];
                    this.f2044c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    Date date = C1696b.f12919e0;
                    C1696b b6 = K7.b();
                    try {
                        int length = stringArray.length;
                        for (final int i6 = 0; i6 < length; i6++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((AsyncTaskC1694B) it.next()).cancel(true);
                                }
                            } else {
                                Uri parse = Uri.parse(stringArray[i6]);
                                if (T.z(parse)) {
                                    strArr[i6] = parse.toString();
                                    countDownLatch.countDown();
                                } else {
                                    ?? r9 = new t1.w() { // from class: M1.Z
                                        @Override // t1.w
                                        public final void a(t1.D d6) {
                                            t1.r rVar;
                                            String str;
                                            String[] strArr2 = strArr;
                                            int i7 = i6;
                                            try {
                                                rVar = d6.f12895c;
                                                str = "Error staging photo.";
                                            } catch (Exception e5) {
                                                this.f2044c[i7] = e5;
                                            }
                                            if (rVar != null) {
                                                String a6 = rVar.a();
                                                if (a6 != null) {
                                                    str = a6;
                                                }
                                                throw new t1.o(d6, str);
                                            }
                                            JSONObject jSONObject = d6.f12894b;
                                            if (jSONObject != null) {
                                                String optString = jSONObject.optString("uri");
                                                if (optString != null) {
                                                    strArr2[i7] = optString;
                                                    countDownLatch.countDown();
                                                    return;
                                                }
                                                throw new t1.n("Error staging photo.");
                                            }
                                            throw new t1.n("Error staging photo.");
                                        }
                                    };
                                    G5.i.e("uri", parse);
                                    concurrentLinkedQueue.add(O5.a(b6, parse, r9).d());
                                }
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((AsyncTaskC1694B) it2.next()).cancel(true);
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.f2043b;
        d0 d0Var = this.f2045d;
        if (R1.a.b(this)) {
            return;
        }
        try {
            ProgressDialog progressDialog = d0Var.f2064X;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            for (Exception exc : this.f2044c) {
                if (exc != null) {
                    d0Var.e(exc);
                    return;
                }
            }
            if (strArr == null) {
                d0Var.e(new t1.n("Failed to stage photos for web dialog"));
                return;
            }
            List a6 = AbstractC1728g.a(strArr);
            if (a6.contains(null)) {
                d0Var.e(new t1.n("Failed to stage photos for web dialog"));
                return;
            }
            T.F(bundle, new JSONArray((Collection) a6));
            d0Var.f2060H = T.a(AbstractC0138j.d(), t1.s.d() + "/dialog/" + this.f2042a, bundle).toString();
            ImageView imageView = d0Var.f2065Y;
            if (imageView != null) {
                d0Var.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                return;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            return a((Void[]) objArr);
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            b((String[]) obj);
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}

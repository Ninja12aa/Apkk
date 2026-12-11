package N1;

import H1.C0144a;
import X2.AbstractC0315r3;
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

/* loaded from: classes.dex */
public final class S extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f2609a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f2610b;

    /* renamed from: c, reason: collision with root package name */
    public Exception[] f2611c = new Exception[0];

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f2612d;

    public S(V v3, String str, Bundle bundle) {
        this.f2612d = v3;
        this.f2609a = str;
        this.f2610b = bundle;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [N1.Q] */
    public final String[] a(Void... p0) {
        if (!S1.a.b(this)) {
            try {
                if (!S1.a.b(this)) {
                    try {
                        kotlin.jvm.internal.l.f(p0, "p0");
                        String[] stringArray = this.f2610b.getStringArray("media");
                        if (stringArray != null) {
                            final String[] strArr = new String[stringArray.length];
                            this.f2611c = new Exception[stringArray.length];
                            final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                            Date date = C0144a.f1892d0;
                            C0144a b2 = X2.H.b();
                            try {
                                int length = stringArray.length;
                                for (final int i5 = 0; i5 < length; i5++) {
                                    if (isCancelled()) {
                                        Iterator it = concurrentLinkedQueue.iterator();
                                        while (it.hasNext()) {
                                            ((H1.G) it.next()).cancel(true);
                                        }
                                    } else {
                                        Uri uri = Uri.parse(stringArray[i5]);
                                        if (K.z(uri)) {
                                            strArr[i5] = uri.toString();
                                            countDownLatch.countDown();
                                        } else {
                                            ?? r9 = new H1.A() { // from class: N1.Q
                                                @Override // H1.A
                                                public final void a(H1.I i6) {
                                                    H1.t tVar;
                                                    String str;
                                                    int i7 = i5;
                                                    String[] strArr2 = strArr;
                                                    S this$0 = this;
                                                    kotlin.jvm.internal.l.f(this$0, "this$0");
                                                    CountDownLatch countDownLatch2 = countDownLatch;
                                                    try {
                                                        tVar = i6.f1856c;
                                                        str = "Error staging photo.";
                                                    } catch (Exception e6) {
                                                        this$0.f2611c[i7] = e6;
                                                    }
                                                    if (tVar != null) {
                                                        String a3 = tVar.a();
                                                        if (a3 != null) {
                                                            str = a3;
                                                        }
                                                        throw new H1.r(i6, str);
                                                    }
                                                    JSONObject jSONObject = i6.f1855b;
                                                    if (jSONObject == null) {
                                                        throw new H1.q("Error staging photo.");
                                                    }
                                                    String optString = jSONObject.optString("uri");
                                                    if (optString == null) {
                                                        throw new H1.q("Error staging photo.");
                                                    }
                                                    strArr2[i7] = optString;
                                                    countDownLatch2.countDown();
                                                }
                                            };
                                            kotlin.jvm.internal.l.e(uri, "uri");
                                            concurrentLinkedQueue.add(AbstractC0315r3.a(b2, uri, r9).d());
                                        }
                                    }
                                }
                                countDownLatch.await();
                                return strArr;
                            } catch (Exception unused) {
                                Iterator it2 = concurrentLinkedQueue.iterator();
                                while (it2.hasNext()) {
                                    ((H1.G) it2.next()).cancel(true);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        S1.a.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                S1.a.a(this, th2);
                return null;
            }
        }
        return null;
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.f2610b;
        V v3 = this.f2612d;
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                ProgressDialog progressDialog = v3.f2619W;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                for (Exception exc : this.f2611c) {
                    if (exc != null) {
                        v3.e(exc);
                        return;
                    }
                }
                if (strArr == null) {
                    v3.e(new H1.q("Failed to stage photos for web dialog"));
                    return;
                }
                List b2 = G4.j.b(strArr);
                if (b2.contains(null)) {
                    v3.e(new H1.q("Failed to stage photos for web dialog"));
                    return;
                }
                K.E(bundle, new JSONArray((Collection) b2));
                v3.f2615S = K.a(AbstractC0166g.e(), H1.w.d() + "/dialog/" + this.f2609a, bundle).toString();
                ImageView imageView = v3.f2620X;
                if (imageView == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                v3.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
            } catch (Throwable th) {
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (!S1.a.b(this)) {
            try {
                if (!S1.a.b(this)) {
                    try {
                        return a((Void[]) objArr);
                    } catch (Throwable th) {
                        S1.a.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                S1.a.a(this, th2);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                b((String[]) obj);
            } catch (Throwable th) {
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }
}

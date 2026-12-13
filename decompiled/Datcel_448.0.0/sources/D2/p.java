package D2;

import O6.B;
import X4.AbstractC0315o;
import X4.K;
import Y4.C0341t;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.CancellationSignal;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import androidx.lifecycle.C;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.p002firebaseauthapi.zzait;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o5.s;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import r2.AbstractC1192f;
import s0.C1227b;
import v0.C1370m;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class p implements C {

    /* renamed from: d, reason: collision with root package name */
    public static p f1422d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1423a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1424b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1425c;

    public static String f(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    public static p j(Object obj) {
        return new p(obj, false, 10);
    }

    public static p k(Serializable serializable) {
        return new p(serializable, true, 10);
    }

    public static K l(Intent intent) {
        Parcelable.Creator<zzait> creator = zzait.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST");
        return K.k(((zzait) (byteArrayExtra == null ? null : AbstractC1192f.c(byteArrayExtra, creator))).zzc(true));
    }

    public static void m(Context context) {
        p pVar = f1422d;
        pVar.f1424b = false;
        if (((BroadcastReceiver) pVar.f1425c) != null) {
            C1227b.a(context).d((BroadcastReceiver) f1422d.f1425c);
        }
        f1422d.f1425c = null;
    }

    public void a(int i9) {
        AbstractC1506a.i(!this.f1424b);
        ((SparseBooleanArray) this.f1425c).append(i9, true);
    }

    public com.google.firebase.storage.k b() {
        com.google.firebase.storage.k kVar = new com.google.firebase.storage.k();
        kVar.f11032a = null;
        kVar.f11033b = null;
        kVar.f11034c = null;
        kVar.f11035d = j(StringUtils.EMPTY);
        kVar.f11036e = null;
        kVar.f11037f = null;
        kVar.f11038g = null;
        kVar.f11040i = null;
        kVar.f11041j = j(StringUtils.EMPTY);
        kVar.f11042k = j(StringUtils.EMPTY);
        kVar.l = j(StringUtils.EMPTY);
        kVar.m = j(StringUtils.EMPTY);
        kVar.f11043n = j(Collections.EMPTY_MAP);
        com.google.firebase.storage.k kVar2 = (com.google.firebase.storage.k) this.f1425c;
        D.g(kVar2);
        kVar.f11032a = kVar2.f11032a;
        kVar.f11033b = kVar2.f11033b;
        kVar.f11035d = kVar2.f11035d;
        kVar.f11041j = kVar2.f11041j;
        kVar.f11042k = kVar2.f11042k;
        kVar.l = kVar2.l;
        kVar.m = kVar2.m;
        kVar.f11043n = kVar2.f11043n;
        if (this.f1424b) {
            kVar.f11040i = kVar2.f11040i;
            kVar.f11039h = kVar2.f11039h;
            kVar.f11038g = kVar2.f11038g;
            kVar.f11037f = kVar2.f11037f;
            kVar.f11036e = kVar2.f11036e;
            kVar.f11034c = kVar2.f11034c;
        }
        return kVar;
    }

    public C1370m c() {
        AbstractC1506a.i(!this.f1424b);
        this.f1424b = true;
        return new C1370m((SparseBooleanArray) this.f1425c);
    }

    public void d() {
        synchronized (this) {
            try {
                if (this.f1424b) {
                    return;
                }
                this.f1424b = true;
                CancellationSignal cancellationSignal = (CancellationSignal) this.f1425c;
                if (cancellationSignal != null) {
                    try {
                        cancellationSignal.cancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean e() {
        return this.f1424b;
    }

    public boolean g(int i9, CharSequence charSequence) {
        if (charSequence == null || i9 < 0 || charSequence.length() - i9 < 0) {
            throw new IllegalArgumentException();
        }
        if (((S.f) this.f1425c) == null) {
            return e();
        }
        char c3 = 2;
        for (int i10 = 0; i10 < i9 && c3 == 2; i10++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i10));
            p pVar = S.g.f5868a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            break;
                        default:
                            c3 = 2;
                            break;
                    }
                }
                c3 = 0;
            }
            c3 = 1;
        }
        if (c3 == 0) {
            return true;
        }
        if (c3 != 1) {
            return e();
        }
        return false;
    }

    public void h(boolean z8) {
        if (this.f1424b) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f1424b = true;
        B b9 = (B) this.f1425c;
        int i9 = b9.f5046b - 1;
        b9.f5046b = i9;
        boolean z9 = z8 | b9.f5047c;
        b9.f5047c = z9;
        if (i9 != 0 || z9) {
            return;
        }
        ((p2.b) b9.f5049e).y((KeyEvent) b9.f5048d);
    }

    public void i(String str, String str2) {
        com.google.firebase.storage.k kVar = (com.google.firebase.storage.k) this.f1425c;
        if (!kVar.f11043n.f1424b) {
            kVar.f11043n = k(new HashMap());
        }
        ((Map) kVar.f11043n.f1425c).put(str, str2);
    }

    @Override // androidx.lifecycle.C
    public void n(Object obj) {
        this.f1424b = true;
        Y6.f fVar = (Y6.f) this.f1425c;
        fVar.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) fVar.f8065b;
        signInHubActivity.setResult(signInHubActivity.f9968N, signInHubActivity.f9969O);
        signInHubActivity.finish();
    }

    public boolean o(Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        if (this.f1424b) {
            return false;
        }
        C0341t c0341t = new C0341t(this, activity, taskCompletionSource, firebaseAuth, abstractC0315o);
        this.f1425c = c0341t;
        C1227b.a(activity).b(c0341t, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
        this.f1424b = true;
        return true;
    }

    public String toString() {
        switch (this.f1423a) {
            case 0:
                String str = this.f1424b ? "Applink" : "Unclassified";
                String str2 = (String) this.f1425c;
                if (str2 == null) {
                    return str;
                }
                return str + '(' + str2 + ')';
            case 12:
                return ((Y6.f) this.f1425c).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p(Object obj, boolean z8, int i9) {
        this.f1423a = i9;
        this.f1425c = obj;
        this.f1424b = z8;
    }

    public p() {
        this.f1423a = 13;
        this.f1425c = new SparseBooleanArray();
    }

    public p(boolean z8, s sVar) {
        this.f1423a = 8;
        this.f1424b = z8;
        this.f1425c = sVar;
    }

    public p(S.f fVar, boolean z8) {
        this.f1423a = 3;
        this.f1423a = 3;
        this.f1425c = fVar;
        this.f1424b = z8;
    }

    public p(B b9) {
        this.f1423a = 1;
        this.f1425c = b9;
        this.f1424b = false;
    }

    public p(s3.d dVar, Y6.f fVar) {
        this.f1423a = 12;
        this.f1424b = false;
        this.f1425c = fVar;
    }

    public p(JSONObject jSONObject, com.google.firebase.storage.n nVar) {
        this.f1423a = 9;
        com.google.firebase.storage.k kVar = new com.google.firebase.storage.k();
        this.f1425c = kVar;
        kVar.f11034c = jSONObject.optString("generation");
        kVar.f11032a = jSONObject.optString("name");
        kVar.f11033b = jSONObject.optString("bucket");
        kVar.f11036e = jSONObject.optString("metageneration");
        kVar.f11037f = jSONObject.optString("timeCreated");
        kVar.f11038g = jSONObject.optString("updated");
        kVar.f11039h = jSONObject.optLong("size");
        kVar.f11040i = jSONObject.optString("md5Hash");
        if (jSONObject.has(ExternalParsersConfigReaderMetKeys.METADATA_TAG) && !jSONObject.isNull(ExternalParsersConfigReaderMetKeys.METADATA_TAG)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(ExternalParsersConfigReaderMetKeys.METADATA_TAG);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                i(next, jSONObject2.getString(next));
            }
        }
        String f9 = f("contentType", jSONObject);
        if (f9 != null) {
            ((com.google.firebase.storage.k) this.f1425c).f11035d = k(f9);
        }
        String f10 = f("cacheControl", jSONObject);
        if (f10 != null) {
            ((com.google.firebase.storage.k) this.f1425c).f11041j = k(f10);
        }
        String f11 = f("contentDisposition", jSONObject);
        if (f11 != null) {
            ((com.google.firebase.storage.k) this.f1425c).f11042k = k(f11);
        }
        String f12 = f("contentEncoding", jSONObject);
        if (f12 != null) {
            ((com.google.firebase.storage.k) this.f1425c).l = k(f12);
        }
        String f13 = f("contentLanguage", jSONObject);
        if (f13 != null) {
            ((com.google.firebase.storage.k) this.f1425c).m = k(f13);
        }
        this.f1424b = true;
        ((com.google.firebase.storage.k) this.f1425c).getClass();
    }
}

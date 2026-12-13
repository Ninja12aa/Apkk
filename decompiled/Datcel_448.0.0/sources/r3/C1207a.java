package r3;

import a1.C0355g;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.C;
import com.google.android.gms.common.api.internal.C0561u;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.x;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import q.C1124m;
import s3.h;
import s3.j;
import u3.C1287f;
import x3.C1439a;

/* renamed from: r3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1207a extends l {

    /* renamed from: a, reason: collision with root package name */
    public static final C1124m f15720a = new C1124m();

    /* renamed from: b, reason: collision with root package name */
    public static int f15721b = 1;

    public final Intent c() {
        Context applicationContext = getApplicationContext();
        int e9 = e();
        int i9 = e9 - 1;
        if (e9 == 0) {
            throw null;
        }
        if (i9 == 2) {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) getApiOptions();
            j.f16017a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = j.a(applicationContext, googleSignInOptions);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        if (i9 == 3) {
            return j.a(applicationContext, (GoogleSignInOptions) getApiOptions());
        }
        GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) getApiOptions();
        j.f16017a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a4 = j.a(applicationContext, googleSignInOptions2);
        a4.setAction("com.google.android.gms.auth.NO_IMPL");
        return a4;
    }

    public final Task d() {
        BasePendingResult doWrite;
        o asGoogleApiClient = asGoogleApiClient();
        Context applicationContext = getApplicationContext();
        int i9 = 1;
        boolean z8 = e() == 3;
        j.f16017a.a("Revoking access", new Object[0]);
        String e9 = s3.b.a(applicationContext).e("refreshToken");
        j.b(applicationContext);
        if (!z8) {
            doWrite = ((C) asGoogleApiClient).f9999b.doWrite((l) new h(asGoogleApiClient, i9));
        } else if (e9 == null) {
            C1439a c1439a = s3.c.f15998c;
            Status status = new Status(4, null, null, null);
            D.a("Status code must not be SUCCESS", !status.h());
            doWrite = new x(status);
            doWrite.setResult(status);
        } else {
            s3.c cVar = new s3.c(e9);
            new Thread(cVar).start();
            doWrite = cVar.f16000b;
        }
        C0355g c0355g = new C0355g(5);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        doWrite.addStatusListener(new y(doWrite, taskCompletionSource, c0355g));
        return taskCompletionSource.getTask();
    }

    public final synchronized int e() {
        int i9;
        try {
            i9 = f15721b;
            if (i9 == 1) {
                Context applicationContext = getApplicationContext();
                C1287f c1287f = C1287f.f16542d;
                int c3 = c1287f.c(applicationContext, 12451000);
                if (c3 == 0) {
                    i9 = 4;
                    f15721b = 4;
                } else if (c1287f.a(c3, applicationContext, null) != null || F3.a.a(applicationContext) == 0) {
                    i9 = 2;
                    f15721b = 2;
                } else {
                    i9 = 3;
                    f15721b = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i9;
    }

    public final Task signOut() {
        BasePendingResult doWrite;
        o asGoogleApiClient = asGoogleApiClient();
        Context applicationContext = getApplicationContext();
        boolean z8 = e() == 3;
        j.f16017a.a("Signing out", new Object[0]);
        j.b(applicationContext);
        if (z8) {
            Status status = Status.f9974e;
            doWrite = new C0561u(asGoogleApiClient, 0);
            doWrite.setResult(status);
        } else {
            doWrite = ((C) asGoogleApiClient).f9999b.doWrite((l) new h(asGoogleApiClient, 0));
        }
        C0355g c0355g = new C0355g(5);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        doWrite.addStatusListener(new y(doWrite, taskCompletionSource, c0355g));
        return taskCompletionSource.getTask();
    }
}

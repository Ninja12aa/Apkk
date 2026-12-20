package com.usdk.android;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.net.SocketTimeoutException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.usdk.android.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC2668o extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Exception f26249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f26250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2670q.c f26251e;

    public AsyncTaskC2668o(l0 l0Var, C2670q.c cVar) {
        this.f26250d = l0Var;
        this.f26251e = cVar;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) throws Throwable {
        String str;
        String str2;
        l0 l0Var = this.f26250d;
        try {
            String strB = l0Var.b();
            Log.d("com.usdk.android.K", "Sending CReq to ACS");
            J j10 = new J();
            String str3 = l0Var.f26239q;
            HashMap map = new HashMap();
            map.put("Content-Type", "application/jose; charset=UTF-8");
            J.a aVarB = j10.b(strB, str3, map, false);
            this.f26247a = new String(aVarB.f26066b, UsdkThreeDS2ServiceImpl.f26111h);
            String str4 = aVarB.f26067c;
            this.f26248b = str4;
            if (TextUtils.isEmpty(str4)) {
                str = "Received empty 'Content-Type' header from ACS";
            } else {
                str = "Received 'Content-Type' header from ACS: " + this.f26248b;
            }
            Log.d("com.usdk.android.K", str);
            if (TextUtils.isEmpty(this.f26247a)) {
                str2 = "Received empty response from ACS";
            } else {
                str2 = "Received response from ACS: " + this.f26247a;
            }
            Log.d("com.usdk.android.K", str2);
            return null;
        } catch (Exception e10) {
            Log.e("com.usdk.android.K", "Error during sending CReq: ", e10);
            this.f26249c = e10;
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Void r10) {
        Void r11 = r10;
        Exception exc = this.f26249c;
        C2670q.c cVar = this.f26251e;
        if (exc == null) {
            cVar.c(this.f26247a, this.f26248b);
        } else if (exc instanceof SocketTimeoutException) {
            cVar.a(exc);
        } else {
            cVar.b(exc);
        }
        super.onPostExecute(r11);
    }
}

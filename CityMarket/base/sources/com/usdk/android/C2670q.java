package com.usdk.android;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: renamed from: com.usdk.android.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2670q {

    /* JADX INFO: renamed from: com.usdk.android.q$a */
    public class a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s0 f26298a;

        public a(s0 s0Var) {
            this.f26298a = s0Var;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) throws Throwable {
            String str;
            s0 s0Var = this.f26298a;
            try {
                s0Var.getClass();
                String json = a0.f26128b.toJson(s0Var);
                Log.d("com.usdk.android.K", "Sending Erro to ACS");
                J j10 = new J();
                String str2 = s0Var.f26317k;
                HashMap map = new HashMap();
                map.put("Content-Type", "application/JSON; charset=UTF-8");
                J.a aVarB = j10.b(json, str2, map, false);
                String str3 = new String(aVarB.f26066b, UsdkThreeDS2ServiceImpl.f26111h);
                String str4 = aVarB.f26067c;
                if (TextUtils.isEmpty(str4)) {
                    str = "Received empty 'Content-Type' header from ACS";
                } else {
                    str = "Received 'Content-Type' header from ACS: " + str4;
                }
                Log.d("com.usdk.android.K", str);
                Log.d("com.usdk.android.K", TextUtils.isEmpty(str3) ? "Received empty response from ACS" : "Received response from ACS: ".concat(str3));
                return null;
            } catch (Exception e10) {
                Log.e("com.usdk.android.K", "Error during sending Erro: ", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.q$b */
    public interface b {
        void a(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.usdk.android.q$c */
    public interface c {
        void a(Exception exc);

        void b(Exception exc);

        void c(String str, String str2);
    }

    public static void a(l0 l0Var, C2661h.b bVar) {
        new AsyncTaskC2668o(l0Var, bVar).execute(new Void[0]);
    }

    public static void b(s0 s0Var) {
        new a(s0Var).execute(new Void[0]);
    }
}

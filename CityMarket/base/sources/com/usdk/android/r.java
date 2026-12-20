package com.usdk.android;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class r extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f26300a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2670q.b f26302c;

    public r(String str, C2670q.b bVar) {
        this.f26301b = str;
        this.f26302c = bVar;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) throws Throwable {
        try {
            J.a aVarA = new J().a(this.f26301b);
            if (!aVarA.f26065a) {
                return null;
            }
            byte[] bArr = aVarA.f26066b;
            this.f26300a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            return null;
        } catch (Exception e10) {
            Log.d("com.usdk.android.K", "Getting image failed: ", e10);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Void r10) {
        this.f26302c.a(this.f26300a);
        super.onPostExecute(r10);
    }
}

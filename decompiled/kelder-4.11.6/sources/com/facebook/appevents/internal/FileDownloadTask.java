package com.facebook.appevents.internal;

import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FileDownloadTask extends AsyncTask<String, Void, Boolean> {
    private final File destFile;
    private final Callback onSuccess;
    private final String uriStr;

    public interface Callback {
        void onComplete(File file);
    }

    public FileDownloadTask(String uriStr, File destFile, Callback onSuccess) {
        l.f(uriStr, "uriStr");
        l.f(destFile, "destFile");
        l.f(onSuccess, "onSuccess");
        this.uriStr = uriStr;
        this.destFile = destFile;
        this.onSuccess = onSuccess;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] strArr) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            if (S1.a.b(this)) {
                return null;
            }
            try {
                return doInBackground2(strArr);
            } catch (Throwable th) {
                S1.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean bool) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                onPostExecute(bool.booleanValue());
            } catch (Throwable th) {
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Boolean doInBackground2(String... args) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            if (S1.a.b(this)) {
                return null;
            }
            try {
                l.f(args, "args");
                try {
                    URL url = new URL(this.uriStr);
                    int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.destFile));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            } catch (Throwable th) {
                S1.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
            return null;
        }
    }

    public void onPostExecute(boolean z2) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (!S1.a.b(this) && z2) {
                try {
                    this.onSuccess.onComplete(this.destFile);
                } catch (Throwable th) {
                    S1.a.a(this, th);
                }
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }
}

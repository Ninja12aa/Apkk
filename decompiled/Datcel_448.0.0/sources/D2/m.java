package D2;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;

/* loaded from: classes.dex */
public final class m extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f1411a;

    /* renamed from: b, reason: collision with root package name */
    public final File f1412b;

    /* renamed from: c, reason: collision with root package name */
    public final l f1413c;

    public m(String uriStr, File file, l lVar) {
        kotlin.jvm.internal.k.f(uriStr, "uriStr");
        this.f1411a = uriStr;
        this.f1412b = file;
        this.f1413c = lVar;
    }

    public final Boolean a(String... args) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(args, "args");
            try {
                URL url = new URL(this.f1411a);
                int contentLength = url.openConnection().getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f1412b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            return a((String[]) objArr);
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            if (!O2.a.b(this) && booleanValue) {
                try {
                    this.f1413c.d(this.f1412b);
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }
}

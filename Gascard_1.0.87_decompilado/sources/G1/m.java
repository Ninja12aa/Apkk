package G1;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f1076a;

    /* renamed from: b, reason: collision with root package name */
    public final File f1077b;

    /* renamed from: c, reason: collision with root package name */
    public final l f1078c;

    public m(String str, File file, l lVar) {
        G5.i.f("uriStr", str);
        this.f1076a = str;
        this.f1077b = file;
        this.f1078c = lVar;
    }

    public final Boolean a(String... strArr) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            G5.i.f("args", strArr);
            try {
                URL url = new URL(this.f1076a);
                int contentLength = url.openConnection().getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f1077b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            return a((String[]) objArr);
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (!R1.a.b(this)) {
            try {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (!R1.a.b(this) && booleanValue) {
                    try {
                        this.f1078c.f(this.f1077b);
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }
}

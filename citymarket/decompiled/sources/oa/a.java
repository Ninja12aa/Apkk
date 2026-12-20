package oa;

import android.os.Environment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import na.g;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f32186a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f32187b = false;

    /* renamed from: c, reason: collision with root package name */
    private File f32188c;

    public a() {
        a();
        this.f32188c = Environment.getExternalStorageDirectory();
    }

    private void a() {
        String externalStorageState = Environment.getExternalStorageState();
        externalStorageState.hashCode();
        if (externalStorageState.equals("mounted")) {
            this.f32187b = true;
            this.f32186a = true;
        } else if (externalStorageState.equals("mounted_ro")) {
            this.f32186a = true;
            this.f32187b = false;
        } else {
            this.f32187b = false;
            this.f32186a = false;
        }
    }

    public void b(String str) {
        this.f32188c = new File(str);
    }

    public void c(String str, byte[] bArr) {
        FileOutputStream fileOutputStream;
        if (!this.f32186a || !this.f32187b) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                if (!this.f32188c.mkdirs()) {
                    if (this.f32188c.isDirectory()) {
                    }
                    g.j(getClass(), fileOutputStream2);
                    return;
                }
                fileOutputStream.write(bArr);
                fileOutputStream2 = fileOutputStream;
                g.j(getClass(), fileOutputStream2);
                return;
            } catch (Throwable th) {
                fileOutputStream2 = fileOutputStream;
                th = th;
                g.j(getClass(), fileOutputStream2);
                throw th;
            }
            fileOutputStream = new FileOutputStream(new File(this.f32188c, str));
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String d(String str) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        String str2 = null;
        FileInputStream fileInputStream2 = null;
        if (this.f32187b) {
            try {
                fileInputStream = new FileInputStream(new File(this.f32188c, str));
            } catch (Throwable th) {
                th = th;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                for (int read = fileInputStream.read(bArr, 0, 1024); read != -1; read = fileInputStream.read(bArr, 0, 1024)) {
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                str2 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                g.j(getClass(), fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                g.j(getClass(), fileInputStream2);
                throw th;
            }
        }
        return str2;
    }
}

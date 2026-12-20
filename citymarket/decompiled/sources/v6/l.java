package v6;

import h2.w0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

/* loaded from: classes.dex */
public class l extends k6.d {

    /* renamed from: a, reason: collision with root package name */
    private File f34743a;

    /* renamed from: b, reason: collision with root package name */
    private int f34744b;

    /* renamed from: c, reason: collision with root package name */
    private String f34745c;

    public l(String str) {
        this(str, null, false);
    }

    public static String b(String str) {
        String str2;
        StringBuilder sb2;
        if (str == null || str.length() <= 0) {
            return str;
        }
        if (str.startsWith("file://")) {
            return str.substring(7);
        }
        if (str.startsWith("gxblobdata://")) {
            str2 = w0.u().s();
            str = str.substring(13);
            sb2 = new StringBuilder();
        } else {
            str2 = File.separator;
            if (str.contains(str2)) {
                return str;
            }
            sb2 = new StringBuilder();
            sb2.append(b2.a.f5233a.s());
        }
        sb2.append(str2);
        sb2.append(str);
        return sb2.toString();
    }

    private void e() {
        this.f34744b = 0;
        this.f34745c = "";
    }

    private void f() {
        this.f34744b = -1;
        this.f34745c = "Unknown error";
    }

    private boolean g() {
        if (this.f34743a != null) {
            return true;
        }
        this.f34744b = 1;
        this.f34745c = "Invalid File instance";
        return false;
    }

    @Override // k6.d
    public String a(String str) {
        if (g()) {
            e();
            File file = this.f34743a;
            if (file != null && file.isFile() && this.f34743a.exists()) {
                try {
                    return str.equals("") ? FileUtils.readFileToString(this.f34743a, "UTF8") : FileUtils.readFileToString(this.f34743a, h2.g.x1(str));
                } catch (IOException e10) {
                    f();
                    e10.printStackTrace();
                }
            } else {
                this.f34744b = 2;
                this.f34745c = "File does not exist";
            }
        }
        return "";
    }

    public Boolean c(String str) {
        Boolean bool = Boolean.FALSE;
        try {
            return d(c.a(str.getBytes()));
        } catch (Exception e10) {
            f();
            e10.printStackTrace();
            return bool;
        }
    }

    public Boolean d(byte[] bArr) {
        if (this.f34743a == null) {
            return Boolean.FALSE;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f34743a));
            bufferedOutputStream.write(bArr, 0, bArr.length);
            bufferedOutputStream.close();
            return Boolean.TRUE;
        } catch (IOException e10) {
            throw new RuntimeException("Error reading " + this.f34743a.getName() + " : " + e10.getMessage());
        }
    }

    public String h() {
        return new String(c.b(i()));
    }

    public byte[] i() {
        byte[] bArr = new byte[0];
        File file = this.f34743a;
        if (file == null || !file.isFile()) {
            return bArr;
        }
        try {
            return h2.g.M1(new BufferedInputStream(new FileInputStream(this.f34743a)));
        } catch (IOException e10) {
            throw new RuntimeException("Error reading " + this.f34743a.getName() + " : " + e10.getMessage());
        }
    }

    public l(String str, n6.l lVar, boolean z10) {
        this.f34743a = new File(b(str));
    }
}

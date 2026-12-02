package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.ProfileInstaller;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f3881a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f3882b;

    /* renamed from: c, reason: collision with root package name */
    private final ProfileInstaller.DiagnosticsCallback f3883c;

    /* renamed from: e, reason: collision with root package name */
    private final File f3885e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3886f;

    /* renamed from: g, reason: collision with root package name */
    private final String f3887g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3888h;

    /* renamed from: j, reason: collision with root package name */
    private d[] f3890j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f3891k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3889i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f3884d = d();

    public c(AssetManager assetManager, Executor executor, ProfileInstaller.DiagnosticsCallback diagnosticsCallback, String str, String str2, String str3, File file) {
        this.f3881a = assetManager;
        this.f3882b = executor;
        this.f3883c = diagnosticsCallback;
        this.f3886f = str;
        this.f3887g = str2;
        this.f3888h = str3;
        this.f3885e = file;
    }

    private c b(d[] dVarArr, byte[] bArr) {
        InputStream g6;
        try {
            g6 = g(this.f3881a, this.f3888h);
        } catch (FileNotFoundException e6) {
            this.f3883c.b(9, e6);
        } catch (IOException e7) {
            this.f3883c.b(7, e7);
        } catch (IllegalStateException e8) {
            this.f3890j = null;
            this.f3883c.b(8, e8);
        }
        if (g6 != null) {
            try {
                this.f3890j = m.q(g6, m.o(g6, m.f3917b), bArr, dVarArr);
                g6.close();
                return this;
            } catch (Throwable th) {
                try {
                    g6.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (g6 != null) {
            g6.close();
        }
        return null;
    }

    private void c() {
        if (this.f3889i) {
        } else {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 24 || i6 > 33) {
            return null;
        }
        switch (i6) {
            case 24:
            case 25:
                return n.f3922e;
            case 26:
                return n.f3921d;
            case 27:
                return n.f3920c;
            case 28:
            case 29:
            case 30:
                return n.f3919b;
            case 31:
            case 32:
            case 33:
                return n.f3918a;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f3887g);
        } catch (FileNotFoundException e6) {
            this.f3883c.b(6, e6);
            return null;
        } catch (IOException e7) {
            this.f3883c.b(7, e7);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e6) {
            String message = e6.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f3883c.a(5, null);
            }
            return null;
        }
    }

    private d[] i(InputStream inputStream) {
        try {
            try {
                try {
                    d[] w6 = m.w(inputStream, m.o(inputStream, m.f3916a), this.f3886f);
                    try {
                        inputStream.close();
                        return w6;
                    } catch (IOException e6) {
                        this.f3883c.b(7, e6);
                        return w6;
                    }
                } catch (IllegalStateException e7) {
                    this.f3883c.b(8, e7);
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        this.f3883c.b(7, e8);
                    }
                    return null;
                }
            } catch (IOException e9) {
                this.f3883c.b(7, e9);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                this.f3883c.b(7, e10);
            }
            throw th;
        }
    }

    private static boolean j() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 24 || i6 > 33) {
            return false;
        }
        if (i6 != 24 && i6 != 25) {
            switch (i6) {
                case 31:
                case 32:
                case 33:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private void k(final int i6, final Object obj) {
        this.f3882b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                c.this.f3883c.b(i6, obj);
            }
        });
    }

    public boolean e() {
        if (this.f3884d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f3885e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f3889i = true;
        return true;
    }

    public c h() {
        c b7;
        c();
        if (this.f3884d != null) {
            InputStream f6 = f(this.f3881a);
            if (f6 != null) {
                this.f3890j = i(f6);
            }
            d[] dVarArr = this.f3890j;
            if (dVarArr != null && j() && (b7 = b(dVarArr, this.f3884d)) != null) {
                return b7;
            }
        }
        return this;
    }

    public c l() {
        ByteArrayOutputStream byteArrayOutputStream;
        d[] dVarArr = this.f3890j;
        byte[] bArr = this.f3884d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    m.E(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e6) {
                this.f3883c.b(7, e6);
            } catch (IllegalStateException e7) {
                this.f3883c.b(8, e7);
            }
            if (!m.B(byteArrayOutputStream, bArr, dVarArr)) {
                this.f3883c.b(5, null);
                this.f3890j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f3891k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f3890j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f3891k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f3885e);
                    try {
                        e.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                this.f3891k = null;
                this.f3890j = null;
            }
        } catch (FileNotFoundException e6) {
            k(6, e6);
            return false;
        } catch (IOException e7) {
            k(7, e7);
            return false;
        }
    }
}

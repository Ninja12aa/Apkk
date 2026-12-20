package androidx.profileinstaller;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f4047a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f4048b;

    /* renamed from: c, reason: collision with root package name */
    private final e.c f4049c;

    /* renamed from: e, reason: collision with root package name */
    private final File f4051e;

    /* renamed from: f, reason: collision with root package name */
    private final String f4052f;

    /* renamed from: g, reason: collision with root package name */
    private final String f4053g;

    /* renamed from: h, reason: collision with root package name */
    private final String f4054h;

    /* renamed from: j, reason: collision with root package name */
    private b[] f4056j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f4057k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4055i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f4050d = c();

    public a(AssetManager assetManager, Executor executor, e.c cVar, String str, String str2, String str3, File file) {
        this.f4047a = assetManager;
        this.f4048b = executor;
        this.f4049c = cVar;
        this.f4052f = str;
        this.f4053g = str2;
        this.f4054h = str3;
        this.f4051e = file;
    }

    private void b() {
        if (!this.f4055i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return null;
        }
        switch (i10) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i10, Object obj) {
        this.f4049c.a(i10, obj);
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return false;
        }
        if (i10 != 24 && i10 != 25) {
            switch (i10) {
            }
            return false;
        }
        return true;
    }

    private void h(final int i10, final Object obj) {
        this.f4048b.execute(new Runnable() { // from class: n0.a
            @Override // java.lang.Runnable
            public final void run() {
                androidx.profileinstaller.a.this.e(i10, obj);
            }
        });
    }

    public boolean d() {
        if (this.f4050d == null) {
            h(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (this.f4051e.canWrite()) {
            this.f4055i = true;
            return true;
        }
        h(4, null);
        return false;
    }

    public a f() {
        AssetFileDescriptor openFd;
        FileInputStream createInputStream;
        b();
        if (this.f4050d == null) {
            return this;
        }
        try {
            openFd = this.f4047a.openFd(this.f4053g);
            try {
                createInputStream = openFd.createInputStream();
                try {
                    this.f4056j = g.w(createInputStream, g.o(createInputStream, g.f4077a), this.f4052f);
                    if (createInputStream != null) {
                        createInputStream.close();
                    }
                    openFd.close();
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e10) {
            this.f4049c.a(6, e10);
        } catch (IOException e11) {
            this.f4049c.a(7, e11);
        } catch (IllegalStateException e12) {
            this.f4049c.a(8, e12);
        }
        b[] bVarArr = this.f4056j;
        if (bVarArr != null && g()) {
            try {
                openFd = this.f4047a.openFd(this.f4054h);
                try {
                    createInputStream = openFd.createInputStream();
                    try {
                        this.f4056j = g.q(createInputStream, g.o(createInputStream, g.f4078b), this.f4050d, bVarArr);
                        if (createInputStream != null) {
                            createInputStream.close();
                        }
                        openFd.close();
                        return this;
                    } finally {
                        if (createInputStream != null) {
                            try {
                                createInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                    }
                } finally {
                }
            } catch (FileNotFoundException e13) {
                this.f4049c.a(9, e13);
            } catch (IOException e14) {
                this.f4049c.a(7, e14);
            } catch (IllegalStateException e15) {
                this.f4056j = null;
                this.f4049c.a(8, e15);
            }
        }
        return this;
    }

    public a i() {
        e.c cVar;
        int i10;
        ByteArrayOutputStream byteArrayOutputStream;
        b[] bVarArr = this.f4056j;
        byte[] bArr = this.f4050d;
        if (bVarArr != null && bArr != null) {
            b();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.E(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                cVar = this.f4049c;
                i10 = 7;
                cVar.a(i10, e);
                this.f4056j = null;
                return this;
            } catch (IllegalStateException e11) {
                e = e11;
                cVar = this.f4049c;
                i10 = 8;
                cVar.a(i10, e);
                this.f4056j = null;
                return this;
            }
            if (!g.B(byteArrayOutputStream, bArr, bVarArr)) {
                this.f4049c.a(5, null);
                this.f4056j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f4057k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f4056j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j() {
        byte[] bArr = this.f4057k;
        if (bArr == null) {
            return false;
        }
        b();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f4051e);
                    try {
                        c.l(byteArrayInputStream, fileOutputStream);
                        h(1, null);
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
                this.f4057k = null;
                this.f4056j = null;
            }
        } catch (FileNotFoundException e10) {
            h(6, e10);
            return false;
        } catch (IOException e11) {
            h(7, e11);
            return false;
        }
    }
}

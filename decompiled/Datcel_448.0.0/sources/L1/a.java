package L1;

import L0.w;
import android.content.res.AssetManager;
import android.os.Build;
import j5.C0864b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4276a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4277b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f4278c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4279d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4280e;

    /* renamed from: f, reason: collision with root package name */
    public Object f4281f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f4282g;

    /* renamed from: h, reason: collision with root package name */
    public Serializable f4283h;

    public a(w wVar, D0.b bVar, D0.b bVar2, C0864b c0864b, boolean z8, String str, String str2, String str3) {
        this.f4281f = wVar;
        this.f4279d = bVar;
        this.f4280e = bVar2;
        this.f4278c = c0864b;
        this.f4276a = z8;
        this.f4277b = str;
        this.f4282g = str2;
        this.f4283h = str3;
    }

    public FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e9) {
            String message = e9.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((c) this.f4279d).r();
            return null;
        }
    }

    public void b(int i9, Serializable serializable) {
        this.f4278c.execute(new B2.f(this, i9, 1, serializable));
    }

    public a(AssetManager assetManager, Executor executor, c cVar, String str, File file) {
        byte[] bArr;
        this.f4276a = false;
        this.f4278c = executor;
        this.f4279d = cVar;
        this.f4277b = str;
        this.f4282g = file;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 31) {
            bArr = d.f4288d;
        } else {
            switch (i9) {
                case 24:
                case 25:
                    bArr = d.f4292h;
                    break;
                case 26:
                    bArr = d.f4291g;
                    break;
                case 27:
                    bArr = d.f4290f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = d.f4289e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.f4280e = bArr;
    }
}

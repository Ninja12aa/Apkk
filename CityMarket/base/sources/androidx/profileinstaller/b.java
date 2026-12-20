package androidx.profileinstaller;

import O.RunnableC0974z;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DeviceProfileWriter.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AssetManager f15415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Executor f15416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final f.c f15417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f15418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final File f15419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final String f15420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final String f15421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final String f15422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15423i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c[] f15424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f15425k;

    public b(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull f.c cVar, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        byte[] bArr;
        this.f15415a = assetManager;
        this.f15416b = executor;
        this.f15417c = cVar;
        this.f15420f = str;
        this.f15421g = str2;
        this.f15422h = str3;
        this.f15419e = file;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            switch (i10) {
                case 26:
                    bArr = j.f15451d;
                    break;
                case 27:
                    bArr = j.f15450c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = j.f15449b;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = j.f15448a;
        }
        this.f15418d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f15417c.b();
            }
            return null;
        }
    }

    public final void b(int i10, Serializable serializable) {
        this.f15416b.execute(new RunnableC0974z(this, i10, serializable));
    }
}

package p357w7;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import p293s7.f;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f36847d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f36848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f36850c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f36851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36852b;

        public a(byte[] bArr, int i10) {
            this.f36851a = bArr;
            this.f36852b = i10;
        }
    }

    public k(File file, int i10) {
        this.f36848a = file;
        this.f36849b = i10;
    }

    @Override // p357w7.d
    public final void a() {
        CommonUtils.b(this.f36850c, "There was a problem closing the Crashlytics log file.");
        this.f36850c = null;
    }

    @Override // p357w7.d
    public final String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f36847d);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // p357w7.d
    public final byte[] c() {
        a aVar;
        if (this.f36848a.exists()) {
            f();
            i iVar = this.f36850c;
            if (iVar == null) {
                aVar = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[iVar.r()];
                try {
                    this.f36850c.c(new j(this, bArr, iArr));
                } catch (IOException e10) {
                    f.f35828b.c("A problem occurred while reading the Crashlytics log file.", e10);
                }
                aVar = new a(bArr, iArr[0]);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        int i10 = aVar.f36852b;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(aVar.f36851a, 0, bArr2, 0, i10);
        return bArr2;
    }

    @Override // p357w7.d
    public final void d() {
        a();
        this.f36848a.delete();
    }

    @Override // p357w7.d
    public final void e(long j10, String str) {
        f();
        int i10 = this.f36849b;
        if (this.f36850c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i11 = i10 / 4;
            if (str.length() > i11) {
                str = "..." + str.substring(str.length() - i11);
            }
            this.f36850c.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f36847d));
            while (!this.f36850c.e() && this.f36850c.r() > i10) {
                this.f36850c.m();
            }
        } catch (IOException e10) {
            f.f35828b.c("There was a problem writing to the Crashlytics log.", e10);
        }
    }

    public final void f() {
        File file = this.f36848a;
        if (this.f36850c == null) {
            try {
                this.f36850c = new i(file);
            } catch (IOException e10) {
                f.f35828b.c("Could not open log file: " + file, e10);
            }
        }
    }
}

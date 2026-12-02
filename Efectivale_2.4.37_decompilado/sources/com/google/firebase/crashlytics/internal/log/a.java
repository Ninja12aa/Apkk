package com.google.firebase.crashlytics.internal.log;

import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.crashlytics.internal.log.QueueFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import n3.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class a implements FileLogStore {

    /* renamed from: d, reason: collision with root package name */
    private static final Charset f10554d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final File f10555a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10556b;

    /* renamed from: c, reason: collision with root package name */
    private QueueFile f10557c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.firebase.crashlytics.internal.log.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0102a implements QueueFile.ElementReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f10558a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f10559b;

        C0102a(byte[] bArr, int[] iArr) {
            this.f10558a = bArr;
            this.f10559b = iArr;
        }

        @Override // com.google.firebase.crashlytics.internal.log.QueueFile.ElementReader
        public void a(InputStream inputStream, int i6) {
            try {
                inputStream.read(this.f10558a, this.f10559b[0], i6);
                int[] iArr = this.f10559b;
                iArr[0] = iArr[0] + i6;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f10561a;

        /* renamed from: b, reason: collision with root package name */
        public final int f10562b;

        b(byte[] bArr, int i6) {
            this.f10561a = bArr;
            this.f10562b = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(File file, int i6) {
        this.f10555a = file;
        this.f10556b = i6;
    }

    private void f(long j6, String str) {
        if (this.f10557c != null) {
            if (str == null) {
                str = "null";
            }
            try {
                int i6 = this.f10556b / 4;
                if (str.length() > i6) {
                    str = "..." + str.substring(str.length() - i6);
                }
                this.f10557c.y(String.format(Locale.US, "%d %s%n", Long.valueOf(j6), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f10554d));
                while (!this.f10557c.b0() && this.f10557c.A0() > this.f10556b) {
                    this.f10557c.w0();
                }
            } catch (IOException e6) {
                e.f().e("There was a problem writing to the Crashlytics log.", e6);
            }
        }
    }

    private b g() {
        if (!this.f10555a.exists()) {
            return null;
        }
        h();
        QueueFile queueFile = this.f10557c;
        if (queueFile == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[queueFile.A0()];
        try {
            this.f10557c.T(new C0102a(bArr, iArr));
        } catch (IOException e6) {
            e.f().e("A problem occurred while reading the Crashlytics log file.", e6);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f10557c == null) {
            try {
                this.f10557c = new QueueFile(this.f10555a);
            } catch (IOException e6) {
                e.f().e("Could not open log file: " + this.f10555a, e6);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void a() {
        g.e(this.f10557c, "There was a problem closing the Crashlytics log file.");
        this.f10557c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public String b() {
        byte[] c7 = c();
        if (c7 != null) {
            return new String(c7, f10554d);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public byte[] c() {
        b g6 = g();
        if (g6 == null) {
            return null;
        }
        int i6 = g6.f10562b;
        byte[] bArr = new byte[i6];
        System.arraycopy(g6.f10561a, 0, bArr, 0, i6);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void d() {
        a();
        this.f10555a.delete();
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void e(long j6, String str) {
        h();
        f(j6, str);
    }
}

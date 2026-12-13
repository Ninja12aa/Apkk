package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class e extends t {
    public final Uri l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public final n f11002n;

    /* renamed from: o, reason: collision with root package name */
    public final M5.e f11003o;

    /* renamed from: p, reason: collision with root package name */
    public long f11004p = -1;

    /* renamed from: q, reason: collision with root package name */
    public String f11005q = null;

    /* renamed from: r, reason: collision with root package name */
    public volatile Exception f11006r = null;

    /* renamed from: s, reason: collision with root package name */
    public long f11007s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f11008t;

    public e(n nVar, Uri uri) {
        this.f11002n = nVar;
        this.l = uri;
        f fVar = nVar.f11047b;
        Q4.i iVar = fVar.f11009a;
        iVar.b();
        this.f11003o = new M5.e(iVar.f5448a, fVar.b(), fVar.a(), fVar.f11014f);
    }

    @Override // com.google.firebase.storage.t
    public final n d() {
        return this.f11002n;
    }

    @Override // com.google.firebase.storage.t
    public final void e() {
        this.f11003o.f4401e = true;
        this.f11006r = j.a(Status.f9978v);
    }

    @Override // com.google.firebase.storage.t
    public final void k() {
        String str;
        if (this.f11006r != null) {
            o(64, false);
            return;
        }
        if (o(4, false)) {
            do {
                this.m = 0L;
                this.f11006r = null;
                this.f11003o.f4401e = false;
                N5.a aVar = new N5.a(this.f11002n.b(), this.f11002n.f11047b.f11009a, this.f11007s);
                this.f11003o.a(aVar, false);
                this.f11008t = aVar.f4756e;
                Exception exc = aVar.f4752a;
                if (exc == null) {
                    exc = this.f11006r;
                }
                this.f11006r = exc;
                int i9 = this.f11008t;
                boolean z8 = (i9 == 308 || (i9 >= 200 && i9 < 300)) && this.f11006r == null && this.f11069h == 4;
                if (z8) {
                    this.f11004p = aVar.f4758g + this.f11007s;
                    String j9 = aVar.j("ETag");
                    if (!TextUtils.isEmpty(j9) && (str = this.f11005q) != null && !str.equals(j9)) {
                        Log.w("FileDownloadTask", "The file at the server has changed.  Restarting from the beginning.");
                        this.f11007s = 0L;
                        this.f11005q = null;
                        aVar.o();
                        l();
                        return;
                    }
                    this.f11005q = j9;
                    try {
                        z8 = q(aVar);
                    } catch (IOException e9) {
                        Log.e("FileDownloadTask", "Exception occurred during file write.  Aborting.", e9);
                        this.f11006r = e9;
                    }
                }
                aVar.o();
                if (z8 && this.f11006r == null && this.f11069h == 4) {
                    o(128, false);
                    return;
                }
                File file = new File(this.l.getPath());
                if (file.exists()) {
                    this.f11007s = file.length();
                } else {
                    this.f11007s = 0L;
                }
                if (this.f11069h == 8) {
                    o(16, false);
                    return;
                } else if (this.f11069h == 32) {
                    if (o(256, false)) {
                        return;
                    }
                    Log.w("FileDownloadTask", "Unable to change download task to final state from " + this.f11069h);
                    return;
                }
            } while (this.m > 0);
            o(64, false);
        }
    }

    @Override // com.google.firebase.storage.t
    public final void l() {
        AbstractC1032b.f14626d.execute(new com.google.android.material.timepicker.e(this, 1));
    }

    @Override // com.google.firebase.storage.t
    public final s n() {
        return new d(this, j.b(this.f11006r, this.f11008t), this.m + this.f11007s);
    }

    public final boolean q(N5.a aVar) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = aVar.f4759h;
        if (inputStream == null) {
            this.f11006r = new IllegalStateException("Unable to open Firebase Storage stream.");
            return false;
        }
        File file = new File(this.l.getPath());
        if (!file.exists()) {
            if (this.f11007s > 0) {
                throw new IOException("The file to download to has been deleted.");
            }
            if (!file.createNewFile()) {
                Log.w("FileDownloadTask", "unable to create file:" + file.getAbsolutePath());
            }
        }
        if (this.f11007s > 0) {
            Log.d("FileDownloadTask", "Resuming download file " + file.getAbsolutePath() + " at " + this.f11007s);
            fileOutputStream = new FileOutputStream(file, true);
        } else {
            fileOutputStream = new FileOutputStream(file);
        }
        try {
            byte[] bArr = new byte[262144];
            boolean z8 = true;
            while (z8) {
                int i9 = 0;
                boolean z9 = false;
                while (i9 != 262144) {
                    try {
                        int read = inputStream.read(bArr, i9, 262144 - i9);
                        if (read == -1) {
                            break;
                        }
                        i9 += read;
                        z9 = true;
                    } catch (IOException e9) {
                        this.f11006r = e9;
                    }
                }
                if (!z9) {
                    i9 = -1;
                }
                if (i9 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i9);
                this.m += i9;
                if (this.f11006r != null) {
                    Log.d("FileDownloadTask", "Exception occurred during file download. Retrying.", this.f11006r);
                    this.f11006r = null;
                    z8 = false;
                }
                if (!o(4, false)) {
                    z8 = false;
                }
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStream.close();
            return z8;
        } catch (Throwable th) {
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStream.close();
            throw th;
        }
    }
}

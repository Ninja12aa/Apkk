package com.google.firebase.storage;

import I.RunnableC0054c;
import Y4.InterfaceC0323a;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import o4.AbstractC1032b;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.json.JSONException;
import z5.C1563d;

/* loaded from: classes.dex */
public final class C extends t {

    /* renamed from: D, reason: collision with root package name */
    public static final Random f10977D = new Random();

    /* renamed from: E, reason: collision with root package name */
    public static final C1563d f10978E = new C1563d(11);

    /* renamed from: F, reason: collision with root package name */
    public static final B3.a f10979F = B3.a.f423a;

    /* renamed from: A, reason: collision with root package name */
    public volatile String f10980A;

    /* renamed from: B, reason: collision with root package name */
    public volatile long f10981B;

    /* renamed from: C, reason: collision with root package name */
    public int f10982C;
    public final n l;
    public final Uri m;

    /* renamed from: n, reason: collision with root package name */
    public final long f10983n;

    /* renamed from: o, reason: collision with root package name */
    public final M5.d f10984o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicLong f10985p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC0323a f10986q;

    /* renamed from: r, reason: collision with root package name */
    public final W4.b f10987r;

    /* renamed from: s, reason: collision with root package name */
    public int f10988s;

    /* renamed from: t, reason: collision with root package name */
    public final M5.e f10989t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f10990u;

    /* renamed from: v, reason: collision with root package name */
    public volatile k f10991v;

    /* renamed from: w, reason: collision with root package name */
    public volatile Uri f10992w;

    /* renamed from: x, reason: collision with root package name */
    public volatile Exception f10993x;

    /* renamed from: y, reason: collision with root package name */
    public volatile Exception f10994y;

    /* renamed from: z, reason: collision with root package name */
    public volatile int f10995z;

    public C(n nVar, k kVar, byte[] bArr) {
        this.f10985p = new AtomicLong(0L);
        this.f10988s = 262144;
        this.f10992w = null;
        this.f10993x = null;
        this.f10994y = null;
        this.f10995z = 0;
        this.f10982C = 0;
        D.g(bArr);
        f fVar = nVar.f11047b;
        this.f10983n = bArr.length;
        this.l = nVar;
        this.f10991v = kVar;
        InterfaceC0323a b9 = fVar.b();
        this.f10986q = b9;
        W4.b a2 = fVar.a();
        this.f10987r = a2;
        this.m = null;
        this.f10984o = new M5.d(new ByteArrayInputStream(bArr));
        this.f10990u = true;
        this.f10981B = 60000L;
        Q4.i iVar = fVar.f11009a;
        iVar.b();
        this.f10989t = new M5.e(iVar.f5448a, b9, a2, fVar.f11013e);
    }

    @Override // com.google.firebase.storage.t
    public final n d() {
        return this.l;
    }

    @Override // com.google.firebase.storage.t
    public final void e() {
        this.f10989t.f4401e = true;
        N5.f fVar = this.f10992w != null ? new N5.f(this.l.b(), this.l.f11047b.f11009a, this.f10992w, 0) : null;
        if (fVar != null) {
            AbstractC1032b.f14624b.execute(new RunnableC0054c(19, this, fVar, false));
        }
        this.f10993x = j.a(Status.f9978v);
    }

    @Override // com.google.firebase.storage.t
    public final void i() {
        this.f10993x = null;
        this.f10994y = null;
        this.f10995z = 0;
        this.f10980A = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // com.google.firebase.storage.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        n nVar;
        this.f10989t.f4401e = false;
        if (!o(4, false)) {
            Log.d("UploadTask", "The upload cannot continue as it is not in a valid state.");
            return;
        }
        n nVar2 = this.l;
        Uri uri = nVar2.f11046a;
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            if (!path.equals("/")) {
                int lastIndexOf = path.lastIndexOf(47);
                nVar = new n(uri.buildUpon().path(lastIndexOf != -1 ? path.substring(0, lastIndexOf) : "/").build(), nVar2.f11047b);
                if (nVar == null) {
                    this.f10993x = new IllegalArgumentException("Cannot upload to getRoot. You should upload to a storage location such as .getReference('image.png').putFile...");
                }
                if (this.f10993x == null) {
                    return;
                }
                if (this.f10992w == null) {
                    String str = this.f10991v != null ? (String) this.f10991v.f11035d.f1425c : null;
                    if (this.m != null && TextUtils.isEmpty(str)) {
                        Q4.i iVar = this.l.f11047b.f11009a;
                        iVar.b();
                        str = iVar.f5448a.getContentResolver().getType(this.m);
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = MimeTypes.OCTET_STREAM;
                    }
                    N5.f fVar = new N5.f(this.l.b(), this.l.f11047b.f11009a, this.f10991v != null ? this.f10991v.a() : null, str);
                    this.f10989t.a(fVar, true);
                    if (r(fVar)) {
                        String j9 = fVar.j("X-Goog-Upload-URL");
                        if (!TextUtils.isEmpty(j9)) {
                            this.f10992w = Uri.parse(j9);
                        }
                    }
                } else {
                    s(false);
                }
                boolean u6 = u();
                while (u6) {
                    try {
                        this.f10984o.b(this.f10988s);
                        int min = Math.min(this.f10988s, this.f10984o.f4391c);
                        N5.e eVar = new N5.e(this.l.b(), this.l.f11047b.f11009a, this.f10992w, this.f10984o.f4390b, this.f10985p.get(), min, this.f10984o.f4392d);
                        if (q(eVar)) {
                            this.f10985p.getAndAdd(min);
                            M5.d dVar = this.f10984o;
                            if (dVar.f4392d) {
                                try {
                                    this.f10991v = new D2.p(eVar.i(), this.l).b();
                                    o(4, false);
                                    o(128, false);
                                } catch (JSONException e9) {
                                    Log.e("UploadTask", "Unable to parse resulting metadata from upload:" + eVar.f4757f, e9);
                                    this.f10993x = e9;
                                }
                            } else {
                                dVar.a(min);
                                int i9 = this.f10988s;
                                if (i9 < 33554432) {
                                    this.f10988s = i9 * 2;
                                    Log.d("UploadTask", "Increasing chunk size to " + this.f10988s);
                                }
                            }
                        } else {
                            this.f10988s = 262144;
                            Log.d("UploadTask", "Resetting chunk size to " + this.f10988s);
                        }
                    } catch (IOException e10) {
                        Log.e("UploadTask", "Unable to read bytes for uploading", e10);
                        this.f10993x = e10;
                    }
                    u6 = u();
                    if (u6) {
                        o(4, false);
                    }
                }
                if (!this.f10990u || this.f11069h == 16) {
                    return;
                }
                try {
                    this.f10984o.f4389a.close();
                    return;
                } catch (IOException e11) {
                    Log.e("UploadTask", "Unable to close stream.", e11);
                    return;
                }
            }
        }
        nVar = null;
        if (nVar == null) {
        }
        if (this.f10993x == null) {
        }
    }

    @Override // com.google.firebase.storage.t
    public final void l() {
        AbstractC1032b.f14625c.execute(new com.google.android.material.timepicker.e(this, 1));
    }

    @Override // com.google.firebase.storage.t
    public final s n() {
        return new B(this, j.b(this.f10993x != null ? this.f10993x : this.f10994y, this.f10995z), this.f10985p.get(), this.f10991v);
    }

    public final boolean q(N5.e eVar) {
        try {
            Log.d("UploadTask", "Waiting " + this.f10982C + " milliseconds");
            C1563d c1563d = f10978E;
            int nextInt = this.f10982C + f10977D.nextInt(250);
            c1563d.getClass();
            Thread.sleep(nextInt);
            String i9 = p8.a.i(this.f10986q);
            String h9 = p8.a.h(this.f10987r);
            Q4.i iVar = this.l.f11047b.f11009a;
            iVar.b();
            eVar.n(iVar.f5448a, i9, h9);
            boolean r9 = r(eVar);
            if (r9) {
                this.f10982C = 0;
            }
            return r9;
        } catch (InterruptedException e9) {
            Log.w("UploadTask", "thread interrupted during exponential backoff.");
            Thread.currentThread().interrupt();
            this.f10994y = e9;
            return false;
        }
    }

    public final boolean r(N5.d dVar) {
        int i9 = dVar.f4756e;
        this.f10989t.getClass();
        if ((i9 >= 500 && i9 < 600) || i9 == -2 || i9 == 429 || i9 == 408) {
            i9 = -2;
        }
        this.f10995z = i9;
        this.f10994y = dVar.f4752a;
        this.f10980A = dVar.j("X-Goog-Upload-Status");
        int i10 = this.f10995z;
        return (i10 == 308 || (i10 >= 200 && i10 < 300)) && this.f10994y == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0067, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        r14 = r1.j("X-Goog-Upload-Size-Received");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0072, code lost:
    
        if (android.text.TextUtils.isEmpty(r14) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0074, code lost:
    
        r5 = java.lang.Long.parseLong(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007b, code lost:
    
        r7 = r13.f10985p.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0083, code lost:
    
        if (r7 <= r5) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        r13.f10993x = new java.io.IOException("Unexpected error. The server lost a chunk update.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        if (r7 >= r5) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ca, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009d, code lost:
    
        if (r13.f10984o.a((int) r9) == (r5 - r7)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
    
        r13.f10993x = new java.io.IOException("Unexpected end of stream encountered.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if (r13.f10985p.compareAndSet(r7, r5) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b3, code lost:
    
        android.util.Log.e("UploadTask", "Somehow, the uploaded bytes changed during an uploaded.  This should nothappen");
        r13.f10993x = new java.lang.IllegalStateException("uploaded bytes changed unexpectedly.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c2, code lost:
    
        android.util.Log.e("UploadTask", "Unable to recover position in Stream during resumable upload", r14);
        r13.f10993x = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004f, code lost:
    
        if (r(r1) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002e, code lost:
    
        if (r(r1) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005c, code lost:
    
        if ("final".equals(r1.j("X-Goog-Upload-Status")) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005e, code lost:
    
        r13.f10993x = new java.io.IOException("The server has terminated the upload session");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(boolean z8) {
        N5.f fVar = new N5.f(this.l.b(), this.l.f11047b.f11009a, this.f10992w, 1);
        if (!"final".equals(this.f10980A)) {
            if (z8) {
                this.f10989t.a(fVar, true);
            } else {
                String i9 = p8.a.i(this.f10986q);
                String h9 = p8.a.h(this.f10987r);
                Q4.i iVar = this.l.f11047b.f11009a;
                iVar.b();
                fVar.n(iVar.f5448a, i9, h9);
            }
        }
        return false;
    }

    public final boolean t() {
        if (!"final".equals(this.f10980A)) {
            return true;
        }
        if (this.f10993x == null) {
            this.f10993x = new IOException("The server has terminated the upload session", this.f10994y);
        }
        o(64, false);
        return false;
    }

    public final boolean u() {
        if (this.f11069h != 128) {
            if (Thread.interrupted()) {
                this.f10993x = new InterruptedException();
                o(64, false);
                return false;
            }
            if (this.f11069h == 32) {
                o(256, false);
                return false;
            }
            if (this.f11069h == 8) {
                o(16, false);
                return false;
            }
            if (t()) {
                if (this.f10992w == null) {
                    if (this.f10993x == null) {
                        this.f10993x = new IllegalStateException("Unable to obtain an upload URL.");
                    }
                    o(64, false);
                    return false;
                }
                if (this.f10993x != null) {
                    o(64, false);
                    return false;
                }
                boolean z8 = this.f10994y != null || this.f10995z < 200 || this.f10995z >= 300;
                B3.a aVar = f10979F;
                aVar.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime() + this.f10981B;
                aVar.getClass();
                long elapsedRealtime2 = SystemClock.elapsedRealtime() + this.f10982C;
                if (!z8) {
                    return true;
                }
                if (elapsedRealtime2 <= elapsedRealtime && s(true)) {
                    this.f10982C = Math.max(this.f10982C * 2, PipesIterator.DEFAULT_QUEUE_SIZE);
                    return true;
                }
                if (t()) {
                    o(64, false);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4  */
    /* JADX WARN: Type inference failed for: r6v0, types: [Y4.a] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8, types: [long] */
    /* JADX WARN: Type inference failed for: r6v9, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C(n nVar, k kVar, Uri uri) {
        FileNotFoundException fileNotFoundException;
        InputStream inputStream;
        InputStream inputStream2;
        ContentResolver contentResolver;
        NullPointerException nullPointerException;
        IOException iOException;
        long j9;
        ParcelFileDescriptor openFileDescriptor;
        this.f10985p = new AtomicLong(0L);
        this.f10988s = 262144;
        this.f10992w = null;
        this.f10993x = null;
        this.f10994y = null;
        this.f10995z = 0;
        this.f10982C = 0;
        D.g(uri);
        f fVar = nVar.f11047b;
        this.l = nVar;
        this.f10991v = kVar;
        ?? b9 = fVar.b();
        this.f10986q = b9;
        W4.b a2 = fVar.a();
        this.f10987r = a2;
        this.m = uri;
        this.f10981B = 60000L;
        Q4.i iVar = nVar.f11047b.f11009a;
        iVar.b();
        this.f10989t = new M5.e(iVar.f5448a, b9, a2, fVar.f11013e);
        long j10 = -1;
        try {
            try {
                Q4.i iVar2 = nVar.f11047b.f11009a;
                iVar2.b();
                contentResolver = iVar2.f5448a.getContentResolver();
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                } catch (IOException e9) {
                    iOException = e9;
                    j9 = -1;
                } catch (NullPointerException e10) {
                    nullPointerException = e10;
                }
            } catch (FileNotFoundException e11) {
                fileNotFoundException = e11;
                inputStream = null;
                j10 = b9;
            }
        } catch (FileNotFoundException e12) {
            fileNotFoundException = e12;
            inputStream = null;
        }
        if (openFileDescriptor != null) {
            long statSize = openFileDescriptor.getStatSize();
            try {
                openFileDescriptor.close();
                b9 = statSize;
            } catch (IOException e13) {
                iOException = e13;
                j9 = statSize;
                Log.w("UploadTask", "could not retrieve file size for upload " + this.m.toString(), iOException);
                b9 = j9;
                inputStream2 = contentResolver.openInputStream(this.m);
                long j11 = b9;
                if (inputStream2 != null) {
                }
                this.f10983n = j11;
                this.f10984o = new M5.d(inputStream2);
                this.f10990u = true;
                this.f10992w = null;
            } catch (NullPointerException e14) {
                nullPointerException = e14;
                Log.w("UploadTask", "NullPointerException during file size calculation.", nullPointerException);
                b9 = -1;
                inputStream2 = contentResolver.openInputStream(this.m);
                long j112 = b9;
                if (inputStream2 != null) {
                }
                this.f10983n = j112;
                this.f10984o = new M5.d(inputStream2);
                this.f10990u = true;
                this.f10992w = null;
            }
            inputStream2 = contentResolver.openInputStream(this.m);
            long j1122 = b9;
            if (inputStream2 != null) {
                if (b9 == -1) {
                    try {
                        int available = inputStream2.available();
                        if (available >= 0) {
                            b9 = available;
                        }
                    } catch (IOException unused) {
                    }
                }
                j10 = b9;
                try {
                    inputStream = new BufferedInputStream(inputStream2);
                } catch (FileNotFoundException e15) {
                    inputStream = inputStream2;
                    fileNotFoundException = e15;
                    Log.e("UploadTask", "could not locate file for uploading:" + this.m.toString());
                    this.f10993x = fileNotFoundException;
                    inputStream2 = inputStream;
                    j1122 = j10;
                    this.f10983n = j1122;
                    this.f10984o = new M5.d(inputStream2);
                    this.f10990u = true;
                    this.f10992w = null;
                }
                inputStream2 = inputStream;
                j1122 = j10;
            }
            this.f10983n = j1122;
            this.f10984o = new M5.d(inputStream2);
            this.f10990u = true;
            this.f10992w = null;
        }
        b9 = -1;
        inputStream2 = contentResolver.openInputStream(this.m);
        long j11222 = b9;
        if (inputStream2 != null) {
        }
        this.f10983n = j11222;
        this.f10984o = new M5.d(inputStream2);
        this.f10990u = true;
        this.f10992w = null;
    }
}

package j7;

import android.net.Uri;
import android.util.SparseArray;
import com.google.firebase.storage.B;
import com.google.firebase.storage.C;
import com.google.firebase.storage.t;
import g7.C0774b;
import java.util.HashMap;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* renamed from: j7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0880b {
    public static final SparseArray l = new SparseArray();

    /* renamed from: a, reason: collision with root package name */
    public final int f13423a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13424b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.firebase.storage.n f13425c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f13426d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f13427e;

    /* renamed from: f, reason: collision with root package name */
    public final com.google.firebase.storage.k f13428f;

    /* renamed from: j, reason: collision with root package name */
    public t f13432j;

    /* renamed from: g, reason: collision with root package name */
    public final Object f13429g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final Object f13430h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final Object f13431i = new Object();

    /* renamed from: k, reason: collision with root package name */
    public Boolean f13433k = Boolean.FALSE;

    public C0880b(int i9, int i10, com.google.firebase.storage.n nVar, byte[] bArr, Uri uri, com.google.firebase.storage.k kVar) {
        this.f13423a = i9;
        this.f13424b = i10;
        this.f13425c = nVar;
        this.f13426d = bArr;
        this.f13427e = uri;
        this.f13428f = kVar;
        SparseArray sparseArray = l;
        synchronized (sparseArray) {
            sparseArray.put(i10, this);
        }
    }

    public static void a() {
        synchronized (l) {
            int i9 = 0;
            while (true) {
                try {
                    SparseArray sparseArray = l;
                    if (i9 < sparseArray.size()) {
                        C0880b c0880b = (C0880b) sparseArray.valueAt(i9);
                        if (c0880b != null) {
                            c0880b.b();
                        }
                        i9++;
                    } else {
                        sparseArray.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static C0880b c(int i9) {
        C0880b c0880b;
        SparseArray sparseArray = l;
        synchronized (sparseArray) {
            c0880b = (C0880b) sparseArray.get(i9);
        }
        return c0880b;
    }

    public static HashMap d(Object obj) {
        if (!(obj instanceof com.google.firebase.storage.d)) {
            B b9 = (B) obj;
            HashMap hashMap = new HashMap();
            hashMap.put("path", b9.f11059b.d().f11046a.getPath());
            hashMap.put("bytesTransferred", Long.valueOf(b9.f10974c));
            hashMap.put("totalBytes", Long.valueOf(b9.f10976e.f10983n));
            com.google.firebase.storage.k kVar = b9.f10975d;
            if (kVar != null) {
                hashMap.put(ExternalParsersConfigReaderMetKeys.METADATA_TAG, C0879a.f(kVar));
            }
            return hashMap;
        }
        com.google.firebase.storage.d dVar = (com.google.firebase.storage.d) obj;
        HashMap hashMap2 = new HashMap();
        hashMap2.put("path", dVar.f11059b.d().f11046a.getPath());
        boolean isSuccessful = dVar.f11059b.isSuccessful();
        com.google.firebase.storage.e eVar = dVar.f11001d;
        if (isSuccessful) {
            hashMap2.put("bytesTransferred", Long.valueOf(eVar.f11004p));
        } else {
            hashMap2.put("bytesTransferred", Long.valueOf(dVar.f11000c));
        }
        hashMap2.put("totalBytes", Long.valueOf(eVar.f11004p));
        return hashMap2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0025, code lost:
    
        if (((r5.f13432j.f11069h & 16) != 0) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        if (this.f13433k.booleanValue()) {
            return;
        }
        this.f13433k = Boolean.TRUE;
        SparseArray sparseArray = l;
        synchronized (sparseArray) {
            try {
                if ((this.f13432j.f11069h & (-465)) == 0) {
                }
                this.f13432j.p(new int[]{256, 32}, true);
                sparseArray.remove(this.f13424b);
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f13431i) {
            this.f13431i.notifyAll();
        }
        synchronized (this.f13429g) {
            this.f13429g.notifyAll();
        }
        synchronized (this.f13430h) {
            this.f13430h.notifyAll();
        }
    }

    public final C0774b e(String str) {
        byte[] bArr;
        com.google.firebase.storage.n nVar = this.f13425c;
        com.google.firebase.storage.k kVar = this.f13428f;
        int i9 = this.f13423a;
        if (i9 != 2 || (bArr = this.f13426d) == null) {
            Uri uri = this.f13427e;
            if (i9 != 1 || uri == null) {
                if (i9 != 3 || uri == null) {
                    throw new Exception("Unable to start task. Some arguments have no been initialized.");
                }
                com.google.firebase.storage.e eVar = new com.google.firebase.storage.e(nVar, uri);
                eVar.h();
                this.f13432j = eVar;
            } else if (kVar == null) {
                C c3 = new C(nVar, (com.google.firebase.storage.k) null, uri);
                c3.h();
                this.f13432j = c3;
            } else {
                C c9 = new C(nVar, kVar, uri);
                c9.h();
                this.f13432j = c9;
            }
        } else if (kVar == null) {
            C c10 = new C(nVar, (com.google.firebase.storage.k) null, bArr);
            c10.h();
            this.f13432j = c10;
        } else {
            C c11 = new C(nVar, kVar, bArr);
            c11.h();
            this.f13432j = c11;
        }
        return new C0774b(this, nVar.f11047b, this.f13432j, str);
    }
}

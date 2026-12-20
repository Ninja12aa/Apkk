package p039c7;

import B.l;
import V6.g;
import V6.m;
import V6.p;
import android.content.Context;
import android.preference.PreferenceManager;
import android.support.v4.media.session.c;
import android.util.Log;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.b;
import com.google.crypto.tink.e;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p055d7.G;
import p055d7.I;
import p055d7.J;
import p150j7.k;
import p183l7.i;

/* JADX INFO: compiled from: AndroidKeysetManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f16521b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16522a;

    /* JADX INFO: renamed from: c7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidKeysetManager.java */
    public static final class C0216a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f16523a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16524b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f16525c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f16526d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f16527e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public KeyTemplate f16528f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b f16529g;

        public static byte[] c(Context context, String str, String str2) throws CharConversionException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return k.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(c.k("can't read keyset; the pref value ", str, " is not a valid hex string"));
            }
        }

        public static b d(byte[] bArr) throws IOException {
            V6.c cVarA = V6.c.a(bArr);
            if (p.f8546a == null) {
                throw new NullPointerException("SecretKeyAccess cannot be null");
            }
            InputStream inputStream = cVarA.f8538a;
            try {
                return b.a(com.google.crypto.tink.a.d(com.google.crypto.tink.proto.a.P(inputStream, C2424q.a())));
            } finally {
                inputStream.close();
            }
        }

        public final synchronized a a() {
            a aVar;
            try {
                if (this.f16524b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (a.f16521b) {
                    try {
                        byte[] bArrC = c(this.f16523a, this.f16524b, this.f16525c);
                        if (bArrC == null) {
                            if (this.f16526d != null) {
                                this.f16527e = f();
                            }
                            this.f16529g = b();
                        } else if (this.f16526d != null) {
                            this.f16529g = e(bArrC);
                        } else {
                            this.f16529g = d(bArrC);
                        }
                        aVar = new a(this, 0);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return aVar;
        }

        public final b b() throws GeneralSecurityException {
            int i10;
            g gVar;
            com.google.crypto.tink.a.c cVar;
            KeyTemplate keyTemplate = this.f16528f;
            if (keyTemplate == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            m mVarA = keyTemplate.f21093b;
            if (mVarA == null) {
                try {
                    mVarA = e.a(keyTemplate.b().n());
                } catch (GeneralSecurityException e10) {
                    throw new I("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(mVarA)), e10);
                }
            }
            com.google.crypto.tink.a.b bVar = new com.google.crypto.tink.a.b();
            com.google.crypto.tink.a.b.C0244a c0244a = new com.google.crypto.tink.a.b.C0244a(mVarA, 0);
            c0244a.f21105e = com.google.crypto.tink.a.b.C0245b.f21107b;
            com.google.crypto.tink.a.b bVar2 = c0244a.f21106f;
            if (bVar2 != null) {
                Iterator it = bVar2.f21098a.iterator();
                while (it.hasNext()) {
                    ((com.google.crypto.tink.a.b.C0244a) it.next()).f21101a = false;
                }
            }
            c0244a.f21101a = true;
            if (c0244a.f21106f != null) {
                throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
            }
            ArrayList<com.google.crypto.tink.a.b.C0244a> arrayList = bVar.f21098a;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((com.google.crypto.tink.a.b.C0244a) it2.next()).f21101a = false;
            }
            c0244a.f21106f = bVar;
            arrayList.add(c0244a);
            if (bVar.f21100c) {
                throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
            }
            bVar.f21100c = true;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (int i11 = 0; i11 < arrayList.size() - 1; i11++) {
                com.google.crypto.tink.a.b.C0245b c0245b = ((com.google.crypto.tink.a.b.C0244a) arrayList.get(i11)).f21105e;
                com.google.crypto.tink.a.b.C0245b c0245b2 = com.google.crypto.tink.a.b.C0245b.f21107b;
                if (c0245b == c0245b2 && ((com.google.crypto.tink.a.b.C0244a) arrayList.get(i11 + 1)).f21105e != c0245b2) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
            HashSet hashSet = new HashSet();
            Integer numValueOf = null;
            for (com.google.crypto.tink.a.b.C0244a c0244a2 : arrayList) {
                if (c0244a2.f21102b == null) {
                    throw new GeneralSecurityException("Key Status not set.");
                }
                com.google.crypto.tink.a.b.C0245b c0245b3 = c0244a2.f21105e;
                if (c0245b3 == null) {
                    throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                }
                if (c0245b3 == com.google.crypto.tink.a.b.C0245b.f21107b) {
                    i10 = 0;
                    while (true) {
                        if (i10 != 0 && !hashSet.contains(Integer.valueOf(i10))) {
                            break;
                        }
                        int i12 = J.f26515a;
                        i10 = 0;
                        while (i10 == 0) {
                            byte[] bArrA = G.a(4);
                            i10 = (bArrA[3] & 255) | ((bArrA[0] & 255) << 24) | ((bArrA[1] & 255) << 16) | ((bArrA[2] & 255) << 8);
                        }
                    }
                } else {
                    i10 = c0245b3.f21108a;
                }
                if (hashSet.contains(Integer.valueOf(i10))) {
                    throw new GeneralSecurityException(i.h("Id ", i10, " is used twice in the keyset"));
                }
                hashSet.add(Integer.valueOf(i10));
                l lVar = com.google.crypto.tink.a.c.f21109h;
                g gVar2 = c0244a2.f21102b;
                V6.e eVar = c0244a2.f21103c;
                if (eVar != null) {
                    Integer numA = eVar.a();
                    if (numA != null && numA.intValue() != i10) {
                        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                    }
                    gVar = gVar2;
                    cVar = new com.google.crypto.tink.a.c(c0244a2.f21103c, com.google.crypto.tink.a.b(gVar2), i10, c0244a2.f21101a, false, lVar, 0);
                } else {
                    gVar = gVar2;
                    m mVar = c0244a2.f21104d;
                    cVar = new com.google.crypto.tink.a.c(p055d7.p.f26543b.b(mVar, mVar.a() ? Integer.valueOf(i10) : null), com.google.crypto.tink.a.b(gVar), i10, c0244a2.f21101a, false, lVar, 0);
                }
                if (c0244a2.f21101a) {
                    if (numValueOf != null) {
                        throw new GeneralSecurityException("Two primaries were set");
                    }
                    numValueOf = Integer.valueOf(i10);
                    if (gVar != g.f8539b) {
                        throw new GeneralSecurityException("Primary key is not enabled");
                    }
                }
                arrayList2.add(cVar);
            }
            if (numValueOf == null) {
                throw new GeneralSecurityException("No primary was set");
            }
            com.google.crypto.tink.a aVarA = com.google.crypto.tink.a.a(new com.google.crypto.tink.a(arrayList2, bVar.f21099b));
            e eVar2 = new e(this.f16523a, this.f16524b, this.f16525c);
            c cVar2 = this.f16527e;
            try {
                if (cVar2 != null) {
                    V6.k.b(aVarA, eVar2, cVar2, new byte[0]);
                } else {
                    V6.k.c(aVarA, eVar2, p.f8546a);
                }
                return b.a(aVarA);
            } catch (IOException e11) {
                throw new GeneralSecurityException(e11);
            }
        }

        public final b e(byte[] bArr) {
            try {
                this.f16527e = new d().b(this.f16526d);
                try {
                    return b.a(V6.k.a(V6.c.a(bArr), this.f16527e, new byte[0]));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return d(bArr);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    b bVarD = d(bArr);
                    Log.w("a", "cannot use Android Keystore, it'll be disabled", e11);
                    return bVarD;
                } catch (IOException unused2) {
                    throw e11;
                }
            }
        }

        public final c f() throws KeyStoreException {
            d dVar = new d();
            try {
                boolean zC = d.c(this.f16526d);
                try {
                    return dVar.b(this.f16526d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (!zC) {
                        throw new KeyStoreException(c.k("the master key ", this.f16526d, " exists but is unusable"), e10);
                    }
                    Log.w("a", "cannot use Android Keystore, it'll be disabled", e10);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e11);
                return null;
            }
        }

        public final void g(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            this.f16526d = str;
        }

        public final void h(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            this.f16523a = context;
            this.f16524b = str;
            this.f16525c = str2;
        }
    }

    private a(C0216a c0216a) {
        new e(c0216a.f16523a, c0216a.f16524b, c0216a.f16525c);
        this.f16522a = c0216a.f16529g;
    }

    public /* synthetic */ a(C0216a c0216a, int i10) {
        this(c0216a);
    }

    public final synchronized com.google.crypto.tink.a a() {
        com.google.crypto.tink.a aVarD;
        b bVar = this.f16522a;
        synchronized (bVar) {
            aVarD = com.google.crypto.tink.a.d(bVar.f21117a.b());
        }
        return aVarD;
    }
}

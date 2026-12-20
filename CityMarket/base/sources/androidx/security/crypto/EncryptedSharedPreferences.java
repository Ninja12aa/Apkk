package androidx.security.crypto;

import V6.d;
import V6.h;
import W6.C1248a;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import androidx.camera.camera2.pipe.internal.j;
import com.google.crypto.tink.KeyTemplate;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p080f0.b;
import p150j7.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class EncryptedSharedPreferences implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f15955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> f15956b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V6.a f15958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f15959e;

    public enum EncryptedType {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int mId;

        EncryptedType(int i10) {
            this.mId = i10;
        }

        public static EncryptedType fromId(int i10) {
            if (i10 == 0) {
                return STRING;
            }
            if (i10 == 1) {
                return STRING_SET;
            }
            if (i10 == 2) {
                return INT;
            }
            if (i10 == 3) {
                return LONG;
            }
            if (i10 == 4) {
                return FLOAT;
            }
            if (i10 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int getId() {
            return this.mId;
        }
    }

    @Deprecated
    public enum PrefKeyEncryptionScheme {
        AES256_SIV("AES256_SIV");

        private final String mDeterministicAeadKeyTemplateName;

        PrefKeyEncryptionScheme(String str) {
            this.mDeterministicAeadKeyTemplateName = str;
        }

        public KeyTemplate getKeyTemplate() {
            return h.a(this.mDeterministicAeadKeyTemplateName);
        }
    }

    @Deprecated
    public enum PrefValueEncryptionScheme {
        AES256_GCM("AES256_GCM");

        private final String mAeadKeyTemplateName;

        PrefValueEncryptionScheme(String str) {
            this.mAeadKeyTemplateName = str;
        }

        public KeyTemplate getKeyTemplate() {
            return h.a(this.mAeadKeyTemplateName);
        }
    }

    public static final class a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EncryptedSharedPreferences f15960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SharedPreferences.Editor f15961b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f15963d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList f15962c = new CopyOnWriteArrayList();

        public a(EncryptedSharedPreferences encryptedSharedPreferences, SharedPreferences.Editor editor) {
            this.f15960a = encryptedSharedPreferences;
            this.f15961b = editor;
        }

        public final void a() {
            if (this.f15963d.getAndSet(false)) {
                EncryptedSharedPreferences encryptedSharedPreferences = this.f15960a;
                for (String str : ((HashMap) encryptedSharedPreferences.getAll()).keySet()) {
                    if (!this.f15962c.contains(str) && !EncryptedSharedPreferences.d(str)) {
                        this.f15961b.remove(encryptedSharedPreferences.b(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            a();
            this.f15961b.apply();
            b();
            this.f15962c.clear();
        }

        public final void b() {
            EncryptedSharedPreferences encryptedSharedPreferences = this.f15960a;
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : encryptedSharedPreferences.f15956b) {
                Iterator it = this.f15962c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(encryptedSharedPreferences, (String) it.next());
                }
            }
        }

        public final void c(String str, byte[] bArr) {
            EncryptedSharedPreferences encryptedSharedPreferences = this.f15960a;
            encryptedSharedPreferences.getClass();
            if (EncryptedSharedPreferences.d(str)) {
                throw new SecurityException(j.l(str, " is a reserved key for the encryption keyset."));
            }
            this.f15962c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                String strB = encryptedSharedPreferences.b(str);
                Pair pair = new Pair(strB, e.b(encryptedSharedPreferences.f15958d.a(bArr, strB.getBytes(StandardCharsets.UTF_8))));
                this.f15961b.putString((String) pair.first, (String) pair.second);
            } catch (GeneralSecurityException e10) {
                throw new SecurityException("Could not encrypt data: " + e10.getMessage(), e10);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            this.f15963d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f15962c;
            a();
            try {
                return this.f15961b.commit();
            } finally {
                b();
                copyOnWriteArrayList.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(EncryptedType.BOOLEAN.getId());
            byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.FLOAT.getId());
            byteBufferAllocate.putFloat(f10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.INT.getId());
            byteBufferAllocate.putInt(i10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(EncryptedType.LONG.getId());
            byteBufferAllocate.putLong(j10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(EncryptedType.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            Set set2 = set;
            if (set == null) {
                b bVar = new b();
                bVar.add("__NULL__");
                set2 = bVar;
            }
            ArrayList<byte[]> arrayList = new ArrayList(set2.size());
            int size = set2.size() * 4;
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(EncryptedType.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            EncryptedSharedPreferences encryptedSharedPreferences = this.f15960a;
            encryptedSharedPreferences.getClass();
            if (EncryptedSharedPreferences.d(str)) {
                throw new SecurityException(j.l(str, " is a reserved key for the encryption keyset."));
            }
            this.f15961b.remove(encryptedSharedPreferences.b(str));
            this.f15962c.add(str);
            return this;
        }
    }

    public EncryptedSharedPreferences(String str, String str2, SharedPreferences sharedPreferences, V6.a aVar, d dVar) {
        this.f15957c = str;
        this.f15955a = sharedPreferences;
        this.f15958d = aVar;
        this.f15959e = dVar;
    }

    public static EncryptedSharedPreferences a(Context context, String str, MasterKey masterKey, PrefKeyEncryptionScheme prefKeyEncryptionScheme, PrefValueEncryptionScheme prefValueEncryptionScheme) throws GeneralSecurityException {
        p007a7.d.a();
        C1248a.a();
        Context applicationContext = context.getApplicationContext();
        p039c7.a.C0216a c0216a = new p039c7.a.C0216a();
        c0216a.f16528f = prefKeyEncryptionScheme.getKeyTemplate();
        c0216a.h(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
        StringBuilder sb2 = new StringBuilder("android-keystore://");
        String str2 = masterKey.f15964a;
        sb2.append(str2);
        c0216a.g(sb2.toString());
        com.google.crypto.tink.a aVarA = c0216a.a().a();
        p039c7.a.C0216a c0216a2 = new p039c7.a.C0216a();
        c0216a2.f16528f = prefValueEncryptionScheme.getKeyTemplate();
        c0216a2.h(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
        c0216a2.g("android-keystore://" + str2);
        com.google.crypto.tink.a aVarA2 = c0216a2.a().a();
        return new EncryptedSharedPreferences(str, str2, applicationContext.getSharedPreferences(str, 0), (V6.a) aVarA2.h(V6.a.class), (d) aVarA.h(d.class));
    }

    public static boolean d(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String b(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return e.b(this.f15959e.a(str.getBytes(StandardCharsets.UTF_8), this.f15957c.getBytes()));
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not encrypt key. " + e10.getMessage(), e10);
        }
    }

    public final Object c(String str) {
        if (d(str)) {
            throw new SecurityException(j.l(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strB = b(str);
            String string = this.f15955a.getString(strB, null);
            if (string == null) {
                return null;
            }
            byte[] bArrA = e.a(string);
            V6.a aVar = this.f15958d;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aVar.b(bArrA, strB.getBytes(charset)));
            byteBufferWrap.position(0);
            int i10 = byteBufferWrap.getInt();
            EncryptedType encryptedTypeFromId = EncryptedType.fromId(i10);
            if (encryptedTypeFromId == null) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i10);
            }
            int iOrdinal = encryptedTypeFromId.ordinal();
            if (iOrdinal == 0) {
                int i11 = byteBufferWrap.getInt();
                ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                byteBufferWrap.limit(i11);
                String string2 = charset.decode(byteBufferSlice).toString();
                if (string2.equals("__NULL__")) {
                    return null;
                }
                return string2;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return Integer.valueOf(byteBufferWrap.getInt());
                }
                if (iOrdinal == 3) {
                    return Long.valueOf(byteBufferWrap.getLong());
                }
                if (iOrdinal == 4) {
                    return Float.valueOf(byteBufferWrap.getFloat());
                }
                if (iOrdinal == 5) {
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                }
                throw new SecurityException("Unhandled type for encrypted pref value: " + encryptedTypeFromId);
            }
            b bVar = new b();
            while (byteBufferWrap.hasRemaining()) {
                int i12 = byteBufferWrap.getInt();
                ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                byteBufferSlice2.limit(i12);
                byteBufferWrap.position(byteBufferWrap.position() + i12);
                bVar.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
            }
            if (bVar.f27196c == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                return null;
            }
            return bVar;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not decrypt value. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (d(str)) {
            throw new SecurityException(j.l(str, " is a reserved key for the encryption keyset."));
        }
        return this.f15955a.contains(b(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new a(this, this.f15955a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f15955a.getAll().entrySet()) {
            if (!d(entry.getKey())) {
                try {
                    String str = new String(this.f15959e.b(e.a(entry.getKey()), this.f15957c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, c(str));
                } catch (GeneralSecurityException e10) {
                    throw new SecurityException("Could not decrypt key. " + e10.getMessage(), e10);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        Object objC = c(str);
        return objC instanceof Boolean ? ((Boolean) objC).booleanValue() : z10;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        Object objC = c(str);
        return objC instanceof Float ? ((Float) objC).floatValue() : f10;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        Object objC = c(str);
        return objC instanceof Integer ? ((Integer) objC).intValue() : i10;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        Object objC = c(str);
        return objC instanceof Long ? ((Long) objC).longValue() : j10;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objC = c(str);
        return objC instanceof String ? (String) objC : str2;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        Object objC = c(str);
        Set<String> bVar = objC instanceof Set ? (Set) objC : new b<>();
        return bVar.size() > 0 ? bVar : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f15956b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f15956b.remove(onSharedPreferenceChangeListener);
    }
}

package P1;

import B.j;
import O4.f;
import android.content.SharedPreferences;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import u7.AbstractC1330t;
import x.C1428f;

/* loaded from: classes.dex */
public final class b implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f5296a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5297b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final String f5298c;

    /* renamed from: d, reason: collision with root package name */
    public final C4.a f5299d;

    /* renamed from: e, reason: collision with root package name */
    public final C4.c f5300e;

    public b(String str, SharedPreferences sharedPreferences, C4.a aVar, C4.c cVar) {
        this.f5298c = str;
        this.f5296a = sharedPreferences;
        this.f5299d = aVar;
        this.f5300e = cVar;
    }

    public static boolean c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(f.b(this.f5300e.a(str.getBytes(StandardCharsets.UTF_8), this.f5298c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e9) {
                throw new AssertionError(e9);
            }
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not encrypt key. " + e10.getMessage(), e10);
        }
    }

    public final Object b(String str) {
        String str2;
        if (c(str)) {
            throw new SecurityException(AbstractC1330t.c(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String a2 = a(str);
            String string = this.f5296a.getString(a2, null);
            if (string != null) {
                byte[] a4 = f.a(string);
                C4.a aVar = this.f5299d;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer wrap = ByteBuffer.wrap(aVar.b(a4, a2.getBytes(charset)));
                wrap.position(0);
                int i9 = wrap.getInt();
                int i10 = i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? 0 : 6 : 5 : 4 : 3 : 2 : 1;
                if (i10 == 0) {
                    throw new SecurityException("Unknown type ID for encrypted pref value: " + i9);
                }
                int d4 = j.d(i10);
                if (d4 == 0) {
                    int i11 = wrap.getInt();
                    ByteBuffer slice = wrap.slice();
                    wrap.limit(i11);
                    String charBuffer = charset.decode(slice).toString();
                    if (!charBuffer.equals("__NULL__")) {
                        return charBuffer;
                    }
                } else {
                    if (d4 != 1) {
                        if (d4 == 2) {
                            return Integer.valueOf(wrap.getInt());
                        }
                        if (d4 == 3) {
                            return Long.valueOf(wrap.getLong());
                        }
                        if (d4 == 4) {
                            return Float.valueOf(wrap.getFloat());
                        }
                        if (d4 == 5) {
                            return Boolean.valueOf(wrap.get() != 0);
                        }
                        switch (i10) {
                            case 1:
                                str2 = "STRING";
                                break;
                            case 2:
                                str2 = "STRING_SET";
                                break;
                            case 3:
                                str2 = "INT";
                                break;
                            case 4:
                                str2 = "LONG";
                                break;
                            case 5:
                                str2 = "FLOAT";
                                break;
                            case 6:
                                str2 = "BOOLEAN";
                                break;
                            default:
                                str2 = "null";
                                break;
                        }
                        throw new SecurityException("Unhandled type for encrypted pref value: ".concat(str2));
                    }
                    C1428f c1428f = new C1428f(0);
                    while (wrap.hasRemaining()) {
                        int i12 = wrap.getInt();
                        ByteBuffer slice2 = wrap.slice();
                        slice2.limit(i12);
                        wrap.position(wrap.position() + i12);
                        c1428f.add(StandardCharsets.UTF_8.decode(slice2).toString());
                    }
                    if (c1428f.f17355c != 1 || !"__NULL__".equals(c1428f.f17354b[0])) {
                        return c1428f;
                    }
                }
            }
            return null;
        } catch (GeneralSecurityException e9) {
            throw new SecurityException("Could not decrypt value. " + e9.getMessage(), e9);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (c(str)) {
            throw new SecurityException(AbstractC1330t.c(str, " is a reserved key for the encryption keyset."));
        }
        return this.f5296a.contains(a(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new a(this, this.f5296a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : this.f5296a.getAll().entrySet()) {
            if (!c(entry.getKey())) {
                try {
                    String str = new String(this.f5300e.b(f.a(entry.getKey()), this.f5298c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    hashMap.put(str, b(str));
                } catch (GeneralSecurityException e9) {
                    throw new SecurityException("Could not decrypt key. " + e9.getMessage(), e9);
                }
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z8) {
        Object b9 = b(str);
        return b9 instanceof Boolean ? ((Boolean) b9).booleanValue() : z8;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f9) {
        Object b9 = b(str);
        return b9 instanceof Float ? ((Float) b9).floatValue() : f9;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i9) {
        Object b9 = b(str);
        return b9 instanceof Integer ? ((Integer) b9).intValue() : i9;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j9) {
        Object b9 = b(str);
        return b9 instanceof Long ? ((Long) b9).longValue() : j9;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object b9 = b(str);
        return b9 instanceof String ? (String) b9 : str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object b9 = b(str);
        Set c1428f = b9 instanceof Set ? (Set) b9 : new C1428f(0);
        return c1428f.size() > 0 ? c1428f : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f5297b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f5297b.remove(onSharedPreferenceChangeListener);
    }
}

package N0;

import B.AbstractC0025m0;
import android.content.SharedPreferences;
import e3.InterfaceC0922a;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f2197a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f2198b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final String f2199c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0922a f2200d;

    /* renamed from: e, reason: collision with root package name */
    public final e3.d f2201e;

    public f(String str, SharedPreferences sharedPreferences, InterfaceC0922a interfaceC0922a, e3.d dVar) {
        this.f2199c = str;
        this.f2197a = sharedPreferences;
        this.f2200d = interfaceC0922a;
        this.f2201e = dVar;
    }

    public static boolean c(String str) {
        if (!"__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) && !"__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str)) {
            return false;
        }
        return true;
    }

    public final String a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(r3.f.b(this.f2201e.a(str.getBytes(StandardCharsets.UTF_8), this.f2199c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e5) {
                throw new AssertionError(e5);
            }
        } catch (GeneralSecurityException e6) {
            throw new SecurityException("Could not encrypt key. " + e6.getMessage(), e6);
        }
    }

    public final Object b(String str) {
        c cVar;
        if (!c(str)) {
            if (str == null) {
                str = "__NULL__";
            }
            try {
                String a6 = a(str);
                String string = this.f2197a.getString(a6, null);
                if (string != null) {
                    byte[] a7 = r3.f.a(string);
                    InterfaceC0922a interfaceC0922a = this.f2200d;
                    Charset charset = StandardCharsets.UTF_8;
                    ByteBuffer wrap = ByteBuffer.wrap(interfaceC0922a.b(a7, a6.getBytes(charset)));
                    boolean z3 = false;
                    wrap.position(0);
                    int i6 = wrap.getInt();
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    if (i6 != 4) {
                                        if (i6 != 5) {
                                            cVar = null;
                                        } else {
                                            cVar = c.BOOLEAN;
                                        }
                                    } else {
                                        cVar = c.FLOAT;
                                    }
                                } else {
                                    cVar = c.LONG;
                                }
                            } else {
                                cVar = c.INT;
                            }
                        } else {
                            cVar = c.STRING_SET;
                        }
                    } else {
                        cVar = c.STRING;
                    }
                    if (cVar != null) {
                        switch (a.f2192a[cVar.ordinal()]) {
                            case 1:
                                int i7 = wrap.getInt();
                                ByteBuffer slice = wrap.slice();
                                wrap.limit(i7);
                                String charBuffer = charset.decode(slice).toString();
                                if (!charBuffer.equals("__NULL__")) {
                                    return charBuffer;
                                }
                                break;
                            case 2:
                                return Integer.valueOf(wrap.getInt());
                            case 3:
                                return Long.valueOf(wrap.getLong());
                            case 4:
                                return Float.valueOf(wrap.getFloat());
                            case 5:
                                if (wrap.get() != 0) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                Y.g gVar = new Y.g(0);
                                while (wrap.hasRemaining()) {
                                    int i8 = wrap.getInt();
                                    ByteBuffer slice2 = wrap.slice();
                                    slice2.limit(i8);
                                    wrap.position(wrap.position() + i8);
                                    gVar.add(StandardCharsets.UTF_8.decode(slice2).toString());
                                }
                                if (gVar.f5244M != 1 || !"__NULL__".equals(gVar.f5243L[0])) {
                                    return gVar;
                                }
                                break;
                            default:
                                throw new SecurityException("Unhandled type for encrypted pref value: " + cVar);
                        }
                    } else {
                        throw new SecurityException("Unknown type ID for encrypted pref value: " + i6);
                    }
                }
                return null;
            } catch (GeneralSecurityException e5) {
                throw new SecurityException("Could not decrypt value. " + e5.getMessage(), e5);
            }
        }
        throw new SecurityException(AbstractC0025m0.l(str, " is a reserved key for the encryption keyset."));
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (!c(str)) {
            return this.f2197a.contains(a(str));
        }
        throw new SecurityException(AbstractC0025m0.l(str, " is a reserved key for the encryption keyset."));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new b(this, this.f2197a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : this.f2197a.getAll().entrySet()) {
            if (!c(entry.getKey())) {
                try {
                    String str = new String(this.f2201e.b(r3.f.a(entry.getKey()), this.f2199c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    hashMap.put(str, b(str));
                } catch (GeneralSecurityException e5) {
                    throw new SecurityException("Could not decrypt key. " + e5.getMessage(), e5);
                }
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z3) {
        Object b6 = b(str);
        if (b6 instanceof Boolean) {
            return ((Boolean) b6).booleanValue();
        }
        return z3;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        Object b6 = b(str);
        if (b6 instanceof Float) {
            return ((Float) b6).floatValue();
        }
        return f2;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i6) {
        Object b6 = b(str);
        if (b6 instanceof Integer) {
            return ((Integer) b6).intValue();
        }
        return i6;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        Object b6 = b(str);
        if (b6 instanceof Long) {
            return ((Long) b6).longValue();
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object b6 = b(str);
        if (b6 instanceof String) {
            return (String) b6;
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Set gVar;
        Object b6 = b(str);
        if (b6 instanceof Set) {
            gVar = (Set) b6;
        } else {
            gVar = new Y.g(0);
        }
        if (gVar.size() > 0) {
            return gVar;
        }
        return set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2198b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2198b.remove(onSharedPreferenceChangeListener);
    }
}

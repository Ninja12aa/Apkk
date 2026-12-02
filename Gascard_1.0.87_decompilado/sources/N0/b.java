package N0;

import B.AbstractC0025m0;
import android.content.SharedPreferences;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements SharedPreferences.Editor {

    /* renamed from: a, reason: collision with root package name */
    public final f f2193a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences.Editor f2194b;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f2196d = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f2195c = new CopyOnWriteArrayList();

    public b(f fVar, SharedPreferences.Editor editor) {
        this.f2193a = fVar;
        this.f2194b = editor;
    }

    public final void a() {
        if (this.f2196d.getAndSet(false)) {
            f fVar = this.f2193a;
            for (String str : ((HashMap) fVar.getAll()).keySet()) {
                if (!this.f2195c.contains(str) && !f.c(str)) {
                    this.f2194b.remove(fVar.a(str));
                }
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        a();
        this.f2194b.apply();
        b();
        this.f2195c.clear();
    }

    public final void b() {
        f fVar = this.f2193a;
        Iterator it = fVar.f2198b.iterator();
        while (it.hasNext()) {
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
            Iterator it2 = this.f2195c.iterator();
            while (it2.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(fVar, (String) it2.next());
            }
        }
    }

    public final void c(String str, byte[] bArr) {
        f fVar = this.f2193a;
        fVar.getClass();
        if (!f.c(str)) {
            this.f2195c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                String a6 = fVar.a(str);
                try {
                    Pair pair = new Pair(a6, new String(r3.f.b(fVar.f2200d.a(bArr, a6.getBytes(StandardCharsets.UTF_8))), "US-ASCII"));
                    this.f2194b.putString((String) pair.first, (String) pair.second);
                    return;
                } catch (UnsupportedEncodingException e5) {
                    throw new AssertionError(e5);
                }
            } catch (GeneralSecurityException e6) {
                throw new SecurityException("Could not encrypt data: " + e6.getMessage(), e6);
            }
        }
        throw new SecurityException(AbstractC0025m0.l(str, " is a reserved key for the encryption keyset."));
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f2196d.set(true);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f2195c;
        a();
        try {
            return this.f2194b.commit();
        } finally {
            b();
            copyOnWriteArrayList.clear();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z3) {
        ByteBuffer allocate = ByteBuffer.allocate(5);
        allocate.putInt(c.BOOLEAN.a());
        allocate.put(z3 ? (byte) 1 : (byte) 0);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f2) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(c.FLOAT.a());
        allocate.putFloat(f2);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i6) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(c.INT.a());
        allocate.putInt(i6);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        ByteBuffer allocate = ByteBuffer.allocate(12);
        allocate.putInt(c.LONG.a());
        allocate.putLong(j);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            str2 = "__NULL__";
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        ByteBuffer allocate = ByteBuffer.allocate(length + 8);
        allocate.putInt(c.STRING.a());
        allocate.putInt(length);
        allocate.put(bytes);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        if (set == null) {
            set = new Y.g(0);
            set.add("__NULL__");
        }
        ArrayList arrayList = new ArrayList(set.size());
        int size = set.size() * 4;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
            arrayList.add(bytes);
            size += bytes.length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(size + 4);
        allocate.putInt(c.STRING_SET.a());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        f fVar = this.f2193a;
        fVar.getClass();
        if (!f.c(str)) {
            this.f2194b.remove(fVar.a(str));
            this.f2195c.add(str);
            return this;
        }
        throw new SecurityException(AbstractC0025m0.l(str, " is a reserved key for the encryption keyset."));
    }
}

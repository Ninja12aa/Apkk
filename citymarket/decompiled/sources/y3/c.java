package y3;

import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class c implements u3.c {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f36250a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.z f36251b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(SharedPreferences sharedPreferences) {
        this(sharedPreferences, null);
        aa.k.f(sharedPreferences, "preferences");
    }

    @Override // u3.c
    public void a(String str) {
        this.f36250a.edit().remove(str).apply();
    }

    @Override // u3.c
    public boolean b(String str, boolean z10) {
        return this.f36250a.getBoolean(str, z10);
    }

    @Override // u3.c
    public long c(String str, long j10) {
        return this.f36250a.getLong(str, j10);
    }

    @Override // u3.c
    public void clear() {
        this.f36250a.edit().clear().apply();
    }

    @Override // u3.c
    public String d(String str, String str2) {
        aa.k.f(str2, "defaultValue");
        String string = this.f36250a.getString(str, str2);
        return string == null ? str2 : string;
    }

    @Override // u3.c
    public int e(String str, int i10) {
        return this.f36250a.getInt(str, i10);
    }

    @Override // u3.c
    public String getString(String str) {
        return d(str, "");
    }

    @Override // u3.c
    public void setBoolean(String str, boolean z10) {
        this.f36250a.edit().putBoolean(str, z10).apply();
    }

    @Override // u3.c
    public void setInt(String str, int i10) {
        this.f36250a.edit().putInt(str, i10).apply();
    }

    @Override // u3.c
    public void setLong(String str, long j10) {
        this.f36250a.edit().putLong(str, j10).apply();
    }

    @Override // u3.c
    public void setString(String str, String str2) {
        this.f36250a.edit().putString(str, str2).apply();
    }

    public c(SharedPreferences sharedPreferences, e3.z zVar) {
        aa.k.f(sharedPreferences, "preferences");
        this.f36250a = sharedPreferences;
        this.f36251b = zVar;
    }
}

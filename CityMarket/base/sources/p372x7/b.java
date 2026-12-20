package p372x7;

import p293s7.e;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_AppData.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f37388f;

    public b(String str, String str2, String str3, String str4, int i10, e eVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f37383a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f37384b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f37385c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f37386d = str4;
        this.f37387e = i10;
        if (eVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f37388f = eVar;
    }

    @Override // x7.e.a
    public final String a() {
        return this.f37383a;
    }

    @Override // x7.e.a
    public final int b() {
        return this.f37387e;
    }

    @Override // x7.e.a
    public final e c() {
        return this.f37388f;
    }

    @Override // x7.e.a
    public final String d() {
        return this.f37386d;
    }

    @Override // x7.e.a
    public final String e() {
        return this.f37384b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.a)) {
            return false;
        }
        e.a aVar = (e.a) obj;
        return this.f37383a.equals(aVar.a()) && this.f37384b.equals(aVar.e()) && this.f37385c.equals(aVar.f()) && this.f37386d.equals(aVar.d()) && this.f37387e == aVar.b() && this.f37388f.equals(aVar.c());
    }

    @Override // x7.e.a
    public final String f() {
        return this.f37385c;
    }

    public final int hashCode() {
        return ((((((((((this.f37383a.hashCode() ^ 1000003) * 1000003) ^ this.f37384b.hashCode()) * 1000003) ^ this.f37385c.hashCode()) * 1000003) ^ this.f37386d.hashCode()) * 1000003) ^ this.f37387e) * 1000003) ^ this.f37388f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f37383a + ", versionCode=" + this.f37384b + ", versionName=" + this.f37385c + ", installUuid=" + this.f37386d + ", deliveryMechanism=" + this.f37387e + ", developmentPlatformProvider=" + this.f37388f + "}";
    }
}

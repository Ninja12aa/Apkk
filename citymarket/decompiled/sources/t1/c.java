package t1;

/* loaded from: classes.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip");


    /* renamed from: a, reason: collision with root package name */
    public final String f34222a;

    c(String str) {
        this.f34222a = str;
    }

    public String b() {
        return ".temp" + this.f34222a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f34222a;
    }
}

package d8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f11484a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f11485b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f11486c;

    /* JADX INFO: Fake field, exist only in values array */
    e EF0;

    static {
        e eVar = new e("CR", 0);
        e eVar2 = new e("CRLF", 1);
        f11484a = eVar2;
        e eVar3 = new e("LF", 2);
        f11485b = eVar3;
        f11486c = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f11486c.clone();
    }
}

package Y6;

import org.apache.tika.mime.MimeTypes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f8034a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a[] f8035b;

    static {
        a aVar = new a("PLAIN_TEXT", 0);
        f8034a = aVar;
        f8035b = new a[]{aVar};
    }

    public static a a(String str) {
        for (a aVar : values()) {
            aVar.getClass();
            if (MimeTypes.PLAIN_TEXT.equals(str)) {
                return aVar;
            }
        }
        throw new NoSuchFieldException(U4.e.h("No such ClipboardContentFormat: ", str));
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f8035b.clone();
    }
}

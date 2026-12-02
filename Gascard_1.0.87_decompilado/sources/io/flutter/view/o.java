package io.flutter.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o {
    private static final /* synthetic */ o[] $VALUES;
    public static final o LOCALE;
    public static final o SPELLOUT;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, io.flutter.view.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, io.flutter.view.o] */
    static {
        ?? r02 = new Enum("SPELLOUT", 0);
        SPELLOUT = r02;
        ?? r12 = new Enum("LOCALE", 1);
        LOCALE = r12;
        $VALUES = new o[]{r02, r12};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}

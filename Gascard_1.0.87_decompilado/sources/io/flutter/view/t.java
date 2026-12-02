package io.flutter.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t manual;
    public static final t resetInBackground;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, io.flutter.view.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, io.flutter.view.t] */
    static {
        ?? r02 = new Enum("manual", 0);
        manual = r02;
        ?? r12 = new Enum("resetInBackground", 1);
        resetInBackground = r12;
        $VALUES = new t[]{r02, r12};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}

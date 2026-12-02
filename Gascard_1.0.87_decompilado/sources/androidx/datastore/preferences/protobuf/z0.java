package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z0 {
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 ASCENDING;
    public static final z0 DESCENDING;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.z0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.z0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("ASCENDING", 0);
        ASCENDING = r02;
        ?? r12 = new Enum("DESCENDING", 1);
        DESCENDING = r12;
        $VALUES = new z0[]{r02, r12};
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}

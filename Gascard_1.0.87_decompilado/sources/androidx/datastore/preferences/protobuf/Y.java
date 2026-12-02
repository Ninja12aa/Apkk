package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y {
    private static final /* synthetic */ Y[] $VALUES;
    public static final Y EDITIONS;
    public static final Y PROTO2;
    public static final Y PROTO3;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.Y, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.Y, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.preferences.protobuf.Y, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PROTO2", 0);
        PROTO2 = r02;
        ?? r12 = new Enum("PROTO3", 1);
        PROTO3 = r12;
        ?? r22 = new Enum("EDITIONS", 2);
        EDITIONS = r22;
        $VALUES = new Y[]{r02, r12, r22};
    }

    public static Y valueOf(String str) {
        return (Y) Enum.valueOf(Y.class, str);
    }

    public static Y[] values() {
        return (Y[]) $VALUES.clone();
    }
}

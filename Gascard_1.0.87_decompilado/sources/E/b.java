package E;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b DYNAMIC_RANGE;
    public static final b FPS_RANGE;
    public static final b IMAGE_FORMAT;
    public static final b VIDEO_STABILIZATION;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, E.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, E.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, E.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, E.b] */
    static {
        ?? r02 = new Enum("DYNAMIC_RANGE", 0);
        DYNAMIC_RANGE = r02;
        ?? r12 = new Enum("FPS_RANGE", 1);
        FPS_RANGE = r12;
        ?? r22 = new Enum("VIDEO_STABILIZATION", 2);
        VIDEO_STABILIZATION = r22;
        ?? r32 = new Enum("IMAGE_FORMAT", 3);
        IMAGE_FORMAT = r32;
        b[] bVarArr = {r02, r12, r22, r32};
        $VALUES = bVarArr;
        $ENTRIES = AbstractC0522q.a(bVarArr);
    }

    public static InterfaceC1928a a() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}

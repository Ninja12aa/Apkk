package H;

import P2.AbstractC0522q;
import android.util.Size;
import com.google.android.libraries.barhopper.RecognitionOptions;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L0 {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ L0[] $VALUES;
    public static final L0 MAXIMUM;
    public static final L0 MAXIMUM_16_9;
    public static final L0 MAXIMUM_4_3;
    public static final L0 NOT_SUPPORT;
    public static final L0 PREVIEW;
    public static final L0 RECORD;
    public static final L0 S1080P_16_9;
    public static final L0 S1080P_4_3;
    public static final L0 S1440P_16_9;
    public static final L0 S1440P_4_3;
    public static final L0 S720P_16_9;
    public static final L0 UHD;
    public static final L0 ULTRA_MAXIMUM;
    public static final L0 VGA;
    public static final L0 X_VGA;
    private final int id;
    private final Size relatedFixedSize;

    static {
        L0 l02 = new L0("VGA", 0, 0, new Size(640, 480));
        VGA = l02;
        L0 l03 = new L0("X_VGA", 1, 1, new Size(RecognitionOptions.UPC_E, 768));
        X_VGA = l03;
        L0 l04 = new L0("S720P_16_9", 2, 2, new Size(1280, 720));
        S720P_16_9 = l04;
        L0 l05 = new L0("PREVIEW", 3, 3, null);
        PREVIEW = l05;
        L0 l06 = new L0("S1080P_4_3", 4, 4, new Size(1440, 1080));
        S1080P_4_3 = l06;
        L0 l07 = new L0("S1080P_16_9", 5, 5, new Size(1920, 1080));
        S1080P_16_9 = l07;
        L0 l08 = new L0("S1440P_4_3", 6, 6, new Size(1920, 1440));
        S1440P_4_3 = l08;
        L0 l09 = new L0("S1440P_16_9", 7, 7, new Size(2560, 1440));
        S1440P_16_9 = l09;
        L0 l010 = new L0("UHD", 8, 8, new Size(3840, 2160));
        UHD = l010;
        L0 l011 = new L0("RECORD", 9, 9, null);
        RECORD = l011;
        L0 l012 = new L0("MAXIMUM", 10, 10, null);
        MAXIMUM = l012;
        L0 l013 = new L0("MAXIMUM_4_3", 11, 11, null);
        MAXIMUM_4_3 = l013;
        L0 l014 = new L0("MAXIMUM_16_9", 12, 12, null);
        MAXIMUM_16_9 = l014;
        L0 l015 = new L0("ULTRA_MAXIMUM", 13, 13, null);
        ULTRA_MAXIMUM = l015;
        L0 l016 = new L0("NOT_SUPPORT", 14, 14, null);
        NOT_SUPPORT = l016;
        L0[] l0Arr = {l02, l03, l04, l05, l06, l07, l08, l09, l010, l011, l012, l013, l014, l015, l016};
        $VALUES = l0Arr;
        $ENTRIES = AbstractC0522q.a(l0Arr);
    }

    public L0(String str, int i6, int i7, Size size) {
        this.id = i7;
        this.relatedFixedSize = size;
    }

    public static L0 valueOf(String str) {
        return (L0) Enum.valueOf(L0.class, str);
    }

    public static L0[] values() {
        return (L0[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }

    public final Size b() {
        return this.relatedFixedSize;
    }
}

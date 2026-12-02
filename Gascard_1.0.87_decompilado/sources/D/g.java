package D;

import P2.AbstractC0522q;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import com.google.android.libraries.barhopper.RecognitionOptions;
import s5.C1677e;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final e Companion;
    public static final g IMAGE_CAPTURE;
    public static final g PREVIEW;
    public static final g STREAM_SHARING;
    public static final g UNDEFINED;
    public static final g VIDEO_CAPTURE;
    private final int defaultImageFormat;
    private final Class<?> surfaceClass;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, D.e] */
    static {
        g gVar = new g("PREVIEW", 0, SurfaceHolder.class, 34);
        PREVIEW = gVar;
        g gVar2 = new g("IMAGE_CAPTURE", 1, null, RecognitionOptions.QR_CODE);
        IMAGE_CAPTURE = gVar2;
        g gVar3 = new g("VIDEO_CAPTURE", 2, MediaCodec.class, 34);
        VIDEO_CAPTURE = gVar3;
        g gVar4 = new g("STREAM_SHARING", 3, SurfaceTexture.class, 34);
        STREAM_SHARING = gVar4;
        g gVar5 = new g("UNDEFINED", 4, null, 34);
        UNDEFINED = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        $VALUES = gVarArr;
        $ENTRIES = AbstractC0522q.a(gVarArr);
        Companion = new Object();
    }

    public g(String str, int i6, Class cls, int i7) {
        this.surfaceClass = cls;
        this.defaultImageFormat = i7;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final Class a() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i6 = f.f737a[ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            return "Undefined";
                        }
                        throw new C1677e();
                    }
                    return "StreamSharing";
                }
                return "VideoCapture";
            }
            return "ImageCapture";
        }
        return "Preview";
    }
}

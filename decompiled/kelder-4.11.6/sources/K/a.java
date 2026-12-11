package K;

import B.r0;
import D.C0087j;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Size;
import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2178S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f2179T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f2178S = i5;
        this.f2179T = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2178S) {
            case 0:
                C0087j c0087j = (C0087j) obj2;
                ((b) this.f2179T).getClass();
                Class cls = ((C0087j) obj).f1123a.j;
                int i5 = 1;
                int i6 = cls == MediaCodec.class ? 2 : cls == r0.class ? 0 : 1;
                Class cls2 = c0087j.f1123a.j;
                if (cls2 == MediaCodec.class) {
                    i5 = 2;
                } else if (cls2 == r0.class) {
                    i5 = 0;
                }
                return i6 - i5;
            default:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                int width = size.getWidth();
                Rect rect = (Rect) this.f2179T;
                return (Math.abs(size.getHeight() - rect.height()) + Math.abs(width - rect.width())) - (Math.abs(size2.getHeight() - rect.height()) + Math.abs(size2.getWidth() - rect.width()));
        }
    }
}

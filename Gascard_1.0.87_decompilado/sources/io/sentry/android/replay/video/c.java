package io.sentry.android.replay.video;

import G5.i;
import G5.j;
import O5.h;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public static final c f9747H = new j(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z3 = false;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        i.e("getCodecInfos(...)", codecInfos);
        int length = codecInfos.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            String name = codecInfos[i6].getName();
            i.e("getName(...)", name);
            if (h.h(name, "c2.exynos", false)) {
                z3 = true;
                break;
            }
            i6++;
        }
        return Boolean.valueOf(z3);
    }
}

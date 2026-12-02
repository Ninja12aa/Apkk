package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Paint;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends G5.j implements Function0 {

    /* renamed from: L, reason: collision with root package name */
    public static final e f9720L;

    /* renamed from: M, reason: collision with root package name */
    public static final e f9721M;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9722H;

    static {
        int i6 = 0;
        f9720L = new e(i6, 0);
        f9721M = new e(i6, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i6, int i7) {
        super(i6);
        this.f9722H = i7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9722H) {
            case 0:
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            default:
                return new Paint();
        }
    }
}

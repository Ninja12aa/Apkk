package io.sentry.android.replay.util;

import O2.N0;
import androidx.compose.ui.text.TextLayoutResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements m {

    /* renamed from: H, reason: collision with root package name */
    public final TextLayoutResult f9713H;

    static {
        int i6 = TextLayoutResult.$stable;
    }

    public b(TextLayoutResult textLayoutResult) {
        this.f9713H = textLayoutResult;
    }

    public final boolean a() {
        if (this.f9713H.getMultiParagraph().getWidth() > ((int) (this.f9713H.getSize-YbymL2g() >> 32))) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.android.replay.util.m
    public final int d() {
        return this.f9713H.getLineCount();
    }

    @Override // io.sentry.android.replay.util.m
    public final float e(int i6) {
        if (a()) {
            return this.f9713H.getMultiParagraph().getLineWidth(i6);
        }
        return this.f9713H.getLineRight(i6);
    }

    @Override // io.sentry.android.replay.util.m
    public final Integer i() {
        return null;
    }

    @Override // io.sentry.android.replay.util.m
    public final int j(int i6) {
        return N0.a(this.f9713H.getLineTop(i6));
    }

    @Override // io.sentry.android.replay.util.m
    public final int p(int i6) {
        return N0.a(this.f9713H.getLineBottom(i6));
    }

    @Override // io.sentry.android.replay.util.m
    public final float q(int i6) {
        if (a()) {
            return 0.0f;
        }
        return this.f9713H.getLineLeft(i6);
    }
}

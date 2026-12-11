package io.sentry.android.replay.util;

import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: Nodes.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lio/sentry/android/replay/util/ComposeTextLayout;", "Lio/sentry/android/replay/util/TextLayout;", "layout", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "dominantTextColor", "", "getDominantTextColor", "()Ljava/lang/Integer;", "getLayout$sentry_android_replay_release", "()Landroidx/compose/ui/text/TextLayoutResult;", "lineCount", "getLineCount", "()I", "paragraphWidthExceedsNode", "", "getParagraphWidthExceedsNode", "()Z", "getLineBottom", "line", "getLineLeft", "", "getLineRight", "getLineTop", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ComposeTextLayout implements TextLayout {
    public static final int $stable = TextLayoutResult.$stable;
    private final TextLayoutResult layout;

    @Override // io.sentry.android.replay.util.TextLayout
    public Integer getDominantTextColor() {
        return null;
    }

    public ComposeTextLayout(TextLayoutResult layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.layout = layout;
    }

    /* renamed from: getLayout$sentry_android_replay_release, reason: from getter */
    public final TextLayoutResult getLayout() {
        return this.layout;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineCount() {
        return this.layout.getLineCount();
    }

    private final boolean getParagraphWidthExceedsNode() {
        return this.layout.getMultiParagraph().getWidth() > ((float) ((int) (this.layout.getSize-YbymL2g() >> 32)));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineLeft(int line) {
        if (getParagraphWidthExceedsNode()) {
            return 0.0f;
        }
        return this.layout.getLineLeft(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineRight(int line) {
        if (getParagraphWidthExceedsNode()) {
            return this.layout.getMultiParagraph().getLineWidth(line);
        }
        return this.layout.getLineRight(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineTop(int line) {
        return MathKt.roundToInt(this.layout.getLineTop(line));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineBottom(int line) {
        return MathKt.roundToInt(this.layout.getLineBottom(line));
    }
}

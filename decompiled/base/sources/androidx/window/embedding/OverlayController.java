package androidx.window.embedding;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: OverlayController.kt */
/* loaded from: classes.dex */
public final class OverlayController {
    public static final Companion Companion = new Companion(null);
    private final EmbeddingBackend backend;

    public static final OverlayController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public OverlayController(EmbeddingBackend backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.backend = backend;
    }

    public final Bundle setOverlayCreateParams$window_release(Bundle options, OverlayCreateParams overlayCreateParams) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(overlayCreateParams, "overlayCreateParams");
        return this.backend.setOverlayCreateParams(options, overlayCreateParams);
    }

    public final void setOverlayAttributesCalculator(Function1<? super OverlayAttributesCalculatorParams, OverlayAttributes> calculator) {
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        this.backend.setOverlayAttributesCalculator(calculator);
    }

    public final void clearOverlayAttributesCalculator() {
        this.backend.clearOverlayAttributesCalculator();
    }

    public final void updateOverlayAttributes(String overlayTag, OverlayAttributes overlayAttributes) {
        Intrinsics.checkNotNullParameter(overlayTag, "overlayTag");
        Intrinsics.checkNotNullParameter(overlayAttributes, "overlayAttributes");
        this.backend.updateOverlayAttributes(overlayTag, overlayAttributes);
    }

    public final Flow<OverlayInfo> overlayInfo(String overlayTag) {
        Intrinsics.checkNotNullParameter(overlayTag, "overlayTag");
        return FlowKt.callbackFlow(new OverlayController$overlayInfo$1(this, overlayTag, null));
    }

    /* compiled from: OverlayController.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OverlayController getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new OverlayController(EmbeddingBackend.Companion.getInstance(context));
        }
    }
}

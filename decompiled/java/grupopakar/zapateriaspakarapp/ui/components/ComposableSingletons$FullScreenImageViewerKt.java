package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SubcomposeAsyncImageScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FullScreenImageViewer.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$FullScreenImageViewerKt {
    public static final ComposableSingletons$FullScreenImageViewerKt INSTANCE = new ComposableSingletons$FullScreenImageViewerKt();

    /* renamed from: lambda$-1858292327, reason: not valid java name */
    private static Function4<SubcomposeAsyncImageScope, AsyncImagePainter.State.Loading, Composer, Integer, Unit> f87lambda$1858292327 = ComposableLambdaKt.composableLambdaInstance(-1858292327, false, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$FullScreenImageViewerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda__1858292327$lambda$0;
            lambda__1858292327$lambda$0 = ComposableSingletons$FullScreenImageViewerKt.lambda__1858292327$lambda$0((SubcomposeAsyncImageScope) obj, (AsyncImagePainter.State.Loading) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            return lambda__1858292327$lambda$0;
        }
    });

    /* renamed from: getLambda$-1858292327$composeApp_release, reason: not valid java name */
    public final Function4<SubcomposeAsyncImageScope, AsyncImagePainter.State.Loading, Composer, Integer, Unit> m8442getLambda$1858292327$composeApp_release() {
        return f87lambda$1858292327;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1858292327$lambda$0(SubcomposeAsyncImageScope SubcomposeAsyncImage, AsyncImagePainter.State.Loading it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!composer.shouldExecute((i & 129) != 128, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1858292327, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$FullScreenImageViewerKt.lambda$-1858292327.<anonymous> (FullScreenImageViewer.kt:46)");
            }
            ProgressIndicatorKt.m2477CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

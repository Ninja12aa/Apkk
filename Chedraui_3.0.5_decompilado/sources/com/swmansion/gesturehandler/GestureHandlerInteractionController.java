package com.swmansion.gesturehandler;

/* loaded from: classes2.dex */
public interface GestureHandlerInteractionController {
    boolean shouldHandlerBeCancelledBy(GestureHandler handler, GestureHandler otherHandler);

    boolean shouldRecognizeSimultaneously(GestureHandler handler, GestureHandler otherHandler);

    boolean shouldRequireHandlerToWaitForFailure(GestureHandler handler, GestureHandler otherHandler);

    boolean shouldWaitForHandlerFailure(GestureHandler handler, GestureHandler otherHandler);
}

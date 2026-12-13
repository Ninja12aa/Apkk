package Q7;

import java.util.concurrent.CancellationException;
import z7.InterfaceC1572f;
import z7.InterfaceC1575i;

/* renamed from: Q7.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0226g0 extends InterfaceC1575i {
    InterfaceC0237p attachChild(r rVar);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    O7.e getChildren();

    InterfaceC0226g0 getParent();

    O invokeOnCompletion(I7.l lVar);

    O invokeOnCompletion(boolean z8, boolean z9, I7.l lVar);

    boolean isActive();

    Object join(InterfaceC1572f interfaceC1572f);

    boolean start();
}

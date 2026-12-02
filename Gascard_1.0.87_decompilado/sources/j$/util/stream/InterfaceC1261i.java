package j$.util.stream;

import j$.util.Spliterator;
import java.util.Iterator;

/* renamed from: j$.util.stream.i, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC1261i extends AutoCloseable {
    boolean isParallel();

    Iterator iterator();

    InterfaceC1261i onClose(Runnable runnable);

    InterfaceC1261i parallel();

    InterfaceC1261i sequential();

    Spliterator spliterator();

    InterfaceC1261i unordered();
}

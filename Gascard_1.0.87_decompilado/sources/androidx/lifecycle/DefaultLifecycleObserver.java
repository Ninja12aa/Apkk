package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface DefaultLifecycleObserver extends InterfaceC0721t {
    default void onCreate(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }

    default void onDestroy(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }

    default void onPause(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }

    default void onResume(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }

    default void onStart(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }

    default void onStop(InterfaceC0722u interfaceC0722u) {
        G5.i.f("owner", interfaceC0722u);
    }
}

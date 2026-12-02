package androidx.camera.core.internal.utils;

/* loaded from: classes.dex */
public interface RingBuffer {

    /* loaded from: classes.dex */
    public interface OnRemoveCallback {
        void onRemove(Object obj);
    }

    Object dequeue();

    void enqueue(Object obj);

    boolean isEmpty();
}

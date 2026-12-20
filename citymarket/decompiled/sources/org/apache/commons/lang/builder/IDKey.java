package org.apache.commons.lang.builder;

/* loaded from: classes3.dex */
final class IDKey {

    /* renamed from: id, reason: collision with root package name */
    private final int f32435id;
    private final Object value;

    public IDKey(Object obj) {
        this.f32435id = System.identityHashCode(obj);
        this.value = obj;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IDKey)) {
            return false;
        }
        IDKey iDKey = (IDKey) obj;
        return this.f32435id == iDKey.f32435id && this.value == iDKey.value;
    }

    public int hashCode() {
        return this.f32435id;
    }
}

package x4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: x4.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1463Y implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1463Y f17521a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1463Y[] f17522b;

    static {
        EnumC1463Y enumC1463Y = new EnumC1463Y("INSTANCE", 0);
        f17521a = enumC1463Y;
        f17522b = new EnumC1463Y[]{enumC1463Y};
    }

    public static EnumC1463Y valueOf(String str) {
        return (EnumC1463Y) Enum.valueOf(EnumC1463Y.class, str);
    }

    public static EnumC1463Y[] values() {
        return (EnumC1463Y[]) f17522b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}

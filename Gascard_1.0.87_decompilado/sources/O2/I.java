package O2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I implements Iterator {
    public static final I zza;
    private static final /* synthetic */ I[] zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, O2.I] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        zza = r02;
        zzb = new I[]{r02};
    }

    public static I[] values() {
        return (I[]) zzb.clone();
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
        AbstractC0236i1.c("no calls to next() since the last call to remove()", false);
    }
}

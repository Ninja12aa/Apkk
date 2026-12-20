package p055d7;

import V6.e;
import V6.p;
import com.google.crypto.tink.c;

/* JADX INFO: renamed from: d7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeySerializer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2687i<KeyT extends e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<KeyT> f26531a;

    /* JADX INFO: renamed from: d7.i$a */
    /* JADX INFO: compiled from: KeySerializer.java */
    public interface a<KeyT extends e> {
        c b(KeyT keyt, p pVar);
    }

    private AbstractC2687i(Class<KeyT> cls) {
        this.f26531a = cls;
    }

    public /* synthetic */ AbstractC2687i(Class cls, int i10) {
        this(cls);
    }

    public abstract c a(KeyT keyt, p pVar);
}

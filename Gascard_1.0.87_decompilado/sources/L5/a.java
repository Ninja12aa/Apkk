package L5;

import P2.AbstractC0533s;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a implements Iterable, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final char f1935H;

    /* renamed from: L, reason: collision with root package name */
    public final char f1936L;

    /* renamed from: M, reason: collision with root package name */
    public final int f1937M = 1;

    public a(char c6, char c7) {
        this.f1935H = c6;
        this.f1936L = (char) AbstractC0533s.a(c6, c7, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f1935H, this.f1936L, this.f1937M);
    }
}

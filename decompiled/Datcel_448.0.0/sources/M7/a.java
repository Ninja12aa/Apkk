package M7;

import java.util.Iterator;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public abstract class a implements Iterable, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final char f4404a;

    /* renamed from: b, reason: collision with root package name */
    public final char f4405b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4406c = 1;

    public a(char c3, char c9) {
        this.f4404a = c3;
        this.f4405b = (char) AbstractC1192f.i(c3, c9, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f4404a, this.f4405b, this.f4406c);
    }
}

package ce;

import java.util.Stack;

/* loaded from: classes3.dex */
public abstract class e implements b {

    /* renamed from: a, reason: collision with root package name */
    private Stack f6033a = new Stack();

    @Override // ce.b
    public String a(String str) {
        String a10;
        int size = this.f6033a.size();
        do {
            size--;
            if (size < 0) {
                return null;
            }
            a10 = ((b) this.f6033a.get(size)).a(str);
        } while (a10 == null);
        return a10;
    }

    public void b(b bVar) {
        this.f6033a.push(bVar);
    }
}

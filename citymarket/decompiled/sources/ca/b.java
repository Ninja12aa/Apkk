package ca;

import aa.k;
import java.util.Random;

/* loaded from: classes3.dex */
public final class b extends ca.a {

    /* renamed from: c, reason: collision with root package name */
    private final a f5886c = new a();

    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // ca.a
    public Random e() {
        Object obj = this.f5886c.get();
        k.e(obj, "implStorage.get()");
        return (Random) obj;
    }
}

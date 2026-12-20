package p107gc;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: gc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2700a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<C2800q3> f28115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2792p1 f28116b = new C2792p1();

    public AbstractC2700a(Set<C2800q3> set) {
        if (set == null) {
            throw new IllegalArgumentException("The supported JWS algorithm set must not be null");
        }
        this.f28115a = Collections.unmodifiableSet(set);
    }
}

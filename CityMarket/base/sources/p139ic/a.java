package p139ic;

import java.util.Collections;
import java.util.Set;
import p107gc.C2757j2;
import p107gc.C2841x3;
import p107gc.P2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<C2757j2> f28873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<C2841x3> f28874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P2 f28875c = new P2();

    public a(Set<C2757j2> set, Set<C2841x3> set2) {
        if (set == null) {
            throw new IllegalArgumentException("The supported JWE algorithm set must not be null");
        }
        this.f28873a = Collections.unmodifiableSet(set);
        if (set2 == null) {
            throw new IllegalArgumentException("The supported encryption methods must not be null");
        }
        this.f28874b = set2;
    }
}

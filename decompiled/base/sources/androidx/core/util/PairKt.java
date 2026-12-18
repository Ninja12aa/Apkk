package androidx.core.util;

/* compiled from: Pair.kt */
/* loaded from: classes.dex */
public final class PairKt {
    public static final <F, S> F component1(Pair<F, S> pair) {
        return (F) pair.first;
    }

    public static final <F, S> S component2(Pair<F, S> pair) {
        return (S) pair.second;
    }

    public static final <F, S> kotlin.Pair toKotlinPair(Pair<F, S> pair) {
        return new kotlin.Pair(pair.first, pair.second);
    }

    public static final <F, S> Pair<F, S> toAndroidXPair(kotlin.Pair pair) {
        return new Pair<>(pair.getFirst(), pair.getSecond());
    }

    public static final <F, S> F component1(android.util.Pair<F, S> pair) {
        return (F) pair.first;
    }

    public static final <F, S> S component2(android.util.Pair<F, S> pair) {
        return (S) pair.second;
    }

    public static final <F, S> kotlin.Pair toKotlinPair(android.util.Pair<F, S> pair) {
        return new kotlin.Pair(pair.first, pair.second);
    }

    public static final <F, S> android.util.Pair<F, S> toAndroidPair(kotlin.Pair pair) {
        return new android.util.Pair<>(pair.getFirst(), pair.getSecond());
    }
}

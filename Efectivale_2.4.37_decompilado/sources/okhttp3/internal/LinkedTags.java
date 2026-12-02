package okhttp3.internal;

import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;
import w5.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
final class LinkedTags<K> extends Tags {

    @NotNull
    private final KClass<K> key;

    @NotNull
    private final Tags next;

    @NotNull
    private final K value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedTags(@NotNull KClass<K> kClass, @NotNull K k6, @NotNull Tags tags) {
        super(null);
        h.f(kClass, "key");
        h.f(k6, "value");
        h.f(tags, "next");
        this.key = kClass;
        this.value = k6;
        this.next = tags;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedTags toString$lambda$0(LinkedTags linkedTags) {
        h.f(linkedTags, "it");
        Tags tags = linkedTags.next;
        if (tags instanceof LinkedTags) {
            return (LinkedTags) tags;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$1(LinkedTags linkedTags) {
        h.f(linkedTags, "it");
        StringBuilder sb = new StringBuilder();
        sb.append(linkedTags.key);
        sb.append('=');
        sb.append(linkedTags.value);
        return sb.toString();
    }

    @Override // okhttp3.internal.Tags
    @Nullable
    public <T> T get(@NotNull KClass<T> kClass) {
        h.f(kClass, "key");
        if (h.a(kClass, this.key)) {
            return (T) r5.a.a(kClass).cast(this.value);
        }
        return (T) this.next.get(kClass);
    }

    @Override // okhttp3.internal.Tags
    @NotNull
    public <T> Tags plus(@NotNull KClass<T> kClass, @Nullable T t6) {
        Tags linkedTags;
        h.f(kClass, "key");
        if (h.a(kClass, this.key)) {
            linkedTags = this.next;
        } else {
            Tags plus = this.next.plus(kClass, null);
            if (plus == this.next) {
                linkedTags = this;
            } else {
                linkedTags = new LinkedTags(this.key, this.value, plus);
            }
        }
        if (t6 != null) {
            return new LinkedTags(kClass, t6, linkedTags);
        }
        return linkedTags;
    }

    @NotNull
    public String toString() {
        return m.L(m.P(g.n(g.f(this, new Function1() { // from class: okhttp3.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LinkedTags string$lambda$0;
                string$lambda$0 = LinkedTags.toString$lambda$0((LinkedTags) obj);
                return string$lambda$0;
            }
        }))), null, "{", "}", 0, null, new Function1() { // from class: okhttp3.internal.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence string$lambda$1;
                string$lambda$1 = LinkedTags.toString$lambda$1((LinkedTags) obj);
                return string$lambda$1;
            }
        }, 25, null);
    }
}

package io.sentry;

import java.util.Objects;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1191z {

    /* renamed from: a, reason: collision with root package name */
    public final String f10489a;

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f10490b;

    public C1191z(String str) {
        Pattern pattern;
        this.f10489a = str;
        try {
            pattern = Pattern.compile(str);
        } catch (Throwable unused) {
            Sentry.getCurrentScopes().getOptions().getLogger().r(SentryLevel.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", str);
            pattern = null;
        }
        this.f10490b = pattern;
    }

    public final boolean equals(Object obj) {
        if (obj != null && C1191z.class == obj.getClass()) {
            return Objects.equals(this.f10489a, ((C1191z) obj).f10489a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f10489a);
    }
}

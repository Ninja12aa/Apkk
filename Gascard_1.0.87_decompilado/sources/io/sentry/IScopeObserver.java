package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface IScopeObserver {
    void a(Map map);

    void addBreadcrumb(Breadcrumb breadcrumb);

    void b(Collection collection);

    void c();

    void d(Request request);

    void e(Map map);

    void f(Attachment attachment);

    void g(w1 w1Var, Scope scope);

    void h(Contexts contexts);

    void removeExtra(String str);

    void removeTag(String str);

    void setExtra(String str, String str2);

    void setFingerprint(List list);

    void setLevel(SentryLevel sentryLevel);

    void setReplayId(SentryId sentryId);

    void setTag(String str, String str2);

    void setTransaction(String str);

    void setUser(User user);
}

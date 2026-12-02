package io.sentry.android.ndk;

/* loaded from: classes2.dex */
interface INativeScope {
    void addBreadcrumb(String level, String message, String category, String type, String timestamp, String data);

    void removeExtra(String key);

    void removeTag(String key);

    void removeUser();

    void setExtra(String key, String value);

    void setTag(String key, String value);

    void setUser(String id, String email, String ipAddress, String username);
}

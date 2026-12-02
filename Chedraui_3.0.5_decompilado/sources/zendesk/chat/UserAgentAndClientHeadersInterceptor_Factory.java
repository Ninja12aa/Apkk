package zendesk.chat;

import dagger.internal.Factory;

/* loaded from: classes3.dex */
public final class UserAgentAndClientHeadersInterceptor_Factory implements Factory<UserAgentAndClientHeadersInterceptor> {
    private static final UserAgentAndClientHeadersInterceptor_Factory INSTANCE = new UserAgentAndClientHeadersInterceptor_Factory();

    @Override // javax.inject.Provider
    public UserAgentAndClientHeadersInterceptor get() {
        return new UserAgentAndClientHeadersInterceptor();
    }

    public static UserAgentAndClientHeadersInterceptor_Factory create() {
        return INSTANCE;
    }

    public static UserAgentAndClientHeadersInterceptor newInstance() {
        return new UserAgentAndClientHeadersInterceptor();
    }
}

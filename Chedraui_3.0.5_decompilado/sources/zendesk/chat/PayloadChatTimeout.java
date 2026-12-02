package zendesk.chat;

import com.google.android.gms.common.Scopes;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
final class PayloadChatTimeout {
    private static final List<String> PATH = Arrays.asList("root", "livechat", Scopes.PROFILE);

    @SerializedName("disconnect_timeout$int")
    private final long timeout;

    static PathValue defaultValues() {
        return new PathValue(PATH, new PayloadChatTimeout(60, TimeUnit.MINUTES));
    }

    private PayloadChatTimeout(int i, TimeUnit timeUnit) {
        this.timeout = TimeUnit.SECONDS.convert(i, timeUnit);
    }

    public long getTimeout() {
        return this.timeout;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.timeout == ((PayloadChatTimeout) obj).timeout;
    }

    public int hashCode() {
        long j = this.timeout;
        return (int) (j ^ (j >>> 32));
    }
}

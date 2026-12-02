package zendesk.chat;

import com.zendesk.util.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import javax.inject.Inject;

/* loaded from: classes3.dex */
class ChatLogBlacklister {
    private static final String BLACKLISTED_LOG_IDS_KEY = "blacklisted_log_ids";
    private final BaseStorage baseStorage;
    private final Set<String> blacklistedLogIds;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatLogBlacklister(BaseStorage baseStorage) {
        this.baseStorage = baseStorage;
        this.blacklistedLogIds = new HashSet(StringUtils.fromCsv(baseStorage.get(BLACKLISTED_LOG_IDS_KEY)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void blacklist(ChatLog chatLog) {
        if (this.blacklistedLogIds.add(chatLog.getId())) {
            this.baseStorage.put(BLACKLISTED_LOG_IDS_KEY, StringUtils.toCsvString(new ArrayList(this.blacklistedLogIds)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isBlackListed(ChatLog chatLog) {
        return this.blacklistedLogIds.contains(chatLog.getId());
    }
}

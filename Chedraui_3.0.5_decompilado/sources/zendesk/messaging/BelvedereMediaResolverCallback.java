package zendesk.messaging;

import com.zendesk.logger.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import zendesk.belvedere.Callback;
import zendesk.belvedere.MediaResult;

@MessagingActivityScope
/* loaded from: classes3.dex */
public class BelvedereMediaResolverCallback extends Callback<List<MediaResult>> {
    private static final String LOG_TAG = "BelvedereMediaResolverCallback";
    private final EventFactory eventFactory;
    private final EventListener eventListener;

    @Inject
    public BelvedereMediaResolverCallback(EventListener eventListener, EventFactory eventFactory) {
        this.eventListener = eventListener;
        this.eventFactory = eventFactory;
    }

    @Override // zendesk.belvedere.Callback
    public void success(List<MediaResult> list) {
        Logger.d(LOG_TAG, "Uris have been resolved, collecting files to send the event", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (MediaResult mediaResult : list) {
            File file = mediaResult.getFile();
            if (file == null) {
                Logger.w(LOG_TAG, "Unable to get file, skipping Uri: %s", mediaResult.getUri().toString());
            } else {
                arrayList.add(file);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.w(LOG_TAG, "No files resolved. No event will be sent", new Object[0]);
        } else {
            Logger.d(LOG_TAG, "Sending attachment event", new Object[0]);
            this.eventListener.onEvent(this.eventFactory.sendAttachment(arrayList));
        }
    }
}

package zendesk.messaging;

import java.io.File;
import java.util.Date;
import java.util.List;
import zendesk.messaging.Engine;

/* loaded from: classes3.dex */
public abstract class MessagingItem implements MessagingEvent {
    private final String id;
    private final Date timestamp;

    MessagingItem(Date date, String str) {
        this.timestamp = date;
        this.id = str;
    }

    @Override // zendesk.messaging.MessagingEvent
    public Date getTimestamp() {
        return this.timestamp;
    }

    public String getId() {
        return this.id;
    }

    /* loaded from: classes3.dex */
    public static abstract class Query extends MessagingItem {
        private final Status status;

        /* loaded from: classes3.dex */
        public enum Status {
            PENDING,
            DELIVERED,
            FAILED,
            FAILED_NO_RETRY
        }

        Query(Date date, String str, Status status) {
            super(date, str);
            this.status = status;
        }

        public Status getStatus() {
            return this.status;
        }
    }

    /* loaded from: classes3.dex */
    public static class TextQuery extends Query {
        private final String message;

        public TextQuery(Date date, String str, Query.Status status, String str2) {
            super(date, str, status);
            this.message = str2;
        }

        public String getMessage() {
            return this.message;
        }
    }

    /* loaded from: classes3.dex */
    public static class ImageQuery extends FileQuery {
        public ImageQuery(Date date, String str, Query.Status status, Attachment attachment, FileQuery.FailureReason failureReason) {
            super(date, str, status, attachment, failureReason);
        }

        @Deprecated
        public ImageQuery(Date date, String str, Query.Status status, File file, String str2, FileQuery.FailureReason failureReason) {
            super(date, str, status, file, str2, failureReason);
        }

        @Deprecated
        public ImageQuery(Date date, String str, Query.Status status, File file, FileQuery.FailureReason failureReason) {
            super(date, str, status, file, failureReason);
        }

        @Deprecated
        public ImageQuery(Date date, String str, Query.Status status, String str2, FileQuery.FailureReason failureReason) {
            super(date, str, status, str2, failureReason);
        }
    }

    /* loaded from: classes3.dex */
    public static class FileQuery extends Query {
        private final Attachment attachment;
        private final FailureReason failureReason;

        /* loaded from: classes3.dex */
        public enum FailureReason {
            FILE_SIZE_TOO_LARGE,
            FILE_SENDING_DISABLED,
            UNSUPPORTED_FILE_TYPE
        }

        public FileQuery(Date date, String str, Query.Status status, Attachment attachment, FailureReason failureReason) {
            super(date, str, status);
            this.attachment = attachment;
            this.failureReason = failureReason;
        }

        @Deprecated
        public FileQuery(Date date, String str, Query.Status status, File file, String str2, FailureReason failureReason) {
            super(date, str, status);
            String name;
            long j;
            if (file != null) {
                name = file.getName();
                j = file.length();
            } else {
                name = new File(str2).getName();
                j = -1;
            }
            this.attachment = new Attachment(name, j, str2, file);
            this.failureReason = failureReason;
        }

        @Deprecated
        public FileQuery(Date date, String str, Query.Status status, File file, FailureReason failureReason) {
            this(date, str, status, file, null, failureReason);
        }

        @Deprecated
        public FileQuery(Date date, String str, Query.Status status, String str2, FailureReason failureReason) {
            this(date, str, status, null, str2, failureReason);
        }

        public Attachment getAttachment() {
            return this.attachment;
        }

        @Deprecated
        public File getLocalFile() {
            return this.attachment.getFile();
        }

        @Deprecated
        public String getRemotePath() {
            return this.attachment.getUrl();
        }

        public FailureReason getFailureReason() {
            return this.failureReason;
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class Response extends MessagingItem {
        private final AgentDetails agentDetails;

        public Response(Date date, String str, AgentDetails agentDetails) {
            super(date, str);
            this.agentDetails = agentDetails;
        }

        public AgentDetails getAgentDetails() {
            return this.agentDetails;
        }
    }

    /* loaded from: classes3.dex */
    public static class TextResponse extends Response {
        private final String message;

        public TextResponse(Date date, String str, AgentDetails agentDetails, String str2) {
            super(date, str, agentDetails);
            this.message = str2;
        }

        public String getMessage() {
            return this.message;
        }
    }

    /* loaded from: classes3.dex */
    public static class ImageResponse extends FileResponse {
        public ImageResponse(Date date, String str, AgentDetails agentDetails, Attachment attachment) {
            super(date, str, agentDetails, attachment);
        }

        @Deprecated
        public ImageResponse(Date date, String str, AgentDetails agentDetails, File file, String str2) {
            super(date, str, agentDetails, file, str2);
        }

        @Deprecated
        public ImageResponse(Date date, String str, AgentDetails agentDetails, File file) {
            super(date, str, agentDetails, file);
        }

        @Deprecated
        public ImageResponse(Date date, String str, AgentDetails agentDetails, String str2) {
            super(date, str, agentDetails, str2);
        }
    }

    /* loaded from: classes3.dex */
    public static class FileResponse extends Response {
        private final Attachment attachment;

        public FileResponse(Date date, String str, AgentDetails agentDetails, Attachment attachment) {
            super(date, str, agentDetails);
            this.attachment = attachment;
        }

        @Deprecated
        public FileResponse(Date date, String str, AgentDetails agentDetails, File file, String str2) {
            super(date, str, agentDetails);
            String name;
            long j;
            if (file != null) {
                name = file.getName();
                j = file.length();
            } else {
                name = new File(str2).getName();
                j = -1;
            }
            this.attachment = new Attachment(name, j, str2, file);
        }

        @Deprecated
        public FileResponse(Date date, String str, AgentDetails agentDetails, File file) {
            this(date, str, agentDetails, file, null);
        }

        @Deprecated
        public FileResponse(Date date, String str, AgentDetails agentDetails, String str2) {
            this(date, str, agentDetails, null, str2);
        }

        public Attachment getAttachment() {
            return this.attachment;
        }

        @Deprecated
        public File getLocalFile() {
            return this.attachment.getFile();
        }

        @Deprecated
        public String getRemotePath() {
            return this.attachment.getUrl();
        }
    }

    /* loaded from: classes3.dex */
    public static class ArticlesResponse extends Response {
        private final List<ArticleSuggestion> articleSuggestions;

        public ArticlesResponse(Date date, String str, AgentDetails agentDetails, List<ArticleSuggestion> list) {
            super(date, str, agentDetails);
            this.articleSuggestions = list;
        }

        public List<ArticleSuggestion> getArticleSuggestions() {
            return this.articleSuggestions;
        }

        /* loaded from: classes3.dex */
        public static class ArticleSuggestion {
            private final long articleId;
            private final String articleInteractionId;
            private final String articleUrl;
            private final String snippet;
            private final String title;

            public ArticleSuggestion(String str, String str2, long j, String str3, String str4) {
                this.articleInteractionId = str;
                this.articleUrl = str2;
                this.articleId = j;
                this.title = str3;
                this.snippet = str4;
            }

            public String getArticleInteractionId() {
                return this.articleInteractionId;
            }

            public String getArticleUrl() {
                return this.articleUrl;
            }

            public long getArticleId() {
                return this.articleId;
            }

            public String getTitle() {
                return this.title;
            }

            public String getSnippet() {
                return this.snippet;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class TransferResponse extends Response {
        private final boolean enabled;
        private final List<Engine.TransferOptionDescription> engineOptions;
        private final String message;

        public TransferResponse(Date date, String str, AgentDetails agentDetails, String str2, List<Engine.TransferOptionDescription> list) {
            this(date, str, agentDetails, str2, list, true);
        }

        public TransferResponse(Date date, String str, AgentDetails agentDetails, String str2, List<Engine.TransferOptionDescription> list, boolean z) {
            super(date, str, agentDetails);
            this.message = str2;
            this.engineOptions = list;
            this.enabled = z;
        }

        public String getMessage() {
            return this.message;
        }

        public List<Engine.TransferOptionDescription> getEngineOptions() {
            return this.engineOptions;
        }

        public boolean isEnabled() {
            return this.enabled;
        }
    }

    /* loaded from: classes3.dex */
    public static class ActionResponse extends Response {
        private List<Action> actions;
        private final String message;

        public ActionResponse(Date date, String str, AgentDetails agentDetails, String str2, List<Action> list) {
            super(date, str, agentDetails);
            this.message = str2;
            this.actions = list;
        }

        public String getMessage() {
            return this.message;
        }

        public List<Action> getActions() {
            return this.actions;
        }
    }

    /* loaded from: classes3.dex */
    public static class OptionsResponse extends MessagingItem {
        private final List<Option> options;

        public OptionsResponse(Date date, String str, List<Option> list) {
            super(date, str);
            this.options = list;
        }

        public List<Option> getOptions() {
            return this.options;
        }
    }

    /* loaded from: classes3.dex */
    public static class SystemMessage extends MessagingItem {
        private final String systemMessage;

        public SystemMessage(Date date, String str, String str2) {
            super(date, str);
            this.systemMessage = str2;
        }

        public String getSystemMessage() {
            return this.systemMessage;
        }
    }

    /* loaded from: classes3.dex */
    public static class Action {
        private final String actionId;
        private final String displayName;

        public Action(String str, String str2) {
            this.actionId = str;
            this.displayName = str2;
        }

        public String getActionId() {
            return this.actionId;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }

    /* loaded from: classes3.dex */
    public static class Option {
        private final String id;
        private final String text;

        public Option(String str, String str2) {
            this.id = str;
            this.text = str2;
        }

        public String getId() {
            return this.id;
        }

        public String getText() {
            return this.text;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Option option = (Option) obj;
            if (this.id.equals(option.id)) {
                return this.text.equals(option.text);
            }
            return false;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.text.hashCode();
        }
    }
}

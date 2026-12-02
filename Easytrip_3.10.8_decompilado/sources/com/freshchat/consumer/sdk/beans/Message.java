package com.freshchat.consumer.sdk.beans;

import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.k;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class Message {
    public static final int DO_NOT_DISPLAY = -1;
    public static final int DO_NOT_TRANSLATE = 0;
    public static final int MESSAGE_READ = 1;
    public static final int MESSAGE_UNREAD = 0;
    public static final int MUST_TRANSLATE = 1;
    public static final int MUST_TRANSLATE_BUT_TRANSLATION_FAILED = 2;
    public static final int RESPONSE_GIVEN = 1;
    public static final int RESPONSE_PENDING = 0;
    public static final int SHOULD_DELETE = 1;
    public static final int SHOULD_NOT_DELETE = 0;
    public static final int SOURCE_MOBILE = 2;
    public static final int UPLOAD_STATE_PENDING = 0;
    public static final int UPLOAD_STATE_UPLOADED = 1;
    private String alias;
    private long channelId;
    private long conversationId;
    private long createdMillis;
    private String flowStepId;

    @SerializedName("messageId")
    private long id;
    private MessageInternalMeta internalMeta;
    private boolean isResponded;
    private long marketingId;
    private List<MessageFragment> messageFragments;
    private int messageType;
    private String messageUserAlias;
    private String messageUserName;
    private String messageUserProfilePic;
    private int messageUserType;

    @SerializedName("readByUser")
    private boolean read;
    private List<MessageFragment> replyFragments;
    private ReplyTo replyTo;
    private int shouldTranslate;
    private int source = 2;
    private List<TriggeredRuleId> triggeredRuleIds;
    private transient int uploadState;

    /* loaded from: classes3.dex */
    public static class Builder {
        private String alias;
        private long channelId;
        private long createdMillis;
        private String flowStepId;
        private long hostConversationId;
        private long id;
        private MessageInternalMeta internalMeta;
        private boolean isResponded;
        private long marketingId;
        private int messageType;
        private String messageUserAlias;
        private String messageUserName;
        private String messageUserProfilePic;
        private int messageUserType;
        private boolean read;
        private List<MessageFragment> replyFragments;
        private ReplyTo replyTo;
        private int shouldTranslate;
        private int source = 2;
        private int uploadState;

        public Builder alias(String str) {
            this.alias = str;
            return this;
        }

        public Message build() {
            Message message = new Message();
            message.id = this.id;
            message.alias = this.alias;
            message.channelId = this.channelId;
            message.marketingId = this.marketingId;
            message.messageType = this.messageType;
            message.conversationId = this.hostConversationId;
            message.messageUserType = this.messageUserType;
            message.messageUserAlias = this.messageUserAlias;
            message.source = this.source;
            message.read = this.read;
            message.createdMillis = this.createdMillis;
            message.uploadState = this.uploadState;
            message.replyFragments = this.replyFragments;
            message.internalMeta = this.internalMeta;
            message.replyTo = this.replyTo;
            message.isResponded = this.isResponded;
            message.shouldTranslate = this.shouldTranslate;
            message.flowStepId = this.flowStepId;
            message.messageUserName = this.messageUserName;
            message.messageUserProfilePic = this.messageUserProfilePic;
            return message;
        }

        public Builder channelId(long j) {
            this.channelId = j;
            return this;
        }

        public Builder createdMillis(long j) {
            this.createdMillis = j;
            return this;
        }

        public Builder hostConversationId(long j) {
            this.hostConversationId = j;
            return this;
        }

        public Builder id(long j) {
            this.id = j;
            return this;
        }

        public Builder internalMeta(MessageInternalMeta messageInternalMeta) {
            this.internalMeta = messageInternalMeta;
            return this;
        }

        public Builder isResponded(boolean z) {
            this.isResponded = z;
            return this;
        }

        public Builder marketingId(long j) {
            this.marketingId = j;
            return this;
        }

        public Builder messageType(int i) {
            this.messageType = i;
            return this;
        }

        public Builder messageUserAlias(String str) {
            this.messageUserAlias = str;
            return this;
        }

        public Builder messageUserType(int i) {
            this.messageUserType = i;
            return this;
        }

        public Builder read(boolean z) {
            this.read = z;
            return this;
        }

        public Builder replyFragments(List<MessageFragment> list) {
            this.replyFragments = list;
            return this;
        }

        public Builder replyTo(ReplyTo replyTo) {
            this.replyTo = replyTo;
            return this;
        }

        public Builder setFlowStepId(String str) {
            this.flowStepId = str;
            return this;
        }

        public Builder setMessageUserName(String str) {
            this.messageUserName = str;
            return this;
        }

        public Builder setMessageUserProfilePic(String str) {
            this.messageUserProfilePic = str;
            return this;
        }

        public Builder setShouldTranslate(int i) {
            this.shouldTranslate = i;
            return this;
        }

        public Builder uploadState(int i) {
            this.uploadState = i;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public enum MessageType {
        MESSAGE_TYPE_UNKNOWN(-1),
        MESSAGE_TYPE_NORMAL(1),
        BOT(2),
        FREDDY_BOT(3),
        POSTBACK_MESSAGE(1001),
        MESSAGE_TYPE_CALENDER_INVITE_SENT_BY_AGENT(ConnectionResult.RESOLUTION_REQUIRED),
        MESSAGE_TYPE_CALENDER_INVITE_CANCELLED_BY_USER(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED),
        MESSAGE_TYPE_CALENDER_BOOKING_SUCCESS(ConnectionResult.RESTRICTED_PROFILE),
        MESSAGE_TYPE_CALENDER_BOOKING_FAILURE(ConnectionResult.SERVICE_UPDATING);

        private final int intValue;

        MessageType(int i) {
            this.intValue = i;
        }

        public static MessageType getMessageTypeFromIntValue(int i) {
            for (MessageType messageType : values()) {
                if (messageType.getIntValue() == i) {
                    return messageType;
                }
            }
            return MESSAGE_TYPE_UNKNOWN;
        }

        public int getIntValue() {
            return this.intValue;
        }
    }

    /* loaded from: classes3.dex */
    public static class ReplyTo {
        private long originalMessageId;

        public long getOriginalMessageId() {
            return this.originalMessageId;
        }

        public void setOriginalMessageId(long j) {
            this.originalMessageId = j;
        }

        public String toString() {
            return "ReplyTo{originalMessageId=" + this.originalMessageId + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public void addMessageFragment(MessageFragment messageFragment) {
        if (this.messageFragments == null) {
            this.messageFragments = new ArrayList();
        }
        if (messageFragment != null) {
            this.messageFragments.add(messageFragment);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Message message = (Message) obj;
            int b = k.b(this.messageFragments);
            boolean z = this.marketingId == message.marketingId && this.channelId == message.channelId && this.conversationId == message.conversationId && this.messageUserType == message.messageUserType && this.source == message.source && this.read == message.read && this.createdMillis == message.createdMillis && this.uploadState == message.uploadState && this.messageType == message.messageType && as.o(this.alias, message.alias) && as.o(this.messageUserAlias, message.messageUserAlias) && b == k.b(message.messageFragments) && k.b(this.replyFragments) == k.b(message.replyFragments) && ((this.internalMeta == null && message.internalMeta == null) || !(this.internalMeta == null || message.internalMeta == null)) && this.id == message.id && this.isResponded == message.isResponded && this.shouldTranslate == message.shouldTranslate && as.o(this.flowStepId, message.flowStepId) && as.o(this.messageUserName, message.messageUserName) && as.o(this.messageUserProfilePic, message.messageUserProfilePic);
            ReplyTo replyTo = this.replyTo;
            long j = replyTo != null ? replyTo.originalMessageId : 0L;
            ReplyTo replyTo2 = message.replyTo;
            long j2 = replyTo2 != null ? replyTo2.originalMessageId : 0L;
            if (z && j == j2) {
                if (this.messageFragments != null && message.messageFragments != null) {
                    for (int i = 0; i < b; i++) {
                        if (!this.messageFragments.get(i).equals(message.getMessageFragments().get(i))) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String getAlias() {
        return this.alias;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public long getConversationId() {
        return this.conversationId;
    }

    public long getCreatedMillis() {
        return this.createdMillis;
    }

    public String getFlowStepId() {
        return this.flowStepId;
    }

    public long getId() {
        return this.id;
    }

    public MessageInternalMeta getInternalMeta() {
        return this.internalMeta;
    }

    public long getMarketingId() {
        return this.marketingId;
    }

    public List<MessageFragment> getMessageFragments() {
        return this.messageFragments;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public String getMessageUserAlias() {
        return this.messageUserAlias;
    }

    public String getMessageUserName() {
        return this.messageUserName;
    }

    public String getMessageUserProfilePic() {
        return this.messageUserProfilePic;
    }

    public int getMessageUserType() {
        return this.messageUserType;
    }

    public List<MessageFragment> getReplyFragments() {
        return this.replyFragments;
    }

    public ReplyTo getReplyTo() {
        return this.replyTo;
    }

    public int getShouldTranslate() {
        return this.shouldTranslate;
    }

    public List<TriggeredRuleId> getTriggeredRuleIds() {
        return this.triggeredRuleIds;
    }

    public int getUploadState() {
        return this.uploadState;
    }

    public boolean isRead() {
        return this.read;
    }

    public boolean isResponded() {
        return this.isResponded;
    }

    public boolean isUploaded() {
        return this.uploadState == 1;
    }

    public boolean isUserMessage() {
        return this.messageUserType == 0;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public void setConversationId(long j) {
        this.conversationId = j;
    }

    public void setCreatedMillis(long j) {
        this.createdMillis = j;
    }

    public void setFlowStepId(String str) {
        this.flowStepId = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setInternalMeta(MessageInternalMeta messageInternalMeta) {
        this.internalMeta = messageInternalMeta;
    }

    public void setMarketingId(long j) {
        this.marketingId = j;
    }

    public void setMessageFragments(List<MessageFragment> list) {
        if (this.messageFragments == null) {
            this.messageFragments = new ArrayList();
        }
        if (k.a(list)) {
            this.messageFragments.clear();
            this.messageFragments.addAll(list);
        }
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public void setMessageUserAlias(String str) {
        this.messageUserAlias = str;
    }

    public void setMessageUserName(String str) {
        this.messageUserName = str;
    }

    public void setMessageUserProfilePic(String str) {
        this.messageUserProfilePic = str;
    }

    public void setMessageUserType(int i) {
        this.messageUserType = i;
    }

    public void setRead(boolean z) {
        this.read = z;
    }

    public void setReplyFragments(List<MessageFragment> list) {
        this.replyFragments = list;
    }

    public void setReplyTo(ReplyTo replyTo) {
        this.replyTo = replyTo;
    }

    public void setResponded(boolean z) {
        this.isResponded = z;
    }

    public void setShouldTranslate(int i) {
        this.shouldTranslate = i;
    }

    public void setTriggeredRuleIds(List<TriggeredRuleId> list) {
        this.triggeredRuleIds = list;
    }

    public void setUploadState(int i) {
        this.uploadState = i;
    }

    public String toString() {
        return "Message{alias='" + this.alias + "', marketingId=" + this.marketingId + ", id=" + this.id + ", channelId='" + this.channelId + "', messageType= '" + this.messageType + "', conversationId=" + this.conversationId + ", messageUserType=" + this.messageUserType + ", messageUserAlias='" + this.messageUserAlias + "', source=" + this.source + ", read=" + this.read + ", createdMillis=" + this.createdMillis + ", uploadState=" + this.uploadState + ", messageFragments=" + this.messageFragments + ", replyFragments=" + this.replyFragments + ", internalMeta=" + this.internalMeta + ", replyTo=" + this.replyTo + ", isResponded=" + this.isResponded + ", shouldTranslate=" + this.shouldTranslate + ", flowStepId=" + this.flowStepId + ", messageUserName=" + this.messageUserName + ", messageUserProfilePic=" + this.messageUserProfilePic + AbstractJsonLexerKt.END_OBJ;
    }
}

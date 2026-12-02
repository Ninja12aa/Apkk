package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.util.CollectionUtils;
import com.zendesk.util.FileUtils;
import com.zendesk.util.MimeUtils;
import com.zendesk.util.ObjectUtils;
import com.zendesk.util.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.chat.Attachment;
import zendesk.chat.ChatLog;
import zendesk.chat.DnModels;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class DnConverterUtils {
    private static final String LOG_TAG = "DnConverter";

    DnConverterUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Attachment.Metadata metadata(DnModels.ChatLog.Attachment attachment) {
        DnModels.ChatLog.Attachment.Metadata metadata;
        if (attachment == null || (metadata = attachment.metadata) == null) {
            return null;
        }
        return new Attachment.Metadata(metadata.width, metadata.height);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<ChatLog> chatLogs(Map<String, DnModels.ChatLog> map) {
        Iterator<Map.Entry<String, DnModels.ChatLog>> it;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, DnModels.ChatLog>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, DnModels.ChatLog> next = it2.next();
            DnModels.ChatLog value = next.getValue();
            if (value.type == null) {
                Logger.e(LOG_TAG, "Unable to convert Dn.ChatLog. No field with key 'type$string'", new Object[0]);
            } else {
                String key = value.messageId != null ? value.messageId : next.getKey();
                long parseLong = StringUtils.isNumeric(value.messageId) ? Long.parseLong(value.messageId) : value.timestamp;
                long j = value.timestamp;
                ChatParticipant chatParticipant = chatParticipant(value.nick);
                DeliveryStatus deliveryStatus = deliveryStatus(chatParticipant, value);
                switch (AnonymousClass1.$SwitchMap$zendesk$chat$DnModels$ChatLog$Type[value.type.ordinal()]) {
                    case 1:
                        if (value.attachment != null) {
                            it = it2;
                            arrayList = arrayList;
                            arrayList.add(new ChatLog.AttachmentMessage(key, parseLong, j, chatParticipant, value.nick, value.displayName, deliveryStatus, new Attachment(metadata(value.attachment), value.attachment.name, value.attachment.mimeType, value.attachment.size, value.attachment.url, null)));
                            break;
                        } else {
                            it = it2;
                            if (StringUtils.hasLength(value.messageOptions)) {
                                arrayList.add(new ChatLog.OptionsMessage(key, parseLong, j, chatParticipant, value.nick, value.displayName, deliveryStatus, value.msg, Arrays.asList(value.messageOptions.split("/"))));
                                break;
                            } else {
                                arrayList.add(new ChatLog.Message(key, parseLong, j, chatParticipant, value.nick, value.displayName, deliveryStatus, value.msg));
                                break;
                            }
                        }
                    case 2:
                        arrayList.add(new ChatLog(key, parseLong, j, ChatLog.Type.MEMBER_JOIN, chatParticipant, value.nick, value.displayName, deliveryStatus));
                        break;
                    case 3:
                        arrayList.add(new ChatLog(key, parseLong, j, ChatLog.Type.MEMBER_LEAVE, chatParticipant, value.nick, value.displayName, deliveryStatus));
                        break;
                    case 4:
                        arrayList.add(new ChatLog(key, parseLong, j, ChatLog.Type.RATING_REQUEST, chatParticipant, value.nick, value.displayName, deliveryStatus));
                        break;
                    case 5:
                        arrayList.add(new ChatLog.Rating(key, parseLong, j, chatParticipant, value.nick, value.displayName, deliveryStatus, value.rating, value.newRating));
                        break;
                    case 6:
                        arrayList.add(new ChatLog.Comment(key, parseLong, j, chatParticipant, value.nick, value.displayName, deliveryStatus, value.comment, value.newComment));
                        break;
                }
                it = it2;
                it2 = it;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatPhase getChatPhase(DnModels.LiveChat liveChat) {
        if (liveChat.getChannel() == null || liveChat.getChannel().isChatting() == null) {
            return ChatPhase.INIT;
        }
        if (liveChat.getChannel().isChatting().booleanValue()) {
            return ChatPhase.ACTIVE;
        }
        return ChatPhase.CONFIG;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Account convertAccount(DnModels.LiveChat liveChat) {
        if (liveChat == null || liveChat.getAccount() == null || liveChat.getAccount().getStatus() == null) {
            return null;
        }
        DnModels.Account.Status status = liveChat.getAccount().getStatus();
        List<Department> convertDepartments = convertDepartments(liveChat.getDepartments());
        if (status == DnModels.Account.Status.ONLINE) {
            return new Account(AccountStatus.ONLINE, convertDepartments);
        }
        return new Account(AccountStatus.OFFLINE, convertDepartments);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Department currentDepartment(DnModels.LiveChat liveChat) {
        if (liveChat.getChannel() != null && liveChat.getChannel().getDepartmentId() != null) {
            long longValue = liveChat.getChannel().getDepartmentId().longValue();
            if (liveChat.getDepartments() != null) {
                for (Department department : convertDepartments(liveChat.getDepartments())) {
                    if (department.getId() == longValue) {
                        return department;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, Agent> convertAgents(DnModels.LiveChat liveChat) {
        if (liveChat.getAgents() == null || liveChat.getAgents().isEmpty()) {
            return Collections.emptyMap();
        }
        Map<String, DnModels.Agent> agents = liveChat.getAgents();
        HashMap hashMap = new HashMap(agents.size());
        for (Map.Entry<String, DnModels.Agent> entry : agents.entrySet()) {
            DnModels.Agent value = entry.getValue();
            String key = entry.getKey();
            String displayName = value.getDisplayName();
            if (StringUtils.hasLengthMany(key, displayName)) {
                hashMap.put(key, new Agent(key, displayName, value.getAvatarPath(), value.isTyping()));
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isChatting(DnModels.Channel channel) {
        if (channel.isChatting() == null) {
            return false;
        }
        return channel.isChatting().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int queuePosition(DnModels.Channel channel) {
        if (channel.getQueuePosition() == null) {
            return -1;
        }
        return channel.getQueuePosition().intValue();
    }

    static List<Department> convertDepartments(Map<Long, DnModels.Department> map) {
        if (map == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Long, DnModels.Department> entry : map.entrySet()) {
            DnModels.Department value = entry.getValue();
            arrayList.add(new Department(entry.getKey().longValue(), value.getName(), value.getStatus() == DnModels.Department.Status.ONLINE ? DepartmentStatus.ONLINE : DepartmentStatus.OFFLINE));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatSettings chatSettings(DnModels.LiveChat liveChat) {
        if (liveChat == null) {
            return null;
        }
        return chatSettings(liveChat.getSettings());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatSettings chatSettings(DnModels.Settings settings) {
        DnModels.FileSending fileSending;
        if (settings == null || (fileSending = settings.getFileSending()) == null) {
            return null;
        }
        return new ChatSettings(fileSending.isEnabled(), new HashSet(StringUtils.fromCsv(fileSending.getAllowedExtensions())), fileSending.getMaxFileSizeLimit());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static VisitorInfo visitorInfo(DnModels.LiveChat liveChat) {
        DnModels.Profile profile;
        if (liveChat == null || (profile = liveChat.getProfile()) == null) {
            return null;
        }
        return VisitorInfo.builder().withName(profile.getDisplayName()).withEmail(profile.getEmail()).withPhoneNumber(profile.getPhone()).build();
    }

    static ChatParticipant chatParticipant(String str) {
        if (StringUtils.isEmpty(str)) {
            return ChatParticipant.VISITOR;
        }
        if (str.equals("agent:system")) {
            return ChatParticipant.SYSTEM;
        }
        if (str.equals("agent:trigger")) {
            return ChatParticipant.TRIGGER;
        }
        if (str.contains("agent")) {
            return ChatParticipant.AGENT;
        }
        return ChatParticipant.VISITOR;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DeliveryStatus deliveryStatus(ChatParticipant chatParticipant, DnModels.ChatLog chatLog) {
        if (chatParticipant != ChatParticipant.VISITOR) {
            return DeliveryStatus.DELIVERED;
        }
        if (StringUtils.hasLength(chatLog.chatId)) {
            return DeliveryStatus.DELIVERED;
        }
        if (ObjectUtils.equals(chatLog.failed, true)) {
            return DeliveryStatus.FAILED_UNKNOWN_REASON;
        }
        if (ObjectUtils.equals(chatLog.unverified, false)) {
            return DeliveryStatus.DELIVERED;
        }
        return DeliveryStatus.PENDING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatSessionStatus chatStatus(DnModels.Channel channel) {
        Boolean isChatting = channel.isChatting();
        if (isChatting == null) {
            return ChatSessionStatus.INITIALIZING;
        }
        if (isChatting.booleanValue()) {
            return ChatSessionStatus.STARTED;
        }
        Map<String, DnModels.ChatLog> log = channel.getLog();
        if (log == null || log.isEmpty()) {
            return ChatSessionStatus.CONFIGURING;
        }
        return ChatSessionStatus.ENDED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getChatId(DnModels.LiveChat liveChat) {
        if (liveChat.getChannel() != null && liveChat.getChannel().getLog() != null) {
            Collection<DnModels.ChatLog> values = liveChat.getChannel().getLog().values();
            if (CollectionUtils.isEmpty(values)) {
                return null;
            }
            Iterator<DnModels.ChatLog> it = values.iterator();
            while (it.hasNext()) {
                String str = it.next().chatId;
                if (StringUtils.hasLength(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatLog.AttachmentMessage attachmentMessage(long j, File file, DataStore dataStore, DeliveryStatus deliveryStatus) {
        DnModels.Profile data = dataStore.getObservableProfile().getData();
        return new ChatLog.AttachmentMessage(String.valueOf(j), j, j, ChatParticipant.VISITOR, data != null ? data.getNick() : "", data != null ? data.getDisplayName() : "", deliveryStatus, new Attachment(null, file.getName(), MimeUtils.guessMimeTypeFromExtension(FileUtils.getFileExtension(file.getName())), file.length(), null, file));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatLog.Message message(long j, String str, DataStore dataStore, DeliveryStatus deliveryStatus) {
        DnModels.Profile data = dataStore.getObservableProfile().getData();
        return new ChatLog.Message(String.valueOf(j), j, j, ChatParticipant.VISITOR, data != null ? data.getNick() : "", data != null ? data.getDisplayName() : "", deliveryStatus, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.chat.DnConverterUtils$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$ChatSessionStatus;
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$DnModels$ChatLog$Type;

        static {
            int[] iArr = new int[ChatSessionStatus.values().length];
            $SwitchMap$zendesk$chat$ChatSessionStatus = iArr;
            try {
                iArr[ChatSessionStatus.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$chat$ChatSessionStatus[ChatSessionStatus.ENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$chat$ChatSessionStatus[ChatSessionStatus.ENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DnModels.ChatLog.Type.values().length];
            $SwitchMap$zendesk$chat$DnModels$ChatLog$Type = iArr2;
            try {
                iArr2[DnModels.ChatLog.Type.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$zendesk$chat$DnModels$ChatLog$Type[DnModels.ChatLog.Type.MEMBER_JOIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$chat$DnModels$ChatLog$Type[DnModels.ChatLog.Type.MEMBER_LEAVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$zendesk$chat$DnModels$ChatLog$Type[DnModels.ChatLog.Type.CHAT_REQUEST_RATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$zendesk$chat$DnModels$ChatLog$Type[DnModels.ChatLog.Type.CHAT_RATING.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$zendesk$chat$DnModels$ChatLog$Type[DnModels.ChatLog.Type.CHAT_COMMENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasChatEnded(ChatState chatState, DnModels.Channel channel) {
        int i;
        return chatState != null && ObjectUtils.equals(channel.isChatting(), false) && ((i = AnonymousClass1.$SwitchMap$zendesk$chat$ChatSessionStatus[chatState.getChatSessionStatus().ordinal()]) == 1 || i == 2 || i == 3);
    }
}

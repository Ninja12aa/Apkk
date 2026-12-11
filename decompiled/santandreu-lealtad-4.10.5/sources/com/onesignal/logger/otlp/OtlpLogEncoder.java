package com.onesignal.logger.otlp;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtlpLogEncoder.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010&\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020&H\u0002J\u0018\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010$\u001a\u00020&H\u0002J\u0018\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\"H\u0002J\u001c\u0010,\u001a\u00020\u001d2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001fH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u0016\u0010/\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\f\u00100\u001a\u00020\u0004*\u00020\u0004H\u0002J*\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004020!*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/onesignal/logger/otlp/OtlpLogEncoder;", "", "()V", "CONTENT_TYPE", "", "FIELD_ANY_BOOL_VALUE", "", "FIELD_ANY_STRING_VALUE", "FIELD_KV_KEY", "FIELD_KV_VALUE", "FIELD_LR_ATTRIBUTES", "FIELD_LR_BODY", "FIELD_LR_OBSERVED_TIME_UNIX_NANO", "FIELD_LR_SEVERITY_NUMBER", "FIELD_LR_SEVERITY_TEXT", "FIELD_LR_TIME_UNIX_NANO", "FIELD_RESOURCE_ATTRIBUTES", "FIELD_RESOURCE_LOGS", "FIELD_RL_RESOURCE", "FIELD_RL_SCOPE_LOGS", "FIELD_SCOPE_NAME", "FIELD_SL_LOG_RECORDS", "FIELD_SL_SCOPE", "MAX_ATTRIBUTE_COUNT", "MAX_ATTRIBUTE_VALUE_LENGTH", "SCOPE_NAME", "SERVICE_NAME", "SERVICE_NAME_KEY", "encode", "", "resourceAttributes", "", "records", "", "Lcom/onesignal/logger/otlp/EncodableRecord;", "encodeAnyValue", "value", "encodeBoolAnyValue", "", "encodeBoolKeyValue", SDKConstants.PARAM_KEY, "encodeKeyValue", "encodeLogRecord", "record", "encodeResource", "attributes", "encodeScope", "encodeScopeLogs", "limitValueLength", "sortedEntries", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OtlpLogEncoder {
    public static final String CONTENT_TYPE = "application/x-protobuf";
    private static final int FIELD_ANY_BOOL_VALUE = 2;
    private static final int FIELD_ANY_STRING_VALUE = 1;
    private static final int FIELD_KV_KEY = 1;
    private static final int FIELD_KV_VALUE = 2;
    private static final int FIELD_LR_ATTRIBUTES = 6;
    private static final int FIELD_LR_BODY = 5;
    private static final int FIELD_LR_OBSERVED_TIME_UNIX_NANO = 11;
    private static final int FIELD_LR_SEVERITY_NUMBER = 2;
    private static final int FIELD_LR_SEVERITY_TEXT = 3;
    private static final int FIELD_LR_TIME_UNIX_NANO = 1;
    private static final int FIELD_RESOURCE_ATTRIBUTES = 1;
    private static final int FIELD_RESOURCE_LOGS = 1;
    private static final int FIELD_RL_RESOURCE = 1;
    private static final int FIELD_RL_SCOPE_LOGS = 2;
    private static final int FIELD_SCOPE_NAME = 1;
    private static final int FIELD_SL_LOG_RECORDS = 2;
    private static final int FIELD_SL_SCOPE = 1;
    public static final OtlpLogEncoder INSTANCE = new OtlpLogEncoder();
    private static final int MAX_ATTRIBUTE_COUNT = 128;
    private static final int MAX_ATTRIBUTE_VALUE_LENGTH = 32000;
    private static final String SCOPE_NAME = "loggerBuilder";
    private static final String SERVICE_NAME = "OneSignalDeviceSDK";
    private static final String SERVICE_NAME_KEY = "service.name";

    private OtlpLogEncoder() {
    }

    public final byte[] encode(Map<String, String> resourceAttributes, List<EncodableRecord> records) {
        Intrinsics.checkNotNullParameter(resourceAttributes, "resourceAttributes");
        Intrinsics.checkNotNullParameter(records, "records");
        ProtoWriter protoWriter = new ProtoWriter();
        OtlpLogEncoder otlpLogEncoder = INSTANCE;
        protoWriter.writeLengthDelimited(1, otlpLogEncoder.encodeResource(resourceAttributes));
        protoWriter.writeLengthDelimited(2, otlpLogEncoder.encodeScopeLogs(records));
        byte[] byteArray = protoWriter.toByteArray();
        ProtoWriter protoWriter2 = new ProtoWriter();
        protoWriter2.writeLengthDelimited(1, byteArray);
        return protoWriter2.toByteArray();
    }

    private final byte[] encodeResource(Map<String, String> attributes) {
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.putAll(attributes);
        createMapBuilder.put(SERVICE_NAME_KEY, SERVICE_NAME);
        Map<String, String> build = MapsKt.build(createMapBuilder);
        ProtoWriter protoWriter = new ProtoWriter();
        for (Map.Entry<String, String> entry : sortedEntries(build)) {
            protoWriter.writeLengthDelimited(1, encodeKeyValue(entry.getKey(), entry.getValue()));
        }
        return protoWriter.toByteArray();
    }

    private final byte[] encodeScopeLogs(List<EncodableRecord> records) {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeLengthDelimited(1, encodeScope());
        Iterator<EncodableRecord> it = records.iterator();
        while (it.hasNext()) {
            protoWriter.writeLengthDelimited(2, encodeLogRecord(it.next()));
        }
        return protoWriter.toByteArray();
    }

    private final byte[] encodeScope() {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeString(1, SCOPE_NAME);
        return protoWriter.toByteArray();
    }

    private final byte[] encodeLogRecord(EncodableRecord record) {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeFixed64(1, record.getTimeUnixNanos());
        protoWriter.writeVarintField(2, record.getSeverity().getSeverityNumber());
        protoWriter.writeString(3, record.getSeverity().getSeverityText());
        protoWriter.writeLengthDelimited(5, encodeAnyValue(record.getBody()));
        int i = 0;
        for (Map.Entry entry : CollectionsKt.sortedWith(record.getBoolAttributes().entrySet(), new Comparator() { // from class: com.onesignal.logger.otlp.OtlpLogEncoder$encodeLogRecord$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
            }
        })) {
            String str = (String) entry.getKey();
            boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
            if (i >= 128) {
                break;
            }
            protoWriter.writeLengthDelimited(6, encodeBoolKeyValue(str, booleanValue));
            i++;
        }
        for (Map.Entry<String, String> entry2 : sortedEntries(record.getAttributes())) {
            String key = entry2.getKey();
            String value = entry2.getValue();
            if (i >= 128) {
                break;
            }
            protoWriter.writeLengthDelimited(6, encodeKeyValue(key, limitValueLength(value)));
            i++;
        }
        protoWriter.writeFixed64(11, record.getTimeUnixNanos());
        return protoWriter.toByteArray();
    }

    private final byte[] encodeKeyValue(String key, String value) {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeString(1, key);
        protoWriter.writeLengthDelimited(2, INSTANCE.encodeAnyValue(value));
        return protoWriter.toByteArray();
    }

    private final byte[] encodeBoolKeyValue(String key, boolean value) {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeString(1, key);
        protoWriter.writeLengthDelimited(2, INSTANCE.encodeBoolAnyValue(value));
        return protoWriter.toByteArray();
    }

    private final byte[] encodeAnyValue(String value) {
        ProtoWriter protoWriter = new ProtoWriter();
        if (value.length() > 0) {
            protoWriter.writeString(1, value);
        }
        return protoWriter.toByteArray();
    }

    private final byte[] encodeBoolAnyValue(boolean value) {
        ProtoWriter protoWriter = new ProtoWriter();
        protoWriter.writeVarintField(2, value ? 1L : 0L);
        return protoWriter.toByteArray();
    }

    private final List<Map.Entry<String, String>> sortedEntries(Map<String, String> map) {
        return CollectionsKt.sortedWith(map.entrySet(), new Comparator() { // from class: com.onesignal.logger.otlp.OtlpLogEncoder$sortedEntries$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
            }
        });
    }

    private final String limitValueLength(String str) {
        if (str.length() <= MAX_ATTRIBUTE_VALUE_LENGTH) {
            return str;
        }
        String substring = str.substring(0, MAX_ATTRIBUTE_VALUE_LENGTH);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
}

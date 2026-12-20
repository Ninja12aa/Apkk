package com.onesignal.session.internal.influence;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InfluenceChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fj\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/onesignal/session/internal/influence/InfluenceChannel;", "", "", "nameValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "otherName", "", "equalsName", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "a", "IAM", "NOTIFICATION", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum InfluenceChannel {
    IAM("iam"),
    NOTIFICATION("notification");


    @NotNull
    private final String nameValue;
    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.onesignal.session.internal.influence.InfluenceChannel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: InfluenceChannel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/session/internal/influence/InfluenceChannel$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static InfluenceChannel a(@Nullable String str) {
            InfluenceChannel influenceChannel;
            if (str != null) {
                InfluenceChannel[] influenceChannelArrValues = InfluenceChannel.values();
                int length = influenceChannelArrValues.length - 1;
                if (length < 0) {
                    influenceChannel = null;
                    break;
                }
                while (true) {
                    int i10 = length - 1;
                    influenceChannel = influenceChannelArrValues[length];
                    if (influenceChannel.equalsName(str)) {
                        break;
                    }
                    if (i10 < 0) {
                        influenceChannel = null;
                        break;
                    }
                    length = i10;
                }
                if (influenceChannel != null) {
                    return influenceChannel;
                }
            }
            return InfluenceChannel.NOTIFICATION;
        }
    }

    InfluenceChannel(String str) {
        this.nameValue = str;
    }

    @NotNull
    public static final InfluenceChannel fromString(@Nullable String str) {
        INSTANCE.getClass();
        return Companion.a(str);
    }

    @NotNull
    public static p092fd.a<InfluenceChannel> getEntries() {
        return $ENTRIES;
    }

    public final boolean equalsName(@NotNull String otherName) {
        Intrinsics.checkNotNullParameter(otherName, "otherName");
        return Intrinsics.a(this.nameValue, otherName);
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.nameValue;
    }
}

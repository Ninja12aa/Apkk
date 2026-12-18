package com.squareup.wire;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: Message.kt */
/* loaded from: classes2.dex */
public abstract class Message implements Serializable {
    public static final Companion Companion = new Companion(null);
    private final transient ProtoAdapter adapter;
    protected transient int hashCode;
    private final transient ByteString unknownFields;

    /* JADX INFO: Access modifiers changed from: protected */
    public Message(ProtoAdapter adapter, ByteString unknownFields) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.adapter = adapter;
        this.unknownFields = unknownFields;
    }

    public ByteString unknownFields() {
        ByteString byteString = this.unknownFields;
        return byteString == null ? ByteString.EMPTY : byteString;
    }

    /* compiled from: Message.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

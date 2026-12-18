package com.squareup.wire;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: ProtoAdapter.kt */
/* loaded from: classes2.dex */
public final class IntArrayProtoAdapter extends ProtoAdapter {
    private final ProtoAdapter originalAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntArrayProtoAdapter(ProtoAdapter originalAdapter) {
        super(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(int[].class), null, originalAdapter.getSyntax(), new int[0], null, 32, null);
        Intrinsics.checkNotNullParameter(originalAdapter, "originalAdapter");
        this.originalAdapter = originalAdapter;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encodeWithTag(ProtoWriter writer, int i, int[] iArr) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (iArr != null) {
            if (iArr.length == 0) {
                return;
            }
            super.encodeWithTag(writer, i, (Object) iArr);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = 0;
        for (int i2 : value) {
            i += this.originalAdapter.encodedSize(Integer.valueOf(i2));
        }
        return i;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSizeWithTag(int i, int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return 0;
        }
        return super.encodedSizeWithTag(i, (Object) iArr);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter writer, int[] value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        for (int i : value) {
            this.originalAdapter.encode(writer, Integer.valueOf(i));
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int[] decode(ProtoReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return new int[]{((Number) this.originalAdapter.decode(reader)).intValue()};
    }
}

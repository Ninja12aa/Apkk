package com.grupopakar.zapateriaspakarapp.dto;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ItemMenuDTO.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes3.dex */
public final /* synthetic */ class ItemMenuDTO$$serializer implements GeneratedSerializer<ItemMenuDTO> {
    public static final int $stable;
    public static final ItemMenuDTO$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private ItemMenuDTO$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ItemMenuDTO$$serializer itemMenuDTO$$serializer = new ItemMenuDTO$$serializer();
        INSTANCE = itemMenuDTO$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO", itemMenuDTO$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("idMenu", true);
        pluginGeneratedSerialDescriptor.addElement("nombre", true);
        pluginGeneratedSerialDescriptor.addElement("idColeccion", true);
        pluginGeneratedSerialDescriptor.addElement("metadato", true);
        pluginGeneratedSerialDescriptor.addElement("padre", true);
        pluginGeneratedSerialDescriptor.addElement("orden", true);
        pluginGeneratedSerialDescriptor.addElement("child", false);
        pluginGeneratedSerialDescriptor.addElement("isParentPassed", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = ItemMenuDTO.$childSerializers;
        return new KSerializer[]{IntSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, lazyArr[6].getValue(), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ItemMenuDTO deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        boolean z;
        String str;
        int i;
        int i2;
        int i3;
        String str2;
        List list;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = ItemMenuDTO.$childSerializers;
        int i6 = 7;
        int i7 = 0;
        if (beginStructure.decodeSequentially()) {
            int decodeIntElement = beginStructure.decodeIntElement(serialDescriptor, 0);
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 1);
            int decodeIntElement2 = beginStructure.decodeIntElement(serialDescriptor, 2);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 3);
            int decodeIntElement3 = beginStructure.decodeIntElement(serialDescriptor, 4);
            int decodeIntElement4 = beginStructure.decodeIntElement(serialDescriptor, 5);
            list = (List) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            i5 = decodeIntElement;
            z = beginStructure.decodeBooleanElement(serialDescriptor, 7);
            i = decodeIntElement4;
            str2 = decodeStringElement2;
            i3 = decodeIntElement3;
            i2 = decodeIntElement2;
            str = decodeStringElement;
            i4 = 255;
        } else {
            boolean z2 = true;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            List list2 = null;
            String str3 = null;
            String str4 = null;
            boolean z3 = false;
            while (z2) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z2 = false;
                        i6 = 7;
                    case 0:
                        i7 |= 1;
                        i8 = beginStructure.decodeIntElement(serialDescriptor, 0);
                        i6 = 7;
                    case 1:
                        str3 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i7 |= 2;
                        i6 = 7;
                    case 2:
                        i11 = beginStructure.decodeIntElement(serialDescriptor, 2);
                        i7 |= 4;
                    case 3:
                        str4 = beginStructure.decodeStringElement(serialDescriptor, 3);
                        i7 |= 8;
                    case 4:
                        i10 = beginStructure.decodeIntElement(serialDescriptor, 4);
                        i7 |= 16;
                    case 5:
                        i9 = beginStructure.decodeIntElement(serialDescriptor, 5);
                        i7 |= 32;
                    case 6:
                        list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list2);
                        i7 |= 64;
                    case 7:
                        z3 = beginStructure.decodeBooleanElement(serialDescriptor, i6);
                        i7 |= 128;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            z = z3;
            str = str3;
            i = i9;
            i2 = i11;
            i3 = i10;
            str2 = str4;
            list = list2;
            i4 = i7;
            i5 = i8;
        }
        beginStructure.endStructure(serialDescriptor);
        return new ItemMenuDTO(i4, i5, str, i2, str2, i3, i, list, z, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ItemMenuDTO value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        ItemMenuDTO.write$Self$composeApp_release(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}

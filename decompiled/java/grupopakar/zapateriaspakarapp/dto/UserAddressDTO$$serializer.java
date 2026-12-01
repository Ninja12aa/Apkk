package com.grupopakar.zapateriaspakarapp.dto;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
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

/* compiled from: UserAddressDTO.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/grupopakar/zapateriaspakarapp/dto/UserAddressDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes3.dex */
public final /* synthetic */ class UserAddressDTO$$serializer implements GeneratedSerializer<UserAddressDTO> {
    public static final int $stable;
    public static final UserAddressDTO$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private UserAddressDTO$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        UserAddressDTO$$serializer userAddressDTO$$serializer = new UserAddressDTO$$serializer();
        INSTANCE = userAddressDTO$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO", userAddressDTO$$serializer, 22);
        pluginGeneratedSerialDescriptor.addElement("idDireccion", true);
        pluginGeneratedSerialDescriptor.addElement("idCliente", true);
        pluginGeneratedSerialDescriptor.addElement("alias", true);
        pluginGeneratedSerialDescriptor.addElement("nombreCompleto", true);
        pluginGeneratedSerialDescriptor.addElement("telefono", true);
        pluginGeneratedSerialDescriptor.addElement("fechaCreacion", true);
        pluginGeneratedSerialDescriptor.addElement("codigoPostal", true);
        pluginGeneratedSerialDescriptor.addElement("colonia", true);
        pluginGeneratedSerialDescriptor.addElement("calle", true);
        pluginGeneratedSerialDescriptor.addElement("numExt", true);
        pluginGeneratedSerialDescriptor.addElement("numInt", true);
        pluginGeneratedSerialDescriptor.addElement("sn", true);
        pluginGeneratedSerialDescriptor.addElement("municipio", true);
        pluginGeneratedSerialDescriptor.addElement("estado", true);
        pluginGeneratedSerialDescriptor.addElement("referencia", true);
        pluginGeneratedSerialDescriptor.addElement("principal", false);
        pluginGeneratedSerialDescriptor.addElement("casa", true);
        pluginGeneratedSerialDescriptor.addElement("trabajo", true);
        pluginGeneratedSerialDescriptor.addElement("tienda", true);
        pluginGeneratedSerialDescriptor.addElement("otro", true);
        pluginGeneratedSerialDescriptor.addElement("entreCalles", true);
        pluginGeneratedSerialDescriptor.addElement("abbCamino", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final UserAddressDTO deserialize(Decoder decoder) {
        Integer num;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        String str14;
        String str15;
        boolean z6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 5;
        int i3 = 3;
        int i4 = 4;
        int i5 = 2;
        int i6 = 0;
        if (beginStructure.decodeSequentially()) {
            Integer num2 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, null);
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 1);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 2);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 3);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 4);
            String decodeStringElement5 = beginStructure.decodeStringElement(serialDescriptor, 5);
            String decodeStringElement6 = beginStructure.decodeStringElement(serialDescriptor, 6);
            String decodeStringElement7 = beginStructure.decodeStringElement(serialDescriptor, 7);
            String decodeStringElement8 = beginStructure.decodeStringElement(serialDescriptor, 8);
            String decodeStringElement9 = beginStructure.decodeStringElement(serialDescriptor, 9);
            String decodeStringElement10 = beginStructure.decodeStringElement(serialDescriptor, 10);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(serialDescriptor, 11);
            String decodeStringElement11 = beginStructure.decodeStringElement(serialDescriptor, 12);
            String decodeStringElement12 = beginStructure.decodeStringElement(serialDescriptor, 13);
            String decodeStringElement13 = beginStructure.decodeStringElement(serialDescriptor, 14);
            boolean decodeBooleanElement2 = beginStructure.decodeBooleanElement(serialDescriptor, 15);
            boolean decodeBooleanElement3 = beginStructure.decodeBooleanElement(serialDescriptor, 16);
            boolean decodeBooleanElement4 = beginStructure.decodeBooleanElement(serialDescriptor, 17);
            boolean decodeBooleanElement5 = beginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean decodeBooleanElement6 = beginStructure.decodeBooleanElement(serialDescriptor, 19);
            str12 = beginStructure.decodeStringElement(serialDescriptor, 20);
            str13 = beginStructure.decodeStringElement(serialDescriptor, 21);
            str14 = decodeStringElement12;
            z5 = decodeBooleanElement6;
            z4 = decodeBooleanElement5;
            z3 = decodeBooleanElement4;
            z = decodeBooleanElement3;
            z6 = decodeBooleanElement2;
            str15 = decodeStringElement13;
            str5 = decodeStringElement5;
            str4 = decodeStringElement4;
            str8 = decodeStringElement8;
            str6 = decodeStringElement6;
            str7 = decodeStringElement7;
            str10 = decodeStringElement10;
            str9 = decodeStringElement9;
            i = 4194303;
            str2 = decodeStringElement2;
            str = decodeStringElement;
            str11 = decodeStringElement11;
            str3 = decodeStringElement3;
            z2 = decodeBooleanElement;
            num = num2;
        } else {
            boolean z7 = true;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            Integer num3 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            String str27 = null;
            String str28 = null;
            String str29 = null;
            String str30 = null;
            boolean z13 = false;
            while (z7) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z7 = false;
                        i3 = 3;
                        i4 = 4;
                        i5 = 2;
                    case 0:
                        i6 |= 1;
                        num3 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num3);
                        i2 = 5;
                        i3 = 3;
                        i4 = 4;
                        i5 = 2;
                    case 1:
                        str16 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i6 |= 2;
                        i2 = 5;
                        i5 = 2;
                    case 2:
                        int i7 = i5;
                        str17 = beginStructure.decodeStringElement(serialDescriptor, i7);
                        i6 |= 4;
                        i5 = i7;
                        i2 = 5;
                    case 3:
                        str18 = beginStructure.decodeStringElement(serialDescriptor, i3);
                        i6 |= 8;
                        i5 = 2;
                    case 4:
                        str19 = beginStructure.decodeStringElement(serialDescriptor, i4);
                        i6 |= 16;
                        i5 = 2;
                    case 5:
                        str20 = beginStructure.decodeStringElement(serialDescriptor, i2);
                        i6 |= 32;
                        i5 = 2;
                    case 6:
                        str21 = beginStructure.decodeStringElement(serialDescriptor, 6);
                        i6 |= 64;
                        i5 = 2;
                    case 7:
                        str22 = beginStructure.decodeStringElement(serialDescriptor, 7);
                        i6 |= 128;
                        i5 = 2;
                    case 8:
                        str23 = beginStructure.decodeStringElement(serialDescriptor, 8);
                        i6 |= 256;
                        i5 = 2;
                    case 9:
                        str24 = beginStructure.decodeStringElement(serialDescriptor, 9);
                        i6 |= 512;
                        i5 = 2;
                    case 10:
                        str25 = beginStructure.decodeStringElement(serialDescriptor, 10);
                        i6 |= 1024;
                        i5 = 2;
                    case 11:
                        z12 = beginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i6 |= 2048;
                        i5 = 2;
                    case 12:
                        str26 = beginStructure.decodeStringElement(serialDescriptor, 12);
                        i6 |= 4096;
                        i5 = 2;
                    case 13:
                        str27 = beginStructure.decodeStringElement(serialDescriptor, 13);
                        i6 |= 8192;
                        i5 = 2;
                    case 14:
                        str28 = beginStructure.decodeStringElement(serialDescriptor, 14);
                        i6 |= 16384;
                        i5 = 2;
                    case 15:
                        i6 |= 32768;
                        z8 = beginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i5 = 2;
                    case 16:
                        i6 |= 65536;
                        z13 = beginStructure.decodeBooleanElement(serialDescriptor, 16);
                        i5 = 2;
                    case 17:
                        z9 = beginStructure.decodeBooleanElement(serialDescriptor, 17);
                        i6 |= 131072;
                        i5 = 2;
                    case 18:
                        z10 = beginStructure.decodeBooleanElement(serialDescriptor, 18);
                        i6 |= 262144;
                        i5 = 2;
                    case 19:
                        z11 = beginStructure.decodeBooleanElement(serialDescriptor, 19);
                        i6 |= 524288;
                        i5 = 2;
                    case 20:
                        str29 = beginStructure.decodeStringElement(serialDescriptor, 20);
                        i6 |= 1048576;
                    case 21:
                        str30 = beginStructure.decodeStringElement(serialDescriptor, 21);
                        i6 |= 2097152;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            num = num3;
            z = z13;
            str = str16;
            str2 = str17;
            str3 = str18;
            str4 = str19;
            str5 = str20;
            str6 = str21;
            str7 = str22;
            str8 = str23;
            str9 = str24;
            str10 = str25;
            str11 = str26;
            str12 = str29;
            str13 = str30;
            z2 = z12;
            i = i6;
            z3 = z9;
            z4 = z10;
            z5 = z11;
            str14 = str27;
            str15 = str28;
            z6 = z8;
        }
        beginStructure.endStructure(serialDescriptor);
        return new UserAddressDTO(i, num, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, z2, str11, str14, str15, z6, z, z3, z4, z5, str12, str13, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, UserAddressDTO value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        UserAddressDTO.write$Self$composeApp_release(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}

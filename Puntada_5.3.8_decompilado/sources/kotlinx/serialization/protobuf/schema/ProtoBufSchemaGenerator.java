package kotlinx.serialization.protobuf.schema;

import androidx.privacysandbox.ads.adservices.adid.AdId$$ExternalSyntheticBackport0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import kotlinx.serialization.protobuf.ProtoNumber;
import kotlinx.serialization.protobuf.ProtoPacked;
import kotlinx.serialization.protobuf.ProtoType;
import kotlinx.serialization.protobuf.internal.HelpersKt;
import kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public final class ProtoBufSchemaGenerator {
    public static final ProtoBufSchemaGenerator INSTANCE = new ProtoBufSchemaGenerator();
    private static final TypeDefinition SyntheticPolymorphicType = new TypeDefinition(SerialDescriptorsKt.buildClassSerialDescriptor("KotlinxSerializationPolymorphic", new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$SyntheticPolymorphicType$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ClassSerialDescriptorBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "type", SerialDescriptorsKt.PrimitiveSerialDescriptor("typeDescriptor", PrimitiveKind.STRING.INSTANCE), null, false, 12, null);
            ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "value", SerialDescriptorsKt.buildSerialDescriptor("valueDescriptor", StructureKind.LIST.INSTANCE, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$SyntheticPolymorphicType$1.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(ClassSerialDescriptorBuilder buildSerialDescriptor) {
                    Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                    ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "0", BuiltinSerializersKt.serializer(ByteCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
                }
            }), null, false, 12, null);
        }
    }), true, "polymorphic types", null, null, 24, null);
    private static final Regex IDENTIFIER_REGEX = new Regex("[A-Za-z][A-Za-z0-9_]*");

    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProtoIntegerType.values().length];
            try {
                iArr[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProtoBufSchemaGenerator() {
    }

    @NotNull
    public final String generateSchemaText(@NotNull SerialDescriptor rootDescriptor, @Nullable String str, @NotNull Map<String, String> options) {
        Intrinsics.checkNotNullParameter(rootDescriptor, "rootDescriptor");
        Intrinsics.checkNotNullParameter(options, "options");
        return generateSchemaText(CollectionsKt.listOf(rootDescriptor), str, options);
    }

    @NotNull
    public final String generateSchemaText(@NotNull List<? extends SerialDescriptor> descriptors, @Nullable String str, @NotNull Map<String, String> options) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Intrinsics.checkNotNullParameter(options, "options");
        if (str != null) {
            INSTANCE.checkIsValidFullIdentifier(str, new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateSchemaText$1$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return "Incorrect protobuf package name '" + it + '\'';
                }
            });
        }
        checkDoubles(descriptors);
        StringBuilder sb = new StringBuilder();
        generateProto2SchemaText(sb, descriptors, str, options);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final void checkDoubles(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        List list2 = list;
        ArrayList<String> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.getMessageOrEnumName((SerialDescriptor) it.next()));
        }
        for (String str : arrayList2) {
            if (!linkedHashSet.add(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException("Serial names of the following types are duplicated: " + arrayList);
    }

    private final void generateProto2SchemaText(StringBuilder sb, List list, String str, Map map) {
        sb.append("syntax = \"proto2\";");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        if (str != null) {
            sb.append("package ");
            sb.append(str);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append(';');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String removeLineBreaks = removeLineBreaks(str2);
            String removeLineBreaks2 = removeLineBreaks(str3);
            checkIsValidFullIdentifier(removeLineBreaks, new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateProto2SchemaText$2
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return "Invalid option name '" + it + '\'';
                }
            });
            sb.append("option ");
            sb.append(removeLineBreaks);
            sb.append(" = \"");
            sb.append(removeLineBreaks2);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append("\";");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeDefinition((SerialDescriptor) it.next(), false, null, null, null, 30, null));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayDeque.add((TypeDefinition) it2.next());
        }
        while (!arrayDeque.isEmpty()) {
            TypeDefinition typeDefinition = (TypeDefinition) arrayDeque.removeFirst();
            SerialDescriptor descriptor = typeDefinition.getDescriptor();
            if (linkedHashSet.add(getMessageOrEnumName(descriptor))) {
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                if (isProtobufMessage(descriptor)) {
                    arrayDeque.addAll(generateMessage(sb, typeDefinition));
                } else {
                    if (!isProtobufEnum(descriptor)) {
                        throw new IllegalStateException("Unrecognized custom type with serial name '" + descriptor.getSerialName() + "' and kind '" + descriptor.getKind() + '\'');
                    }
                    generateEnum(sb, typeDefinition);
                }
            }
        }
    }

    private final List generateMessage(StringBuilder sb, TypeDefinition typeDefinition) {
        final String messageOrEnumName;
        List generateMapType;
        char c;
        ProtoBufSchemaGenerator protoBufSchemaGenerator = this;
        final SerialDescriptor descriptor = typeDefinition.getDescriptor();
        if (typeDefinition.isSynthetic()) {
            sb.append("// This message was generated to support ");
            sb.append(typeDefinition.getAbility());
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append(" and does not present in Kotlin.");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            messageOrEnumName = descriptor.getSerialName();
            if (typeDefinition.getContainingMessageName() != null) {
                sb.append("// Containing message '");
                sb.append(typeDefinition.getContainingMessageName());
                sb.append("', field '");
                sb.append(typeDefinition.getFieldName());
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\'');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        } else {
            messageOrEnumName = protoBufSchemaGenerator.getMessageOrEnumName(descriptor);
            protoBufSchemaGenerator.checkIsValidIdentifier(messageOrEnumName, new Function0() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateMessage$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Invalid name for the message in protobuf schema '" + messageOrEnumName + "'. Serial name of the class '" + descriptor.getSerialName() + '\'';
                }
            });
            String removeLineBreaks = protoBufSchemaGenerator.removeLineBreaks(descriptor.getSerialName());
            if (!Intrinsics.areEqual(removeLineBreaks, messageOrEnumName)) {
                sb.append("// serial name '");
                sb.append(removeLineBreaks);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\'');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append("message ");
        sb.append(messageOrEnumName);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append(" {");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        int elementsCount = descriptor.getElementsCount();
        int i = 0;
        while (i < elementsCount) {
            final String elementName = descriptor.getElementName(i);
            protoBufSchemaGenerator.checkIsValidIdentifier(elementName, new Function0() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateMessage$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Invalid name of the field '" + elementName + "' in message '" + messageOrEnumName + "' for class with serial name '" + descriptor.getSerialName() + '\'';
                }
            });
            SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
            boolean isProtobufRepeated = protoBufSchemaGenerator.isProtobufRepeated(elementDescriptor);
            if (protoBufSchemaGenerator.isProtobufNamedType(elementDescriptor)) {
                generateMapType = protoBufSchemaGenerator.generateNamedType(sb, typeDefinition, i);
            } else if (isProtobufRepeated) {
                generateMapType = protoBufSchemaGenerator.generateListType(sb, typeDefinition, i);
            } else {
                if (!protoBufSchemaGenerator.isProtobufMap(elementDescriptor)) {
                    throw new IllegalStateException("Unprocessed message field type with serial name '" + elementDescriptor.getSerialName() + "' and kind '" + elementDescriptor.getKind() + '\'');
                }
                generateMapType = protoBufSchemaGenerator.generateMapType(sb, typeDefinition, i);
            }
            CollectionsKt.addAll(arrayList, generateMapType);
            List<Annotation> elementAnnotations = descriptor.getElementAnnotations(i);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : elementAnnotations) {
                if (obj instanceof ProtoNumber) {
                    arrayList2.add(obj);
                }
            }
            ProtoNumber protoNumber = (ProtoNumber) CollectionsKt.singleOrNull(arrayList2);
            int number = protoNumber != null ? protoNumber.number() : i + 1;
            if (!linkedHashSet.add(Integer.valueOf(number))) {
                throw new IllegalArgumentException("Field number " + number + " is repeated in the class with serial name " + descriptor.getSerialName());
            }
            sb.append(' ');
            sb.append(elementName);
            sb.append(" = ");
            sb.append(number);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : elementAnnotations) {
                if (obj2 instanceof ProtoPacked) {
                    arrayList3.add(obj2);
                }
            }
            if (CollectionsKt.singleOrNull(arrayList3) == null || !isProtobufRepeated) {
                c = '\n';
            } else if (HelpersKt.isPackable(elementDescriptor.getElementDescriptor(0))) {
                sb.append(" [packed=true];");
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                i++;
                protoBufSchemaGenerator = this;
            } else {
                c = '\n';
            }
            sb.append(';');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append(c);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            i++;
            protoBufSchemaGenerator = this;
        }
        sb.append('}');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List generateNamedType(StringBuilder sb, TypeDefinition typeDefinition, int i) {
        String str;
        List listOf;
        String messageOrEnumName;
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        SerialDescriptor serialDescriptor = elementDescriptor;
        while (serialDescriptor.isInline()) {
            serialDescriptor = serialDescriptor.getElementDescriptor(0);
        }
        if (isSealedPolymorphic(descriptor) && i == 1) {
            sb.append("  // decoded as message with one of these types:");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            Iterable elementDescriptors = SerialDescriptorKt.getElementDescriptors(serialDescriptor);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elementDescriptors, 10));
            Iterator it = elementDescriptors.iterator();
            while (it.hasNext()) {
                arrayList.add(new TypeDefinition((SerialDescriptor) it.next(), false, null, null, null, 30, null));
            }
            listOf = CollectionsKt.toList(arrayList);
            int i2 = 0;
            for (Object obj : listOf) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TypeDefinition typeDefinition2 = (TypeDefinition) obj;
                sb.append("  //   message ");
                ProtoBufSchemaGenerator protoBufSchemaGenerator = INSTANCE;
                sb.append(protoBufSchemaGenerator.getMessageOrEnumName(typeDefinition2.getDescriptor()));
                sb.append(", serial name '");
                sb.append(protoBufSchemaGenerator.removeLineBreaks(typeDefinition2.getDescriptor().getSerialName()));
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\'');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                i2 = i3;
            }
            messageOrEnumName = scalarTypeName$default(this, serialDescriptor, null, 1, null);
        } else if (isProtobufScalar(serialDescriptor)) {
            listOf = CollectionsKt.emptyList();
            messageOrEnumName = scalarTypeName(serialDescriptor, descriptor.getElementAnnotations(i));
        } else {
            if (isOpenPolymorphic(serialDescriptor)) {
                TypeDefinition typeDefinition3 = SyntheticPolymorphicType;
                List listOf2 = CollectionsKt.listOf(typeDefinition3);
                str = "append(...)";
                messageOrEnumName = typeDefinition3.getDescriptor().getSerialName();
                listOf = listOf2;
            } else {
                str = "append(...)";
                listOf = CollectionsKt.listOf(new TypeDefinition(serialDescriptor, false, null, null, null, 30, null));
                messageOrEnumName = getMessageOrEnumName(serialDescriptor);
            }
            if (descriptor.isElementOptional(i)) {
                sb.append("  // WARNING: a default value decoded when value is missing");
                Intrinsics.checkNotNullExpressionValue(sb, str);
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, str);
            }
            boolean z = !elementDescriptor.isNullable() || descriptor.isElementOptional(i);
            sb.append("  ");
            sb.append(!z ? "optional " : "required ");
            sb.append(messageOrEnumName);
            return listOf;
        }
        str = "append(...)";
        if (descriptor.isElementOptional(i)) {
        }
        if (elementDescriptor.isNullable()) {
        }
        sb.append("  ");
        sb.append(!z ? "optional " : "required ");
        sb.append(messageOrEnumName);
        return listOf;
    }

    private final List generateMapType(StringBuilder sb, TypeDefinition typeDefinition, int i) {
        TypeDefinition typeDefinition2;
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        SerialDescriptor elementDescriptor2 = elementDescriptor.getElementDescriptor(1);
        if (isProtobufCollection(elementDescriptor2)) {
            typeDefinition2 = createNestedCollectionType(typeDefinition, i, elementDescriptor2, "nested collection in map value");
        } else {
            typeDefinition2 = new TypeDefinition(elementDescriptor2, false, null, null, null, 30, null);
        }
        SerialDescriptor descriptor2 = typeDefinition2.getDescriptor();
        if (elementDescriptor2.isNullable()) {
            sb.append("  // WARNING: nullable map values can not be represented in protobuf");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        generateCollectionAbsenceComment(sb, descriptor, elementDescriptor, i);
        String scalarTypeName = scalarTypeName(elementDescriptor.getElementDescriptor(0), elementDescriptor.getElementAnnotations(0));
        String protobufTypeName = protobufTypeName(descriptor2, elementDescriptor.getElementAnnotations(1));
        sb.append("  map<");
        sb.append(scalarTypeName);
        sb.append(", ");
        sb.append(protobufTypeName);
        sb.append(">");
        if (isProtobufMessageOrEnum(descriptor2)) {
            return CollectionsKt.listOf(typeDefinition2);
        }
        return CollectionsKt.emptyList();
    }

    private final List generateListType(StringBuilder sb, TypeDefinition typeDefinition, int i) {
        TypeDefinition createLegacyMapType;
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        SerialDescriptor elementDescriptor2 = elementDescriptor.getElementDescriptor(0);
        if (Intrinsics.areEqual(elementDescriptor.getKind(), StructureKind.LIST.INSTANCE)) {
            if (isProtobufCollection(elementDescriptor2)) {
                createLegacyMapType = createNestedCollectionType(typeDefinition, i, elementDescriptor2, "nested collection in list");
            } else {
                createLegacyMapType = new TypeDefinition(elementDescriptor2, false, null, null, null, 30, null);
            }
        } else {
            createLegacyMapType = createLegacyMapType(typeDefinition, i, "legacy map");
        }
        SerialDescriptor descriptor2 = createLegacyMapType.getDescriptor();
        if (descriptor2.isNullable()) {
            sb.append("  // WARNING: nullable elements of collections can not be represented in protobuf");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        generateCollectionAbsenceComment(sb, descriptor, elementDescriptor, i);
        String protobufTypeName = protobufTypeName(descriptor2, descriptor.getElementAnnotations(i));
        sb.append("  repeated ");
        sb.append(protobufTypeName);
        if (isProtobufMessageOrEnum(descriptor2)) {
            return CollectionsKt.listOf(createLegacyMapType);
        }
        return CollectionsKt.emptyList();
    }

    private final void generateEnum(StringBuilder sb, TypeDefinition typeDefinition) {
        final SerialDescriptor descriptor = typeDefinition.getDescriptor();
        final String messageOrEnumName = getMessageOrEnumName(descriptor);
        checkIsValidIdentifier(messageOrEnumName, new Function0() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateEnum$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Invalid name for the enum in protobuf schema '" + messageOrEnumName + "'. Serial name of the enum class '" + descriptor.getSerialName() + '\'';
            }
        });
        String removeLineBreaks = removeLineBreaks(descriptor.getSerialName());
        if (!Intrinsics.areEqual(removeLineBreaks, messageOrEnumName)) {
            sb.append("// serial name '");
            sb.append(removeLineBreaks);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\'');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        sb.append("enum ");
        sb.append(messageOrEnumName);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append(" {");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i = 0;
        for (Object obj : SerialDescriptorKt.getElementDescriptors(descriptor)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProtoBufSchemaGenerator protoBufSchemaGenerator = INSTANCE;
            final String protobufEnumElementName = protoBufSchemaGenerator.getProtobufEnumElementName((SerialDescriptor) obj);
            protoBufSchemaGenerator.checkIsValidIdentifier(protobufEnumElementName, new Function0() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$generateEnum$2$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "The enum element name '" + protobufEnumElementName + "' is invalid in the protobuf schema. Serial name of the enum class '" + descriptor.getSerialName() + '\'';
                }
            });
            List<Annotation> elementAnnotations = descriptor.getElementAnnotations(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : elementAnnotations) {
                if (obj2 instanceof ProtoNumber) {
                    arrayList.add(obj2);
                }
            }
            ProtoNumber protoNumber = (ProtoNumber) CollectionsKt.singleOrNull(arrayList);
            if (protoNumber != null) {
                i = protoNumber.number();
            }
            if (!linkedHashSet.add(Integer.valueOf(i))) {
                linkedHashSet2.add(Integer.valueOf(i));
            }
            sb.append("  ");
            sb.append(protobufEnumElementName);
            sb.append(" = ");
            sb.append(i);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append(';');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            i = i2;
        }
        if (!linkedHashSet2.isEmpty()) {
            throw new IllegalArgumentException("The class with serial name " + descriptor.getSerialName() + " has duplicate elements with numbers " + linkedHashSet2);
        }
        sb.append('}');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
    }

    private final boolean isOpenPolymorphic(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.OPEN.INSTANCE);
    }

    private final boolean isSealedPolymorphic(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.SEALED.INSTANCE);
    }

    private final boolean isProtobufNamedType(SerialDescriptor serialDescriptor) {
        return isProtobufMessageOrEnum(serialDescriptor) || isProtobufScalar(serialDescriptor);
    }

    private final boolean isProtobufScalar(SerialDescriptor serialDescriptor) {
        return (serialDescriptor.getKind() instanceof PrimitiveKind) || ((serialDescriptor.getKind() instanceof StructureKind.LIST) && serialDescriptor.getElementDescriptor(0).getKind() == PrimitiveKind.BYTE.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE);
    }

    private final boolean isProtobufMessageOrEnum(SerialDescriptor serialDescriptor) {
        return isProtobufMessage(serialDescriptor) || isProtobufEnum(serialDescriptor);
    }

    private final boolean isProtobufMessage(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.CLASS.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.OBJECT.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.SEALED.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.OPEN.INSTANCE);
    }

    private final boolean isProtobufCollection(SerialDescriptor serialDescriptor) {
        return isProtobufRepeated(serialDescriptor) || isProtobufMap(serialDescriptor);
    }

    private final boolean isProtobufRepeated(SerialDescriptor serialDescriptor) {
        return (Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.LIST.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getElementDescriptor(0).getKind(), PrimitiveKind.BYTE.INSTANCE)) || (Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE) && !isValidMapKey(serialDescriptor.getElementDescriptor(0)));
    }

    private final boolean isProtobufMap(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE) && isValidMapKey(serialDescriptor.getElementDescriptor(0));
    }

    private final boolean isProtobufEnum(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.ENUM.INSTANCE);
    }

    private final boolean isValidMapKey(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.INT.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.LONG.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.BOOLEAN.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.STRING.INSTANCE);
    }

    private final String getMessageOrEnumName(SerialDescriptor serialDescriptor) {
        return StringsKt.removeSuffix(StringsKt.substringAfterLast(serialDescriptor.getSerialName(), '.', serialDescriptor.getSerialName()), "?");
    }

    private final String protobufTypeName(SerialDescriptor serialDescriptor, List list) {
        if (isProtobufScalar(serialDescriptor)) {
            return scalarTypeName(serialDescriptor, list);
        }
        return getMessageOrEnumName(serialDescriptor);
    }

    private final String getProtobufEnumElementName(SerialDescriptor serialDescriptor) {
        return StringsKt.substringAfterLast(serialDescriptor.getSerialName(), '.', serialDescriptor.getSerialName());
    }

    static /* synthetic */ String scalarTypeName$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, SerialDescriptor serialDescriptor, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return protoBufSchemaGenerator.scalarTypeName(serialDescriptor, list);
    }

    private final String scalarTypeName(SerialDescriptor serialDescriptor, List list) {
        ProtoIntegerType protoIntegerType;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ProtoType) {
                arrayList.add(obj);
            }
        }
        ProtoType protoType = (ProtoType) CollectionsKt.firstOrNull((List) arrayList);
        if (protoType == null || (protoIntegerType = protoType.type()) == null) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        if (Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE)) {
            return "bytes";
        }
        if ((serialDescriptor.getKind() instanceof StructureKind.LIST) && Intrinsics.areEqual(serialDescriptor.getElementDescriptor(0).getKind(), PrimitiveKind.BYTE.INSTANCE)) {
            return "bytes";
        }
        SerialKind kind = serialDescriptor.getKind();
        Intrinsics.checkNotNull(kind, "null cannot be cast to non-null type kotlinx.serialization.descriptors.PrimitiveKind");
        PrimitiveKind primitiveKind = (PrimitiveKind) kind;
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.BOOLEAN.INSTANCE)) {
            return "bool";
        }
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.BYTE.INSTANCE) ? true : Intrinsics.areEqual(primitiveKind, PrimitiveKind.CHAR.INSTANCE) ? true : Intrinsics.areEqual(primitiveKind, PrimitiveKind.SHORT.INSTANCE) ? true : Intrinsics.areEqual(primitiveKind, PrimitiveKind.INT.INSTANCE)) {
            int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
            if (i == 1) {
                return "int32";
            }
            if (i == 2) {
                return "sint32";
            }
            if (i == 3) {
                return "fixed32";
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.LONG.INSTANCE)) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
            if (i2 == 1) {
                return "int64";
            }
            if (i2 == 2) {
                return "sint64";
            }
            if (i2 == 3) {
                return "fixed64";
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.FLOAT.INSTANCE)) {
            return "float";
        }
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.DOUBLE.INSTANCE)) {
            return "double";
        }
        if (Intrinsics.areEqual(primitiveKind, PrimitiveKind.STRING.INSTANCE)) {
            return "string";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TypeDefinition {
        private final String ability;
        private final String containingMessageName;
        private final SerialDescriptor descriptor;
        private final String fieldName;
        private final boolean isSynthetic;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TypeDefinition)) {
                return false;
            }
            TypeDefinition typeDefinition = (TypeDefinition) obj;
            return Intrinsics.areEqual(this.descriptor, typeDefinition.descriptor) && this.isSynthetic == typeDefinition.isSynthetic && Intrinsics.areEqual(this.ability, typeDefinition.ability) && Intrinsics.areEqual(this.containingMessageName, typeDefinition.containingMessageName) && Intrinsics.areEqual(this.fieldName, typeDefinition.fieldName);
        }

        public int hashCode() {
            int hashCode = ((this.descriptor.hashCode() * 31) + AdId$$ExternalSyntheticBackport0.m(this.isSynthetic)) * 31;
            String str = this.ability;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.containingMessageName;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fieldName;
            return hashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "TypeDefinition(descriptor=" + this.descriptor + ", isSynthetic=" + this.isSynthetic + ", ability=" + this.ability + ", containingMessageName=" + this.containingMessageName + ", fieldName=" + this.fieldName + ')';
        }

        public TypeDefinition(SerialDescriptor descriptor, boolean z, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            this.descriptor = descriptor;
            this.isSynthetic = z;
            this.ability = str;
            this.containingMessageName = str2;
            this.fieldName = str3;
        }

        public /* synthetic */ TypeDefinition(SerialDescriptor serialDescriptor, boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(serialDescriptor, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
        }

        public final SerialDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final boolean isSynthetic() {
            return this.isSynthetic;
        }

        public final String getAbility() {
            return this.ability;
        }

        public final String getContainingMessageName() {
            return this.containingMessageName;
        }

        public final String getFieldName() {
            return this.fieldName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class NotNullSerialDescriptor implements SerialDescriptor {
        private final boolean isNullable;
        private final SerialDescriptor original;

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public List getAnnotations() {
            return this.original.getAnnotations();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public List getElementAnnotations(int i) {
            return this.original.getElementAnnotations(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public SerialDescriptor getElementDescriptor(int i) {
            return this.original.getElementDescriptor(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public int getElementIndex(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.original.getElementIndex(name);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public String getElementName(int i) {
            return this.original.getElementName(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public int getElementsCount() {
            return this.original.getElementsCount();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public SerialKind getKind() {
            return this.original.getKind();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public String getSerialName() {
            return this.original.getSerialName();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isElementOptional(int i) {
            return this.original.isElementOptional(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isInline() {
            return this.original.isInline();
        }

        public NotNullSerialDescriptor(SerialDescriptor original) {
            Intrinsics.checkNotNullParameter(original, "original");
            this.original = original;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isNullable() {
            return this.isNullable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotNullSerialDescriptor getNotNull(SerialDescriptor serialDescriptor) {
        return new NotNullSerialDescriptor(serialDescriptor);
    }

    private final void generateCollectionAbsenceComment(StringBuilder sb, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2, int i) {
        if (!serialDescriptor2.isNullable() && serialDescriptor.isElementOptional(i)) {
            sb.append("  // WARNING: a default value decoded when value is missing");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            return;
        }
        if (serialDescriptor2.isNullable() && !serialDescriptor.isElementOptional(i)) {
            sb.append("  // WARNING: an empty collection decoded when a value is missing");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            return;
        }
        if (serialDescriptor2.isNullable() && serialDescriptor.isElementOptional(i)) {
            sb.append("  // WARNING: a default value decoded when value is missing");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
    }

    private final TypeDefinition createLegacyMapType(TypeDefinition typeDefinition, int i, String str) {
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        final SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        String elementName = descriptor.getElementName(i);
        String messageOrEnumName = getMessageOrEnumName(descriptor);
        SerialDescriptor buildClassSerialDescriptor = SerialDescriptorsKt.buildClassSerialDescriptor(messageOrEnumName + '_' + elementName, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$createLegacyMapType$wrapperDescriptor$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ClassSerialDescriptorBuilder) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ClassSerialDescriptorBuilder buildClassSerialDescriptor2) {
                ProtoBufSchemaGenerator.NotNullSerialDescriptor notNull;
                ProtoBufSchemaGenerator.NotNullSerialDescriptor notNull2;
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor2, "$this$buildClassSerialDescriptor");
                ProtoBufSchemaGenerator protoBufSchemaGenerator = ProtoBufSchemaGenerator.INSTANCE;
                notNull = protoBufSchemaGenerator.getNotNull(SerialDescriptor.this.getElementDescriptor(0));
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor2, "key", notNull, null, false, 12, null);
                notNull2 = protoBufSchemaGenerator.getNotNull(SerialDescriptor.this.getElementDescriptor(1));
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor2, "value", notNull2, null, false, 12, null);
            }
        });
        String containingMessageName = typeDefinition.getContainingMessageName();
        String str2 = containingMessageName == null ? messageOrEnumName : containingMessageName;
        String fieldName = typeDefinition.getFieldName();
        return new TypeDefinition(buildClassSerialDescriptor, true, str, str2, fieldName == null ? elementName : fieldName);
    }

    private final TypeDefinition createNestedCollectionType(TypeDefinition typeDefinition, int i, final SerialDescriptor serialDescriptor, String str) {
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        String elementName = descriptor.getElementName(i);
        String messageOrEnumName = getMessageOrEnumName(descriptor);
        SerialDescriptor buildClassSerialDescriptor = SerialDescriptorsKt.buildClassSerialDescriptor(messageOrEnumName + '_' + elementName, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator$createNestedCollectionType$wrapperDescriptor$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ClassSerialDescriptorBuilder) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ClassSerialDescriptorBuilder buildClassSerialDescriptor2) {
                ProtoBufSchemaGenerator.NotNullSerialDescriptor notNull;
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor2, "$this$buildClassSerialDescriptor");
                notNull = ProtoBufSchemaGenerator.INSTANCE.getNotNull(SerialDescriptor.this);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor2, "value", notNull, null, false, 12, null);
            }
        });
        String containingMessageName = typeDefinition.getContainingMessageName();
        String str2 = containingMessageName == null ? messageOrEnumName : containingMessageName;
        String fieldName = typeDefinition.getFieldName();
        return new TypeDefinition(buildClassSerialDescriptor, true, str, str2, fieldName == null ? elementName : fieldName);
    }

    private final String removeLineBreaks(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(str, '\n', ' ', false, 4, (Object) null), '\r', ' ', false, 4, (Object) null);
    }

    private final void checkIsValidFullIdentifier(String str, Function1 function1) {
        List split$default = StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, null);
        if ((split$default instanceof Collection) && split$default.isEmpty()) {
            return;
        }
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            if (!IDENTIFIER_REGEX.matches((String) it.next())) {
                throw new IllegalArgumentException((String) function1.invoke(str));
            }
        }
    }

    private final void checkIsValidIdentifier(String str, Function0 function0) {
        if (!IDENTIFIER_REGEX.matches(str)) {
            throw new IllegalArgumentException((String) function0.invoke());
        }
    }
}

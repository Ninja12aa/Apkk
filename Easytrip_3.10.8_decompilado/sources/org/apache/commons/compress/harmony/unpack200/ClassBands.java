package org.apache.commons.compress.harmony.unpack200;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.stripe.android.model.Stripe3ds2AuthResult;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantValueAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.DeprecatedAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.EnclosingMethodAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionsAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LineNumberTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LocalVariableTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LocalVariableTypeTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.SignatureAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.SourceFileAttribute;

/* loaded from: classes4.dex */
public class ClassBands extends BandSet {
    private final AttributeLayoutMap attrMap;
    private long[] classAccessFlags;
    private ArrayList[] classAttributes;
    private final int classCount;
    private int[] classFieldCount;
    private long[] classFlags;
    private int[][] classInterfacesInts;
    private int[] classMethodCount;
    private int[] classSuperInts;
    private String[] classThis;
    private int[] classThisInts;
    private int[] classVersionMajor;
    private int[] classVersionMinor;
    private List[] codeAttributes;
    private int[][] codeHandlerCatchPO;
    private int[][] codeHandlerClassRCN;
    private int[] codeHandlerCount;
    private int[][] codeHandlerEndPO;
    private int[][] codeHandlerStartP;
    private boolean[] codeHasAttributes;
    private int[] codeMaxNALocals;
    private int[] codeMaxStack;
    private final CpBands cpBands;
    private long[][] fieldAccessFlags;
    private ArrayList[][] fieldAttributes;
    private String[][] fieldDescr;
    private int[][] fieldDescrInts;
    private long[][] fieldFlags;
    private IcTuple[][] icLocal;
    private long[][] methodAccessFlags;
    private int[] methodAttrCalls;
    private ArrayList[][] methodAttributes;
    private String[][] methodDescr;
    private int[][] methodDescrInts;
    private long[][] methodFlags;
    private final SegmentOptions options;

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
    }

    public ClassBands(Segment segment) {
        super(segment);
        this.attrMap = segment.getAttrDefinitionBands().getAttributeDefinitionMap();
        this.cpBands = segment.getCpBands();
        this.classCount = this.header.getClassCount();
        this.options = this.header.getOptions();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) throws IOException, Pack200Exception {
        int classCount = this.header.getClassCount();
        int[] decodeBandInt = decodeBandInt("class_this", inputStream, Codec.DELTA5, classCount);
        this.classThisInts = decodeBandInt;
        this.classThis = getReferences(decodeBandInt, this.cpBands.getCpClass());
        this.classSuperInts = decodeBandInt("class_super", inputStream, Codec.DELTA5, classCount);
        this.classInterfacesInts = decodeBandInt("class_interface", inputStream, Codec.DELTA5, decodeBandInt("class_interface_count", inputStream, Codec.DELTA5, classCount));
        this.classFieldCount = decodeBandInt("class_field_count", inputStream, Codec.DELTA5, classCount);
        this.classMethodCount = decodeBandInt("class_method_count", inputStream, Codec.DELTA5, classCount);
        parseFieldBands(inputStream);
        parseMethodBands(inputStream);
        parseClassAttrBands(inputStream);
        parseCodeBands(inputStream);
    }

    private void parseFieldBands(InputStream inputStream) throws IOException, Pack200Exception {
        int[][] decodeBandInt = decodeBandInt("field_descr", inputStream, Codec.DELTA5, this.classFieldCount);
        this.fieldDescrInts = decodeBandInt;
        this.fieldDescr = getReferences(decodeBandInt, this.cpBands.getCpDescriptor());
        parseFieldAttrBands(inputStream);
    }

    private void parseFieldAttrBands(InputStream inputStream) throws IOException, Pack200Exception {
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        InputStream inputStream2 = inputStream;
        long[][] parseFlags = parseFlags("field_flags", inputStream, this.classFieldCount, Codec.UNSIGNED5, this.options.hasFieldFlagsHi());
        this.fieldFlags = parseFlags;
        int[] decodeBandInt = decodeBandInt("field_attr_calls", inputStream2, Codec.UNSIGNED5, getCallCount(decodeBandInt("field_attr_indexes", inputStream2, Codec.UNSIGNED5, decodeBandInt("field_attr_count", inputStream2, Codec.UNSIGNED5, SegmentUtils.countBit16(parseFlags))), this.fieldFlags, 1));
        this.fieldAttributes = new ArrayList[this.classCount];
        for (int i3 = 0; i3 < this.classCount; i3++) {
            this.fieldAttributes[i3] = new ArrayList[this.fieldFlags[i3].length];
            for (int i4 = 0; i4 < this.fieldFlags[i3].length; i4++) {
                this.fieldAttributes[i3][i4] = new ArrayList();
            }
        }
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CONSTANT_VALUE, 1);
        int[] decodeBandInt2 = decodeBandInt("field_ConstantValue_KQ", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(this.fieldFlags, attributeLayout));
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 1);
        int[] decodeBandInt3 = decodeBandInt("field_Signature_RS", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(this.fieldFlags, attributeLayout2));
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 1);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < this.classCount) {
            int i8 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i5];
                if (i8 < jArr.length) {
                    long j = jArr[i8];
                    if (attributeLayout3.matches(j)) {
                        this.fieldAttributes[i5][i8].add(new DeprecatedAttribute());
                    }
                    if (attributeLayout.matches(j)) {
                        iArr2 = decodeBandInt3;
                        long j2 = decodeBandInt2[i6];
                        String str = this.fieldDescr[i5][i8];
                        iArr = decodeBandInt2;
                        i2 = 58;
                        String substring = str.substring(str.indexOf(58) + 1);
                        if (substring.equals("B") || substring.equals(ExifInterface.LATITUDE_SOUTH) || substring.equals(Stripe3ds2AuthResult.Ares.VALUE_CHALLENGE) || substring.equals("Z")) {
                            substring = "I";
                        }
                        this.fieldAttributes[i5][i8].add(new ConstantValueAttribute(attributeLayout.getValue(j2, substring, this.cpBands.getConstantPool())));
                        i6++;
                    } else {
                        iArr = decodeBandInt2;
                        iArr2 = decodeBandInt3;
                        i2 = 58;
                    }
                    if (attributeLayout2.matches(j)) {
                        long j3 = iArr2[i7];
                        String str2 = this.fieldDescr[i5][i8];
                        this.fieldAttributes[i5][i8].add(new SignatureAttribute((CPUTF8) attributeLayout2.getValue(j3, str2.substring(str2.indexOf(i2) + 1), this.cpBands.getConstantPool())));
                        i7++;
                    }
                    i8++;
                    decodeBandInt3 = iArr2;
                    decodeBandInt2 = iArr;
                }
            }
            i5++;
            inputStream2 = inputStream;
        }
        InputStream inputStream3 = inputStream2;
        int parseFieldMetadataBands = parseFieldMetadataBands(inputStream3, decodeBandInt);
        int i9 = this.options.hasFieldFlagsHi() ? 62 : 31;
        int i10 = i9 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i10];
        int[] iArr3 = new int[i10];
        List[] listArr = new List[i10];
        for (int i11 = 0; i11 < i9; i11++) {
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i11, 1);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i11] = attributeLayout4;
                iArr3[i11] = SegmentUtils.countMatches(this.fieldFlags, attributeLayout4);
            }
        }
        for (int i12 = 0; i12 < i10; i12++) {
            if (iArr3[i12] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i12]);
                listArr[i12] = attributeBands.parseAttributes(inputStream3, iArr3[i12]);
                int numBackwardsCallables = attributeLayoutArr[i12].numBackwardsCallables();
                if (numBackwardsCallables > 0) {
                    int[] iArr4 = new int[numBackwardsCallables];
                    System.arraycopy(decodeBandInt, parseFieldMetadataBands, iArr4, 0, numBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr4);
                    parseFieldMetadataBands += numBackwardsCallables;
                }
            }
        }
        for (int i13 = 0; i13 < this.classCount; i13++) {
            int i14 = 0;
            while (true) {
                long[] jArr2 = this.fieldFlags[i13];
                if (i14 < jArr2.length) {
                    long j4 = jArr2[i14];
                    int i15 = 0;
                    for (int i16 = 0; i16 < i10; i16++) {
                        AttributeLayout attributeLayout5 = attributeLayoutArr[i16];
                        if (attributeLayout5 != null && attributeLayout5.matches(j4)) {
                            if (attributeLayoutArr[i16].getIndex() < 15) {
                                i = 0;
                                this.fieldAttributes[i13][i14].add(i15, listArr[i16].get(0));
                                i15++;
                            } else {
                                i = 0;
                                this.fieldAttributes[i13][i14].add(listArr[i16].get(0));
                            }
                            listArr[i16].remove(i);
                        }
                    }
                    i14++;
                }
            }
        }
    }

    private void parseMethodBands(InputStream inputStream) throws IOException, Pack200Exception {
        int[][] decodeBandInt = decodeBandInt("method_descr", inputStream, Codec.MDELTA5, this.classMethodCount);
        this.methodDescrInts = decodeBandInt;
        this.methodDescr = getReferences(decodeBandInt, this.cpBands.getCpDescriptor());
        parseMethodAttrBands(inputStream);
    }

    private void parseMethodAttrBands(InputStream inputStream) throws IOException, Pack200Exception {
        int i;
        AttributeLayout attributeLayout;
        int[][] iArr;
        long[][] parseFlags = parseFlags("method_flags", inputStream, this.classMethodCount, Codec.UNSIGNED5, this.options.hasMethodFlagsHi());
        this.methodFlags = parseFlags;
        this.methodAttrCalls = decodeBandInt("method_attr_calls", inputStream, Codec.UNSIGNED5, getCallCount(decodeBandInt("method_attr_indexes", inputStream, Codec.UNSIGNED5, decodeBandInt("method_attr_count", inputStream, Codec.UNSIGNED5, SegmentUtils.countBit16(parseFlags))), this.methodFlags, 2));
        this.methodAttributes = new ArrayList[this.classCount];
        for (int i2 = 0; i2 < this.classCount; i2++) {
            this.methodAttributes[i2] = new ArrayList[this.methodFlags[i2].length];
            for (int i3 = 0; i3 < this.methodFlags[i2].length; i3++) {
                this.methodAttributes[i2][i3] = new ArrayList();
            }
        }
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_EXCEPTIONS, 2);
        int[] decodeBandInt = decodeBandInt("method_Exceptions_n", inputStream, Codec.UNSIGNED5, SegmentUtils.countMatches(this.methodFlags, attributeLayout2));
        int[][] decodeBandInt2 = decodeBandInt("method_Exceptions_RC", inputStream, Codec.UNSIGNED5, decodeBandInt);
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 2);
        int[] decodeBandInt3 = decodeBandInt("method_signature_RS", inputStream, Codec.UNSIGNED5, SegmentUtils.countMatches(this.methodFlags, attributeLayout3));
        AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 2);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.methodAttributes.length; i6++) {
            int i7 = 0;
            while (i7 < this.methodAttributes[i6].length) {
                int[] iArr2 = decodeBandInt;
                long j = this.methodFlags[i6][i7];
                if (attributeLayout2.matches(j)) {
                    int i8 = iArr2[i4];
                    int[] iArr3 = decodeBandInt2[i4];
                    CPClass[] cPClassArr = new CPClass[i8];
                    int i9 = 0;
                    while (i9 < i8) {
                        cPClassArr[i9] = this.cpBands.cpClassValue(iArr3[i9]);
                        i9++;
                        attributeLayout2 = attributeLayout2;
                        decodeBandInt2 = decodeBandInt2;
                    }
                    attributeLayout = attributeLayout2;
                    iArr = decodeBandInt2;
                    this.methodAttributes[i6][i7].add(new ExceptionsAttribute(cPClassArr));
                    i4++;
                } else {
                    attributeLayout = attributeLayout2;
                    iArr = decodeBandInt2;
                }
                if (attributeLayout3.matches(j)) {
                    long j2 = decodeBandInt3[i5];
                    String str = this.methodDescr[i6][i7];
                    String substring = str.substring(str.indexOf(58) + 1);
                    if (substring.equals("B") || substring.equals("H")) {
                        substring = "I";
                    }
                    this.methodAttributes[i6][i7].add(new SignatureAttribute((CPUTF8) attributeLayout3.getValue(j2, substring, this.cpBands.getConstantPool())));
                    i5++;
                }
                if (attributeLayout4.matches(j)) {
                    this.methodAttributes[i6][i7].add(new DeprecatedAttribute());
                }
                i7++;
                decodeBandInt = iArr2;
                attributeLayout2 = attributeLayout;
                decodeBandInt2 = iArr;
            }
        }
        int parseMethodMetadataBands = parseMethodMetadataBands(inputStream, this.methodAttrCalls);
        int i10 = this.options.hasMethodFlagsHi() ? 62 : 31;
        int i11 = i10 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i11];
        int[] iArr4 = new int[i11];
        List[] listArr = new List[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            AttributeLayout attributeLayout5 = this.attrMap.getAttributeLayout(i12, 2);
            if (attributeLayout5 != null && !attributeLayout5.isDefaultLayout()) {
                attributeLayoutArr[i12] = attributeLayout5;
                iArr4[i12] = SegmentUtils.countMatches(this.methodFlags, attributeLayout5);
            }
        }
        for (int i13 = 0; i13 < i11; i13++) {
            if (iArr4[i13] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i13]);
                listArr[i13] = attributeBands.parseAttributes(inputStream, iArr4[i13]);
                int numBackwardsCallables = attributeLayoutArr[i13].numBackwardsCallables();
                if (numBackwardsCallables > 0) {
                    int[] iArr5 = new int[numBackwardsCallables];
                    System.arraycopy(this.methodAttrCalls, parseMethodMetadataBands, iArr5, 0, numBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr5);
                    parseMethodMetadataBands += numBackwardsCallables;
                }
            }
        }
        for (int i14 = 0; i14 < this.methodAttributes.length; i14++) {
            for (int i15 = 0; i15 < this.methodAttributes[i14].length; i15++) {
                long j3 = this.methodFlags[i14][i15];
                int i16 = 0;
                for (int i17 = 0; i17 < i11; i17++) {
                    AttributeLayout attributeLayout6 = attributeLayoutArr[i17];
                    if (attributeLayout6 != null && attributeLayout6.matches(j3)) {
                        if (attributeLayoutArr[i17].getIndex() < 15) {
                            i = 0;
                            this.methodAttributes[i14][i15].add(i16, listArr[i17].get(0));
                            i16++;
                        } else {
                            i = 0;
                            this.methodAttributes[i14][i15].add(listArr[i17].get(0));
                        }
                        listArr[i17].remove(i);
                    }
                }
            }
        }
    }

    private int getCallCount(int[][] iArr, long[][] jArr, int i) throws Pack200Exception {
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            int i3 = 0;
            while (true) {
                if (i3 < iArr2.length) {
                    i2 += this.attrMap.getAttributeLayout(iArr2[i3], i).numBackwardsCallables();
                    i3++;
                }
            }
        }
        int i4 = 0;
        for (long[] jArr2 : jArr) {
            int i5 = 0;
            while (true) {
                if (i5 < jArr2.length) {
                    i4 = (int) (i4 | jArr2[i5]);
                    i5++;
                }
            }
        }
        for (int i6 = 0; i6 < 26; i6++) {
            if (((1 << i6) & i4) != 0) {
                i2 += this.attrMap.getAttributeLayout(i6, i).numBackwardsCallables();
            }
        }
        return i2;
    }

    private void parseClassAttrBands(InputStream inputStream) throws IOException, Pack200Exception {
        int i;
        AttributeLayout attributeLayout;
        List[] listArr;
        AttributeLayout attributeLayout2;
        int[] iArr;
        int i2;
        int i3;
        AttributeLayout attributeLayout3;
        int i4;
        int i5;
        AttributeLayout attributeLayout4;
        AttributeLayout attributeLayout5;
        int i6;
        int i7;
        AttributeLayout attributeLayout6;
        int i8;
        int i9;
        String str;
        String str2;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        int i13;
        int[][] iArr3;
        InputStream inputStream2 = inputStream;
        String[] cpUTF8 = this.cpBands.getCpUTF8();
        String[] cpClass = this.cpBands.getCpClass();
        this.classAttributes = new ArrayList[this.classCount];
        int i14 = 0;
        while (true) {
            i = this.classCount;
            if (i14 >= i) {
                break;
            }
            this.classAttributes[i14] = new ArrayList();
            i14++;
        }
        long[] parseFlags = parseFlags("class_flags", inputStream, i, Codec.UNSIGNED5, this.options.hasClassFlagsHi());
        this.classFlags = parseFlags;
        int[] decodeBandInt = decodeBandInt("class_attr_calls", inputStream2, Codec.UNSIGNED5, getCallCount(decodeBandInt("class_attr_indexes", inputStream2, Codec.UNSIGNED5, decodeBandInt("class_attr_count", inputStream2, Codec.UNSIGNED5, SegmentUtils.countBit16(parseFlags))), new long[][]{this.classFlags}, 0));
        AttributeLayout attributeLayout7 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 0);
        AttributeLayout attributeLayout8 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SOURCE_FILE, 0);
        int[] decodeBandInt2 = decodeBandInt("class_SourceFile_RUN", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(this.classFlags, attributeLayout8));
        AttributeLayout attributeLayout9 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_ENCLOSING_METHOD, 0);
        int countMatches = SegmentUtils.countMatches(this.classFlags, attributeLayout9);
        int[] decodeBandInt3 = decodeBandInt("class_EnclosingMethod_RC", inputStream2, Codec.UNSIGNED5, countMatches);
        int[] decodeBandInt4 = decodeBandInt("class_EnclosingMethod_RDN", inputStream2, Codec.UNSIGNED5, countMatches);
        AttributeLayout attributeLayout10 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 0);
        int[] decodeBandInt5 = decodeBandInt("class_Signature_RS", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(this.classFlags, attributeLayout10));
        int parseClassMetadataBands = parseClassMetadataBands(inputStream2, decodeBandInt);
        AttributeLayout attributeLayout11 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_INNER_CLASSES, 0);
        int[] decodeBandInt6 = decodeBandInt("class_InnerClasses_N", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(this.classFlags, attributeLayout11));
        int[][] decodeBandInt7 = decodeBandInt("class_InnerClasses_RC", inputStream2, Codec.UNSIGNED5, decodeBandInt6);
        int[][] decodeBandInt8 = decodeBandInt("class_InnerClasses_F", inputStream2, Codec.UNSIGNED5, decodeBandInt6);
        int i15 = 0;
        int i16 = 0;
        while (i16 < decodeBandInt8.length) {
            AttributeLayout attributeLayout12 = attributeLayout11;
            int i17 = 0;
            while (true) {
                int[] iArr4 = decodeBandInt8[i16];
                iArr3 = decodeBandInt8;
                if (i17 < iArr4.length) {
                    if (iArr4[i17] != 0) {
                        i15++;
                    }
                    i17++;
                    decodeBandInt8 = iArr3;
                }
            }
            i16++;
            attributeLayout11 = attributeLayout12;
            decodeBandInt8 = iArr3;
        }
        int[][] iArr5 = decodeBandInt8;
        AttributeLayout attributeLayout13 = attributeLayout11;
        int[] decodeBandInt9 = decodeBandInt("class_InnerClasses_outer_RCN", inputStream2, Codec.UNSIGNED5, i15);
        int[] decodeBandInt10 = decodeBandInt("class_InnerClasses_name_RUN", inputStream2, Codec.UNSIGNED5, i15);
        AttributeLayout attributeLayout14 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CLASS_FILE_VERSION, 0);
        int countMatches2 = SegmentUtils.countMatches(this.classFlags, attributeLayout14);
        AttributeLayout attributeLayout15 = attributeLayout14;
        int[] decodeBandInt11 = decodeBandInt("class_file_version_minor_H", inputStream2, Codec.UNSIGNED5, countMatches2);
        int[] decodeBandInt12 = decodeBandInt("class_file_version_major_H", inputStream2, Codec.UNSIGNED5, countMatches2);
        if (countMatches2 > 0) {
            int i18 = this.classCount;
            this.classVersionMajor = new int[i18];
            this.classVersionMinor = new int[i18];
        }
        int defaultClassMajorVersion = this.header.getDefaultClassMajorVersion();
        int defaultClassMinorVersion = this.header.getDefaultClassMinorVersion();
        int i19 = this.options.hasClassFlagsHi() ? 62 : 31;
        int i20 = i19 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i20];
        int[] iArr6 = new int[i20];
        List[] listArr2 = new List[i20];
        int i21 = 0;
        while (i21 < i19) {
            int i22 = i19;
            AttributeLayout attributeLayout16 = attributeLayout10;
            AttributeLayout attributeLayout17 = this.attrMap.getAttributeLayout(i21, 0);
            if (attributeLayout17 != null && !attributeLayout17.isDefaultLayout()) {
                attributeLayoutArr[i21] = attributeLayout17;
                iArr6[i21] = SegmentUtils.countMatches(this.classFlags, attributeLayout17);
            }
            i21++;
            i19 = i22;
            attributeLayout10 = attributeLayout16;
        }
        AttributeLayout attributeLayout18 = attributeLayout10;
        int i23 = parseClassMetadataBands;
        int i24 = 0;
        while (i24 < i20) {
            if (iArr6[i24] > 0) {
                i13 = i20;
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i24]);
                listArr2[i24] = attributeBands.parseAttributes(inputStream2, iArr6[i24]);
                int numBackwardsCallables = attributeLayoutArr[i24].numBackwardsCallables();
                if (numBackwardsCallables > 0) {
                    int[] iArr7 = new int[numBackwardsCallables];
                    iArr2 = iArr6;
                    System.arraycopy(decodeBandInt, i23, iArr7, 0, numBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr7);
                    i23 += numBackwardsCallables;
                } else {
                    iArr2 = iArr6;
                }
            } else {
                iArr2 = iArr6;
                i13 = i20;
            }
            i24++;
            inputStream2 = inputStream;
            i20 = i13;
            iArr6 = iArr2;
        }
        int i25 = i20;
        this.icLocal = new IcTuple[this.classCount];
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        while (i32 < this.classCount) {
            int i33 = i31;
            long j = this.classFlags[i32];
            if (attributeLayout7.matches(j)) {
                attributeLayout = attributeLayout7;
                listArr = listArr2;
                this.classAttributes[i32].add(new DeprecatedAttribute());
            } else {
                attributeLayout = attributeLayout7;
                listArr = listArr2;
            }
            if (attributeLayout8.matches(j)) {
                i2 = i30;
                ClassFileEntry value = attributeLayout8.getValue(decodeBandInt2[i27], this.cpBands.getConstantPool());
                if (value == null) {
                    String str3 = this.classThis[i32];
                    String substring = str3.substring(str3.lastIndexOf(47) + 1);
                    String substring2 = substring.substring(substring.lastIndexOf(46) + 1);
                    char[] charArray = substring2.toCharArray();
                    attributeLayout2 = attributeLayout8;
                    int i34 = 0;
                    while (true) {
                        if (i34 >= charArray.length) {
                            iArr = decodeBandInt2;
                            i12 = -1;
                            i34 = -1;
                            break;
                        } else {
                            iArr = decodeBandInt2;
                            if (charArray[i34] <= '-') {
                                i12 = -1;
                                break;
                            } else {
                                i34++;
                                decodeBandInt2 = iArr;
                            }
                        }
                    }
                    if (i34 > i12) {
                        substring2 = substring2.substring(0, i34);
                    }
                    value = this.cpBands.cpUTF8Value(substring2 + ".java", true);
                } else {
                    attributeLayout2 = attributeLayout8;
                    iArr = decodeBandInt2;
                }
                this.classAttributes[i32].add(new SourceFileAttribute((CPUTF8) value));
                i27++;
            } else {
                attributeLayout2 = attributeLayout8;
                iArr = decodeBandInt2;
                i2 = i30;
            }
            if (attributeLayout9.matches(j)) {
                CPClass cpClassValue = this.cpBands.cpClassValue(decodeBandInt3[i28]);
                int i35 = decodeBandInt4[i28];
                this.classAttributes[i32].add(new EnclosingMethodAttribute(cpClassValue, i35 != 0 ? this.cpBands.cpNameAndTypeValue(i35 - 1) : null));
                i28++;
            }
            AttributeLayout attributeLayout19 = attributeLayout18;
            if (attributeLayout19.matches(j)) {
                this.classAttributes[i32].add(new SignatureAttribute((CPUTF8) attributeLayout19.getValue(decodeBandInt5[i29], this.cpBands.getConstantPool())));
                i29++;
            }
            AttributeLayout attributeLayout20 = attributeLayout13;
            if (attributeLayout20.matches(j)) {
                this.icLocal[i32] = new IcTuple[decodeBandInt6[i2]];
                i5 = i26;
                int i36 = 0;
                while (i36 < this.icLocal[i32].length) {
                    int i37 = decodeBandInt7[i2][i36];
                    String str4 = cpClass[i37];
                    int i38 = iArr5[i2][i36];
                    if (i38 != 0) {
                        int i39 = decodeBandInt9[i5];
                        int i40 = decodeBandInt10[i5];
                        String str5 = cpClass[i39];
                        i5++;
                        i7 = i27;
                        attributeLayout6 = attributeLayout19;
                        i8 = i28;
                        i10 = i39;
                        i11 = i40;
                        str2 = cpUTF8[i40];
                        str = str5;
                        i9 = i38;
                    } else {
                        i7 = i27;
                        IcTuple[] icTuples = this.segment.getIcBands().getIcTuples();
                        attributeLayout6 = attributeLayout19;
                        i8 = i28;
                        int i41 = 0;
                        while (true) {
                            if (i41 >= icTuples.length) {
                                i9 = i38;
                                str = null;
                                str2 = null;
                                break;
                            } else {
                                if (icTuples[i41].getC().equals(str4)) {
                                    int f = icTuples[i41].getF();
                                    String c2 = icTuples[i41].getC2();
                                    str2 = icTuples[i41].getN();
                                    i9 = f;
                                    str = c2;
                                    break;
                                }
                                i41++;
                            }
                        }
                        i10 = -1;
                        i11 = -1;
                    }
                    this.icLocal[i32][i36] = new IcTuple(str4, i9, str, str2, i37, i10, i11, i36);
                    i36++;
                    i27 = i7;
                    attributeLayout19 = attributeLayout6;
                    i28 = i8;
                }
                i3 = i27;
                attributeLayout3 = attributeLayout19;
                i4 = i28;
                i30 = i2 + 1;
                attributeLayout4 = attributeLayout15;
            } else {
                i3 = i27;
                attributeLayout3 = attributeLayout19;
                i4 = i28;
                i5 = i26;
                attributeLayout4 = attributeLayout15;
                i30 = i2;
            }
            if (attributeLayout4.matches(j)) {
                this.classVersionMajor[i32] = decodeBandInt12[i33];
                this.classVersionMinor[i32] = decodeBandInt11[i33];
                i33++;
            } else {
                int[] iArr8 = this.classVersionMajor;
                if (iArr8 != null) {
                    iArr8[i32] = defaultClassMajorVersion;
                    this.classVersionMinor[i32] = defaultClassMinorVersion;
                }
            }
            int i42 = i25;
            int i43 = 0;
            while (i43 < i42) {
                AttributeLayout attributeLayout21 = attributeLayoutArr[i43];
                if (attributeLayout21 == null || !attributeLayout21.matches(j)) {
                    attributeLayout5 = attributeLayout4;
                    i6 = i42;
                } else {
                    attributeLayout5 = attributeLayout4;
                    i6 = i42;
                    this.classAttributes[i32].add(listArr[i43].get(0));
                    listArr[i43].remove(0);
                }
                i43++;
                i42 = i6;
                attributeLayout4 = attributeLayout5;
            }
            attributeLayout15 = attributeLayout4;
            i25 = i42;
            i32++;
            attributeLayout13 = attributeLayout20;
            i26 = i5;
            i31 = i33;
            attributeLayout7 = attributeLayout;
            listArr2 = listArr;
            attributeLayout8 = attributeLayout2;
            decodeBandInt2 = iArr;
            i27 = i3;
            attributeLayout18 = attributeLayout3;
            i28 = i4;
        }
    }

    private void parseCodeBands(InputStream inputStream) throws Pack200Exception, IOException {
        char c;
        char c2 = 2;
        int countMatches = SegmentUtils.countMatches(this.methodFlags, this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CODE, 2));
        int[] decodeBandInt = decodeBandInt("code_headers", inputStream, Codec.BYTE1, countMatches);
        boolean hasAllCodeFlags = this.segment.getSegmentHeader().getOptions().hasAllCodeFlags();
        if (!hasAllCodeFlags) {
            this.codeHasAttributes = new boolean[countMatches];
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < countMatches; i3++) {
            if (decodeBandInt[i3] == 0) {
                i2++;
                if (!hasAllCodeFlags) {
                    this.codeHasAttributes[i3] = true;
                }
            }
        }
        int[] decodeBandInt2 = decodeBandInt("code_max_stack", inputStream, Codec.UNSIGNED5, i2);
        int[] decodeBandInt3 = decodeBandInt("code_max_na_locals", inputStream, Codec.UNSIGNED5, i2);
        int[] decodeBandInt4 = decodeBandInt("code_handler_count", inputStream, Codec.UNSIGNED5, i2);
        this.codeMaxStack = new int[countMatches];
        this.codeMaxNALocals = new int[countMatches];
        this.codeHandlerCount = new int[countMatches];
        int i4 = 0;
        int i5 = 0;
        while (i4 < countMatches) {
            int i6 = decodeBandInt[i4] & 255;
            if (i6 < 0) {
                throw new IllegalStateException("Shouldn't get here");
            }
            if (i6 == 0) {
                this.codeMaxStack[i4] = decodeBandInt2[i5];
                this.codeMaxNALocals[i4] = decodeBandInt3[i5];
                this.codeHandlerCount[i4] = decodeBandInt4[i5];
                i5++;
                c = c2;
            } else {
                if (i6 <= 144) {
                    int i7 = i6 - 1;
                    this.codeMaxStack[i4] = i7 % 12;
                    this.codeMaxNALocals[i4] = i7 / 12;
                    this.codeHandlerCount[i4] = 0;
                } else if (i6 <= 208) {
                    int i8 = i6 - 145;
                    this.codeMaxStack[i4] = i8 % 8;
                    this.codeMaxNALocals[i4] = i8 / 8;
                    this.codeHandlerCount[i4] = 1;
                } else if (i6 <= 255) {
                    int i9 = i6 - 209;
                    this.codeMaxStack[i4] = i9 % 7;
                    this.codeMaxNALocals[i4] = i9 / 7;
                    c = 2;
                    this.codeHandlerCount[i4] = 2;
                } else {
                    throw new IllegalStateException("Shouldn't get here either");
                }
                c = 2;
            }
            i4++;
            c2 = c;
        }
        this.codeHandlerStartP = decodeBandInt("code_handler_start_P", inputStream, Codec.BCI5, this.codeHandlerCount);
        this.codeHandlerEndPO = decodeBandInt("code_handler_end_PO", inputStream, Codec.BRANCH5, this.codeHandlerCount);
        this.codeHandlerCatchPO = decodeBandInt("code_handler_catch_PO", inputStream, Codec.BRANCH5, this.codeHandlerCount);
        this.codeHandlerClassRCN = decodeBandInt("code_handler_class_RCN", inputStream, Codec.UNSIGNED5, this.codeHandlerCount);
        if (!hasAllCodeFlags) {
            countMatches = i2;
        }
        this.codeAttributes = new List[countMatches];
        while (true) {
            List[] listArr = this.codeAttributes;
            if (i < listArr.length) {
                listArr[i] = new ArrayList();
                i++;
            } else {
                parseCodeAttrBands(inputStream, countMatches);
                return;
            }
        }
    }

    private void parseCodeAttrBands(InputStream inputStream, int i) throws IOException, Pack200Exception {
        AttributeLayout attributeLayout;
        int[] iArr;
        int i2;
        InputStream inputStream2 = inputStream;
        long[] parseFlags = parseFlags("code_flags", inputStream, i, Codec.UNSIGNED5, this.segment.getSegmentHeader().getOptions().hasCodeFlagsHi());
        int i3 = 0;
        for (int[] iArr2 : decodeBandInt("code_attr_indexes", inputStream2, Codec.UNSIGNED5, decodeBandInt("code_attr_count", inputStream2, Codec.UNSIGNED5, SegmentUtils.countBit16(parseFlags)))) {
            int i4 = 0;
            while (true) {
                if (i4 < iArr2.length) {
                    i3 += this.attrMap.getAttributeLayout(iArr2[i4], 3).numBackwardsCallables();
                    i4++;
                }
            }
        }
        int[] decodeBandInt = decodeBandInt("code_attr_calls", inputStream2, Codec.UNSIGNED5, i3);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LINE_NUMBER_TABLE, 3);
        int[] decodeBandInt2 = decodeBandInt("code_LineNumberTable_N", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(parseFlags, attributeLayout2));
        int[][] decodeBandInt3 = decodeBandInt("code_LineNumberTable_bci_P", inputStream2, Codec.BCI5, decodeBandInt2);
        int[][] decodeBandInt4 = decodeBandInt("code_LineNumberTable_line", inputStream2, Codec.UNSIGNED5, decodeBandInt2);
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TABLE, 3);
        AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TYPE_TABLE, 3);
        int[] decodeBandInt5 = decodeBandInt("code_LocalVariableTable_N", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(parseFlags, attributeLayout3));
        int[][] decodeBandInt6 = decodeBandInt("code_LocalVariableTable_bci_P", inputStream2, Codec.BCI5, decodeBandInt5);
        int[][] decodeBandInt7 = decodeBandInt("code_LocalVariableTable_span_O", inputStream2, Codec.BRANCH5, decodeBandInt5);
        CPUTF8[][] parseCPUTF8References = parseCPUTF8References("code_LocalVariableTable_name_RU", inputStream2, Codec.UNSIGNED5, decodeBandInt5);
        CPUTF8[][] parseCPSignatureReferences = parseCPSignatureReferences("code_LocalVariableTable_type_RS", inputStream2, Codec.UNSIGNED5, decodeBandInt5);
        int[][] decodeBandInt8 = decodeBandInt("code_LocalVariableTable_slot", inputStream2, Codec.UNSIGNED5, decodeBandInt5);
        AttributeLayout attributeLayout5 = attributeLayout4;
        int[] decodeBandInt9 = decodeBandInt("code_LocalVariableTypeTable_N", inputStream2, Codec.UNSIGNED5, SegmentUtils.countMatches(parseFlags, attributeLayout4));
        int[][] decodeBandInt10 = decodeBandInt("code_LocalVariableTypeTable_bci_P", inputStream2, Codec.BCI5, decodeBandInt9);
        int[][] decodeBandInt11 = decodeBandInt("code_LocalVariableTypeTable_span_O", inputStream2, Codec.BRANCH5, decodeBandInt9);
        CPUTF8[][] parseCPUTF8References2 = parseCPUTF8References("code_LocalVariableTypeTable_name_RU", inputStream2, Codec.UNSIGNED5, decodeBandInt9);
        CPUTF8[][] parseCPSignatureReferences2 = parseCPSignatureReferences("code_LocalVariableTypeTable_type_RS", inputStream2, Codec.UNSIGNED5, decodeBandInt9);
        int[][] decodeBandInt12 = decodeBandInt("code_LocalVariableTypeTable_slot", inputStream2, Codec.UNSIGNED5, decodeBandInt9);
        int i5 = this.options.hasCodeFlagsHi() ? 62 : 31;
        int i6 = i5 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i6];
        int[] iArr3 = new int[i6];
        List[] listArr = new List[i6];
        int i7 = 0;
        while (i7 < i5) {
            int i8 = i5;
            int[] iArr4 = decodeBandInt5;
            AttributeLayout attributeLayout6 = this.attrMap.getAttributeLayout(i7, 3);
            if (attributeLayout6 != null && !attributeLayout6.isDefaultLayout()) {
                attributeLayoutArr[i7] = attributeLayout6;
                iArr3[i7] = SegmentUtils.countMatches(parseFlags, attributeLayout6);
            }
            i7++;
            i5 = i8;
            decodeBandInt5 = iArr4;
        }
        int[] iArr5 = decodeBandInt5;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i6) {
            if (iArr3[i9] > 0) {
                i2 = i6;
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i9]);
                listArr[i9] = attributeBands.parseAttributes(inputStream2, iArr3[i9]);
                int numBackwardsCallables = attributeLayoutArr[i9].numBackwardsCallables();
                iArr = iArr3;
                if (numBackwardsCallables > 0) {
                    int[] iArr6 = new int[numBackwardsCallables];
                    System.arraycopy(decodeBandInt, i10, iArr6, 0, numBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr6);
                    i10 += numBackwardsCallables;
                }
            } else {
                iArr = iArr3;
                i2 = i6;
            }
            i9++;
            inputStream2 = inputStream;
            i6 = i2;
            iArr3 = iArr;
        }
        int i11 = i6;
        int i12 = i;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12) {
            if (attributeLayout2.matches(parseFlags[i15])) {
                attributeLayout = attributeLayout2;
                LineNumberTableAttribute lineNumberTableAttribute = new LineNumberTableAttribute(decodeBandInt2[i13], decodeBandInt3[i13], decodeBandInt4[i13]);
                i13++;
                this.codeAttributes[i15].add(lineNumberTableAttribute);
            } else {
                attributeLayout = attributeLayout2;
            }
            if (attributeLayout3.matches(parseFlags[i15])) {
                LocalVariableTableAttribute localVariableTableAttribute = new LocalVariableTableAttribute(iArr5[i14], decodeBandInt6[i14], decodeBandInt7[i14], parseCPUTF8References[i14], parseCPSignatureReferences[i14], decodeBandInt8[i14]);
                i14++;
                this.codeAttributes[i15].add(localVariableTableAttribute);
            }
            AttributeLayout attributeLayout7 = attributeLayout5;
            if (attributeLayout7.matches(parseFlags[i15])) {
                LocalVariableTypeTableAttribute localVariableTypeTableAttribute = new LocalVariableTypeTableAttribute(decodeBandInt9[i16], decodeBandInt10[i16], decodeBandInt11[i16], parseCPUTF8References2[i16], parseCPSignatureReferences2[i16], decodeBandInt12[i16]);
                i16++;
                this.codeAttributes[i15].add(localVariableTypeTableAttribute);
            }
            int i17 = i11;
            int i18 = 0;
            while (i18 < i17) {
                AttributeLayout attributeLayout8 = attributeLayoutArr[i18];
                int i19 = i13;
                int i20 = i14;
                if (attributeLayout8 != null && attributeLayout8.matches(parseFlags[i15])) {
                    this.codeAttributes[i15].add(listArr[i18].get(0));
                    listArr[i18].remove(0);
                }
                i18++;
                i13 = i19;
                i14 = i20;
            }
            i15++;
            i12 = i;
            attributeLayout5 = attributeLayout7;
            attributeLayout2 = attributeLayout;
            i11 = i17;
        }
    }

    private int parseFieldMetadataBands(InputStream inputStream, int[] iArr) throws Pack200Exception, IOException {
        int i;
        String[] strArr = {"RVA", "RIA"};
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 1);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 1);
        int countMatches = SegmentUtils.countMatches(this.fieldFlags, attributeLayout);
        int countMatches2 = SegmentUtils.countMatches(this.fieldFlags, attributeLayout2);
        int[] iArr2 = {countMatches, countMatches2};
        int[] iArr3 = {0, 0};
        if (countMatches > 0) {
            iArr3[0] = iArr[0];
            if (countMatches2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            }
            i = 1;
        } else if (countMatches2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        MetadataBandGroup[] parseMetadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "field");
        List attributes = parseMetadata[0].getAttributes();
        List attributes2 = parseMetadata[1].getAttributes();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.fieldFlags.length; i4++) {
            int i5 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i4];
                if (i5 < jArr.length) {
                    if (attributeLayout.matches(jArr[i5])) {
                        this.fieldAttributes[i4][i5].add(attributes.get(i2));
                        i2++;
                    }
                    if (attributeLayout2.matches(this.fieldFlags[i4][i5])) {
                        this.fieldAttributes[i4][i5].add(attributes2.get(i3));
                        i3++;
                    }
                    i5++;
                }
            }
        }
        return i;
    }

    private MetadataBandGroup[] parseMetadata(InputStream inputStream, String[] strArr, int[] iArr, int[] iArr2, String str) throws IOException, Pack200Exception {
        int i;
        ClassBands classBands = this;
        InputStream inputStream2 = inputStream;
        String[] strArr2 = strArr;
        MetadataBandGroup[] metadataBandGroupArr = new MetadataBandGroup[strArr2.length];
        int i2 = 0;
        while (i2 < strArr2.length) {
            metadataBandGroupArr[i2] = new MetadataBandGroup(strArr2[i2], classBands.cpBands);
            String str2 = strArr2[i2];
            if (str2.indexOf(80) >= 0) {
                metadataBandGroupArr[i2].param_NB = classBands.decodeBandInt(str + "_" + str2 + "_param_NB", inputStream2, Codec.BYTE1, iArr[i2]);
            }
            if (!str2.equals("AD")) {
                metadataBandGroupArr[i2].anno_N = classBands.decodeBandInt(str + "_" + str2 + "_anno_N", inputStream2, Codec.UNSIGNED5, iArr[i2]);
                metadataBandGroupArr[i2].type_RS = classBands.parseCPSignatureReferences(str + "_" + str2 + "_type_RS", inputStream2, Codec.UNSIGNED5, metadataBandGroupArr[i2].anno_N);
                metadataBandGroupArr[i2].pair_N = classBands.decodeBandInt(str + "_" + str2 + "_pair_N", inputStream2, Codec.UNSIGNED5, metadataBandGroupArr[i2].anno_N);
                i = 0;
                for (int i3 = 0; i3 < metadataBandGroupArr[i2].pair_N.length; i3++) {
                    for (int i4 = 0; i4 < metadataBandGroupArr[i2].pair_N[i3].length; i4++) {
                        i += metadataBandGroupArr[i2].pair_N[i3][i4];
                    }
                }
                metadataBandGroupArr[i2].name_RU = classBands.parseCPUTF8References(str + "_" + str2 + "_name_RU", inputStream2, Codec.UNSIGNED5, i);
            } else {
                i = iArr[i2];
            }
            metadataBandGroupArr[i2].T = classBands.decodeBandInt(str + "_" + str2 + "_T", inputStream2, Codec.BYTE1, i + iArr2[i2]);
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i5 < metadataBandGroupArr[i2].T.length) {
                char c = (char) metadataBandGroupArr[i2].T[i5];
                String str3 = str2;
                if (c == '@') {
                    i11++;
                } else if (c != 'F') {
                    if (c != 'S') {
                        if (c == 'c') {
                            i10++;
                        } else if (c == 'e') {
                            i14++;
                        } else if (c == 's') {
                            i13++;
                        } else if (c != 'I') {
                            if (c == 'J') {
                                i9++;
                            } else if (c != 'Z') {
                                if (c != '[') {
                                    switch (c) {
                                        case 'D':
                                            i7++;
                                            break;
                                    }
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                    i6++;
                } else {
                    i8++;
                }
                i5++;
                str2 = str3;
            }
            MetadataBandGroup metadataBandGroup = metadataBandGroupArr[i2];
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            int i15 = i11;
            sb.append("_caseI_KI");
            metadataBandGroup.caseI_KI = parseCPIntReferences(sb.toString(), inputStream, Codec.UNSIGNED5, i6);
            metadataBandGroupArr[i2].caseD_KD = parseCPDoubleReferences(str + "_" + str2 + "_caseD_KD", inputStream, Codec.UNSIGNED5, i7);
            metadataBandGroupArr[i2].caseF_KF = parseCPFloatReferences(str + "_" + str2 + "_caseF_KF", inputStream, Codec.UNSIGNED5, i8);
            metadataBandGroupArr[i2].caseJ_KJ = parseCPLongReferences(str + "_" + str2 + "_caseJ_KJ", inputStream, Codec.UNSIGNED5, i9);
            metadataBandGroupArr[i2].casec_RS = parseCPSignatureReferences(str + "_" + str2 + "_casec_RS", inputStream, Codec.UNSIGNED5, i10);
            int i16 = i14;
            metadataBandGroupArr[i2].caseet_RS = parseReferences(str + "_" + str2 + "_caseet_RS", inputStream, Codec.UNSIGNED5, i16, this.cpBands.getCpSignature());
            metadataBandGroupArr[i2].caseec_RU = parseReferences(str + "_" + str2 + "_caseec_RU", inputStream, Codec.UNSIGNED5, i16, this.cpBands.getCpUTF8());
            metadataBandGroupArr[i2].cases_RU = parseCPUTF8References(str + "_" + str2 + "_cases_RU", inputStream, Codec.UNSIGNED5, i13);
            metadataBandGroupArr[i2].casearray_N = decodeBandInt(str + "_" + str2 + "_casearray_N", inputStream, Codec.UNSIGNED5, i12);
            metadataBandGroupArr[i2].nesttype_RS = parseCPUTF8References(str + "_" + str2 + "_nesttype_RS", inputStream, Codec.UNSIGNED5, i15);
            metadataBandGroupArr[i2].nestpair_N = decodeBandInt(str + "_" + str2 + "_nestpair_N", inputStream, Codec.UNSIGNED5, i15);
            int i17 = 0;
            for (int i18 = 0; i18 < metadataBandGroupArr[i2].nestpair_N.length; i18++) {
                i17 += metadataBandGroupArr[i2].nestpair_N[i18];
            }
            metadataBandGroupArr[i2].nestname_RU = parseCPUTF8References(str + "_" + str2 + "_nestname_RU", inputStream, Codec.UNSIGNED5, i17);
            i2++;
            classBands = this;
            inputStream2 = inputStream;
            strArr2 = strArr;
        }
        return metadataBandGroupArr;
    }

    private int parseMethodMetadataBands(InputStream inputStream, int[] iArr) throws Pack200Exception, IOException {
        String[] strArr = {"RVA", "RIA", "RVPA", "RIPA", "AD"};
        int[] iArr2 = new int[5];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        iArr2[4] = 0;
        AttributeLayout[] attributeLayoutArr = {this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_ANNOTATION_DEFAULT, 2)};
        for (int i = 0; i < 5; i++) {
            iArr2[i] = SegmentUtils.countMatches(this.methodFlags, attributeLayoutArr[i]);
        }
        int[] iArr3 = new int[5];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 5; i4++) {
            if (iArr2[i4] > 0) {
                i3++;
                iArr3[i4] = iArr[i2];
                i2++;
            } else {
                iArr3[i4] = 0;
            }
        }
        MetadataBandGroup[] parseMetadata = parseMetadata(inputStream, strArr, iArr2, iArr3, FirebaseAnalytics.Param.METHOD);
        List[] listArr = new List[5];
        int[] iArr4 = new int[5];
        for (int i5 = 0; i5 < parseMetadata.length; i5++) {
            listArr[i5] = parseMetadata[i5].getAttributes();
            iArr4[i5] = 0;
        }
        for (int i6 = 0; i6 < this.methodFlags.length; i6++) {
            for (int i7 = 0; i7 < this.methodFlags[i6].length; i7++) {
                for (int i8 = 0; i8 < 5; i8++) {
                    if (attributeLayoutArr[i8].matches(this.methodFlags[i6][i7])) {
                        ArrayList arrayList = this.methodAttributes[i6][i7];
                        List list = listArr[i8];
                        int i9 = iArr4[i8];
                        iArr4[i8] = i9 + 1;
                        arrayList.add(list.get(i9));
                    }
                }
            }
        }
        return i3;
    }

    private int parseClassMetadataBands(InputStream inputStream, int[] iArr) throws Pack200Exception, IOException {
        int i;
        String[] strArr = {"RVA", "RIA"};
        int i2 = 0;
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 0);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 0);
        int countMatches = SegmentUtils.countMatches(this.classFlags, attributeLayout);
        int countMatches2 = SegmentUtils.countMatches(this.classFlags, attributeLayout2);
        int[] iArr2 = {countMatches, countMatches2};
        int[] iArr3 = {0, 0};
        if (countMatches > 0) {
            iArr3[0] = iArr[0];
            if (countMatches2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            }
            i = 1;
        } else if (countMatches2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        MetadataBandGroup[] parseMetadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "class");
        List attributes = parseMetadata[0].getAttributes();
        List attributes2 = parseMetadata[1].getAttributes();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            long[] jArr = this.classFlags;
            if (i2 >= jArr.length) {
                return i;
            }
            if (attributeLayout.matches(jArr[i2])) {
                this.classAttributes[i2].add(attributes.get(i3));
                i3++;
            }
            if (attributeLayout2.matches(this.classFlags[i2])) {
                this.classAttributes[i2].add(attributes2.get(i4));
                i4++;
            }
            i2++;
        }
    }

    public ArrayList[] getClassAttributes() {
        return this.classAttributes;
    }

    public int[] getClassFieldCount() {
        return this.classFieldCount;
    }

    public long[] getRawClassFlags() {
        return this.classFlags;
    }

    public long[] getClassFlags() throws Pack200Exception {
        if (this.classAccessFlags == null) {
            int i = 0;
            long j = 32767;
            for (int i2 = 0; i2 < 16; i2++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i2, 0);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= ~(1 << i2);
                }
            }
            this.classAccessFlags = new long[this.classFlags.length];
            while (true) {
                long[] jArr = this.classFlags;
                if (i >= jArr.length) {
                    break;
                }
                this.classAccessFlags[i] = jArr[i] & j;
                i++;
            }
        }
        return this.classAccessFlags;
    }

    public int[][] getClassInterfacesInts() {
        return this.classInterfacesInts;
    }

    public int[] getClassMethodCount() {
        return this.classMethodCount;
    }

    public int[] getClassSuperInts() {
        return this.classSuperInts;
    }

    public int[] getClassThisInts() {
        return this.classThisInts;
    }

    public int[] getCodeMaxNALocals() {
        return this.codeMaxNALocals;
    }

    public int[] getCodeMaxStack() {
        return this.codeMaxStack;
    }

    public ArrayList[][] getFieldAttributes() {
        return this.fieldAttributes;
    }

    public int[][] getFieldDescrInts() {
        return this.fieldDescrInts;
    }

    public int[][] getMethodDescrInts() {
        return this.methodDescrInts;
    }

    public long[][] getFieldFlags() throws Pack200Exception {
        if (this.fieldAccessFlags == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i, 1);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= ~(1 << i);
                }
            }
            this.fieldAccessFlags = new long[this.fieldFlags.length];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.fieldFlags;
                if (i2 >= jArr.length) {
                    break;
                }
                this.fieldAccessFlags[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.fieldFlags[i2];
                    if (i3 < jArr2.length) {
                        this.fieldAccessFlags[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.fieldAccessFlags;
    }

    public ArrayList getOrderedCodeAttributes() {
        ArrayList arrayList = new ArrayList(this.codeAttributes.length);
        for (int i = 0; i < this.codeAttributes.length; i++) {
            ArrayList arrayList2 = new ArrayList(this.codeAttributes[i].size());
            for (int i2 = 0; i2 < this.codeAttributes[i].size(); i2++) {
                arrayList2.add((Attribute) this.codeAttributes[i].get(i2));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public ArrayList[][] getMethodAttributes() {
        return this.methodAttributes;
    }

    public String[][] getMethodDescr() {
        return this.methodDescr;
    }

    public long[][] getMethodFlags() throws Pack200Exception {
        if (this.methodAccessFlags == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i, 2);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= ~(1 << i);
                }
            }
            this.methodAccessFlags = new long[this.methodFlags.length];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.methodFlags;
                if (i2 >= jArr.length) {
                    break;
                }
                this.methodAccessFlags[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.methodFlags[i2];
                    if (i3 < jArr2.length) {
                        this.methodAccessFlags[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.methodAccessFlags;
    }

    public int[] getClassVersionMajor() {
        return this.classVersionMajor;
    }

    public int[] getClassVersionMinor() {
        return this.classVersionMinor;
    }

    public int[] getCodeHandlerCount() {
        return this.codeHandlerCount;
    }

    public int[][] getCodeHandlerCatchPO() {
        return this.codeHandlerCatchPO;
    }

    public int[][] getCodeHandlerClassRCN() {
        return this.codeHandlerClassRCN;
    }

    public int[][] getCodeHandlerEndPO() {
        return this.codeHandlerEndPO;
    }

    public int[][] getCodeHandlerStartP() {
        return this.codeHandlerStartP;
    }

    public IcTuple[][] getIcLocal() {
        return this.icLocal;
    }

    public boolean[] getCodeHasAttributes() {
        return this.codeHasAttributes;
    }
}

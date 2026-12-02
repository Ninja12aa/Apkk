package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.View;
import com.horcrux.svg.TextProperties;
import java.util.ArrayList;

/* loaded from: classes2.dex */
class TextLayoutAlgorithm {
    TextLayoutAlgorithm() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class CharacterInformation {
        double advance;
        char character;
        TextView element;
        int index;
        double x = 0.0d;
        double y = 0.0d;
        double rotate = 0.0d;
        boolean hidden = false;
        boolean middle = false;
        boolean resolved = false;
        boolean xSpecified = false;
        boolean ySpecified = false;
        boolean addressable = true;
        boolean anchoredChunk = false;
        boolean rotateSpecified = false;
        boolean firstCharacterInResolvedDescendant = false;

        CharacterInformation(int index, char c) {
            this.index = index;
            this.character = c;
        }
    }

    /* loaded from: classes2.dex */
    class LayoutInput {
        boolean horizontal;
        TextView text;

        LayoutInput() {
        }
    }

    private void getSubTreeTypographicCharacterPositions(ArrayList<TextPathView> inTextPath, ArrayList<TextView> subtree, StringBuilder line, View node, TextPathView textPath) {
        int i = 0;
        if (node instanceof TSpanView) {
            TSpanView tSpanView = (TSpanView) node;
            String str = tSpanView.mContent;
            if (str == null) {
                while (i < tSpanView.getChildCount()) {
                    getSubTreeTypographicCharacterPositions(inTextPath, subtree, line, tSpanView.getChildAt(i), textPath);
                    i++;
                }
                return;
            } else {
                while (i < str.length()) {
                    subtree.add(tSpanView);
                    inTextPath.add(textPath);
                    i++;
                }
                line.append(str);
                return;
            }
        }
        if (node instanceof TextPathView) {
            textPath = (TextPathView) node;
        }
        while (i < textPath.getChildCount()) {
            getSubTreeTypographicCharacterPositions(inTextPath, subtree, line, textPath.getChildAt(i), textPath);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01df, code lost:
    
        r12 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ca, code lost:
    
        r12 = com.horcrux.svg.TextProperties.Direction.ltr;
        r2 = r2 - ((r18 + r16) / 2.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d4, code lost:
    
        if (r13 != com.horcrux.svg.TextProperties.Direction.ltr) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01a1, code lost:
    
        if (r4 == (r10 - 1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019a, code lost:
    
        if (r18 == Double.POSITIVE_INFINITY) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a3, code lost:
    
        r12 = com.horcrux.svg.TextProperties.TextAnchor.start;
        r13 = com.horcrux.svg.TextProperties.Direction.ltr;
        r14 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a9, code lost:
    
        if (r4 != r14) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ab, code lost:
    
        r16 = r0;
        r18 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01af, code lost:
    
        r2 = r11[r8].x;
        r12 = com.horcrux.svg.TextLayoutAlgorithm.AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[r12.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bc, code lost:
    
        if (r12 == 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (r12 == 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c2, code lost:
    
        if (r12 == 3) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c7, code lost:
    
        if (r13 != com.horcrux.svg.TextProperties.Direction.ltr) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r2 = r2 - r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d9, code lost:
    
        r2 = r2 - r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01db, code lost:
    
        if (r4 != r14) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01dd, code lost:
    
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e1, code lost:
    
        if (r8 > r12) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e3, code lost:
    
        r11[r8].x += r2;
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ed, code lost:
    
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ee, code lost:
    
        r20 = r16;
        r16 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0318  */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.horcrux.svg.TextLayoutAlgorithm$1TextLengthResolver] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.graphics.Canvas, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    CharacterInformation[] layoutText(LayoutInput layoutInput) {
        PathMeasure pathMeasure;
        boolean z;
        ArrayList<TextPathView> arrayList;
        int i;
        Object obj;
        Path path;
        char c;
        double d;
        TextView textView = layoutInput.text;
        StringBuilder sb = new StringBuilder();
        ArrayList<TextView> arrayList2 = new ArrayList<>();
        ArrayList<TextPathView> arrayList3 = new ArrayList<>();
        getSubTreeTypographicCharacterPositions(arrayList3, arrayList2, sb, textView, null);
        char[] charArray = sb.toString().toCharArray();
        int length = charArray.length;
        final CharacterInformation[] characterInformationArr = new CharacterInformation[length];
        for (int i2 = 0; i2 < length; i2++) {
            characterInformationArr[i2] = new CharacterInformation(i2, charArray[i2]);
        }
        if (length == 0) {
            return characterInformationArr;
        }
        PointF[] pointFArr = new PointF[length];
        for (int i3 = 0; i3 < length; i3++) {
            pointFArr[i3] = new PointF(0.0f, 0.0f);
        }
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                break;
            }
            characterInformationArr[i4].addressable = true;
            characterInformationArr[i4].middle = false;
            characterInformationArr[i4].anchoredChunk = i4 == 0;
            if (characterInformationArr[i4].addressable && !characterInformationArr[i4].middle) {
                pointFArr[i4].set(0.0f, 0.0f);
            } else if (i4 > 0) {
                pointFArr[i4].set(pointFArr[i4 - 1]);
            }
            i4++;
        }
        String[] strArr = new String[length];
        String[] strArr2 = new String[length];
        new Object(characterInformationArr, strArr, strArr2, new String[length], new String[length]) { // from class: com.horcrux.svg.TextLayoutAlgorithm.1CharacterPositioningResolver
            private int global = 0;
            private boolean horizontal = true;
            private boolean in_text_path = false;
            private String[] resolve_dx;
            private String[] resolve_dy;
            private String[] resolve_x;
            private String[] resolve_y;
            private CharacterInformation[] result;

            {
                this.result = characterInformationArr;
                this.resolve_x = strArr;
                this.resolve_y = strArr2;
                this.resolve_dx = resolve_dx;
                this.resolve_dy = resolve_dy;
            }

            private void resolveCharacterPositioning(TextView node) {
                int i5;
                if (node.getClass() == TextView.class || node.getClass() == TSpanView.class) {
                    int i6 = this.global;
                    String[] strArr3 = new String[0];
                    String[] strArr4 = new String[0];
                    String[] strArr5 = new String[0];
                    String[] strArr6 = new String[0];
                    double[] dArr = new double[0];
                    if (!this.in_text_path) {
                        i5 = Math.max(0, 0);
                    } else {
                        boolean z2 = this.horizontal;
                        i5 = 0;
                    }
                    String str = ((TSpanView) node).mContent;
                    int length2 = str == null ? 0 : str.length();
                    int i7 = 0;
                    for (int i8 = 0; i8 < length2; i8++) {
                        int i9 = i6 + i8;
                        if (this.result[i9].addressable) {
                            this.result[i9].anchoredChunk = i7 < i5;
                            if (i7 < 0) {
                                this.resolve_x[i9] = strArr3[i7];
                            }
                            boolean z3 = this.in_text_path;
                            if (z3 && !this.horizontal) {
                                this.resolve_x[i6] = "";
                            }
                            if (i7 < 0) {
                                this.resolve_y[i9] = strArr4[i7];
                            }
                            if (z3 && this.horizontal) {
                                this.resolve_y[i6] = "";
                            }
                            if (i7 < 0) {
                                this.resolve_dx[i9] = strArr5[i7];
                            }
                            if (i7 < 0) {
                                this.resolve_dy[i9] = strArr6[i7];
                            }
                            if (i7 < 0) {
                                this.result[i9].rotate = dArr[i7];
                            }
                        }
                        i7++;
                    }
                    return;
                }
                if (node.getClass() == TextPathView.class) {
                    this.result[this.global].anchoredChunk = true;
                    this.in_text_path = true;
                    for (int i10 = 0; i10 < node.getChildCount(); i10++) {
                        resolveCharacterPositioning((TextView) node.getChildAt(i10));
                    }
                    if (node instanceof TextPathView) {
                        this.in_text_path = false;
                    }
                }
            }
        };
        PointF pointF = new PointF(0.0f, 0.0f);
        for (int i5 = 0; i5 < length; i5++) {
            if (strArr[i5].equals("")) {
                strArr[i5] = "0";
            }
            if (strArr2[i5].equals("")) {
                strArr2[i5] = "0";
            }
            pointF.x += Float.parseFloat(strArr[i5]);
            pointF.y += Float.parseFloat(strArr2[i5]);
            characterInformationArr[i5].x = pointFArr[i5].x + pointF.x;
            characterInformationArr[i5].y = pointFArr[i5].y + pointF.y;
        }
        new Object() { // from class: com.horcrux.svg.TextLayoutAlgorithm.1TextLengthResolver
            int global;

            /* JADX INFO: Access modifiers changed from: private */
            public void resolveTextLength(TextView node) {
                TSpanView tSpanView;
                TSpanView tSpanView2;
                Class<?> cls = node.getClass();
                boolean z2 = node.mTextLength != null;
                if (cls == TSpanView.class && z2) {
                    double d2 = Double.NEGATIVE_INFINITY;
                    TSpanView tSpanView3 = (TSpanView) node;
                    String str = tSpanView3.mContent;
                    int i6 = this.global;
                    int length2 = (str == null ? 0 : str.length()) + i6;
                    int i7 = i6;
                    double d3 = Double.POSITIVE_INFINITY;
                    while (i7 <= length2) {
                        if (characterInformationArr[i6].addressable) {
                            char c2 = characterInformationArr[i6].character;
                            if (c2 == '\n' || c2 == '\r') {
                                return;
                            }
                            double d4 = characterInformationArr[i7].x;
                            tSpanView2 = tSpanView3;
                            double d5 = characterInformationArr[i7].advance + d4;
                            d3 = Math.min(d3, Math.min(d4, d5));
                            d2 = Math.max(d2, Math.max(d4, d5));
                        } else {
                            tSpanView2 = tSpanView3;
                        }
                        i7++;
                        tSpanView3 = tSpanView2;
                    }
                    TSpanView tSpanView4 = tSpanView3;
                    if (d3 != Double.POSITIVE_INFINITY) {
                        double d6 = node.mTextLength.value - (d2 - d3);
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        while (i8 < node.getChildCount()) {
                            if (((TextPathView) node.getChildAt(i8)).mTextLength == null) {
                                tSpanView = tSpanView4;
                                String str2 = tSpanView.mContent;
                                i9 += str2 == null ? 0 : str2.length();
                            } else {
                                tSpanView = tSpanView4;
                                characterInformationArr[i9].firstCharacterInResolvedDescendant = true;
                                i10++;
                            }
                            i8++;
                            tSpanView4 = tSpanView;
                        }
                        double d7 = d6 / (i9 + (i10 - 1));
                        double d8 = 0.0d;
                        while (i6 <= length2) {
                            characterInformationArr[i6].x += d8;
                            if (!characterInformationArr[i6].middle && (!characterInformationArr[i6].resolved || characterInformationArr[i6].firstCharacterInResolvedDescendant)) {
                                d8 += d7;
                            }
                            i6++;
                        }
                    }
                }
            }
        }.resolveTextLength(textView);
        pointF.set(0.0f, 0.0f);
        int i6 = 1;
        while (i6 < length) {
            if (strArr[i6] != null) {
                pointF.x = (float) (Double.parseDouble(strArr[i6]) - characterInformationArr[i6].x);
            }
            if (strArr2[i6] != null) {
                pointF.y = (float) (Double.parseDouble(strArr2[i6]) - characterInformationArr[i6].y);
            }
            characterInformationArr[i6].x += pointF.x;
            characterInformationArr[i6].y += pointF.y;
            if (characterInformationArr[i6].middle && characterInformationArr[i6].anchoredChunk) {
                characterInformationArr[i6].anchoredChunk = false;
            }
            i6++;
            if (i6 < length) {
                characterInformationArr[i6].anchoredChunk = true;
            }
        }
        int i7 = 0;
        double d2 = Double.POSITIVE_INFINITY;
        int i8 = 0;
        double d3 = Double.NEGATIVE_INFINITY;
        double d4 = Double.POSITIVE_INFINITY;
        double d5 = Double.NEGATIVE_INFINITY;
        while (i7 < length) {
            if (characterInformationArr[i7].addressable) {
                if (characterInformationArr[i7].anchoredChunk) {
                    d4 = d2;
                    d2 = Double.POSITIVE_INFINITY;
                    d = Double.NEGATIVE_INFINITY;
                } else {
                    d = d3;
                    d3 = d5;
                }
                double d6 = characterInformationArr[i7].x;
                double d7 = characterInformationArr[i7].advance + d6;
                d2 = Math.min(d2, Math.min(d6, d7));
                double max = Math.max(d, Math.max(d6, d7));
                if (i7 <= 0 || !characterInformationArr[i7].anchoredChunk) {
                }
            }
            i7++;
        }
        PointF pointF2 = new PointF(0.0f, 0.0f);
        PathMeasure pathMeasure2 = new PathMeasure();
        ?? r3 = 0;
        Path path2 = null;
        boolean z2 = false;
        int i9 = 0;
        boolean z3 = false;
        while (i9 < length) {
            TextPathView textPathView = arrayList3.get(i9);
            if (textPathView == 0 || !characterInformationArr[i9].addressable) {
                pathMeasure = pathMeasure2;
                z = z2;
                arrayList = arrayList3;
                i = length;
            } else {
                Path textPath = textPathView.getTextPath(r3, r3);
                if (!characterInformationArr[i9].middle) {
                    textPathView.getSide();
                    TextProperties.TextPathSide textPathSide = TextProperties.TextPathSide.right;
                    pathMeasure2.setPath(textPath, false);
                    double length2 = pathMeasure2.getLength();
                    z = z2;
                    double d8 = textPathView.getStartOffset().value;
                    PathMeasure pathMeasure3 = pathMeasure2;
                    double d9 = characterInformationArr[i9].advance;
                    path = textPath;
                    double d10 = characterInformationArr[i9].x;
                    arrayList = arrayList3;
                    i = length;
                    double d11 = characterInformationArr[i9].y;
                    double d12 = characterInformationArr[i9].rotate;
                    double d13 = d10 + (d9 / 2.0d) + d8;
                    if (!pathMeasure3.isClosed() && (d13 < 0.0d || d13 > length2)) {
                        characterInformationArr[i9].hidden = true;
                    }
                    if (pathMeasure3.isClosed()) {
                        TextProperties.TextAnchor textAnchor = TextProperties.TextAnchor.start;
                        TextProperties.Direction direction = TextProperties.Direction.ltr;
                        double d14 = characterInformationArr[i8].x;
                        int i10 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
                        if (i10 == 1) {
                            if (direction != TextProperties.Direction.ltr) {
                                c = 1;
                                if (d13 < (-length2) || d13 > 0.0d) {
                                    characterInformationArr[i9].hidden = true;
                                }
                            } else if (d13 < 0.0d || d13 > length2) {
                                c = 1;
                                characterInformationArr[i9].hidden = true;
                            }
                            double d15 = d13 % length2;
                            if (characterInformationArr[i9].hidden) {
                            }
                        } else if (i10 != 2) {
                            if (i10 == 3) {
                                if (direction != TextProperties.Direction.ltr) {
                                    c = 1;
                                    if (d13 < 0.0d || d13 > length2) {
                                        characterInformationArr[i9].hidden = true;
                                    }
                                } else if (d13 < (-length2) || d13 > 0.0d) {
                                    c = 1;
                                    characterInformationArr[i9].hidden = true;
                                }
                                double d152 = d13 % length2;
                                if (characterInformationArr[i9].hidden) {
                                    pathMeasure = pathMeasure3;
                                } else {
                                    pathMeasure = pathMeasure3;
                                    pathMeasure.getPosTan((float) d152, new float[2], new float[2]);
                                    double atan2 = Math.atan2(r3[c], r3[0]) * 57.29577951308232d;
                                    double d16 = 90.0d + atan2;
                                    Math.cos(d16);
                                    Math.sin(d16);
                                    characterInformationArr[i9].rotate += atan2;
                                }
                            }
                        } else if (d13 < (-length2) / 2.0d || d13 > length2 / 2.0d) {
                            characterInformationArr[i9].hidden = true;
                        }
                    }
                    c = 1;
                    double d1522 = d13 % length2;
                    if (characterInformationArr[i9].hidden) {
                    }
                } else {
                    pathMeasure = pathMeasure2;
                    z = z2;
                    path = textPath;
                    arrayList = arrayList3;
                    i = length;
                    int i11 = i9 - 1;
                    characterInformationArr[i9].x = characterInformationArr[i11].x;
                    characterInformationArr[i9].y = characterInformationArr[i11].y;
                    characterInformationArr[i9].rotate = characterInformationArr[i11].rotate;
                }
                path2 = path;
                z3 = true;
            }
            if (textPathView == 0 && characterInformationArr[i9].addressable) {
                if (z3) {
                    pathMeasure.setPath(path2, false);
                    float[] fArr = new float[2];
                    obj = null;
                    pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
                    pointF2.set(fArr[0], fArr[1]);
                    z3 = false;
                    z = true;
                } else {
                    obj = null;
                }
                if (z) {
                    if (characterInformationArr[i9].anchoredChunk) {
                        z = false;
                    } else {
                        characterInformationArr[i9].x += pointF2.x;
                        characterInformationArr[i9].y += pointF2.y;
                    }
                }
            } else {
                obj = null;
            }
            i9++;
            r3 = obj;
            pathMeasure2 = pathMeasure;
            z2 = z;
            arrayList3 = arrayList;
            length = i;
        }
        return characterInformationArr;
    }

    /* renamed from: com.horcrux.svg.TextLayoutAlgorithm$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;

        static {
            int[] iArr = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr;
            try {
                iArr[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}

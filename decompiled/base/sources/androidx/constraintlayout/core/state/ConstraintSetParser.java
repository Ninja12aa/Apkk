package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.parser.CLArray;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.parser.CLString;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.ChainReference;
import androidx.constraintlayout.core.state.helpers.FlowReference;
import androidx.constraintlayout.core.state.helpers.GridReference;
import androidx.constraintlayout.core.state.helpers.GuidelineReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintSetParser {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface GeneratedValue {
        float value();
    }

    /* loaded from: classes.dex */
    public enum MotionLayoutDebugFlags {
        NONE,
        SHOW_ALL,
        UNKNOWN
    }

    /* loaded from: classes.dex */
    public static class DesignElement {
        String mId;
        HashMap mParams;
        String mType;

        public String getId() {
            return this.mId;
        }

        public String getType() {
            return this.mType;
        }

        public HashMap<String, String> getParams() {
            return this.mParams;
        }

        DesignElement(String str, String str2, HashMap hashMap) {
            this.mId = str;
            this.mType = str2;
            this.mParams = hashMap;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutVariables {
        HashMap mMargins = new HashMap();
        HashMap mGenerators = new HashMap();
        HashMap mArrayIds = new HashMap();

        void put(String str, int i) {
            this.mMargins.put(str, Integer.valueOf(i));
        }

        void put(String str, float f, float f2) {
            if (this.mGenerators.containsKey(str) && (this.mGenerators.get(str) instanceof OverrideValue)) {
                return;
            }
            this.mGenerators.put(str, new Generator(f, f2));
        }

        void put(String str, float f, float f2, float f3, String str2, String str3) {
            if (this.mGenerators.containsKey(str) && (this.mGenerators.get(str) instanceof OverrideValue)) {
                return;
            }
            FiniteGenerator finiteGenerator = new FiniteGenerator(f, f2, f3, str2, str3);
            this.mGenerators.put(str, finiteGenerator);
            this.mArrayIds.put(str, finiteGenerator.array());
        }

        public void putOverride(String str, float f) {
            this.mGenerators.put(str, new OverrideValue(f));
        }

        float get(Object obj) {
            if (obj instanceof CLString) {
                String content = ((CLString) obj).content();
                if (this.mGenerators.containsKey(content)) {
                    return ((GeneratedValue) this.mGenerators.get(content)).value();
                }
                if (this.mMargins.containsKey(content)) {
                    return ((Integer) this.mMargins.get(content)).floatValue();
                }
                return 0.0f;
            }
            if (obj instanceof CLNumber) {
                return ((CLNumber) obj).getFloat();
            }
            return 0.0f;
        }

        ArrayList getList(String str) {
            if (this.mArrayIds.containsKey(str)) {
                return (ArrayList) this.mArrayIds.get(str);
            }
            return null;
        }

        void put(String str, ArrayList arrayList) {
            this.mArrayIds.put(str, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Generator implements GeneratedValue {
        float mCurrent;
        float mIncrementBy;
        float mStart;
        boolean mStop = false;

        Generator(float f, float f2) {
            this.mStart = f;
            this.mIncrementBy = f2;
            this.mCurrent = f;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            if (!this.mStop) {
                this.mCurrent += this.mIncrementBy;
            }
            return this.mCurrent;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FiniteGenerator implements GeneratedValue {
        float mFrom;
        float mInitial;
        float mMax;
        String mPostfix;
        String mPrefix;
        float mStep;
        float mTo;
        boolean mStop = false;
        float mCurrent = 0.0f;

        FiniteGenerator(float f, float f2, float f3, String str, String str2) {
            this.mFrom = f;
            this.mTo = f2;
            this.mStep = f3;
            this.mPrefix = str == null ? "" : str;
            this.mPostfix = str2 == null ? "" : str2;
            this.mMax = f2;
            this.mInitial = f;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            float f = this.mCurrent;
            if (f >= this.mMax) {
                this.mStop = true;
            }
            if (!this.mStop) {
                this.mCurrent = f + this.mStep;
            }
            return this.mCurrent;
        }

        public ArrayList array() {
            ArrayList arrayList = new ArrayList();
            int i = (int) this.mInitial;
            int i2 = (int) this.mMax;
            int i3 = i;
            while (i <= i2) {
                arrayList.add(this.mPrefix + i3 + this.mPostfix);
                i3 += (int) this.mStep;
                i++;
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class OverrideValue implements GeneratedValue {
        float mValue;

        OverrideValue(float f) {
            this.mValue = f;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            return this.mValue;
        }
    }

    public static void parseJSON(String str, Transition transition, int i) {
        CLObject objectOrNull;
        try {
            CLObject parse = CLParser.parse(str);
            ArrayList<String> names = parse.names();
            if (names == null) {
                return;
            }
            int size = names.size();
            int i2 = 0;
            while (i2 < size) {
                String str2 = names.get(i2);
                i2++;
                String str3 = str2;
                CLElement cLElement = parse.get(str3);
                if ((cLElement instanceof CLObject) && (objectOrNull = ((CLObject) cLElement).getObjectOrNull("custom")) != null) {
                    ArrayList<String> names2 = objectOrNull.names();
                    int size2 = names2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        String str4 = names2.get(i3);
                        i3++;
                        String str5 = str4;
                        CLElement cLElement2 = objectOrNull.get(str5);
                        if (cLElement2 instanceof CLNumber) {
                            transition.addCustomFloat(i, str3, str5, cLElement2.getFloat());
                        } else if (cLElement2 instanceof CLString) {
                            long parseColorString = parseColorString(cLElement2.content());
                            if (parseColorString != -1) {
                                transition.addCustomColor(i, str3, str5, (int) parseColorString);
                            }
                        }
                    }
                }
            }
        } catch (CLParsingException e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void parseMotionSceneJSON(CoreMotionScene coreMotionScene, String str) {
        char c;
        try {
            CLObject parse = CLParser.parse(str);
            ArrayList<String> names = parse.names();
            if (names == null) {
                return;
            }
            int size = names.size();
            int i = 0;
            while (i < size) {
                String str2 = names.get(i);
                i++;
                String str3 = str2;
                CLElement cLElement = parse.get(str3);
                if (cLElement instanceof CLObject) {
                    CLObject cLObject = (CLObject) cLElement;
                    int hashCode = str3.hashCode();
                    if (hashCode == -2137403731) {
                        if (str3.equals("Header")) {
                            c = 2;
                            if (c != 0) {
                            }
                        }
                        c = 65535;
                        if (c != 0) {
                        }
                    } else if (hashCode != -241441378) {
                        if (hashCode == 1101852654 && str3.equals("ConstraintSets")) {
                            c = 0;
                            if (c != 0) {
                                parseConstraintSets(coreMotionScene, cLObject);
                            } else if (c == 1) {
                                parseTransitions(coreMotionScene, cLObject);
                            } else if (c == 2) {
                                parseHeader(coreMotionScene, cLObject);
                            }
                        }
                        c = 65535;
                        if (c != 0) {
                        }
                    } else {
                        if (str3.equals("Transitions")) {
                            c = 1;
                            if (c != 0) {
                            }
                        }
                        c = 65535;
                        if (c != 0) {
                        }
                    }
                }
            }
        } catch (CLParsingException e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    static void parseConstraintSets(CoreMotionScene coreMotionScene, CLObject cLObject) {
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            String str2 = str;
            CLObject object = cLObject.getObject(str2);
            String stringOrNull = object.getStringOrNull("Extends");
            if (stringOrNull != null && !stringOrNull.isEmpty()) {
                String constraintSet = coreMotionScene.getConstraintSet(stringOrNull);
                if (constraintSet != null) {
                    CLObject parse = CLParser.parse(constraintSet);
                    ArrayList<String> names2 = object.names();
                    if (names2 != null) {
                        int size2 = names2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            String str3 = names2.get(i2);
                            i2++;
                            String str4 = str3;
                            CLElement cLElement = object.get(str4);
                            if (cLElement instanceof CLObject) {
                                override(parse, str4, (CLObject) cLElement);
                            }
                        }
                        coreMotionScene.setConstraintSetContent(str2, parse.toJSON());
                    }
                }
            } else {
                coreMotionScene.setConstraintSetContent(str2, object.toJSON());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        switch(r7) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            default: goto L33;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r8.remove(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        r8.remove("width");
        r8.remove("height");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        r8.remove("start");
        r8.remove("end");
        r8.remove("top");
        r8.remove("bottom");
        r8.remove("baseline");
        r8.remove("center");
        r8.remove("centerHorizontally");
        r8.remove("centerVertically");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        r8.remove("visibility");
        r8.remove("alpha");
        r8.remove("pivotX");
        r8.remove("pivotY");
        r8.remove("rotationX");
        r8.remove("rotationY");
        r8.remove("rotationZ");
        r8.remove("scaleX");
        r8.remove("scaleY");
        r8.remove("translationX");
        r8.remove("translationY");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void override(CLObject cLObject, String str, CLObject cLObject2) {
        if (!cLObject.has(str)) {
            cLObject.put(str, cLObject2);
            return;
        }
        CLObject object = cLObject.getObject(str);
        ArrayList<String> names = cLObject2.names();
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str2 = names.get(i);
            i++;
            String str3 = str2;
            if (!str3.equals("clear")) {
                object.put(str3, cLObject2.get(str3));
            } else {
                CLArray array = cLObject2.getArray("clear");
                for (int i2 = 0; i2 < array.size(); i2++) {
                    String stringOrNull = array.getStringOrNull(i2);
                    if (stringOrNull != null) {
                        char c = 65535;
                        switch (stringOrNull.hashCode()) {
                            case -1727069561:
                                if (stringOrNull.equals("transforms")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1606703562:
                                if (stringOrNull.equals("constraints")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 414334925:
                                if (stringOrNull.equals("dimensions")) {
                                    c = 2;
                                    break;
                                }
                                break;
                        }
                    }
                }
            }
        }
    }

    static void parseTransitions(CoreMotionScene coreMotionScene, CLObject cLObject) {
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            String str2 = str;
            coreMotionScene.setTransitionContent(str2, cLObject.getObject(str2).toJSON());
        }
    }

    static void parseHeader(CoreMotionScene coreMotionScene, CLObject cLObject) {
        String stringOrNull = cLObject.getStringOrNull("export");
        if (stringOrNull != null) {
            coreMotionScene.setDebugName(stringOrNull);
        }
    }

    public static void parseJSON(String str, State state, LayoutVariables layoutVariables) {
        try {
            populateState(CLParser.parse(str), state, layoutVariables);
        } catch (CLParsingException e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x00bb, code lost:
    
        if (r6.equals("hChain") == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void populateState(CLObject cLObject, State state, LayoutVariables layoutVariables) {
        boolean z;
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            String str2 = str;
            CLElement cLElement = cLObject.get(str2);
            str2.getClass();
            char c = 2;
            switch (str2.hashCode()) {
                case -1824489883:
                    if (str2.equals("Helpers")) {
                        z = false;
                        break;
                    }
                    break;
                case 1875016085:
                    if (str2.equals("Generate")) {
                        z = true;
                        break;
                    }
                    break;
                case 1921490263:
                    if (str2.equals("Variables")) {
                        z = 2;
                        break;
                    }
                    break;
            }
            z = -1;
            switch (z) {
                case false:
                    if (!(cLElement instanceof CLArray)) {
                        break;
                    } else {
                        parseHelpers(state, layoutVariables, (CLArray) cLElement);
                        break;
                    }
                case true:
                    if (!(cLElement instanceof CLObject)) {
                        break;
                    } else {
                        parseGenerate(state, layoutVariables, (CLObject) cLElement);
                        break;
                    }
                case true:
                    if (!(cLElement instanceof CLObject)) {
                        break;
                    } else {
                        parseVariables(state, layoutVariables, (CLObject) cLElement);
                        break;
                    }
                default:
                    if (cLElement instanceof CLObject) {
                        CLObject cLObject2 = (CLObject) cLElement;
                        String lookForType = lookForType(cLObject2);
                        if (lookForType != null) {
                            switch (lookForType.hashCode()) {
                                case -1785507558:
                                    if (lookForType.equals("vGuideline")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                                case -1354837162:
                                    if (lookForType.equals("column")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case -1252464839:
                                    break;
                                case -851656725:
                                    if (lookForType.equals("vChain")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                                case -333143113:
                                    if (lookForType.equals("barrier")) {
                                        c = 4;
                                        break;
                                    }
                                    break;
                                case 113114:
                                    if (lookForType.equals("row")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case 3181382:
                                    if (lookForType.equals("grid")) {
                                        c = 6;
                                        break;
                                    }
                                    break;
                                case 98238902:
                                    if (lookForType.equals("hFlow")) {
                                        c = 7;
                                        break;
                                    }
                                    break;
                                case 111168196:
                                    if (lookForType.equals("vFlow")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case 965681512:
                                    if (lookForType.equals("hGuideline")) {
                                        c = '\t';
                                        break;
                                    }
                                    break;
                            }
                            c = 65535;
                            switch (c) {
                                case 0:
                                    parseGuidelineParams(1, state, str2, cLObject2);
                                    break;
                                case 1:
                                case 5:
                                case 6:
                                    parseGridType(lookForType, state, str2, layoutVariables, cLObject2);
                                    break;
                                case 2:
                                case 3:
                                    parseChainType(lookForType, state, str2, layoutVariables, cLObject2);
                                    break;
                                case 4:
                                    parseBarrier(state, str2, cLObject2);
                                    break;
                                case 7:
                                case '\b':
                                    parseFlowType(lookForType, state, str2, layoutVariables, cLObject2);
                                    break;
                                case '\t':
                                    parseGuidelineParams(0, state, str2, cLObject2);
                                    break;
                            }
                        } else {
                            parseWidget(state, layoutVariables, str2, cLObject2);
                            break;
                        }
                    } else if (!(cLElement instanceof CLNumber)) {
                        break;
                    } else {
                        layoutVariables.put(str2, cLElement.getInt());
                        break;
                    }
            }
        }
    }

    private static void parseVariables(State state, LayoutVariables layoutVariables, CLObject cLObject) {
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            String str2 = str;
            CLElement cLElement = cLObject.get(str2);
            if (cLElement instanceof CLNumber) {
                layoutVariables.put(str2, cLElement.getInt());
            } else if (cLElement instanceof CLObject) {
                CLObject cLObject2 = (CLObject) cLElement;
                if (cLObject2.has("from") && cLObject2.has("to")) {
                    layoutVariables.put(str2, layoutVariables.get(cLObject2.get("from")), layoutVariables.get(cLObject2.get("to")), 1.0f, cLObject2.getStringOrNull("prefix"), cLObject2.getStringOrNull("postfix"));
                } else if (cLObject2.has("from") && cLObject2.has("step")) {
                    layoutVariables.put(str2, layoutVariables.get(cLObject2.get("from")), layoutVariables.get(cLObject2.get("step")));
                } else if (cLObject2.has("ids")) {
                    CLArray array = cLObject2.getArray("ids");
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < array.size(); i2++) {
                        arrayList.add(array.getString(i2));
                    }
                    layoutVariables.put(str2, arrayList);
                } else if (cLObject2.has("tag")) {
                    layoutVariables.put(str2, state.getIdsForTag(cLObject2.getString("tag")));
                }
            }
        }
    }

    public static void parseDesignElementsJSON(String str, ArrayList<DesignElement> arrayList) {
        CLObject parse = CLParser.parse(str);
        ArrayList<String> names = parse.names();
        if (names != null && names.size() > 0) {
            String str2 = names.get(0);
            CLElement cLElement = parse.get(str2);
            str2.getClass();
            if (str2.equals("Design") && (cLElement instanceof CLObject)) {
                CLObject cLObject = (CLObject) cLElement;
                ArrayList<String> names2 = cLObject.names();
                for (int i = 0; i < names2.size(); i++) {
                    String str3 = names2.get(i);
                    CLObject cLObject2 = (CLObject) cLObject.get(str3);
                    System.out.printf("element found " + str3 + "", new Object[0]);
                    String stringOrNull = cLObject2.getStringOrNull("type");
                    if (stringOrNull != null) {
                        HashMap hashMap = new HashMap();
                        int size = cLObject2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            CLKey cLKey = (CLKey) cLObject2.get(i);
                            String content = cLKey.content();
                            String content2 = cLKey.getValue().content();
                            if (content2 != null) {
                                hashMap.put(content, content2);
                            }
                        }
                        arrayList.add(new DesignElement(str2, stringOrNull, hashMap));
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0025. Please report as an issue. */
    static void parseHelpers(State state, LayoutVariables layoutVariables, CLArray cLArray) {
        for (int i = 0; i < cLArray.size(); i++) {
            CLElement cLElement = cLArray.get(i);
            if (cLElement instanceof CLArray) {
                CLArray cLArray2 = (CLArray) cLElement;
                if (cLArray2.size() > 1) {
                    String string = cLArray2.getString(0);
                    string.getClass();
                    char c = 65535;
                    switch (string.hashCode()) {
                        case -1785507558:
                            if (string.equals("vGuideline")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1252464839:
                            if (string.equals("hChain")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -851656725:
                            if (string.equals("vChain")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 965681512:
                            if (string.equals("hGuideline")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            parseGuideline(1, state, cLArray2);
                            break;
                        case 1:
                            parseChain(0, state, layoutVariables, cLArray2);
                            break;
                        case 2:
                            parseChain(1, state, layoutVariables, cLArray2);
                            break;
                        case 3:
                            parseGuideline(0, state, cLArray2);
                            break;
                    }
                }
            }
        }
    }

    static void parseGenerate(State state, LayoutVariables layoutVariables, CLObject cLObject) {
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            String str2 = str;
            CLElement cLElement = cLObject.get(str2);
            ArrayList list = layoutVariables.getList(str2);
            if (list != null && (cLElement instanceof CLObject)) {
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = list.get(i2);
                    i2++;
                    parseWidget(state, layoutVariables, (String) obj, (CLObject) cLElement);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void parseChain(int i, State state, LayoutVariables layoutVariables, CLArray cLArray) {
        String content;
        ChainReference horizontalChain = i == 0 ? state.horizontalChain() : state.verticalChain();
        CLElement cLElement = cLArray.get(1);
        if (cLElement instanceof CLArray) {
            CLArray cLArray2 = (CLArray) cLElement;
            if (cLArray2.size() < 1) {
                return;
            }
            for (int i2 = 0; i2 < cLArray2.size(); i2++) {
                horizontalChain.add(cLArray2.getString(i2));
            }
            if (cLArray.size() > 2) {
                CLElement cLElement2 = cLArray.get(2);
                if (cLElement2 instanceof CLObject) {
                    CLObject cLObject = (CLObject) cLElement2;
                    ArrayList<String> names = cLObject.names();
                    int size = names.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = names.get(i3);
                        i3++;
                        String str2 = str;
                        str2.getClass();
                        if (str2.equals("style")) {
                            CLElement cLElement3 = cLObject.get(str2);
                            if (cLElement3 instanceof CLArray) {
                                CLArray cLArray3 = (CLArray) cLElement3;
                                if (cLArray3.size() > 1) {
                                    content = cLArray3.getString(0);
                                    horizontalChain.bias(cLArray3.getFloat(1));
                                    content.getClass();
                                    if (!content.equals("packed")) {
                                        horizontalChain.style(State.Chain.PACKED);
                                    } else if (content.equals("spread_inside")) {
                                        horizontalChain.style(State.Chain.SPREAD_INSIDE);
                                    } else {
                                        horizontalChain.style(State.Chain.SPREAD);
                                    }
                                }
                            }
                            content = cLElement3.content();
                            content.getClass();
                            if (!content.equals("packed")) {
                            }
                        } else {
                            parseConstraint(state, layoutVariables, cLObject, horizontalChain, str2);
                        }
                    }
                }
            }
        }
    }

    private static float toPix(State state, float f) {
        return state.getDpToPixel().toPixels(f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x00a5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseChainType(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) {
        CLArray cLArray;
        int i;
        int i2;
        int i3;
        boolean z;
        float f;
        String str3;
        float f2;
        float f3;
        float f4;
        float f5;
        String content;
        int i4 = 0;
        ChainReference horizontalChain = str.charAt(0) == 'h' ? state.horizontalChain() : state.verticalChain();
        horizontalChain.setKey(str2);
        ArrayList<String> names = cLObject.names();
        int size = names.size();
        int i5 = 0;
        while (i5 < size) {
            int i6 = i5 + 1;
            String str4 = names.get(i5);
            str4.getClass();
            int i7 = 6;
            int i8 = 4;
            int i9 = 3;
            int i10 = 2;
            int i11 = -1;
            switch (str4.hashCode()) {
                case -1383228885:
                    if (str4.equals("bottom")) {
                        i11 = i4;
                    }
                    switch (i11) {
                        case 0:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            parseConstraint(state, layoutVariables, cLObject, horizontalChain, str4);
                            i5 = i6;
                            i4 = 0;
                        case 1:
                            CLElement cLElement = cLObject.get(str4);
                            if (cLElement instanceof CLArray) {
                                CLArray cLArray2 = (CLArray) cLElement;
                                if (cLArray2.size() >= 1) {
                                    int i12 = i4;
                                    while (i12 < cLArray2.size()) {
                                        CLElement cLElement2 = cLArray2.get(i12);
                                        if (cLElement2 instanceof CLArray) {
                                            CLArray cLArray3 = (CLArray) cLElement2;
                                            if (cLArray3.size() > 0) {
                                                String content2 = cLArray3.get(i4).content();
                                                int size2 = cLArray3.size();
                                                if (size2 != i10) {
                                                    if (size2 == i9) {
                                                        i3 = i10;
                                                        CLArray cLArray4 = cLArray2;
                                                        f = cLArray3.getFloat(1);
                                                        cLArray = cLArray4;
                                                        i2 = i9;
                                                        z = true;
                                                        f4 = Float.NaN;
                                                        i = 4;
                                                        f2 = toPix(state, cLArray3.getFloat(i3));
                                                        f3 = f2;
                                                        str3 = content2;
                                                    } else if (size2 != i8) {
                                                        if (size2 != i7) {
                                                            cLArray = cLArray2;
                                                            i = i8;
                                                            i2 = i9;
                                                            i3 = i10;
                                                            str3 = content2;
                                                            f = Float.NaN;
                                                            f2 = Float.NaN;
                                                            f3 = Float.NaN;
                                                            f4 = Float.NaN;
                                                            f5 = Float.NaN;
                                                        } else {
                                                            float f6 = cLArray3.getFloat(1);
                                                            float pix = toPix(state, cLArray3.getFloat(i10));
                                                            float pix2 = toPix(state, cLArray3.getFloat(i9));
                                                            float pix3 = toPix(state, cLArray3.getFloat(i8));
                                                            f5 = toPix(state, cLArray3.getFloat(5));
                                                            str3 = content2;
                                                            f4 = pix3;
                                                            f3 = pix2;
                                                            cLArray = cLArray2;
                                                            i = i8;
                                                            f2 = pix;
                                                            f = f6;
                                                            i3 = 2;
                                                            i2 = 3;
                                                        }
                                                        z = true;
                                                    } else {
                                                        float f7 = cLArray3.getFloat(1);
                                                        i3 = 2;
                                                        i2 = 3;
                                                        z = true;
                                                        i = 4;
                                                        f2 = toPix(state, cLArray3.getFloat(2));
                                                        f3 = toPix(state, cLArray3.getFloat(3));
                                                        cLArray = cLArray2;
                                                        f = f7;
                                                        str3 = content2;
                                                        f4 = Float.NaN;
                                                    }
                                                    f5 = f4;
                                                } else {
                                                    i3 = i10;
                                                    float f8 = cLArray3.getFloat(1);
                                                    CLArray cLArray5 = cLArray2;
                                                    f = f8;
                                                    cLArray = cLArray5;
                                                    i2 = i9;
                                                    z = true;
                                                    str3 = content2;
                                                    f2 = Float.NaN;
                                                    f3 = Float.NaN;
                                                    f4 = Float.NaN;
                                                    f5 = Float.NaN;
                                                    i = 4;
                                                }
                                                horizontalChain.addChainElement(str3, f, f2, f3, f4, f5);
                                            } else {
                                                cLArray = cLArray2;
                                                i = i8;
                                                i2 = i9;
                                                i3 = i10;
                                                z = true;
                                            }
                                        } else {
                                            cLArray = cLArray2;
                                            i = i8;
                                            i2 = i9;
                                            i3 = i10;
                                            z = true;
                                            horizontalChain.add(cLElement2.content());
                                        }
                                        i12++;
                                        cLArray2 = cLArray;
                                        i10 = i3;
                                        i8 = i;
                                        i9 = i2;
                                        i4 = 0;
                                        i7 = 6;
                                    }
                                    i5 = i6;
                                    i4 = 0;
                                }
                            }
                            System.err.println(str2 + " contains should be an array \"" + cLElement.content() + "\"");
                            return;
                        case 7:
                            CLElement cLElement3 = cLObject.get(str4);
                            if (cLElement3 instanceof CLArray) {
                                CLArray cLArray6 = (CLArray) cLElement3;
                                if (cLArray6.size() > 1) {
                                    content = cLArray6.getString(i4);
                                    horizontalChain.bias(cLArray6.getFloat(1));
                                    content.getClass();
                                    if (!content.equals("packed")) {
                                        horizontalChain.style(State.Chain.PACKED);
                                    } else if (content.equals("spread_inside")) {
                                        horizontalChain.style(State.Chain.SPREAD_INSIDE);
                                    } else {
                                        horizontalChain.style(State.Chain.SPREAD);
                                    }
                                    i5 = i6;
                                    i4 = 0;
                                }
                            }
                            content = cLElement3.content();
                            content.getClass();
                            if (!content.equals("packed")) {
                            }
                            i5 = i6;
                            i4 = 0;
                        default:
                            i5 = i6;
                            i4 = 0;
                    }
                case -567445985:
                    if (str4.equals("contains")) {
                        i11 = 1;
                    }
                    switch (i11) {
                    }
                case 100571:
                    if (str4.equals("end")) {
                        i11 = 2;
                    }
                    switch (i11) {
                    }
                case 115029:
                    if (str4.equals("top")) {
                        i11 = 3;
                    }
                    switch (i11) {
                    }
                case 3317767:
                    if (str4.equals("left")) {
                        i11 = 4;
                    }
                    switch (i11) {
                    }
                case 108511772:
                    if (str4.equals("right")) {
                        i11 = 5;
                    }
                    switch (i11) {
                    }
                case 109757538:
                    if (str4.equals("start")) {
                        i11 = 6;
                    }
                    switch (i11) {
                    }
                case 109780401:
                    if (str4.equals("style")) {
                        i11 = 7;
                    }
                    switch (i11) {
                    }
                default:
                    switch (i11) {
                    }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0023. Please report as an issue. */
    private static void parseGridType(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        CLElement cLElement;
        GridReference grid = state.getGrid(str2, str);
        ArrayList<String> names = cLObject.names();
        int size = names.size();
        int i2 = 0;
        while (i2 < size) {
            String str3 = names.get(i2);
            i2++;
            String str4 = str3;
            str4.getClass();
            char c = 65535;
            switch (str4.hashCode()) {
                case -1439500848:
                    if (str4.equals("orientation")) {
                        c = 0;
                        break;
                    }
                    break;
                case -806339567:
                    if (str4.equals("padding")) {
                        c = 1;
                        break;
                    }
                    break;
                case -567445985:
                    if (str4.equals("contains")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3169614:
                    if (str4.equals("hGap")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3506649:
                    if (str4.equals("rows")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3586688:
                    if (str4.equals("vGap")) {
                        c = 5;
                        break;
                    }
                    break;
                case 97513095:
                    if (str4.equals("flags")) {
                        c = 6;
                        break;
                    }
                    break;
                case 109497044:
                    if (str4.equals("skips")) {
                        c = 7;
                        break;
                    }
                    break;
                case 109638249:
                    if (str4.equals("spans")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 144441793:
                    if (str4.equals("rowWeights")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 949721053:
                    if (str4.equals("columns")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 2033353925:
                    if (str4.equals("columnWeights")) {
                        c = 11;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    grid.setOrientation(cLObject.get(str4).getInt());
                    break;
                case 1:
                    CLElement cLElement2 = cLObject.get(str4);
                    if (cLElement2 instanceof CLArray) {
                        CLArray cLArray = (CLArray) cLElement2;
                        if (cLArray.size() > 1) {
                            f = cLArray.getInt(0);
                            f4 = cLArray.getInt(1);
                            if (cLArray.size() > 2) {
                                f3 = cLArray.getInt(2);
                                try {
                                    f2 = ((CLArray) cLElement2).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = f4;
                                f3 = f;
                            }
                            grid.setPaddingStart(Math.round(toPix(state, f)));
                            grid.setPaddingTop(Math.round(toPix(state, f4)));
                            grid.setPaddingEnd(Math.round(toPix(state, f3)));
                            grid.setPaddingBottom(Math.round(toPix(state, f2)));
                            break;
                        }
                    }
                    f = cLElement2.getInt();
                    f2 = f;
                    f3 = f2;
                    f4 = f3;
                    grid.setPaddingStart(Math.round(toPix(state, f)));
                    grid.setPaddingTop(Math.round(toPix(state, f4)));
                    grid.setPaddingEnd(Math.round(toPix(state, f3)));
                    grid.setPaddingBottom(Math.round(toPix(state, f2)));
                case 2:
                    CLArray arrayOrNull = cLObject.getArrayOrNull(str4);
                    if (arrayOrNull != null) {
                        for (int i3 = 0; i3 < arrayOrNull.size(); i3++) {
                            grid.add(state.constraints(arrayOrNull.get(i3).content()));
                        }
                        break;
                    } else {
                        break;
                    }
                case 3:
                    grid.setHorizontalGaps(toPix(state, cLObject.get(str4).getFloat()));
                    break;
                case 4:
                    int i4 = cLObject.get(str4).getInt();
                    if (i4 > 0) {
                        grid.setRowsSet(i4);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    grid.setVerticalGaps(toPix(state, cLObject.get(str4).getFloat()));
                    break;
                case 6:
                    String str5 = "";
                    try {
                        cLElement = cLObject.get(str4);
                    } catch (Exception e) {
                        System.err.println("Error parsing grid flags " + e);
                    }
                    if (cLElement instanceof CLNumber) {
                        i = cLElement.getInt();
                        if (str5 == null && !str5.isEmpty()) {
                            grid.setFlags(str5);
                            break;
                        } else {
                            grid.setFlags(i);
                            break;
                        }
                    } else {
                        str5 = cLElement.content();
                        i = 0;
                        if (str5 == null) {
                        }
                        grid.setFlags(i);
                    }
                case 7:
                    String content = cLObject.get(str4).content();
                    if (content != null && content.contains(":")) {
                        grid.setSkips(content);
                        break;
                    }
                    break;
                case '\b':
                    String content2 = cLObject.get(str4).content();
                    if (content2 != null && content2.contains(":")) {
                        grid.setSpans(content2);
                        break;
                    }
                    break;
                case '\t':
                    String content3 = cLObject.get(str4).content();
                    if (content3 != null && content3.contains(",")) {
                        grid.setRowWeights(content3);
                        break;
                    }
                    break;
                case '\n':
                    int i5 = cLObject.get(str4).getInt();
                    if (i5 > 0) {
                        grid.setColumnsSet(i5);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    String content4 = cLObject.get(str4).content();
                    if (content4 != null && content4.contains(",")) {
                        grid.setColumnWeights(content4);
                        break;
                    }
                    break;
                default:
                    applyAttribute(state, layoutVariables, state.constraints(str2), cLObject, str4);
                    break;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:57|(2:59|(11:61|(1:63)(1:76)|64|65|(1:67)|68|(1:70)|71|72|73|14))|77|64|65|(0)|68|(0)|71|72|73|14) */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00e0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03cc A[Catch: NumberFormatException -> 0x025e, TryCatch #1 {NumberFormatException -> 0x025e, blocks: (B:65:0x0239, B:67:0x0248, B:68:0x024f, B:70:0x0257, B:138:0x03bd, B:140:0x03cc, B:141:0x03d3, B:143:0x03db), top: B:64:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03db A[Catch: NumberFormatException -> 0x025e, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x025e, blocks: (B:65:0x0239, B:67:0x0248, B:68:0x024f, B:70:0x0257, B:138:0x03bd, B:140:0x03cc, B:141:0x03d3, B:143:0x03db), top: B:64:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0248 A[Catch: NumberFormatException -> 0x025e, TryCatch #1 {NumberFormatException -> 0x025e, blocks: (B:65:0x0239, B:67:0x0248, B:68:0x024f, B:70:0x0257, B:138:0x03bd, B:140:0x03cc, B:141:0x03d3, B:143:0x03db), top: B:64:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0257 A[Catch: NumberFormatException -> 0x025e, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x025e, blocks: (B:65:0x0239, B:67:0x0248, B:68:0x024f, B:70:0x0257, B:138:0x03bd, B:140:0x03cc, B:141:0x03d3, B:143:0x03db), top: B:64:0x0239 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseFlowType(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) {
        int i;
        int i2;
        int i3;
        String content;
        String str3;
        String str4;
        Float valueOf;
        Float f;
        Float f2;
        char c;
        int i4;
        String content2;
        String str5;
        String str6;
        float f3;
        float f4;
        float f5;
        float f6;
        Float valueOf2;
        Float f7;
        Float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13 = 0.5f;
        Float valueOf3 = Float.valueOf(0.5f);
        int i5 = 0;
        int i6 = 1;
        FlowReference flow = state.getFlow(str2, str.charAt(0) == 'v');
        ArrayList<String> names = cLObject.names();
        int size = names.size();
        int i7 = 0;
        while (i7 < size) {
            String str7 = names.get(i7);
            i7++;
            String str8 = str7;
            str8.getClass();
            int i8 = 3;
            float f14 = f13;
            int i9 = 2;
            switch (str8.hashCode()) {
                case -1254185091:
                    if (str8.equals("hAlign")) {
                        i = i5;
                        break;
                    }
                    break;
                case -1237307863:
                    if (str8.equals("hStyle")) {
                        i = i6;
                        break;
                    }
                    break;
                case -1198076529:
                    if (str8.equals("hFlowBias")) {
                        i = 2;
                        break;
                    }
                    break;
                case -853376977:
                    if (str8.equals("vAlign")) {
                        i = 3;
                        break;
                    }
                    break;
                case -836499749:
                    if (str8.equals("vStyle")) {
                        i = 4;
                        break;
                    }
                    break;
                case -806339567:
                    if (str8.equals("padding")) {
                        i = 5;
                        break;
                    }
                    break;
                case -732635235:
                    if (str8.equals("vFlowBias")) {
                        i = 6;
                        break;
                    }
                    break;
                case -567445985:
                    if (str8.equals("contains")) {
                        i = 7;
                        break;
                    }
                    break;
                case -488900360:
                    if (str8.equals("maxElement")) {
                        i = 8;
                        break;
                    }
                    break;
                case 3169614:
                    if (str8.equals("hGap")) {
                        i = 9;
                        break;
                    }
                    break;
                case 3575610:
                    if (str8.equals("type")) {
                        i = 10;
                        break;
                    }
                    break;
                case 3586688:
                    if (str8.equals("vGap")) {
                        i = 11;
                        break;
                    }
                    break;
                case 3657802:
                    if (str8.equals("wrap")) {
                        i = 12;
                        break;
                    }
                    break;
            }
            i = -1;
            switch (i) {
                case 0:
                    String content3 = cLObject.get(str8).content();
                    content3.getClass();
                    if (content3.equals("end")) {
                        i2 = 0;
                        i3 = 1;
                        flow.setHorizontalAlign(1);
                        i5 = i2;
                        i6 = i3;
                        f13 = f14;
                    } else if (content3.equals("start")) {
                        i2 = 0;
                        flow.setHorizontalAlign(0);
                        i3 = 1;
                        i5 = i2;
                        i6 = i3;
                        f13 = f14;
                    } else {
                        flow.setHorizontalAlign(2);
                        i2 = 0;
                        i3 = 1;
                        i5 = i2;
                        i6 = i3;
                        f13 = f14;
                    }
                case 1:
                    CLElement cLElement = cLObject.get(str8);
                    if (cLElement instanceof CLArray) {
                        CLArray cLArray = (CLArray) cLElement;
                        if (cLArray.size() > 1) {
                            str3 = cLArray.getString(0);
                            content = cLArray.getString(1);
                            if (cLArray.size() > 2) {
                                str4 = cLArray.getString(2);
                            } else {
                                str4 = "";
                            }
                            if (!content.equals("")) {
                                flow.setHorizontalStyle(State.Chain.getValueByString(content));
                            }
                            if (!str3.equals("")) {
                                flow.setFirstHorizontalStyle(State.Chain.getValueByString(str3));
                            }
                            if (!str4.equals("")) {
                                flow.setLastHorizontalStyle(State.Chain.getValueByString(str4));
                            }
                            i2 = 0;
                            i3 = 1;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    content = cLElement.content();
                    str3 = "";
                    str4 = str3;
                    if (!content.equals("")) {
                    }
                    if (!str3.equals("")) {
                    }
                    if (!str4.equals("")) {
                    }
                    i2 = 0;
                    i3 = 1;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 2:
                    int i10 = i6;
                    CLElement cLElement2 = cLObject.get(str8);
                    if (cLElement2 instanceof CLArray) {
                        CLArray cLArray2 = (CLArray) cLElement2;
                        if (cLArray2.size() > i10) {
                            f = Float.valueOf(cLArray2.getFloat(0));
                            valueOf = Float.valueOf(cLArray2.getFloat(i10));
                            f2 = cLArray2.size() > 2 ? Float.valueOf(cLArray2.getFloat(2)) : valueOf3;
                            flow.horizontalBias(valueOf.floatValue());
                            if (f.floatValue() != f14) {
                                flow.setFirstHorizontalBias(f.floatValue());
                            }
                            if (f2.floatValue() != f14) {
                                flow.setLastHorizontalBias(f2.floatValue());
                            }
                            i2 = 0;
                            i3 = 1;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    valueOf = Float.valueOf(cLElement2.getFloat());
                    f = valueOf3;
                    f2 = f;
                    flow.horizontalBias(valueOf.floatValue());
                    if (f.floatValue() != f14) {
                    }
                    if (f2.floatValue() != f14) {
                    }
                    i2 = 0;
                    i3 = 1;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 3:
                    String content4 = cLObject.get(str8).content();
                    content4.getClass();
                    switch (content4.hashCode()) {
                        case -1720785339:
                            if (content4.equals("baseline")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1383228885:
                            if (content4.equals("bottom")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 115029:
                            if (content4.equals("top")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    c = 65535;
                    switch (c) {
                        case 0:
                            i4 = 1;
                            flow.setVerticalAlign(3);
                            break;
                        case 1:
                            i4 = 1;
                            flow.setVerticalAlign(1);
                            break;
                        case 2:
                            flow.setVerticalAlign(0);
                            break;
                        default:
                            flow.setVerticalAlign(2);
                            break;
                    }
                    i4 = 1;
                    i3 = i4;
                    i2 = 0;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 4:
                    CLElement cLElement3 = cLObject.get(str8);
                    if (cLElement3 instanceof CLArray) {
                        CLArray cLArray3 = (CLArray) cLElement3;
                        if (cLArray3.size() > 1) {
                            str5 = cLArray3.getString(0);
                            content2 = cLArray3.getString(1);
                            if (cLArray3.size() > 2) {
                                str6 = cLArray3.getString(2);
                            } else {
                                str6 = "";
                            }
                            if (!content2.equals("")) {
                                flow.setVerticalStyle(State.Chain.getValueByString(content2));
                            }
                            if (!str5.equals("")) {
                                flow.setFirstVerticalStyle(State.Chain.getValueByString(str5));
                            }
                            if (!str6.equals("")) {
                                flow.setLastVerticalStyle(State.Chain.getValueByString(str6));
                            }
                            i2 = 0;
                            i3 = 1;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    content2 = cLElement3.content();
                    str5 = "";
                    str6 = str5;
                    if (!content2.equals("")) {
                    }
                    if (!str5.equals("")) {
                    }
                    if (!str6.equals("")) {
                    }
                    i2 = 0;
                    i3 = 1;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 5:
                    CLElement cLElement4 = cLObject.get(str8);
                    if (cLElement4 instanceof CLArray) {
                        CLArray cLArray4 = (CLArray) cLElement4;
                        if (cLArray4.size() > 1) {
                            f3 = cLArray4.getInt(0);
                            f6 = cLArray4.getInt(1);
                            if (cLArray4.size() > 2) {
                                f5 = cLArray4.getInt(2);
                                try {
                                    f4 = ((CLArray) cLElement4).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f4 = 0.0f;
                                }
                            } else {
                                f5 = f3;
                                f4 = f6;
                            }
                            flow.setPaddingLeft(Math.round(toPix(state, f3)));
                            flow.setPaddingTop(Math.round(toPix(state, f6)));
                            flow.setPaddingRight(Math.round(toPix(state, f5)));
                            flow.setPaddingBottom(Math.round(toPix(state, f4)));
                            i2 = 0;
                            i3 = 1;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    f3 = cLElement4.getInt();
                    f4 = f3;
                    f5 = f4;
                    f6 = f5;
                    flow.setPaddingLeft(Math.round(toPix(state, f3)));
                    flow.setPaddingTop(Math.round(toPix(state, f6)));
                    flow.setPaddingRight(Math.round(toPix(state, f5)));
                    flow.setPaddingBottom(Math.round(toPix(state, f4)));
                    i2 = 0;
                    i3 = 1;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 6:
                    CLElement cLElement5 = cLObject.get(str8);
                    if (cLElement5 instanceof CLArray) {
                        CLArray cLArray5 = (CLArray) cLElement5;
                        if (cLArray5.size() > 1) {
                            f7 = Float.valueOf(cLArray5.getFloat(0));
                            valueOf2 = Float.valueOf(cLArray5.getFloat(1));
                            f8 = cLArray5.size() > 2 ? Float.valueOf(cLArray5.getFloat(2)) : valueOf3;
                            flow.verticalBias(valueOf2.floatValue());
                            if (f7.floatValue() != f14) {
                                flow.setFirstVerticalBias(f7.floatValue());
                            }
                            if (f8.floatValue() != f14) {
                                flow.setLastVerticalBias(f8.floatValue());
                            }
                            i2 = 0;
                            i3 = 1;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    valueOf2 = Float.valueOf(cLElement5.getFloat());
                    f7 = valueOf3;
                    f8 = f7;
                    flow.verticalBias(valueOf2.floatValue());
                    if (f7.floatValue() != f14) {
                    }
                    if (f8.floatValue() != f14) {
                    }
                    i2 = 0;
                    i3 = 1;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 7:
                    CLElement cLElement6 = cLObject.get(str8);
                    if (cLElement6 instanceof CLArray) {
                        CLArray cLArray6 = (CLArray) cLElement6;
                        if (cLArray6.size() >= i6) {
                            int i11 = i5;
                            while (i11 < cLArray6.size()) {
                                CLElement cLElement7 = cLArray6.get(i11);
                                if (cLElement7 instanceof CLArray) {
                                    CLArray cLArray7 = (CLArray) cLElement7;
                                    if (cLArray7.size() > 0) {
                                        String content5 = cLArray7.get(i5).content();
                                        int size2 = cLArray7.size();
                                        if (size2 == i9) {
                                            f9 = cLArray7.getFloat(1);
                                            f10 = Float.NaN;
                                        } else {
                                            if (size2 == i8) {
                                                f12 = cLArray7.getFloat(1);
                                                f10 = toPix(state, cLArray7.getFloat(2));
                                                f11 = f10;
                                            } else if (size2 != 4) {
                                                f9 = Float.NaN;
                                                f10 = Float.NaN;
                                            } else {
                                                f12 = cLArray7.getFloat(1);
                                                f11 = toPix(state, cLArray7.getFloat(i9));
                                                f10 = toPix(state, cLArray7.getFloat(3));
                                            }
                                            f9 = f12;
                                            flow.addFlowElement(content5, f9, f11, f10);
                                        }
                                        f11 = f10;
                                        flow.addFlowElement(content5, f9, f11, f10);
                                    }
                                } else {
                                    flow.add(cLElement7.content());
                                }
                                i11++;
                                i9 = 2;
                                i5 = 0;
                                i6 = 1;
                                i8 = 3;
                            }
                            i3 = i6;
                            i2 = i5;
                            i5 = i2;
                            i6 = i3;
                            f13 = f14;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + cLElement6.content() + "\"");
                    return;
                case 8:
                    flow.setMaxElementsWrap(cLObject.get(str8).getInt());
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 9:
                    flow.setHorizontalGap(cLObject.get(str8).getInt());
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 10:
                    if (cLObject.get(str8).content().equals("hFlow")) {
                        flow.setOrientation(i5);
                    } else {
                        flow.setOrientation(i6);
                    }
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 11:
                    flow.setVerticalGap(cLObject.get(str8).getInt());
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                case 12:
                    flow.setWrapMode(State.Wrap.getValueByString(cLObject.get(str8).content()));
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
                default:
                    applyAttribute(state, layoutVariables, state.constraints(str2), cLObject, str8);
                    i3 = i6;
                    i2 = i5;
                    i5 = i2;
                    i6 = i3;
                    f13 = f14;
            }
        }
    }

    static void parseGuideline(int i, State state, CLArray cLArray) {
        CLObject cLObject;
        String stringOrNull;
        CLElement cLElement = cLArray.get(1);
        if ((cLElement instanceof CLObject) && (stringOrNull = (cLObject = (CLObject) cLElement).getStringOrNull("id")) != null) {
            parseGuidelineParams(i, state, stringOrNull, cLObject);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0084. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0104. Please report as an issue. */
    static void parseGuidelineParams(int i, State state, String str, CLObject cLObject) {
        char c;
        float pix;
        char c2;
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        ConstraintReference constraints = state.constraints(str);
        if (i == 0) {
            state.horizontalGuideline(str);
        } else {
            state.verticalGuideline(str);
        }
        boolean z = !state.isRtl() || i == 0;
        GuidelineReference guidelineReference = (GuidelineReference) constraints.getFacade();
        int size = names.size();
        float f = 0.0f;
        boolean z2 = false;
        boolean z3 = true;
        int i2 = 0;
        while (i2 < size) {
            String str2 = names.get(i2);
            i2++;
            String str3 = str2;
            str3.getClass();
            switch (str3.hashCode()) {
                case -678927291:
                    if (str3.equals("percent")) {
                        c = 0;
                        break;
                    }
                    break;
                case 100571:
                    if (str3.equals("end")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3317767:
                    if (str3.equals("left")) {
                        c = 2;
                        break;
                    }
                    break;
                case 108511772:
                    if (str3.equals("right")) {
                        c = 3;
                        break;
                    }
                    break;
                case 109757538:
                    if (str3.equals("start")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            c = 65535;
            switch (c) {
                case 0:
                    CLArray arrayOrNull = cLObject.getArrayOrNull(str3);
                    if (arrayOrNull == null) {
                        f = cLObject.getFloat(str3);
                        z2 = true;
                        z3 = true;
                        break;
                    } else {
                        if (arrayOrNull.size() > 1) {
                            String string = arrayOrNull.getString(0);
                            float f2 = arrayOrNull.getFloat(1);
                            string.getClass();
                            switch (string.hashCode()) {
                                case 100571:
                                    if (string.equals("end")) {
                                        c2 = 0;
                                        break;
                                    }
                                    break;
                                case 3317767:
                                    if (string.equals("left")) {
                                        c2 = 1;
                                        break;
                                    }
                                    break;
                                case 108511772:
                                    if (string.equals("right")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                                case 109757538:
                                    if (string.equals("start")) {
                                        c2 = 3;
                                        break;
                                    }
                                    break;
                            }
                            c2 = 65535;
                            switch (c2) {
                                case 0:
                                    z3 = !z;
                                    f = f2;
                                    break;
                                case 1:
                                    f = f2;
                                    z2 = true;
                                    z3 = true;
                                    break;
                                case 2:
                                    f = f2;
                                    z3 = false;
                                    break;
                                case 3:
                                    z3 = z;
                                    f = f2;
                                    break;
                                default:
                                    f = f2;
                                    break;
                            }
                        }
                        z2 = true;
                        break;
                    }
                case 1:
                    pix = toPix(state, cLObject.getFloat(str3));
                    z3 = !z;
                    f = pix;
                    break;
                case 2:
                    f = toPix(state, cLObject.getFloat(str3));
                    z3 = true;
                    break;
                case 3:
                    f = toPix(state, cLObject.getFloat(str3));
                    z3 = false;
                    break;
                case 4:
                    pix = toPix(state, cLObject.getFloat(str3));
                    z3 = z;
                    f = pix;
                    break;
            }
        }
        if (z2) {
            if (z3) {
                guidelineReference.percent(f);
                return;
            } else {
                guidelineReference.percent(1.0f - f);
                return;
            }
        }
        if (z3) {
            guidelineReference.start(Float.valueOf(f));
        } else {
            guidelineReference.end(Float.valueOf(f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00af, code lost:
    
        if (r5.equals("top") == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void parseBarrier(State state, String str, CLObject cLObject) {
        boolean z;
        boolean isRtl = state.isRtl();
        BarrierReference barrier = state.barrier(str, State.Direction.END);
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str2 = names.get(i);
            i++;
            String str3 = str2;
            str3.getClass();
            char c = 2;
            switch (str3.hashCode()) {
                case -1081309778:
                    if (str3.equals("margin")) {
                        z = false;
                        break;
                    }
                    break;
                case -962590849:
                    if (str3.equals("direction")) {
                        z = true;
                        break;
                    }
                    break;
                case -567445985:
                    if (str3.equals("contains")) {
                        z = 2;
                        break;
                    }
                    break;
            }
            z = -1;
            switch (z) {
                case false:
                    float floatOrNaN = cLObject.getFloatOrNaN(str3);
                    if (Float.isNaN(floatOrNaN)) {
                        break;
                    } else {
                        barrier.margin(Float.valueOf(toPix(state, floatOrNaN)));
                        break;
                    }
                case true:
                    String string = cLObject.getString(str3);
                    string.getClass();
                    switch (string.hashCode()) {
                        case -1383228885:
                            if (string.equals("bottom")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 100571:
                            if (string.equals("end")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 115029:
                            break;
                        case 3317767:
                            if (string.equals("left")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 108511772:
                            if (string.equals("right")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 109757538:
                            if (string.equals("start")) {
                                c = 5;
                                break;
                            }
                            break;
                    }
                    c = 65535;
                    switch (c) {
                        case 0:
                            barrier.setBarrierDirection(State.Direction.BOTTOM);
                            break;
                        case 1:
                            if (!isRtl) {
                                barrier.setBarrierDirection(State.Direction.RIGHT);
                                break;
                            } else {
                                barrier.setBarrierDirection(State.Direction.LEFT);
                                break;
                            }
                        case 2:
                            barrier.setBarrierDirection(State.Direction.TOP);
                            break;
                        case 3:
                            barrier.setBarrierDirection(State.Direction.LEFT);
                            break;
                        case 4:
                            barrier.setBarrierDirection(State.Direction.RIGHT);
                            break;
                        case 5:
                            if (!isRtl) {
                                barrier.setBarrierDirection(State.Direction.LEFT);
                                break;
                            } else {
                                barrier.setBarrierDirection(State.Direction.RIGHT);
                                break;
                            }
                    }
                case true:
                    CLArray arrayOrNull = cLObject.getArrayOrNull(str3);
                    if (arrayOrNull != null) {
                        for (int i2 = 0; i2 < arrayOrNull.size(); i2++) {
                            barrier.add(state.constraints(arrayOrNull.get(i2).content()));
                        }
                        break;
                    } else {
                        break;
                    }
            }
        }
    }

    static void parseWidget(State state, LayoutVariables layoutVariables, String str, CLObject cLObject) {
        parseWidget(state, layoutVariables, state.constraints(str), cLObject);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0168, code lost:
    
        if (r8.equals("visible") == false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void applyAttribute(State state, LayoutVariables layoutVariables, ConstraintReference constraintReference, CLObject cLObject, String str) {
        char c;
        ConstraintReference constraints;
        str.getClass();
        char c2 = 2;
        switch (str.hashCode()) {
            case -1448775240:
                if (str.equals("centerVertically")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1068318794:
                if (str.equals("motion")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -247669061:
                if (str.equals("hRtlBias")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -61505906:
                if (str.equals("vWeight")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 98116417:
                if (str.equals("hBias")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 111045711:
                if (str.equals("vBias")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 398344448:
                if (str.equals("hWeight")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1404070310:
                if (str.equals("centerHorizontally")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                String string = cLObject.getString(str);
                boolean equals = string.equals("parent");
                Object obj = string;
                if (equals) {
                    obj = State.PARENT;
                }
                ConstraintReference constraints2 = state.constraints(obj);
                constraintReference.topToTop(constraints2);
                constraintReference.bottomToBottom(constraints2);
                return;
            case 1:
                String string2 = cLObject.getString(str);
                if (string2.equals("parent")) {
                    constraints = state.constraints(State.PARENT);
                } else {
                    constraints = state.constraints(string2);
                }
                constraintReference.startToStart(constraints);
                constraintReference.endToEnd(constraints);
                constraintReference.topToTop(constraints);
                constraintReference.bottomToBottom(constraints);
                return;
            case 2:
                parseCustomProperties(cLObject, constraintReference, str);
                return;
            case 3:
                constraintReference.rotationX(layoutVariables.get(cLObject.get(str)));
                return;
            case 4:
                constraintReference.rotationY(layoutVariables.get(cLObject.get(str)));
                return;
            case 5:
                constraintReference.rotationZ(layoutVariables.get(cLObject.get(str)));
                return;
            case 6:
                constraintReference.translationX(toPix(state, layoutVariables.get(cLObject.get(str))));
                return;
            case 7:
                constraintReference.translationY(toPix(state, layoutVariables.get(cLObject.get(str))));
                return;
            case '\b':
                constraintReference.translationZ(toPix(state, layoutVariables.get(cLObject.get(str))));
                return;
            case '\t':
                constraintReference.setHeight(parseDimension(cLObject, str, state, state.getDpToPixel()));
                return;
            case '\n':
                parseMotionProperties(cLObject.get(str), constraintReference);
                return;
            case 11:
                constraintReference.pivotX(layoutVariables.get(cLObject.get(str)));
                return;
            case '\f':
                constraintReference.pivotY(layoutVariables.get(cLObject.get(str)));
                return;
            case '\r':
                constraintReference.scaleX(layoutVariables.get(cLObject.get(str)));
                return;
            case 14:
                constraintReference.scaleY(layoutVariables.get(cLObject.get(str)));
                return;
            case 15:
                float f = layoutVariables.get(cLObject.get(str));
                if (state.isRtl()) {
                    f = 1.0f - f;
                }
                constraintReference.horizontalBias(f);
                return;
            case 16:
                constraintReference.setVerticalChainWeight(layoutVariables.get(cLObject.get(str)));
                return;
            case 17:
                constraintReference.alpha(layoutVariables.get(cLObject.get(str)));
                return;
            case 18:
                constraintReference.horizontalBias(layoutVariables.get(cLObject.get(str)));
                return;
            case 19:
                constraintReference.verticalBias(layoutVariables.get(cLObject.get(str)));
                return;
            case 20:
                constraintReference.setWidth(parseDimension(cLObject, str, state, state.getDpToPixel()));
                return;
            case 21:
                constraintReference.setHorizontalChainWeight(layoutVariables.get(cLObject.get(str)));
                return;
            case 22:
                String string3 = cLObject.getString(str);
                boolean equals2 = string3.equals("parent");
                Object obj2 = string3;
                if (equals2) {
                    obj2 = State.PARENT;
                }
                ConstraintReference constraints3 = state.constraints(obj2);
                constraintReference.startToStart(constraints3);
                constraintReference.endToEnd(constraints3);
                return;
            case 23:
                String string4 = cLObject.getString(str);
                string4.getClass();
                switch (string4.hashCode()) {
                    case -1901805651:
                        if (string4.equals("invisible")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3178655:
                        if (string4.equals("gone")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 466743410:
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        constraintReference.visibility(4);
                        constraintReference.alpha(0.0f);
                        return;
                    case 1:
                        constraintReference.visibility(8);
                        return;
                    case 2:
                        constraintReference.visibility(0);
                        return;
                    default:
                        return;
                }
            default:
                parseConstraint(state, layoutVariables, cLObject, constraintReference, str);
                return;
        }
    }

    static void parseWidget(State state, LayoutVariables layoutVariables, ConstraintReference constraintReference, CLObject cLObject) {
        if (constraintReference.getWidth() == null) {
            constraintReference.setWidth(Dimension.createWrap());
        }
        if (constraintReference.getHeight() == null) {
            constraintReference.setHeight(Dimension.createWrap());
        }
        ArrayList<String> names = cLObject.names();
        if (names == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            applyAttribute(state, layoutVariables, constraintReference, cLObject, str);
        }
    }

    static void parseCustomProperties(CLObject cLObject, ConstraintReference constraintReference, String str) {
        ArrayList<String> names;
        CLObject objectOrNull = cLObject.getObjectOrNull(str);
        if (objectOrNull == null || (names = objectOrNull.names()) == null) {
            return;
        }
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str2 = names.get(i);
            i++;
            String str3 = str2;
            CLElement cLElement = objectOrNull.get(str3);
            if (cLElement instanceof CLNumber) {
                constraintReference.addCustomFloat(str3, cLElement.getFloat());
            } else if (cLElement instanceof CLString) {
                long parseColorString = parseColorString(cLElement.content());
                if (parseColorString != -1) {
                    constraintReference.addCustomColor(str3, (int) parseColorString);
                }
            }
        }
    }

    private static int indexOf(String str, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals(str)) {
                return i;
            }
        }
        return -1;
    }

    private static void parseMotionProperties(CLElement cLElement, ConstraintReference constraintReference) {
        char c;
        if (cLElement instanceof CLObject) {
            CLObject cLObject = (CLObject) cLElement;
            TypedBundle typedBundle = new TypedBundle();
            ArrayList<String> names = cLObject.names();
            if (names == null) {
                return;
            }
            int size = names.size();
            int i = 0;
            while (i < size) {
                String str = names.get(i);
                i++;
                String str2 = str;
                str2.getClass();
                switch (str2.hashCode()) {
                    case -1897525331:
                        if (str2.equals("stagger")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1310311125:
                        if (str2.equals("easing")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1285003983:
                        if (str2.equals("quantize")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -791482387:
                        if (str2.equals("pathArc")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -236944793:
                        if (str2.equals("relativeTo")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                c = 65535;
                switch (c) {
                    case 0:
                        typedBundle.add(600, cLObject.getFloat(str2));
                        break;
                    case 1:
                        typedBundle.add(603, cLObject.getString(str2));
                        break;
                    case 2:
                        CLElement cLElement2 = cLObject.get(str2);
                        if (cLElement2 instanceof CLArray) {
                            CLArray cLArray = (CLArray) cLElement2;
                            int size2 = cLArray.size();
                            if (size2 <= 0) {
                                break;
                            } else {
                                typedBundle.add(610, cLArray.getInt(0));
                                if (size2 <= 1) {
                                    break;
                                } else {
                                    typedBundle.add(611, cLArray.getString(1));
                                    if (size2 <= 2) {
                                        break;
                                    } else {
                                        typedBundle.add(602, cLArray.getFloat(2));
                                        break;
                                    }
                                }
                            }
                        } else {
                            typedBundle.add(610, cLObject.getInt(str2));
                            break;
                        }
                    case 3:
                        String string = cLObject.getString(str2);
                        int indexOf = indexOf(string, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                        if (indexOf == -1) {
                            System.err.println(cLObject.getLine() + " pathArc = '" + string + "'");
                            break;
                        } else {
                            typedBundle.add(607, indexOf);
                            break;
                        }
                    case 4:
                        typedBundle.add(605, cLObject.getString(str2));
                        break;
                }
            }
            constraintReference.mMotionProperties = typedBundle;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x00d0. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    static void parseConstraint(State state, LayoutVariables layoutVariables, CLObject cLObject, ConstraintReference constraintReference, String str) {
        ConstraintReference constraints;
        char c;
        ConstraintReference constraints2;
        char c2;
        boolean z;
        char c3;
        char c4;
        char c5;
        boolean z2;
        char c6;
        boolean z3;
        ?? r16;
        boolean z4;
        boolean isRtl = state.isRtl();
        boolean z5 = !isRtl;
        CLArray arrayOrNull = cLObject.getArrayOrNull(str);
        if (arrayOrNull != null && arrayOrNull.size() > 1) {
            String string = arrayOrNull.getString(0);
            String stringOrNull = arrayOrNull.getStringOrNull(1);
            float pix = arrayOrNull.size() > 2 ? toPix(state, layoutVariables.get(arrayOrNull.getOrNull(2))) : 0.0f;
            float pix2 = arrayOrNull.size() > 3 ? toPix(state, layoutVariables.get(arrayOrNull.getOrNull(3))) : 0.0f;
            if (string.equals("parent")) {
                constraints2 = state.constraints(State.PARENT);
            } else {
                constraints2 = state.constraints(string);
            }
            str.getClass();
            float f = pix;
            switch (str.hashCode()) {
                case -1720785339:
                    if (str.equals("baseline")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1498085729:
                    if (str.equals("circular")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1383228885:
                    if (str.equals("bottom")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (str.equals("end")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 115029:
                    if (str.equals("top")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    z = true;
                    c3 = 2;
                    stringOrNull.getClass();
                    switch (stringOrNull.hashCode()) {
                        case -1720785339:
                            if (stringOrNull.equals("baseline")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1383228885:
                            if (stringOrNull.equals("bottom")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 115029:
                            if (stringOrNull.equals("top")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            state.baselineNeededFor(constraintReference.getKey());
                            state.baselineNeededFor(constraints2.getKey());
                            constraintReference.baselineToBaseline(constraints2);
                            break;
                        case 1:
                            state.baselineNeededFor(constraintReference.getKey());
                            constraintReference.baselineToBottom(constraints2);
                            break;
                        case 2:
                            state.baselineNeededFor(constraintReference.getKey());
                            constraintReference.baselineToTop(constraints2);
                            break;
                    }
                    z2 = z;
                    z3 = false;
                    break;
                case 1:
                    z = true;
                    c3 = 2;
                    constraintReference.circularConstraint(constraints2, layoutVariables.get(arrayOrNull.get(1)), arrayOrNull.size() > 2 ? toPix(state, layoutVariables.get(arrayOrNull.getOrNull(2))) : 0.0f);
                    z2 = z;
                    z3 = false;
                    break;
                case 2:
                    stringOrNull.getClass();
                    switch (stringOrNull.hashCode()) {
                        case -1720785339:
                            if (stringOrNull.equals("baseline")) {
                                c5 = 0;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case -1383228885:
                            if (stringOrNull.equals("bottom")) {
                                c5 = 1;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 115029:
                            if (stringOrNull.equals("top")) {
                                c5 = 2;
                                break;
                            }
                            c5 = 65535;
                            break;
                        default:
                            c5 = 65535;
                            break;
                    }
                    switch (c5) {
                        case 0:
                            state.baselineNeededFor(constraints2.getKey());
                            constraintReference.bottomToBaseline(constraints2);
                            break;
                        case 1:
                            constraintReference.bottomToBottom(constraints2);
                            break;
                        case 2:
                            constraintReference.bottomToTop(constraints2);
                            break;
                    }
                    z = true;
                    c3 = 2;
                    z2 = z;
                    z3 = false;
                    break;
                case 3:
                    z2 = isRtl;
                    z = true;
                    c3 = 2;
                    z3 = true;
                    break;
                case 4:
                    stringOrNull.getClass();
                    switch (stringOrNull.hashCode()) {
                        case -1720785339:
                            if (stringOrNull.equals("baseline")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1383228885:
                            if (stringOrNull.equals("bottom")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 115029:
                            if (stringOrNull.equals("top")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            state.baselineNeededFor(constraints2.getKey());
                            constraintReference.topToBaseline(constraints2);
                            break;
                        case 1:
                            constraintReference.topToBottom(constraints2);
                            break;
                        case 2:
                            constraintReference.topToTop(constraints2);
                            break;
                    }
                    z = true;
                    c3 = 2;
                    z2 = z;
                    z3 = false;
                    break;
                case 5:
                    z2 = true;
                    z = true;
                    c3 = 2;
                    z3 = true;
                    break;
                case 6:
                    z2 = false;
                    z = true;
                    c3 = 2;
                    z3 = true;
                    break;
                case 7:
                    z2 = z5;
                    z = true;
                    c3 = 2;
                    z3 = true;
                    break;
                default:
                    z = true;
                    c3 = 2;
                    z2 = z;
                    z3 = false;
                    break;
            }
            if (z3) {
                stringOrNull.getClass();
                switch (stringOrNull.hashCode()) {
                    case 100571:
                        if (stringOrNull.equals("end")) {
                            r16 = 0;
                            break;
                        }
                        r16 = -1;
                        break;
                    case 3317767:
                        if (stringOrNull.equals("left")) {
                            r16 = z;
                            break;
                        }
                        r16 = -1;
                        break;
                    case 108511772:
                        if (stringOrNull.equals("right")) {
                            r16 = c3;
                            break;
                        }
                        r16 = -1;
                        break;
                    case 109757538:
                        if (stringOrNull.equals("start")) {
                            r16 = 3;
                            break;
                        }
                        r16 = -1;
                        break;
                    default:
                        r16 = -1;
                        break;
                }
                switch (r16) {
                    case 0:
                        z4 = isRtl;
                        break;
                    case 1:
                    default:
                        z4 = z;
                        break;
                    case 2:
                        z4 = false;
                        break;
                    case 3:
                        z4 = z5;
                        break;
                }
                if (z2) {
                    if (z4) {
                        constraintReference.leftToLeft(constraints2);
                    } else {
                        constraintReference.leftToRight(constraints2);
                    }
                } else if (z4) {
                    constraintReference.rightToLeft(constraints2);
                } else {
                    constraintReference.rightToRight(constraints2);
                }
            }
            constraintReference.margin(Float.valueOf(f)).marginGone(Float.valueOf(pix2));
            return;
        }
        String stringOrNull2 = cLObject.getStringOrNull(str);
        if (stringOrNull2 != null) {
            if (stringOrNull2.equals("parent")) {
                constraints = state.constraints(State.PARENT);
            } else {
                constraints = state.constraints(stringOrNull2);
            }
            str.getClass();
            switch (str.hashCode()) {
                case -1720785339:
                    if (str.equals("baseline")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1383228885:
                    if (str.equals("bottom")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 100571:
                    if (str.equals("end")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 115029:
                    if (str.equals("top")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    state.baselineNeededFor(constraintReference.getKey());
                    state.baselineNeededFor(constraints.getKey());
                    constraintReference.baselineToBaseline(constraints);
                    return;
                case 1:
                    constraintReference.bottomToBottom(constraints);
                    return;
                case 2:
                    if (!isRtl) {
                        constraintReference.rightToRight(constraints);
                        return;
                    } else {
                        constraintReference.leftToLeft(constraints);
                        return;
                    }
                case 3:
                    constraintReference.topToTop(constraints);
                    return;
                case 4:
                    if (!isRtl) {
                        constraintReference.leftToLeft(constraints);
                        return;
                    } else {
                        constraintReference.rightToRight(constraints);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    static Dimension parseDimensionMode(String str) {
        Dimension createFixed = Dimension.createFixed(0);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1460244870:
                if (str.equals("preferWrap")) {
                    c = 0;
                    break;
                }
                break;
            case -995424086:
                if (str.equals("parent")) {
                    c = 1;
                    break;
                }
                break;
            case -895684237:
                if (str.equals("spread")) {
                    c = 2;
                    break;
                }
                break;
            case 3657802:
                if (str.equals("wrap")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return Dimension.createSuggested(Dimension.WRAP_DIMENSION);
            case 1:
                return Dimension.createParent();
            case 2:
                return Dimension.createSuggested(Dimension.SPREAD_DIMENSION);
            case 3:
                return Dimension.createWrap();
            default:
                if (str.endsWith("%")) {
                    return Dimension.createPercent(0, Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f).suggested(0);
                }
                return str.contains(":") ? Dimension.createRatio(str).suggested(Dimension.SPREAD_DIMENSION) : createFixed;
        }
    }

    static Dimension parseDimension(CLObject cLObject, String str, State state, CorePixelDp corePixelDp) {
        CLElement cLElement = cLObject.get(str);
        Dimension createFixed = Dimension.createFixed(0);
        if (cLElement instanceof CLString) {
            return parseDimensionMode(cLElement.content());
        }
        if (cLElement instanceof CLNumber) {
            return Dimension.createFixed(state.convertDimension(Float.valueOf(corePixelDp.toPixels(cLObject.getFloat(str)))));
        }
        if (cLElement instanceof CLObject) {
            CLObject cLObject2 = (CLObject) cLElement;
            String stringOrNull = cLObject2.getStringOrNull("value");
            if (stringOrNull != null) {
                createFixed = parseDimensionMode(stringOrNull);
            }
            CLElement orNull = cLObject2.getOrNull("min");
            if (orNull != null) {
                if (orNull instanceof CLNumber) {
                    createFixed.min(state.convertDimension(Float.valueOf(corePixelDp.toPixels(((CLNumber) orNull).getFloat()))));
                } else if (orNull instanceof CLString) {
                    createFixed.min(Dimension.WRAP_DIMENSION);
                }
            }
            CLElement orNull2 = cLObject2.getOrNull("max");
            if (orNull2 != null) {
                if (orNull2 instanceof CLNumber) {
                    createFixed.max(state.convertDimension(Float.valueOf(corePixelDp.toPixels(((CLNumber) orNull2).getFloat()))));
                    return createFixed;
                }
                if (orNull2 instanceof CLString) {
                    createFixed.max(Dimension.WRAP_DIMENSION);
                }
            }
        }
        return createFixed;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long parseColorString(String str) {
        if (!str.startsWith("#")) {
            return -1L;
        }
        String substring = str.substring(1);
        if (substring.length() == 6) {
            substring = "FF" + substring;
        }
        return Long.parseLong(substring, 16);
    }

    static String lookForType(CLObject cLObject) {
        ArrayList<String> names = cLObject.names();
        int size = names.size();
        int i = 0;
        while (i < size) {
            String str = names.get(i);
            i++;
            if (str.equals("type")) {
                return cLObject.getString("type");
            }
        }
        return null;
    }
}

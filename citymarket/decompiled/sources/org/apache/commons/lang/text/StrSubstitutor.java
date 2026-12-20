package org.apache.commons.lang.text;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes3.dex */
public class StrSubstitutor {
    public static final char DEFAULT_ESCAPE = '$';
    public static final StrMatcher DEFAULT_PREFIX = StrMatcher.stringMatcher("${");
    public static final StrMatcher DEFAULT_SUFFIX = StrMatcher.stringMatcher("}");
    private boolean enableSubstitutionInVariables;
    private char escapeChar;
    private StrMatcher prefixMatcher;
    private StrMatcher suffixMatcher;
    private StrLookup variableResolver;

    public StrSubstitutor() {
        this((StrLookup) null, DEFAULT_PREFIX, DEFAULT_SUFFIX, '$');
    }

    private void checkCyclicSubstitution(String str, List list) {
        if (list.contains(str)) {
            StrBuilder strBuilder = new StrBuilder(256);
            strBuilder.append("Infinite loop in property interpolation of ");
            strBuilder.append(list.remove(0));
            strBuilder.append(": ");
            strBuilder.appendWithSeparators(list, "->");
            throw new IllegalStateException(strBuilder.toString());
        }
    }

    public static String replaceSystemProperties(Object obj) {
        return new StrSubstitutor(StrLookup.systemPropertiesLookup()).replace(obj);
    }

    private int substitute(StrBuilder strBuilder, int i10, int i11, List list) {
        StrMatcher strMatcher;
        StrMatcher strMatcher2;
        int isMatch;
        StrMatcher variablePrefixMatcher = getVariablePrefixMatcher();
        StrMatcher variableSuffixMatcher = getVariableSuffixMatcher();
        char escapeChar = getEscapeChar();
        boolean z10 = list == null;
        int i12 = i10;
        int i13 = i10 + i11;
        int i14 = 0;
        int i15 = 0;
        char[] cArr = strBuilder.buffer;
        List list2 = list;
        while (i12 < i13) {
            int isMatch2 = variablePrefixMatcher.isMatch(cArr, i12, i10, i13);
            if (isMatch2 != 0) {
                if (i12 > i10) {
                    int i16 = i12 - 1;
                    if (cArr[i16] == escapeChar) {
                        strBuilder.deleteCharAt(i16);
                        i14--;
                        i13--;
                        strMatcher = variablePrefixMatcher;
                        strMatcher2 = variableSuffixMatcher;
                        cArr = strBuilder.buffer;
                        i15 = 1;
                    }
                }
                int i17 = i12 + isMatch2;
                int i18 = i17;
                int i19 = 0;
                while (true) {
                    if (i18 >= i13) {
                        strMatcher = variablePrefixMatcher;
                        strMatcher2 = variableSuffixMatcher;
                        i12 = i18;
                        break;
                    }
                    if (!isEnableSubstitutionInVariables() || (isMatch = variablePrefixMatcher.isMatch(cArr, i18, i10, i13)) == 0) {
                        int isMatch3 = variableSuffixMatcher.isMatch(cArr, i18, i10, i13);
                        if (isMatch3 == 0) {
                            i18++;
                        } else {
                            strMatcher = variablePrefixMatcher;
                            if (i19 == 0) {
                                strMatcher2 = variableSuffixMatcher;
                                String str = new String(cArr, i17, (i18 - i12) - isMatch2);
                                if (isEnableSubstitutionInVariables()) {
                                    StrBuilder strBuilder2 = new StrBuilder(str);
                                    substitute(strBuilder2, 0, strBuilder2.length());
                                    str = strBuilder2.toString();
                                }
                                int i20 = i18 + isMatch3;
                                if (list2 == null) {
                                    list2 = new ArrayList();
                                    list2.add(new String(cArr, i10, i11));
                                }
                                checkCyclicSubstitution(str, list2);
                                list2.add(str);
                                String resolveVariable = resolveVariable(str, strBuilder, i12, i20);
                                if (resolveVariable != null) {
                                    int length = resolveVariable.length();
                                    strBuilder.replace(i12, i20, resolveVariable);
                                    int substitute = substitute(strBuilder, i12, length, list2) + (length - (i20 - i12));
                                    i13 += substitute;
                                    i14 += substitute;
                                    cArr = strBuilder.buffer;
                                    i12 = i20 + substitute;
                                    i15 = 1;
                                } else {
                                    i12 = i20;
                                }
                                list2.remove(list2.size() - 1);
                            } else {
                                i19--;
                                i18 += isMatch3;
                                variablePrefixMatcher = strMatcher;
                                variableSuffixMatcher = variableSuffixMatcher;
                            }
                        }
                    } else {
                        i19++;
                        i18 += isMatch;
                    }
                }
            } else {
                i12++;
                strMatcher = variablePrefixMatcher;
                strMatcher2 = variableSuffixMatcher;
            }
            variablePrefixMatcher = strMatcher;
            variableSuffixMatcher = strMatcher2;
        }
        return z10 ? i15 : i14;
    }

    public char getEscapeChar() {
        return this.escapeChar;
    }

    public StrMatcher getVariablePrefixMatcher() {
        return this.prefixMatcher;
    }

    public StrLookup getVariableResolver() {
        return this.variableResolver;
    }

    public StrMatcher getVariableSuffixMatcher() {
        return this.suffixMatcher;
    }

    public boolean isEnableSubstitutionInVariables() {
        return this.enableSubstitutionInVariables;
    }

    public String replace(Object obj) {
        if (obj == null) {
            return null;
        }
        StrBuilder append = new StrBuilder().append(obj);
        substitute(append, 0, append.length());
        return append.toString();
    }

    public boolean replaceIn(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return false;
        }
        return replaceIn(stringBuffer, 0, stringBuffer.length());
    }

    protected String resolveVariable(String str, StrBuilder strBuilder, int i10, int i11) {
        StrLookup variableResolver = getVariableResolver();
        if (variableResolver == null) {
            return null;
        }
        return variableResolver.lookup(str);
    }

    public void setEnableSubstitutionInVariables(boolean z10) {
        this.enableSubstitutionInVariables = z10;
    }

    public void setEscapeChar(char c10) {
        this.escapeChar = c10;
    }

    public StrSubstitutor setVariablePrefix(char c10) {
        return setVariablePrefixMatcher(StrMatcher.charMatcher(c10));
    }

    public StrSubstitutor setVariablePrefixMatcher(StrMatcher strMatcher) {
        if (strMatcher == null) {
            throw new IllegalArgumentException("Variable prefix matcher must not be null!");
        }
        this.prefixMatcher = strMatcher;
        return this;
    }

    public void setVariableResolver(StrLookup strLookup) {
        this.variableResolver = strLookup;
    }

    public StrSubstitutor setVariableSuffix(char c10) {
        return setVariableSuffixMatcher(StrMatcher.charMatcher(c10));
    }

    public StrSubstitutor setVariableSuffixMatcher(StrMatcher strMatcher) {
        if (strMatcher == null) {
            throw new IllegalArgumentException("Variable suffix matcher must not be null!");
        }
        this.suffixMatcher = strMatcher;
        return this;
    }

    public StrSubstitutor(Map map) {
        this(StrLookup.mapLookup(map), DEFAULT_PREFIX, DEFAULT_SUFFIX, '$');
    }

    public static String replace(Object obj, Map map) {
        return new StrSubstitutor(map).replace(obj);
    }

    public boolean replaceIn(StringBuffer stringBuffer, int i10, int i11) {
        if (stringBuffer == null) {
            return false;
        }
        StrBuilder append = new StrBuilder(i11).append(stringBuffer, i10, i11);
        if (!substitute(append, 0, i11)) {
            return false;
        }
        stringBuffer.replace(i10, i11 + i10, append.toString());
        return true;
    }

    public StrSubstitutor setVariablePrefix(String str) {
        if (str != null) {
            return setVariablePrefixMatcher(StrMatcher.stringMatcher(str));
        }
        throw new IllegalArgumentException("Variable prefix must not be null!");
    }

    public StrSubstitutor setVariableSuffix(String str) {
        if (str != null) {
            return setVariableSuffixMatcher(StrMatcher.stringMatcher(str));
        }
        throw new IllegalArgumentException("Variable suffix must not be null!");
    }

    protected boolean substitute(StrBuilder strBuilder, int i10, int i11) {
        return substitute(strBuilder, i10, i11, null) > 0;
    }

    public StrSubstitutor(Map map, String str, String str2) {
        this(StrLookup.mapLookup(map), str, str2, '$');
    }

    public static String replace(Object obj, Map map, String str, String str2) {
        return new StrSubstitutor(map, str, str2).replace(obj);
    }

    public boolean replaceIn(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return false;
        }
        return substitute(strBuilder, 0, strBuilder.length());
    }

    public StrSubstitutor(Map map, String str, String str2, char c10) {
        this(StrLookup.mapLookup(map), str, str2, c10);
    }

    public static String replace(Object obj, Properties properties) {
        if (properties == null) {
            return obj.toString();
        }
        HashMap hashMap = new HashMap();
        Enumeration<?> propertyNames = properties.propertyNames();
        while (propertyNames.hasMoreElements()) {
            String str = (String) propertyNames.nextElement();
            hashMap.put(str, properties.getProperty(str));
        }
        return replace(obj, hashMap);
    }

    public boolean replaceIn(StrBuilder strBuilder, int i10, int i11) {
        if (strBuilder == null) {
            return false;
        }
        return substitute(strBuilder, i10, i11);
    }

    public StrSubstitutor(StrLookup strLookup) {
        this(strLookup, DEFAULT_PREFIX, DEFAULT_SUFFIX, '$');
    }

    public String replace(String str) {
        if (str == null) {
            return null;
        }
        StrBuilder strBuilder = new StrBuilder(str);
        return !substitute(strBuilder, 0, str.length()) ? str : strBuilder.toString();
    }

    public StrSubstitutor(StrLookup strLookup, String str, String str2, char c10) {
        setVariableResolver(strLookup);
        setVariablePrefix(str);
        setVariableSuffix(str2);
        setEscapeChar(c10);
    }

    public String replace(String str, int i10, int i11) {
        if (str == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(i11).append(str, i10, i11);
        return !substitute(append, 0, i11) ? str.substring(i10, i11 + i10) : append.toString();
    }

    public StrSubstitutor(StrLookup strLookup, StrMatcher strMatcher, StrMatcher strMatcher2, char c10) {
        setVariableResolver(strLookup);
        setVariablePrefixMatcher(strMatcher);
        setVariableSuffixMatcher(strMatcher2);
        setEscapeChar(c10);
    }

    public String replace(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(stringBuffer.length()).append(stringBuffer);
        substitute(append, 0, append.length());
        return append.toString();
    }

    public String replace(StringBuffer stringBuffer, int i10, int i11) {
        if (stringBuffer == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(i11).append(stringBuffer, i10, i11);
        substitute(append, 0, i11);
        return append.toString();
    }

    public String replace(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(strBuilder.length()).append(strBuilder);
        substitute(append, 0, append.length());
        return append.toString();
    }

    public String replace(StrBuilder strBuilder, int i10, int i11) {
        if (strBuilder == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(i11).append(strBuilder, i10, i11);
        substitute(append, 0, i11);
        return append.toString();
    }

    public String replace(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(cArr.length).append(cArr);
        substitute(append, 0, cArr.length);
        return append.toString();
    }

    public String replace(char[] cArr, int i10, int i11) {
        if (cArr == null) {
            return null;
        }
        StrBuilder append = new StrBuilder(i11).append(cArr, i10, i11);
        substitute(append, 0, i11);
        return append.toString();
    }
}

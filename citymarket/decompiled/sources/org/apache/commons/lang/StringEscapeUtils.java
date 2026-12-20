package org.apache.commons.lang;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;
import org.apache.commons.lang.exception.NestableRuntimeException;
import org.apache.commons.lang.text.StrBuilder;

/* loaded from: classes3.dex */
public class StringEscapeUtils {
    private static final char CSV_QUOTE = '\"';
    private static final String CSV_QUOTE_STR = String.valueOf('\"');
    private static final char CSV_DELIMITER = ',';
    private static final char[] CSV_SEARCH_CHARS = {CSV_DELIMITER, '\"', CharUtils.CR, '\n'};

    public static String escapeCsv(String str) {
        if (StringUtils.containsNone(str, CSV_SEARCH_CHARS)) {
            return str;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            escapeCsv(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String escapeHtml(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter((int) (str.length() * 1.5d));
            escapeHtml(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String escapeJava(String str) {
        return escapeJavaStyleString(str, false, false);
    }

    public static String escapeJavaScript(String str) {
        return escapeJavaStyleString(str, true, true);
    }

    private static String escapeJavaStyleString(String str, boolean z10, boolean z11) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            escapeJavaStyleString(stringWriter, str, z10, z11);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String escapeSql(String str) {
        if (str == null) {
            return null;
        }
        return StringUtils.replace(str, "'", "''");
    }

    public static String escapeXml(String str) {
        if (str == null) {
            return null;
        }
        return Entities.XML.escape(str);
    }

    private static String hex(char c10) {
        return Integer.toHexString(c10).toUpperCase(Locale.ENGLISH);
    }

    public static String unescapeCsv(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            unescapeCsv(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String unescapeHtml(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter((int) (str.length() * 1.5d));
            unescapeHtml(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String unescapeJava(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length());
            unescapeJava(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new UnhandledException(e10);
        }
    }

    public static String unescapeJavaScript(String str) {
        return unescapeJava(str);
    }

    public static String unescapeXml(String str) {
        if (str == null) {
            return null;
        }
        return Entities.XML.unescape(str);
    }

    public static void escapeCsv(Writer writer, String str) {
        if (StringUtils.containsNone(str, CSV_SEARCH_CHARS)) {
            if (str != null) {
                writer.write(str);
                return;
            }
            return;
        }
        writer.write(34);
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\"') {
                writer.write(34);
            }
            writer.write(charAt);
        }
        writer.write(34);
    }

    public static void escapeHtml(Writer writer, String str) {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null.");
        }
        if (str == null) {
            return;
        }
        Entities.HTML40.escape(writer, str);
    }

    public static void escapeJava(Writer writer, String str) {
        escapeJavaStyleString(writer, str, false, false);
    }

    public static void escapeJavaScript(Writer writer, String str) {
        escapeJavaStyleString(writer, str, true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        if (r9 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009f, code lost:
    
        if (r8 != false) goto L43;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x004c. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void escapeJavaStyleString(Writer writer, String str, boolean z10, boolean z11) {
        String str2;
        StringBuffer stringBuffer;
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (str == null) {
            return;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt > 4095) {
                stringBuffer = new StringBuffer();
                str2 = "\\u";
            } else if (charAt > 255) {
                stringBuffer = new StringBuffer();
                str2 = "\\u0";
            } else {
                str2 = "\\u00";
                if (charAt > 127) {
                    stringBuffer = new StringBuffer();
                } else {
                    if (charAt < ' ') {
                        switch (charAt) {
                            case '\b':
                                writer.write(92);
                                charAt = 'b';
                                break;
                            case '\t':
                                writer.write(92);
                                charAt = 't';
                                break;
                            case '\n':
                                writer.write(92);
                                charAt = 'n';
                                break;
                            case 11:
                            default:
                                if (charAt > 15) {
                                    stringBuffer = new StringBuffer();
                                    break;
                                } else {
                                    stringBuffer = new StringBuffer();
                                    str2 = "\\u000";
                                    break;
                                }
                            case '\f':
                                writer.write(92);
                                charAt = 'f';
                                break;
                            case '\r':
                                writer.write(92);
                                charAt = 'r';
                                break;
                        }
                    } else {
                        int i11 = 34;
                        if (charAt != '\"') {
                            i11 = 39;
                            if (charAt != '\'') {
                                i11 = 47;
                                if (charAt != '/') {
                                    if (charAt == '\\') {
                                        writer.write(92);
                                        writer.write(92);
                                    }
                                }
                            }
                        }
                        writer.write(92);
                        writer.write(i11);
                    }
                    writer.write(charAt);
                }
            }
            stringBuffer.append(str2);
            stringBuffer.append(hex(charAt));
            writer.write(stringBuffer.toString());
        }
    }

    public static void escapeXml(Writer writer, String str) {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null.");
        }
        if (str == null) {
            return;
        }
        Entities.XML.escape(writer, str);
    }

    public static void unescapeCsv(Writer writer, String str) {
        if (str == null) {
            return;
        }
        if (str.length() < 2) {
            writer.write(str);
            return;
        }
        if (str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') {
            writer.write(str);
            return;
        }
        String substring = str.substring(1, str.length() - 1);
        if (StringUtils.containsAny(substring, CSV_SEARCH_CHARS)) {
            StringBuffer stringBuffer = new StringBuffer();
            String str2 = CSV_QUOTE_STR;
            stringBuffer.append(str2);
            stringBuffer.append(str2);
            str = StringUtils.replace(substring, stringBuffer.toString(), str2);
        }
        writer.write(str);
    }

    public static void unescapeHtml(Writer writer, String str) {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null.");
        }
        if (str == null) {
            return;
        }
        Entities.HTML40.unescape(writer, str);
    }

    public static void unescapeJava(Writer writer, String str) {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (str == null) {
            return;
        }
        int length = str.length();
        StrBuilder strBuilder = new StrBuilder(4);
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (z11) {
                strBuilder.append(charAt);
                if (strBuilder.length() == 4) {
                    try {
                        writer.write((char) Integer.parseInt(strBuilder.toString(), 16));
                        strBuilder.setLength(0);
                        z10 = false;
                        z11 = false;
                    } catch (NumberFormatException e10) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Unable to parse unicode value: ");
                        stringBuffer.append(strBuilder);
                        throw new NestableRuntimeException(stringBuffer.toString(), e10);
                    }
                } else {
                    continue;
                }
            } else if (z10) {
                int i11 = 34;
                if (charAt != '\"') {
                    i11 = 39;
                    if (charAt != '\'') {
                        if (charAt == '\\') {
                            writer.write(92);
                        } else if (charAt == 'b') {
                            i11 = 8;
                        } else if (charAt == 'f') {
                            i11 = 12;
                        } else if (charAt == 'n') {
                            i11 = 10;
                        } else if (charAt == 'r') {
                            i11 = 13;
                        } else if (charAt == 't') {
                            i11 = 9;
                        } else if (charAt != 'u') {
                            writer.write(charAt);
                        } else {
                            z10 = false;
                            z11 = true;
                        }
                        z10 = false;
                    }
                }
                writer.write(i11);
                z10 = false;
            } else if (charAt == '\\') {
                z10 = true;
            } else {
                writer.write(charAt);
            }
        }
        if (z10) {
            writer.write(92);
        }
    }

    public static void unescapeJavaScript(Writer writer, String str) {
        unescapeJava(writer, str);
    }

    public static void unescapeXml(Writer writer, String str) {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null.");
        }
        if (str == null) {
            return;
        }
        Entities.XML.unescape(writer, str);
    }
}

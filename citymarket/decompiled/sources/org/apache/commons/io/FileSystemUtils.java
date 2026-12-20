package org.apache.commons.io;

import com.google.android.gms.common.api.Api;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

/* loaded from: classes3.dex */
public class FileSystemUtils {
    private static final String DF;
    private static final int INIT_PROBLEM = -1;
    private static final FileSystemUtils INSTANCE = new FileSystemUtils();
    private static final int OS;
    private static final int OTHER = 0;
    private static final int POSIX_UNIX = 3;
    private static final int UNIX = 2;
    private static final int WINDOWS = 1;

    static {
        String property;
        String str = "df";
        int i10 = -1;
        try {
            property = System.getProperty("os.name");
        } catch (Exception unused) {
        }
        if (property == null) {
            throw new IOException("os.name not found");
        }
        String lowerCase = property.toLowerCase(Locale.ENGLISH);
        if (lowerCase.indexOf("windows") != -1) {
            i10 = 1;
        } else {
            if (lowerCase.indexOf("linux") == -1 && lowerCase.indexOf("mpe/ix") == -1 && lowerCase.indexOf("freebsd") == -1 && lowerCase.indexOf("irix") == -1 && lowerCase.indexOf("digital unix") == -1 && lowerCase.indexOf("unix") == -1 && lowerCase.indexOf("mac os x") == -1) {
                if (lowerCase.indexOf("sun os") == -1 && lowerCase.indexOf("sunos") == -1 && lowerCase.indexOf("solaris") == -1) {
                    if (lowerCase.indexOf("hp-ux") == -1 && lowerCase.indexOf("aix") == -1) {
                        i10 = 0;
                    }
                    i10 = 3;
                }
                str = "/usr/xpg4/bin/df";
                i10 = 3;
            }
            i10 = 2;
        }
        OS = i10;
        DF = str;
    }

    @Deprecated
    public static long freeSpace(String str) {
        return INSTANCE.freeSpaceOS(str, OS, false, -1L);
    }

    public static long freeSpaceKb() {
        return freeSpaceKb(-1L);
    }

    long freeSpaceOS(String str, int i10, boolean z10, long j10) {
        if (str == null) {
            throw new IllegalArgumentException("Path must not be empty");
        }
        if (i10 == 0) {
            throw new IllegalStateException("Unsupported operating system");
        }
        if (i10 == 1) {
            long freeSpaceWindows = freeSpaceWindows(str, j10);
            return z10 ? freeSpaceWindows / FileUtils.ONE_KB : freeSpaceWindows;
        }
        if (i10 == 2) {
            return freeSpaceUnix(str, z10, false, j10);
        }
        if (i10 == 3) {
            return freeSpaceUnix(str, z10, true, j10);
        }
        throw new IllegalStateException("Exception caught when determining operating system");
    }

    long freeSpaceUnix(String str, boolean z10, boolean z11, long j10) {
        if (str.length() == 0) {
            throw new IllegalArgumentException("Path must not be empty");
        }
        String str2 = "-";
        if (z10) {
            str2 = "-k";
        }
        if (z11) {
            str2 = str2 + "P";
        }
        List<String> performCommand = performCommand(str2.length() > 1 ? new String[]{DF, str2, str} : new String[]{DF, str}, 3, j10);
        if (performCommand.size() < 2) {
            throw new IOException("Command line '" + DF + "' did not return info as expected for path '" + str + "'- response was " + performCommand);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(performCommand.get(1), " ");
        if (stringTokenizer.countTokens() >= 4) {
            stringTokenizer.nextToken();
        } else {
            if (stringTokenizer.countTokens() != 1 || performCommand.size() < 3) {
                throw new IOException("Command line '" + DF + "' did not return data as expected for path '" + str + "'- check path is valid");
            }
            stringTokenizer = new StringTokenizer(performCommand.get(2), " ");
        }
        stringTokenizer.nextToken();
        stringTokenizer.nextToken();
        return parseBytes(stringTokenizer.nextToken(), str);
    }

    long freeSpaceWindows(String str, long j10) {
        String normalize = FilenameUtils.normalize(str, false);
        if (normalize.length() > 0 && normalize.charAt(0) != '\"') {
            normalize = "\"" + normalize + "\"";
        }
        List<String> performCommand = performCommand(new String[]{"cmd.exe", "/C", "dir /a /-c " + normalize}, Api.BaseClientBuilder.API_PRIORITY_OTHER, j10);
        for (int size = performCommand.size() + (-1); size >= 0; size--) {
            String str2 = performCommand.get(size);
            if (str2.length() > 0) {
                return parseDir(str2, normalize);
            }
        }
        throw new IOException("Command line 'dir /-c' did not return any info for path '" + normalize + "'");
    }

    Process openProcess(String[] strArr) {
        return Runtime.getRuntime().exec(strArr);
    }

    long parseBytes(String str, String str2) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong >= 0) {
                return parseLong;
            }
            throw new IOException("Command line '" + DF + "' did not find free space in response for path '" + str2 + "'- check path is valid");
        } catch (NumberFormatException e10) {
            throw new IOExceptionWithCause("Command line '" + DF + "' did not return numeric data as expected for path '" + str2 + "'- check path is valid", e10);
        }
    }

    long parseDir(String str, String str2) {
        int i10;
        int i11;
        int i12;
        int length = str.length();
        while (true) {
            length--;
            i10 = 0;
            if (length < 0) {
                i11 = 0;
                break;
            }
            if (Character.isDigit(str.charAt(length))) {
                i11 = length + 1;
                break;
            }
        }
        while (true) {
            if (length < 0) {
                i12 = 0;
                break;
            }
            char charAt = str.charAt(length);
            if (!Character.isDigit(charAt) && charAt != ',' && charAt != '.') {
                i12 = length + 1;
                break;
            }
            length--;
        }
        if (length < 0) {
            throw new IOException("Command line 'dir /-c' did not return valid info for path '" + str2 + "'");
        }
        StringBuilder sb2 = new StringBuilder(str.substring(i12, i11));
        while (i10 < sb2.length()) {
            if (sb2.charAt(i10) == ',' || sb2.charAt(i10) == '.') {
                sb2.deleteCharAt(i10);
                i10--;
            }
            i10++;
        }
        return parseBytes(sb2.toString(), str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.BufferedReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<String> performCommand(String[] strArr, int i10, long j10) {
        Process process;
        OutputStream outputStream;
        InputStream inputStream;
        InputStream inputStream2;
        ?? r72;
        ?? r73;
        Thread start;
        ArrayList arrayList = new ArrayList(20);
        InputStream inputStream3 = null;
        try {
            start = ThreadMonitor.start(j10);
            process = openProcess(strArr);
            try {
                inputStream = process.getInputStream();
            } catch (InterruptedException e10) {
                e = e10;
                inputStream = null;
                outputStream = null;
            } catch (Throwable th) {
                th = th;
                outputStream = null;
                inputStream2 = outputStream;
                r73 = inputStream2;
                IOUtils.closeQuietly(inputStream3);
                IOUtils.closeQuietly(outputStream);
                IOUtils.closeQuietly(inputStream2);
                IOUtils.closeQuietly((Reader) r73);
                if (process != null) {
                }
                throw th;
            }
        } catch (InterruptedException e11) {
            e = e11;
            inputStream = null;
            outputStream = null;
            inputStream2 = null;
            r72 = 0;
        } catch (Throwable th2) {
            th = th2;
            process = null;
            outputStream = null;
        }
        try {
            outputStream = process.getOutputStream();
            try {
                inputStream2 = process.getErrorStream();
                try {
                    r72 = new BufferedReader(new InputStreamReader(inputStream));
                    while (true) {
                        try {
                            String readLine = r72.readLine();
                            if (readLine == null || arrayList.size() >= i10) {
                                break;
                            }
                            arrayList.add(readLine.toLowerCase(Locale.ENGLISH).trim());
                        } catch (InterruptedException e12) {
                            e = e12;
                            inputStream3 = process;
                            r72 = r72;
                            try {
                                throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
                            } catch (Throwable th3) {
                                th = th3;
                                process = inputStream3;
                                inputStream3 = inputStream;
                                r73 = r72;
                                IOUtils.closeQuietly(inputStream3);
                                IOUtils.closeQuietly(outputStream);
                                IOUtils.closeQuietly(inputStream2);
                                IOUtils.closeQuietly((Reader) r73);
                                if (process != null) {
                                    process.destroy();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream3 = inputStream;
                            r73 = r72;
                            IOUtils.closeQuietly(inputStream3);
                            IOUtils.closeQuietly(outputStream);
                            IOUtils.closeQuietly(inputStream2);
                            IOUtils.closeQuietly((Reader) r73);
                            if (process != null) {
                            }
                            throw th;
                        }
                    }
                    process.waitFor();
                    ThreadMonitor.stop(start);
                    if (process.exitValue() != 0) {
                        throw new IOException("Command line returned OS error code '" + process.exitValue() + "' for command " + Arrays.asList(strArr));
                    }
                    if (arrayList.isEmpty()) {
                        throw new IOException("Command line did not return any info for command " + Arrays.asList(strArr));
                    }
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly(outputStream);
                    IOUtils.closeQuietly(inputStream2);
                    IOUtils.closeQuietly((Reader) r72);
                    process.destroy();
                    return arrayList;
                } catch (InterruptedException e13) {
                    e = e13;
                    r72 = 0;
                } catch (Throwable th5) {
                    th = th5;
                    r72 = 0;
                }
            } catch (InterruptedException e14) {
                e = e14;
                inputStream2 = null;
                r72 = inputStream2;
                inputStream3 = process;
                r72 = r72;
                throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
            } catch (Throwable th6) {
                th = th6;
                inputStream2 = null;
                r72 = inputStream2;
                inputStream3 = inputStream;
                r73 = r72;
                IOUtils.closeQuietly(inputStream3);
                IOUtils.closeQuietly(outputStream);
                IOUtils.closeQuietly(inputStream2);
                IOUtils.closeQuietly((Reader) r73);
                if (process != null) {
                }
                throw th;
            }
        } catch (InterruptedException e15) {
            e = e15;
            outputStream = null;
            inputStream2 = outputStream;
            r72 = inputStream2;
            inputStream3 = process;
            r72 = r72;
            throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
        } catch (Throwable th7) {
            th = th7;
            outputStream = null;
            inputStream2 = null;
        }
    }

    public static long freeSpaceKb(long j10) {
        return freeSpaceKb(new File(".").getAbsolutePath(), j10);
    }

    public static long freeSpaceKb(String str) {
        return freeSpaceKb(str, -1L);
    }

    public static long freeSpaceKb(String str, long j10) {
        return INSTANCE.freeSpaceOS(str, OS, true, j10);
    }
}

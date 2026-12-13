package org.apache.tika.parser.external;

import B2.j;
import com.google.android.material.timepicker.e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.XHTMLContentHandler;
import org.apache.tika.utils.StringUtils;
import org.xml.sax.ContentHandler;
import q8.b;
import q8.d;

/* loaded from: classes.dex */
public class ExternalParser implements Parser {
    public static final String INPUT_FILE_TOKEN = "${INPUT}";
    private static final b LOG = d.b(ExternalParser.class);
    public static final String OUTPUT_FILE_TOKEN = "${OUTPUT}";
    private static final long serialVersionUID = -1079128990650687037L;
    private final long timeoutMs = 60000;
    private Set<MediaType> supportedTypes = Collections.EMPTY_SET;
    private Map<Pattern, String> metadataPatterns = null;
    private String[] command = {"cat"};
    private LineConsumer ignoredLineConsumer = LineConsumer.NULL;

    public interface LineConsumer extends Serializable {
        public static final LineConsumer NULL = new a();

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$static$e2402a94$1(String str) {
        }

        void consume(String str);
    }

    public static boolean check(String str, int... iArr) {
        return check(new String[]{str}, iArr);
    }

    private void extractMetadata(InputStream inputStream, Metadata metadata) {
        Thread thread = new Thread(new j(this, inputStream, metadata, 13));
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException unused) {
        }
    }

    private void extractOutput(InputStream inputStream, XHTMLContentHandler xHTMLContentHandler) {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
        try {
            xHTMLContentHandler.startDocument();
            xHTMLContentHandler.startElement("p");
            char[] cArr = new char[1024];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    xHTMLContentHandler.endElement("p");
                    xHTMLContentHandler.endDocument();
                    inputStreamReader.close();
                    return;
                }
                xHTMLContentHandler.characters(cArr, 0, read);
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void ignoreStream(InputStream inputStream) {
        ignoreStream(inputStream, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$extractMetadata$2(InputStream inputStream, Metadata metadata) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    d8.d.a(bufferedReader);
                    d8.d.a(inputStream);
                    return;
                }
                boolean z8 = false;
                for (Map.Entry<Pattern, String> entry : this.metadataPatterns.entrySet()) {
                    Matcher matcher = entry.getKey().matcher(readLine);
                    if (matcher.find()) {
                        if (entry.getValue() == null || entry.getValue().equals(StringUtils.EMPTY)) {
                            metadata.add(matcher.group(1), matcher.group(2));
                        } else {
                            metadata.add(entry.getValue(), matcher.group(1));
                        }
                        z8 = true;
                    }
                }
                if (!z8) {
                    this.ignoredLineConsumer.consume(readLine);
                }
            } catch (IOException unused) {
                d8.d.a(bufferedReader);
                d8.d.a(inputStream);
                return;
            } catch (Throwable th) {
                d8.d.a(bufferedReader);
                d8.d.a(inputStream);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$ignoreStream$0(InputStream inputStream) {
        try {
            d8.d.b(inputStream, i8.a.f12642a);
        } catch (IOException unused) {
        } finally {
            d8.d.a(inputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendInput$1(Process process, InputStream inputStream) {
        try {
            d8.d.b(inputStream, process.getOutputStream());
        } catch (IOException unused) {
        }
    }

    private void sendInput(Process process, InputStream inputStream) {
        Thread thread = new Thread(new Z4.d(24, process, inputStream));
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException unused) {
        }
    }

    public String[] getCommand() {
        return this.command;
    }

    public LineConsumer getIgnoredLineConsumer() {
        return this.ignoredLineConsumer;
    }

    public Map<Pattern, String> getMetadataExtractionPatterns() {
        return this.metadataPatterns;
    }

    @Override // org.apache.tika.parser.Parser
    public Set<MediaType> getSupportedTypes(ParseContext parseContext) {
        return getSupportedTypes();
    }

    @Override // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) {
        XHTMLContentHandler xHTMLContentHandler = new XHTMLContentHandler(contentHandler, metadata);
        TemporaryResources temporaryResources = new TemporaryResources();
        try {
            parse(TikaInputStream.get(inputStream, temporaryResources, metadata), xHTMLContentHandler, metadata, temporaryResources);
        } finally {
            temporaryResources.dispose();
        }
    }

    public void setCommand(String... strArr) {
        this.command = strArr;
    }

    public void setIgnoredLineConsumer(LineConsumer lineConsumer) {
        this.ignoredLineConsumer = lineConsumer;
    }

    public void setMetadataExtractionPatterns(Map<Pattern, String> map) {
        this.metadataPatterns = map;
    }

    public void setSupportedTypes(Set<MediaType> set) {
        this.supportedTypes = Collections.unmodifiableSet(new HashSet(set));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (0 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        null.destroyForcibly();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        if (0 != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean check(String[] strArr, int... iArr) {
        boolean waitFor;
        if (iArr.length == 0) {
            iArr = new int[]{127};
        }
        try {
            try {
                try {
                    Process exec = Runtime.getRuntime().exec(strArr);
                    Thread ignoreStream = ignoreStream(exec.getErrorStream(), false);
                    Thread ignoreStream2 = ignoreStream(exec.getInputStream(), false);
                    ignoreStream.join();
                    ignoreStream2.join();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    waitFor = exec.waitFor(60000L, TimeUnit.MILLISECONDS);
                    if (!waitFor) {
                        throw new TimeoutException();
                    }
                    int exitValue = exec.exitValue();
                    LOG.w("exit value for {}: {}", strArr[0], Integer.valueOf(exitValue));
                    for (int i9 : iArr) {
                        if (exitValue == i9) {
                            exec.destroyForcibly();
                            return false;
                        }
                    }
                    exec.destroyForcibly();
                    return true;
                } catch (SecurityException e9) {
                    throw e9;
                } catch (TimeoutException e10) {
                    e = e10;
                    LOG.i("exception trying to run  " + strArr[0], e);
                }
            } catch (IOException e11) {
                e = e11;
                LOG.i("exception trying to run  " + strArr[0], e);
            } catch (Error e12) {
                if (e12.getMessage() == null || !(e12.getMessage().contains("posix_spawn") || e12.getMessage().contains("UNIXProcess"))) {
                    throw e12;
                }
                LOG.i("(TIKA-1526): exception trying to run: " + strArr[0], e12);
            } catch (InterruptedException e13) {
                e = e13;
                LOG.i("exception trying to run  " + strArr[0], e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                ((Process) null).destroyForcibly();
            }
            throw th;
        }
    }

    private static Thread ignoreStream(InputStream inputStream, boolean z8) {
        Thread thread = new Thread(new e(inputStream, 13));
        thread.start();
        if (z8) {
            try {
                thread.join();
            } catch (InterruptedException unused) {
            }
        }
        return thread;
    }

    public Set<MediaType> getSupportedTypes() {
        return this.supportedTypes;
    }

    private void parse(TikaInputStream tikaInputStream, XHTMLContentHandler xHTMLContentHandler, Metadata metadata, TemporaryResources temporaryResources) {
        String[] strArr;
        Process exec;
        Map<Pattern, String> map = this.metadataPatterns;
        boolean z8 = (map == null || map.isEmpty()) ? false : true;
        String[] strArr2 = this.command;
        if (strArr2.length == 1) {
            strArr = strArr2[0].split(StringUtils.SPACE);
        } else {
            String[] strArr3 = new String[strArr2.length];
            System.arraycopy(strArr2, 0, strArr3, 0, strArr2.length);
            strArr = strArr3;
        }
        Process process = null;
        boolean z9 = true;
        boolean z10 = true;
        File file = null;
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (strArr[i9].contains(INPUT_FILE_TOKEN)) {
                strArr[i9] = strArr[i9].replace(INPUT_FILE_TOKEN, tikaInputStream.getFile().getPath());
                z9 = false;
            }
            if (strArr[i9].contains(OUTPUT_FILE_TOKEN)) {
                file = temporaryResources.createTemporaryFile();
                strArr[i9] = strArr[i9].replace(OUTPUT_FILE_TOKEN, file.getPath());
                z10 = false;
            }
        }
        try {
            if (strArr.length == 1) {
                exec = Runtime.getRuntime().exec(strArr[0]);
            } else {
                exec = Runtime.getRuntime().exec(strArr);
            }
            process = exec;
        } catch (Exception e9) {
            LOG.g("problem with process exec", e9);
        }
        try {
            if (z9) {
                sendInput(process, tikaInputStream);
            } else {
                process.getOutputStream().close();
            }
            InputStream inputStream = process.getInputStream();
            InputStream errorStream = process.getErrorStream();
            if (z8) {
                extractMetadata(errorStream, metadata);
                if (z10) {
                    extractOutput(inputStream, xHTMLContentHandler);
                } else {
                    extractMetadata(inputStream, metadata);
                }
            } else {
                ignoreStream(errorStream);
                if (z10) {
                    extractOutput(inputStream, xHTMLContentHandler);
                } else {
                    ignoreStream(inputStream);
                }
            }
            try {
                process.waitFor();
            } catch (InterruptedException unused) {
            }
            if (z10) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                extractOutput(fileInputStream, xHTMLContentHandler);
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                process.waitFor();
            } catch (InterruptedException unused2) {
            }
            throw th3;
        }
    }
}

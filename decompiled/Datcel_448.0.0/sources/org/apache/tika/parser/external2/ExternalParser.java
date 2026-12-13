package org.apache.tika.parser.external2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.Param;
import org.apache.tika.config.TikaTaskTimeout;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.ExternalProcess;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.EmptyParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.XHTMLContentHandler;
import org.apache.tika.utils.FileProcessResult;
import org.apache.tika.utils.ProcessUtils;
import org.apache.tika.utils.StringUtils;
import org.xml.sax.ContentHandler;
import q8.b;
import q8.d;

/* loaded from: classes.dex */
public class ExternalParser implements Parser, Initializable {
    public static final long DEFAULT_TIMEOUT_MS = 60000;
    public static final String INPUT_FILE_TOKEN = "${INPUT_FILE}";
    public static final String OUTPUT_FILE_TOKEN = "${OUTPUT_FILE}";
    private static Pattern INPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{INPUT_FILE}");
    private static Pattern OUTPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{OUTPUT_FILE}");
    private static final b LOG = d.b(ExternalParser.class);
    private Set<MediaType> supportedTypes = new HashSet();
    private List<String> commandLine = new ArrayList();
    private Parser outputParser = EmptyParser.INSTANCE;
    private boolean returnStdout = false;
    private boolean returnStderr = true;
    private long timeoutMs = 60000;
    private int maxStdErr = PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;
    private int maxStdOut = PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;

    private void handleOutput(FileProcessResult fileProcessResult, Path path, XHTMLContentHandler xHTMLContentHandler, Metadata metadata, ParseContext parseContext) {
        BufferedReader newBufferedReader;
        if (this.outputParser == EmptyParser.INSTANCE) {
            if (path == null) {
                xHTMLContentHandler.characters(fileProcessResult.getStdout());
                return;
            }
            newBufferedReader = Files.newBufferedReader(path);
            try {
                for (String readLine = newBufferedReader.readLine(); readLine != null; readLine = newBufferedReader.readLine()) {
                    xHTMLContentHandler.characters(readLine);
                    xHTMLContentHandler.newline();
                }
                newBufferedReader.close();
                return;
            } catch (Throwable th) {
                if (newBufferedReader != null) {
                    try {
                        newBufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (path != null) {
            TikaInputStream tikaInputStream = TikaInputStream.get(path);
            try {
                this.outputParser.parse(tikaInputStream, new BodyContentHandler(xHTMLContentHandler), metadata, parseContext);
                if (tikaInputStream != null) {
                    tikaInputStream.close();
                    return;
                }
                return;
            } catch (Throwable th3) {
                if (tikaInputStream != null) {
                    try {
                        tikaInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
        TikaInputStream tikaInputStream2 = TikaInputStream.get(fileProcessResult.getStdout().getBytes(StandardCharsets.UTF_8));
        try {
            this.outputParser.parse(tikaInputStream2, new BodyContentHandler(xHTMLContentHandler), metadata, parseContext);
            if (tikaInputStream2 != null) {
                tikaInputStream2.close();
            }
        } catch (Throwable th5) {
            if (tikaInputStream2 != null) {
                try {
                    tikaInputStream2.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    @Override // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler) {
        if (this.supportedTypes.size() == 0) {
            throw new TikaConfigException("supportedTypes size must be > 0");
        }
        if (this.commandLine.isEmpty()) {
            throw new TikaConfigException("commandLine is empty?!");
        }
        if (this.outputParser == EmptyParser.INSTANCE) {
            LOG.u("no parser selected for the output; contents will be written to the content handler");
        }
    }

    public Parser getOutputParser() {
        return this.outputParser;
    }

    @Override // org.apache.tika.parser.Parser
    public Set<MediaType> getSupportedTypes(ParseContext parseContext) {
        return this.supportedTypes;
    }

    @Override // org.apache.tika.config.Initializable
    public void initialize(Map<String, Param> map) {
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    @Override // org.apache.tika.parser.Parser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) {
        Throwable th;
        TemporaryResources temporaryResources;
        Throwable th2;
        FileProcessResult execute;
        Path path;
        Path absolutePath;
        String path2;
        Path absolutePath2;
        String path3;
        Path path4 = null;
        try {
            temporaryResources = new TemporaryResources();
            try {
                Path path5 = TikaInputStream.get(inputStream, temporaryResources, metadata).getPath();
                ArrayList arrayList = new ArrayList();
                Matcher matcher = INPUT_TOKEN_MATCHER.matcher(StringUtils.EMPTY);
                Matcher matcher2 = OUTPUT_TOKEN_MATCHER.matcher(StringUtils.EMPTY);
                boolean z8 = false;
                for (String str : this.commandLine) {
                    if (matcher.reset(str).find()) {
                        absolutePath = path5.toAbsolutePath();
                        path2 = absolutePath.toString();
                        arrayList.add(str.replace(INPUT_FILE_TOKEN, ProcessUtils.escapeCommandLine(path2)));
                    } else if (matcher2.reset(str).find()) {
                        path4 = Files.createTempFile("tika-external2-", StringUtils.EMPTY, new FileAttribute[0]);
                        absolutePath2 = path4.toAbsolutePath();
                        path3 = absolutePath2.toString();
                        arrayList.add(str.replace(OUTPUT_FILE_TOKEN, ProcessUtils.escapeCommandLine(path3)));
                        z8 = true;
                    } else {
                        arrayList.add(str);
                    }
                }
                long timeoutMillis = TikaTaskTimeout.getTimeoutMillis(parseContext, this.timeoutMs);
                if (z8) {
                    execute = ProcessUtils.execute(new ProcessBuilder(arrayList), timeoutMillis, this.maxStdOut, this.maxStdErr);
                } else {
                    path4 = Files.createTempFile("tika-external2-", StringUtils.EMPTY, new FileAttribute[0]);
                    execute = ProcessUtils.execute(new ProcessBuilder(arrayList), timeoutMillis, path4, this.maxStdErr);
                }
                FileProcessResult fileProcessResult = execute;
                path = path4;
                try {
                    metadata.set(ExternalProcess.IS_TIMEOUT, fileProcessResult.isTimeout());
                    metadata.set(ExternalProcess.EXIT_VALUE, fileProcessResult.getExitValue());
                    metadata.set(ExternalProcess.STD_OUT_LENGTH, fileProcessResult.getStdoutLength());
                    metadata.set(ExternalProcess.STD_OUT_IS_TRUNCATED, fileProcessResult.isStdoutTruncated());
                    metadata.set(ExternalProcess.STD_ERR_LENGTH, fileProcessResult.getStderrLength());
                    metadata.set(ExternalProcess.STD_ERR_IS_TRUNCATED, fileProcessResult.isStderrTruncated());
                    if (this.returnStdout) {
                        metadata.set(ExternalProcess.STD_OUT, fileProcessResult.getStdout());
                    }
                    if (this.returnStderr) {
                        metadata.set(ExternalProcess.STD_ERR, fileProcessResult.getStderr());
                    }
                    XHTMLContentHandler xHTMLContentHandler = new XHTMLContentHandler(contentHandler, metadata);
                    xHTMLContentHandler.startDocument();
                    handleOutput(fileProcessResult, path, xHTMLContentHandler, metadata, parseContext);
                    xHTMLContentHandler.endDocument();
                } catch (Throwable th3) {
                    th2 = th3;
                    path4 = path;
                    try {
                        temporaryResources.close();
                        throw th2;
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                        throw th2;
                    }
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            if (path4 != null) {
                throw th;
            }
            Files.delete(path4);
            throw th;
        }
        try {
            temporaryResources.close();
            if (path != null) {
                Files.delete(path);
            }
        } catch (Throwable th7) {
            th = th7;
            path4 = path;
            if (path4 != null) {
            }
        }
    }

    @Field
    public void setCommandLine(List<String> list) {
        this.commandLine = list;
    }

    @Field
    public void setMaxStdErr(int i9) {
        this.maxStdErr = i9;
    }

    @Field
    public void setMaxStdOut(int i9) {
        this.maxStdOut = i9;
    }

    @Field
    public void setOutputParser(Parser parser) {
        this.outputParser = parser;
    }

    @Field
    public void setReturnStderr(boolean z8) {
        this.returnStderr = z8;
    }

    @Field
    public void setReturnStdout(boolean z8) {
        this.returnStdout = z8;
    }

    @Field
    public void setSupportedTypes(List<String> list) {
        if (this.supportedTypes.size() > 0) {
            throw new IllegalStateException("can't set supportedTypes after initialization");
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.supportedTypes.add(MediaType.parse(it.next()));
        }
    }

    @Field
    public void setTimeoutMs(long j9) {
        this.timeoutMs = j9;
    }
}

package org.apache.tika.parser;

import U4.e;
import h8.a;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.exception.CorruptedFileException;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.exception.WriteLimitReachedException;
import org.apache.tika.exception.ZeroByteFileException;
import org.apache.tika.extractor.ParentContentHandler;
import org.apache.tika.io.FilenameUtils;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.ContentHandlerFactory;
import org.apache.tika.sax.SecureContentHandler;
import org.apache.tika.sax.WriteLimiter;
import org.apache.tika.utils.ExceptionUtils;
import org.apache.tika.utils.ParserUtils;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class RecursiveParserWrapper extends ParserDecorator {
    private static final long serialVersionUID = 9086536568120690938L;
    private final boolean catchEmbeddedExceptions;
    private final boolean inlineContent;

    public class EmbeddedParserDecorator extends StatefulParser {
        private static final long serialVersionUID = 207648200464263337L;
        private String embeddedIdPath;
        private String location;
        private final ParserState parserState;

        public /* synthetic */ EmbeddedParserDecorator(RecursiveParserWrapper recursiveParserWrapper, Parser parser, ParserState parserState) {
            this(parser, "/", "/", parserState);
        }

        @Override // org.apache.tika.parser.ParserDecorator, org.apache.tika.parser.Parser
        public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) {
            String str;
            TemporaryResources temporaryResources;
            if (this.parserState.recursiveParserWrapperHandler.hasHitMaximumEmbeddedResources()) {
                return;
            }
            String c3 = AbstractC1330t.c(this.location, RecursiveParserWrapper.getResourceName(metadata, this.parserState.unknownCount));
            metadata.add(TikaCoreProperties.EMBEDDED_RESOURCE_PATH, c3);
            if (this.embeddedIdPath.equals("/")) {
                String str2 = this.embeddedIdPath;
                ParserState parserState = this.parserState;
                int i9 = parserState.embeddedCount + 1;
                parserState.embeddedCount = i9;
                str = str2 + i9;
            } else {
                String str3 = this.embeddedIdPath;
                ParserState parserState2 = this.parserState;
                int i10 = parserState2.embeddedCount + 1;
                parserState2.embeddedCount = i10;
                str = str3 + "/" + i10;
            }
            String str4 = str;
            metadata.add(TikaCoreProperties.EMBEDDED_ID_PATH, str4);
            metadata.set(TikaCoreProperties.EMBEDDED_ID, this.parserState.embeddedCount);
            ContentHandler newContentHandler = this.parserState.recursiveParserWrapperHandler.getNewContentHandler();
            this.parserState.recursiveParserWrapperHandler.startEmbeddedDocument(newContentHandler, metadata);
            Parser parser = (Parser) parseContext.get(Parser.class);
            parseContext.set(Parser.class, RecursiveParserWrapper.this.new EmbeddedParserDecorator(getWrappedParser(), c3, str4, this.parserState));
            long currentTimeMillis = System.currentTimeMillis();
            RecursivelySecureContentHandler recursivelySecureContentHandler = (RecursivelySecureContentHandler) parseContext.get(RecursivelySecureContentHandler.class);
            ParentContentHandler parentContentHandler = (ParentContentHandler) parseContext.get(ParentContentHandler.class);
            parseContext.set(ParentContentHandler.class, new ParentContentHandler(recursivelySecureContentHandler));
            TikaInputStream cast = TikaInputStream.cast(inputStream);
            if (cast == null) {
                TemporaryResources temporaryResources2 = new TemporaryResources();
                temporaryResources = temporaryResources2;
                cast = TikaInputStream.get(new a(inputStream), temporaryResources2, metadata);
            } else {
                temporaryResources = null;
            }
            TikaInputStream tikaInputStream = cast;
            try {
                try {
                    try {
                        super.parse(inputStream, new RecursivelySecureContentHandler(newContentHandler, tikaInputStream, recursivelySecureContentHandler.handlerCounter, recursivelySecureContentHandler.throwOnWriteLimitReached, parseContext), metadata, parseContext);
                        parseContext.set(Parser.class, parser);
                        parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler);
                        parseContext.set(ParentContentHandler.class, parentContentHandler);
                        metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                        this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(newContentHandler, metadata);
                        if (temporaryResources != null) {
                            tikaInputStream.close();
                        }
                    } catch (SAXException e9) {
                        if (WriteLimitReachedException.isWriteLimitReached(e9)) {
                            metadata.add(TikaCoreProperties.WRITE_LIMIT_REACHED, "true");
                            throw e9;
                        }
                        if (!RecursiveParserWrapper.this.catchEmbeddedExceptions) {
                            throw e9;
                        }
                        ParserUtils.recordParserFailure(this, e9, metadata);
                        parseContext.set(Parser.class, parser);
                        parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler);
                        parseContext.set(ParentContentHandler.class, parentContentHandler);
                        metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                        this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(newContentHandler, metadata);
                        if (temporaryResources == null) {
                            return;
                        }
                        tikaInputStream.close();
                    }
                } catch (CorruptedFileException e10) {
                    throw e10;
                } catch (TikaException e11) {
                    if (e11 instanceof EncryptedDocumentException) {
                        metadata.set(TikaCoreProperties.IS_ENCRYPTED, true);
                    }
                    if (parseContext.get(ZeroByteFileException.IgnoreZeroByteFileException.class) == null || !(e11 instanceof ZeroByteFileException)) {
                        if (!RecursiveParserWrapper.this.catchEmbeddedExceptions) {
                            throw e11;
                        }
                        ParserUtils.recordParserFailure(this, e11, metadata);
                    }
                    parseContext.set(Parser.class, parser);
                    parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler);
                    parseContext.set(ParentContentHandler.class, parentContentHandler);
                    metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                    this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(newContentHandler, metadata);
                    if (temporaryResources == null) {
                        return;
                    }
                    tikaInputStream.close();
                }
            } catch (Throwable th) {
                parseContext.set(Parser.class, parser);
                parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler);
                parseContext.set(ParentContentHandler.class, parentContentHandler);
                metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(newContentHandler, metadata);
                if (temporaryResources != null) {
                    tikaInputStream.close();
                }
                throw th;
            }
        }

        private EmbeddedParserDecorator(Parser parser, String str, String str2, ParserState parserState) {
            super(parser);
            this.embeddedIdPath = null;
            this.location = str;
            if (!str.endsWith("/")) {
                this.location = AbstractC1330t.c(this.location, "/");
            }
            this.embeddedIdPath = str2;
            this.parserState = parserState;
        }
    }

    public static class ParserState {
        private int embeddedCount;
        private final AbstractRecursiveParserWrapperHandler recursiveParserWrapperHandler;
        private AtomicInteger unknownCount;

        public /* synthetic */ ParserState(AbstractRecursiveParserWrapperHandler abstractRecursiveParserWrapperHandler, int i9) {
            this(abstractRecursiveParserWrapperHandler);
        }

        private ParserState(AbstractRecursiveParserWrapperHandler abstractRecursiveParserWrapperHandler) {
            this.unknownCount = new AtomicInteger(0);
            this.embeddedCount = 0;
            this.recursiveParserWrapperHandler = abstractRecursiveParserWrapperHandler;
        }
    }

    public static class RecursivelySecureContentHandler extends SecureContentHandler {
        private static AtomicInteger COUNTER = new AtomicInteger();
        private final ContentHandler handler;
        private final SecureHandlerCounter handlerCounter;
        private final int id;
        private final ParseContext parseContext;
        private final boolean throwOnWriteLimitReached;

        public RecursivelySecureContentHandler(ContentHandler contentHandler, TikaInputStream tikaInputStream, SecureHandlerCounter secureHandlerCounter, boolean z8, ParseContext parseContext) {
            super(contentHandler, tikaInputStream);
            this.id = COUNTER.getAndIncrement();
            this.handler = contentHandler;
            this.handlerCounter = secureHandlerCounter;
            this.throwOnWriteLimitReached = z8;
            this.parseContext = parseContext;
        }

        private void handleWriteLimitReached() {
            this.handlerCounter.writeLimitReached = true;
            if (this.throwOnWriteLimitReached) {
                throw new WriteLimitReachedException(this.handlerCounter.totalWriteLimit);
            }
            ParseRecord parseRecord = (ParseRecord) this.parseContext.get(ParseRecord.class);
            if (parseRecord != null) {
                parseRecord.setWriteLimitReached(true);
            }
        }

        @Override // org.apache.tika.sax.SecureContentHandler, org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i9, int i10) {
            if (this.handlerCounter.writeLimitReached) {
                return;
            }
            if (this.handlerCounter.totalWriteLimit < 0) {
                super.characters(cArr, i9, i10);
                return;
            }
            int available = this.handlerCounter.getAvailable(i10);
            super.characters(cArr, i9, available);
            this.handlerCounter.addChars(available);
            if (available < i10) {
                handleWriteLimitReached();
            }
        }

        @Override // org.apache.tika.sax.SecureContentHandler, org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            this.handler.endElement(str, str2, str3);
        }

        @Override // org.apache.tika.sax.SecureContentHandler, org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i9, int i10) {
            if (this.handlerCounter.writeLimitReached) {
                return;
            }
            if (this.handlerCounter.totalWriteLimit < 0) {
                super.ignorableWhitespace(cArr, i9, i10);
                return;
            }
            int available = this.handlerCounter.getAvailable(i10);
            super.ignorableWhitespace(cArr, i9, available);
            this.handlerCounter.addChars(available);
            if (available < i10) {
                handleWriteLimitReached();
            }
        }

        @Override // org.apache.tika.sax.SecureContentHandler, org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) {
            this.handler.startElement(str, str2, str3, attributes);
        }
    }

    public static class SecureHandlerCounter {
        private int totalChars;
        private final int totalWriteLimit;
        private boolean writeLimitReached;

        public /* synthetic */ SecureHandlerCounter(int i9, int i10) {
            this(i9);
        }

        public void addChars(int i9) {
            this.totalChars += i9;
        }

        public int getAvailable(int i9) {
            return Math.min(this.totalWriteLimit - this.totalChars, i9);
        }

        private SecureHandlerCounter(int i9) {
            this.writeLimitReached = false;
            this.totalChars = 0;
            this.totalWriteLimit = i9;
        }
    }

    public RecursiveParserWrapper(Parser parser) {
        this(parser, true);
    }

    public static String getResourceName(Metadata metadata, AtomicInteger atomicInteger) {
        String h9;
        if (metadata.get(TikaCoreProperties.RESOURCE_NAME_KEY) != null) {
            h9 = metadata.get(TikaCoreProperties.RESOURCE_NAME_KEY);
        } else if (metadata.get(TikaCoreProperties.EMBEDDED_RELATIONSHIP_ID) != null) {
            h9 = metadata.get(TikaCoreProperties.EMBEDDED_RELATIONSHIP_ID);
        } else {
            Property property = TikaCoreProperties.VERSION_NUMBER;
            h9 = metadata.get(property) != null ? e.h("version-number-", metadata.get(property)) : h.e.i(atomicInteger.incrementAndGet(), "embedded-");
        }
        return FilenameUtils.getName(h9);
    }

    @Override // org.apache.tika.parser.ParserDecorator, org.apache.tika.parser.Parser
    public Set<MediaType> getSupportedTypes(ParseContext parseContext) {
        return getWrappedParser().getSupportedTypes(parseContext);
    }

    @Override // org.apache.tika.parser.ParserDecorator, org.apache.tika.parser.Parser
    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) {
        int i9;
        boolean z8;
        ContentHandler contentHandler2;
        if (!(contentHandler instanceof AbstractRecursiveParserWrapperHandler)) {
            throw new IllegalStateException("ContentHandler must implement RecursiveParserWrapperHandler");
        }
        AbstractRecursiveParserWrapperHandler abstractRecursiveParserWrapperHandler = (AbstractRecursiveParserWrapperHandler) contentHandler;
        int i10 = 0;
        ParserState parserState = new ParserState(abstractRecursiveParserWrapperHandler, i10);
        parseContext.set(Parser.class, new EmbeddedParserDecorator(this, getWrappedParser(), parserState));
        ContentHandler newContentHandler = parserState.recursiveParserWrapperHandler.getNewContentHandler();
        long currentTimeMillis = System.currentTimeMillis();
        parserState.recursiveParserWrapperHandler.startDocument();
        TemporaryResources temporaryResources = new TemporaryResources();
        try {
            try {
                if (contentHandler != null) {
                    ContentHandlerFactory contentHandlerFactory = abstractRecursiveParserWrapperHandler.getContentHandlerFactory();
                    if (contentHandlerFactory instanceof WriteLimiter) {
                        WriteLimiter writeLimiter = (WriteLimiter) contentHandlerFactory;
                        i9 = writeLimiter.getWriteLimit();
                        z8 = writeLimiter.isThrowOnWriteLimitReached();
                        boolean z9 = z8;
                        TikaInputStream tikaInputStream = TikaInputStream.get(inputStream, temporaryResources, metadata);
                        SecureHandlerCounter secureHandlerCounter = new SecureHandlerCounter(i9, i10);
                        contentHandler2 = newContentHandler;
                        RecursivelySecureContentHandler recursivelySecureContentHandler = new RecursivelySecureContentHandler(contentHandler2, tikaInputStream, secureHandlerCounter, z9, parseContext);
                        parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler);
                        getWrappedParser().parse(tikaInputStream, recursivelySecureContentHandler, metadata, parseContext);
                        temporaryResources.dispose();
                        metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                        parserState.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata);
                        parserState.recursiveParserWrapperHandler.endDocument();
                        parseContext.set(RecursivelySecureContentHandler.class, null);
                        return;
                    }
                }
                RecursivelySecureContentHandler recursivelySecureContentHandler2 = new RecursivelySecureContentHandler(contentHandler2, tikaInputStream, secureHandlerCounter, z9, parseContext);
                parseContext.set(RecursivelySecureContentHandler.class, recursivelySecureContentHandler2);
                getWrappedParser().parse(tikaInputStream, recursivelySecureContentHandler2, metadata, parseContext);
                temporaryResources.dispose();
                metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                parserState.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata);
                parserState.recursiveParserWrapperHandler.endDocument();
                parseContext.set(RecursivelySecureContentHandler.class, null);
                return;
            } catch (Throwable th) {
                th = th;
                try {
                    if (th instanceof EncryptedDocumentException) {
                        metadata.set(TikaCoreProperties.IS_ENCRYPTED, "true");
                    }
                    if (!WriteLimitReachedException.isWriteLimitReached(th)) {
                        metadata.add(TikaCoreProperties.CONTAINER_EXCEPTION, ExceptionUtils.getFilteredStackTrace(th));
                        throw th;
                    }
                    metadata.set(TikaCoreProperties.WRITE_LIMIT_REACHED, "true");
                    temporaryResources.dispose();
                    metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                    parserState.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata);
                    parserState.recursiveParserWrapperHandler.endDocument();
                    parseContext.set(RecursivelySecureContentHandler.class, null);
                    return;
                } catch (Throwable th2) {
                    temporaryResources.dispose();
                    metadata.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - currentTimeMillis));
                    parserState.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata);
                    parserState.recursiveParserWrapperHandler.endDocument();
                    parseContext.set(RecursivelySecureContentHandler.class, null);
                    throw th2;
                }
            }
            TikaInputStream tikaInputStream2 = TikaInputStream.get(inputStream, temporaryResources, metadata);
            SecureHandlerCounter secureHandlerCounter2 = new SecureHandlerCounter(i9, i10);
            contentHandler2 = newContentHandler;
        } catch (Throwable th3) {
            th = th3;
            contentHandler2 = newContentHandler;
        }
        i9 = -1;
        z8 = true;
        boolean z92 = z8;
    }

    public RecursiveParserWrapper(Parser parser, boolean z8) {
        super(parser);
        this.inlineContent = false;
        this.catchEmbeddedExceptions = z8;
    }
}

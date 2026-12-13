package org.apache.tika.parser;

import java.io.InputStream;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.ZeroByteFileException;
import org.apache.tika.extractor.EmbeddedDocumentExtractor;
import org.apache.tika.extractor.EmbeddedDocumentExtractorFactory;
import org.apache.tika.extractor.ParsingEmbeddedDocumentExtractorFactory;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.parser.RecursiveParserWrapper;
import org.apache.tika.sax.SecureContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

/* loaded from: classes.dex */
public class AutoDetectParser extends CompositeParser {
    private static final long serialVersionUID = 6110455808615143122L;
    private AutoDetectParserConfig autoDetectParserConfig;
    private Detector detector;

    public AutoDetectParser() {
        this(TikaConfig.getDefaultConfig());
    }

    private static Parser buildFallbackParser(TikaConfig tikaConfig) {
        Parser parser = tikaConfig.getParser();
        Parser fallback = parser instanceof DefaultParser ? ((DefaultParser) parser).getFallback() : new EmptyParser();
        return tikaConfig.getAutoDetectParserConfig().getDigesterFactory() == null ? fallback : new DigestingParser(fallback, tikaConfig.getAutoDetectParserConfig().getDigesterFactory().build(), tikaConfig.getAutoDetectParserConfig().getDigesterFactory().isSkipContainerDocument());
    }

    private SecureContentHandler createSecureContentHandler(ContentHandler contentHandler, TikaInputStream tikaInputStream, AutoDetectParserConfig autoDetectParserConfig) {
        SecureContentHandler secureContentHandler = new SecureContentHandler(contentHandler, tikaInputStream);
        if (autoDetectParserConfig != null) {
            if (autoDetectParserConfig.getOutputThreshold() != null) {
                secureContentHandler.setOutputThreshold(autoDetectParserConfig.getOutputThreshold().longValue());
            }
            if (autoDetectParserConfig.getMaximumCompressionRatio() != null) {
                secureContentHandler.setMaximumCompressionRatio(autoDetectParserConfig.getMaximumCompressionRatio().longValue());
            }
            if (autoDetectParserConfig.getMaximumDepth() != null) {
                secureContentHandler.setMaximumDepth(autoDetectParserConfig.getMaximumDepth().intValue());
            }
            if (autoDetectParserConfig.getMaximumPackageEntryDepth() != null) {
                secureContentHandler.setMaximumPackageEntryDepth(autoDetectParserConfig.getMaximumPackageEntryDepth().intValue());
            }
        }
        return secureContentHandler;
    }

    private ContentHandler decorateHandler(ContentHandler contentHandler, Metadata metadata, ParseContext parseContext, AutoDetectParserConfig autoDetectParserConfig) {
        if (parseContext.get(RecursiveParserWrapper.RecursivelySecureContentHandler.class) != null) {
            return autoDetectParserConfig.getContentHandlerDecoratorFactory().decorate(contentHandler, metadata, parseContext);
        }
        ParseRecord parseRecord = (ParseRecord) parseContext.get(ParseRecord.class);
        return (parseRecord == null || parseRecord.getDepth() == 0) ? autoDetectParserConfig.getContentHandlerDecoratorFactory().decorate(contentHandler, metadata, parseContext) : contentHandler;
    }

    private static Parser getParser(TikaConfig tikaConfig) {
        return tikaConfig.getAutoDetectParserConfig().getDigesterFactory() == null ? tikaConfig.getParser() : new DigestingParser(tikaConfig.getParser(), tikaConfig.getAutoDetectParserConfig().getDigesterFactory().build(), tikaConfig.getAutoDetectParserConfig().getDigesterFactory().isSkipContainerDocument());
    }

    private void initializeEmbeddedDocumentExtractor(Metadata metadata, ParseContext parseContext) {
        if (parseContext.get(EmbeddedDocumentExtractor.class) != null) {
            return;
        }
        if (((Parser) parseContext.get(Parser.class)) == null) {
            parseContext.set(Parser.class, this);
        }
        EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory = this.autoDetectParserConfig.getEmbeddedDocumentExtractorFactory();
        if (embeddedDocumentExtractorFactory == null) {
            embeddedDocumentExtractorFactory = new ParsingEmbeddedDocumentExtractorFactory();
        }
        parseContext.set(EmbeddedDocumentExtractor.class, embeddedDocumentExtractorFactory.newInstance(metadata, parseContext));
    }

    private void maybeSpool(TikaInputStream tikaInputStream, AutoDetectParserConfig autoDetectParserConfig, Metadata metadata) {
        if (tikaInputStream.hasFile() || autoDetectParserConfig.getSpoolToDisk() == null) {
            return;
        }
        if (autoDetectParserConfig.getSpoolToDisk().longValue() == 0) {
            tikaInputStream.getPath();
            metadata.set(HttpHeaders.CONTENT_LENGTH, Long.toString(tikaInputStream.getLength()));
        } else if (metadata.get(HttpHeaders.CONTENT_LENGTH) != null) {
            try {
                if (Long.parseLong(metadata.get(HttpHeaders.CONTENT_LENGTH)) > autoDetectParserConfig.getSpoolToDisk().longValue()) {
                    tikaInputStream.getPath();
                    metadata.set(HttpHeaders.CONTENT_LENGTH, Long.toString(tikaInputStream.getLength()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public AutoDetectParserConfig getAutoDetectParserConfig() {
        return this.autoDetectParserConfig;
    }

    public Detector getDetector() {
        return this.detector;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:6:0x001a, B:8:0x0031, B:11:0x004b, B:13:0x0051, B:15:0x0059, B:17:0x0064, B:18:0x0068, B:19:0x006f, B:21:0x0070, B:23:0x0078, B:24:0x0080, B:26:0x0083, B:31:0x008b, B:32:0x008e, B:34:0x0042), top: B:5:0x001a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:6:0x001a, B:8:0x0031, B:11:0x004b, B:13:0x0051, B:15:0x0059, B:17:0x0064, B:18:0x0068, B:19:0x006f, B:21:0x0070, B:23:0x0078, B:24:0x0080, B:26:0x0083, B:31:0x008b, B:32:0x008e, B:34:0x0042), top: B:5:0x001a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:6:0x001a, B:8:0x0031, B:11:0x004b, B:13:0x0051, B:15:0x0059, B:17:0x0064, B:18:0x0068, B:19:0x006f, B:21:0x0070, B:23:0x0078, B:24:0x0080, B:26:0x0083, B:31:0x008b, B:32:0x008e, B:34:0x0042), top: B:5:0x001a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    @Override // org.apache.tika.parser.CompositeParser, org.apache.tika.parser.Parser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) {
        SecureContentHandler createSecureContentHandler;
        if (this.autoDetectParserConfig.getMetadataWriteFilterFactory() != null) {
            metadata.setMetadataWriteFilter(this.autoDetectParserConfig.getMetadataWriteFilterFactory().newInstance());
        }
        TemporaryResources temporaryResources = new TemporaryResources();
        try {
            TikaInputStream tikaInputStream = TikaInputStream.get(inputStream, temporaryResources, metadata);
            maybeSpool(tikaInputStream, this.autoDetectParserConfig, metadata);
            MediaType detect = this.detector.detect(tikaInputStream, metadata);
            Property property = TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE;
            try {
                if (metadata.get(property) != null) {
                    if (!metadata.get(property).equals(detect.toString())) {
                    }
                    if (tikaInputStream.getOpenContainer() == null && this.autoDetectParserConfig.getThrowOnZeroBytes()) {
                        tikaInputStream.mark(1);
                        if (tikaInputStream.read() != -1) {
                            throw new ZeroByteFileException("InputStream must have > 0 bytes");
                        }
                        tikaInputStream.reset();
                    }
                    ContentHandler decorateHandler = decorateHandler(contentHandler, metadata, parseContext, this.autoDetectParserConfig);
                    createSecureContentHandler = decorateHandler == null ? createSecureContentHandler(decorateHandler, tikaInputStream, this.autoDetectParserConfig) : null;
                    initializeEmbeddedDocumentExtractor(metadata, parseContext);
                    super.parse(tikaInputStream, createSecureContentHandler, metadata, parseContext);
                    temporaryResources.dispose();
                    return;
                }
                super.parse(tikaInputStream, createSecureContentHandler, metadata, parseContext);
                temporaryResources.dispose();
                return;
            } catch (SAXException e9) {
                createSecureContentHandler.throwIfCauseOf(e9);
                throw e9;
            }
            metadata.set(HttpHeaders.CONTENT_TYPE, detect.toString());
            if (tikaInputStream.getOpenContainer() == null) {
                tikaInputStream.mark(1);
                if (tikaInputStream.read() != -1) {
                }
            }
            ContentHandler decorateHandler2 = decorateHandler(contentHandler, metadata, parseContext, this.autoDetectParserConfig);
            if (decorateHandler2 == null) {
            }
            initializeEmbeddedDocumentExtractor(metadata, parseContext);
        } catch (Throwable th) {
            temporaryResources.dispose();
            throw th;
        }
    }

    public void setAutoDetectParserConfig(AutoDetectParserConfig autoDetectParserConfig) {
        this.autoDetectParserConfig = autoDetectParserConfig;
    }

    public void setDetector(Detector detector) {
        this.detector = detector;
    }

    public AutoDetectParser(Detector detector) {
        this(TikaConfig.getDefaultConfig());
        setDetector(detector);
    }

    public AutoDetectParser(Parser... parserArr) {
        this(new DefaultDetector(), parserArr);
    }

    public AutoDetectParser(Detector detector, Parser... parserArr) {
        super(MediaTypeRegistry.getDefaultRegistry(), parserArr);
        setDetector(detector);
        setAutoDetectParserConfig(AutoDetectParserConfig.DEFAULT);
    }

    public AutoDetectParser(TikaConfig tikaConfig) {
        super(tikaConfig.getMediaTypeRegistry(), getParser(tikaConfig));
        setFallback(buildFallbackParser(tikaConfig));
        setDetector(tikaConfig.getDetector());
        setAutoDetectParserConfig(tikaConfig.getAutoDetectParserConfig());
    }

    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata) {
        ParseContext parseContext = new ParseContext();
        parseContext.set(Parser.class, this);
        parse(inputStream, contentHandler, metadata, parseContext);
    }
}
